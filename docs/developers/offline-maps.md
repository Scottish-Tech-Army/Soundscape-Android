---
title: Offline maps
layout: page
parent: Information for developers
has_toc: false
---
# Offline maps
A new feature for Android Soundscape is support for using offline maps. These maps are extracts of the planet wide .pmtiles map that can be downloaded to users' phones so that the app can run without accessing the Internet. This document aims to describe the processes for creating and using those extracts.

## Generating extracts
The `pmtiles` tool <https://github.com/protomaps/PMTiles> is very efficient at creating extracts either from a bounding box, or from a GeoJSON region. We've now got a couple of Python scripts to automate the process.

Both scripts, the canonical `world_countries_and_city_groups.geojson` they consume, and the supporting build shell scripts live in the `soundscape-maps/` directory of our planetiler fork: <https://github.com/davecraig/planetiler-openmaptiles/tree/main/soundscape-maps>. The same repo is described in more detail in [Mapping data]({% link developers/mapping.md %}); the offline-maps pipeline runs on top of the same planet-wide `.pmtiles` file that the online tile server uses.

### step1-generate-geojson-for-extracts.py
This script generates a GeoJSON file with a `Feature` for each extract that we want to generate. At it's simplest it generates a `Feature` for every country in the world using data from GeoNames <https://download.geonames.org/export/dump/>. However, it can also be configured to output a `Feature` for each of the states or provinces for specific countries, and even to generate a coalesced `Feature` for every city in the world. The country and state `Feature` (known in geonames as admin1) are expanded so that there is a large overlap between adjacent `Feature` and also simplified so that the polygons contain fewer corners. That's important as we want to keep the size of the GeoJSON down because it forms the basis of what ends up being parsed when choosing extracts from within the app.
The countries that are split up are currently:
* USA
* Canada
* China
* Japan
* India
* Russia
* Australia
* Germany
* Poland

They were chosen because the country files were the largest and were easy to split up. There's some more finessing required here - possibly to group some of the Japan prefectures into larger zones, to split the UK into countries and to decide what to do about France which has very small departments.

The GeoJSON file is currently around 1MB uncompressed which is very manageable and can easily be viewed on <https://geojson.io> to check that it looks as expected.

Many countries end up as `MultiPolygon` - the UK is currently two `Polygon`, one for most of the UK and the other for Rockall, a tiny island in the Atlantic. This requires some care when dealing with it and we need to improve the `FeatureTree` support so that we can efficiently search to find which extracts apply to a given location.

### step2-generate-extracts-from-geojson.py
Once we're happy with GeoJSON we pass it in to this script which creates the extracts themselves. Each extract is a standalone `.pmtiles` file that can be downloaded and used directly by the app. It also outputs a GeoJSON file which is the input GeoJSON file with the addition of properties for each `Feature` which contain the size of the extract, its filename and its schema version (see [Schema version](#schema-version)). This is so the app can allow for informed selection of different extracts. With only country extracts being generated, most users will only have a single extract that includes their location, but if we add smaller city extracts then the number to choose from will increase.

The script also writes each extract's manifest entry, without the size, into the extract's own metadata as `soundscape:extract`, using `pmtiles edit`. It is how the app identifies an extract that was passed on as a file (see [Importing an extract from a file](#importing-an-extract-from-a-file)). Running the script again on extracts which don't have it adds it without cutting them again. To see it:

```
pmtiles show <file>.pmtiles --metadata | jq '."soundscape:extract".properties'
```

## Serving up the extracts
The extracts are all going to be made available from R2 on Cloudflare. This is by far the most cost effective way to serve up large files. The cost is for storage only (~1.5 cents per GB) with no charge for the bandwidth used downloading the files. There is a very small charge for each download, but there is a large number of free downloads (millions!) and so we should never hit that limit. 

The manifest will be hosted there too and the cost should be less than around $5 per month - all the cost of the storage of all the extracts.

## App behaviour
During onboarding, the app will offer the option of downloading offline maps. Extracts that cover the user's current location will be suggested and the user can either download them or choose to run in online mode. There will also be a list based download user interface which will categorize the extracts by continent and country. These can be shown on top of our map, but the list approach is generally much more accessible. We need to consider how we are going to deal with translations for this, though initially country and state names may just be in English.

It will be possible to download the extracts to either internal or external (microSD card) storage.

The `maplibre` code can work directly from a `.pmtiles` file, but it can only handle a single file. We'll either have to write some code to make multiple files appear as a single file, or have an initial limit of one extract per user.

Our own audio code which parses `.pmtiles` can use multiple sources, though there may be a small performance hit.

### Importing an extract from a file
Some users can't reach the extract server at all: from Iran, requests to it time out. For
them, *Import offline map from file* on the Offline maps screen installs a
`.pmtiles` file that someone else downloaded and passed on. On Android, opening such a file from a
messaging app or file manager also imports it: `SoundscapeIntents` recognises it by its `PMTiles`
magic bytes, not by MIME type, because those apps send it as `application/octet-stream`.

`OfflineMapManager.importExtract` follows the same steps as a download. It copies the file to a
`.downloading` temp file, checks it with `isPmtilesUsable`, moves it to
`<logical name>.v<timestamp>.pmtiles`, writes the sidecar and deletes other versions. The logical
name decides what the import replaces, so importing Glasgow replaces a downloaded Glasgow.

The file's name can't be relied on: WhatsApp sends a map as `DOC-20261227-WA0000.bin`. So
`identifyExtract` looks for the extract's manifest entry in this order:

1. The entry in the file's own metadata, `soundscape:extract`, which step 2 writes. It works with no
   manifest. It is ignored if the file's header bounds are for a different area, because
   `pmtiles extract` copies the metadata into anything that is cut from an extract.
2. The entry in the manifest whose area has the same bounds, for extracts generated before that.
3. The entry in the manifest with the file's name (`importedExtractName` drops the " (1)" that
   messaging apps add).

The entry is what's written to the sidecar. When there isn't one, the sidecar is built from the file's
header bounds and its name, and the next time the manifest loads `completeImportedMetadata` tries
again, renaming the file if it had the wrong name.

On iOS, opening a `.pmtiles` file from Files, AirDrop or a messaging app imports it too:
`project.yml` declares the type, and `IntentBridge` passes the file to `IosOfflineMapImporter`. A
file in the app's own Inbox is moved into place. Files opens the user's own file where it is, so
that one is copied, never moved; on the phone's own storage the copy is an APFS clone, which takes
no extra space.

From a share sheet (WhatsApp's, for one), the file reaches the app only if the Share Extension
turns it down. When both accept an item, the share sheet's "Soundscape" is the extension, which
handles Apple Maps places and links but can't hand a file to the app. A file URL conforms to
`public.url`, and a messaging app may add a text caption, so the extension's
`NSExtensionActivationRule` in `project.yml` turns down any item that has a file, an offline
map, a route or a GPX file in it.

### Sharing a downloaded extract
The details of a downloaded map have *Share offline map*, and on Android *Save a copy* as well.
Neither is offered for a damaged map. Extracts are large, so sharing never makes a copy first:

- **Android** (`AndroidOfflineMapExporter`) shares a `FileProvider` URI for the app's own file.
  `file_paths.xml` has a `root-path` for `storage/`, because an extract can be on an SD card and
  `external-files-path` only covers the phone's own storage. *Save a copy* opens the system's
  "save to" screen and copies the file there, as Android's share sheet often can't save a file.
- **iOS** (`IosOfflineMapSharer`) shares a hard link to the app's own file, and deletes the link
  when the share sheet finishes. The share sheet has *Save to Files*, so there is no separate
  button.

Both give the file its logical name (`glasgow-gb.pmtiles`), without the local timestamp.
`OfflineMapManager.exportExtract` runs *Save a copy* as the manager's download job, so it shows
progress, can be cancelled, and can't overlap a download, import or update.

### When an extract was built
The offline map details show the day the extract was built, which isn't the date of its OpenStreetMap
data: two builds can use the same data. Step 2 records it as `created` in the manifest entry, both in
the manifest and inside the extract. Extracts from before that only have the build prefix of their
filename in the manifest (`20261206-2149-`), which is kept in the sidecar when one is downloaded. An
imported file without `created` gets the manifest's date only if it is exactly the manifest's size, as
otherwise it is from another build. `planetiler:buildtime` in the metadata is no use here: it is when
the planetiler program was built.

## Map updates
Whenever we rebuild the planet wide map we should regenerate all of the extracts. Users don't have to download new extracts just because the OpenStreetMap data is fresher. However, when we add data to the maps that new app features rely on, users need new offline maps for those features to work, and the app tells them so.

### Schema version
The planet wide map carries a Soundscape schema version, an integer that we bump by hand only when the tile contents change in a way the app makes use of. It's `SOUNDSCAPE_SCHEMA` in `OpenMapTilesProfile.java` in our planetiler fork, which writes it into the JSON metadata of the `.pmtiles` file as `soundscape:schema`. The comment beside it records what each version added. `pmtiles extract` copies the metadata unchanged, so every extract carries the same version, and `step2-generate-extracts-from-geojson.py` reads it from the planet wide map and adds it to every manifest `Feature` as a `schema` property. Maps built before the version existed have no `soundscape:schema` and count as version 0.

To check the version of any `.pmtiles` file:

```
pmtiles show <file>.pmtiles --metadata | jq -r '."soundscape:schema" // 0'
```

The planet build runs the packaged jar, not the compiled classes, so after changing the profile run `./mvnw package -DskipTests` before building, or the new version won't be in the map.

On the app side, `WANTED_EXTRACT_SCHEMA` in `Configuration.kt` is the version that the app makes use of. The app reads the version from each downloaded extract itself, and when the Offline maps screen loads the manifest it flags any extract whose version is lower than both the manifest's `schema` for that extract and `WANTED_EXTRACT_SCHEMA`. Flagged extracts show *Update this map to use new Soundscape features.* in the list of downloaded maps. This means that:

* a routine rebuild with the same version flags nothing,
* a version the app doesn't use yet flags nothing, so the server can be updated before the app,
* and an app release that wants a version the server doesn't have yet flags nothing until the new extracts are published.

So adding new map data for a feature means bumping `SOUNDSCAPE_SCHEMA`, rebuilding the planet wide map and the extracts, and bumping `WANTED_EXTRACT_SCHEMA` in the app release that uses the new data.


## Minimum viable release
I think we could ship this to Beta testers once we have:
* Extracts for each country or states/provinces available with associated metadata
* Support for a single downloaded extract within the app

This covers the use cases for a lot of users where they just need a single region. The extracts may be too large for some users, and that's where we need to look at how to improve our extracts via groups of cities etc.

We do need to take care that we are happy with the metadata format prior to shipping initial support. We want to try and avoid dealing with multiple versions of the metadata. Once we ship parsing a type of metadata in the app then we'll have to ensure that format is supported 'forever' on the server. However, hopefully any changes will just be the addition of new properties to the GeoJSON `Feature` and so there'll be some amount of backwards compatibility.