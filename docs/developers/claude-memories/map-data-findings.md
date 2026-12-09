---
title: Map data findings
layout: page
parent: Claude memories
grand_parent: Information for developers
has_toc: true
---

# Map data findings

Measurements of what our vector tiles really contain, and of how OpenStreetMap data really
looks, made while working on features that depend on them. The tile build itself is described
in [Mapping data]({% link developers/mapping.md %}). Each finding below says how it was measured,
so that it can be measured again when the tiles change.

* TOC
{:toc}

## Probing the tiles

GDAL reads `.pmtiles` directly, which is the quickest way to look at a layer without writing a
test:

```
ogr2ogr -f CSV /vsistdout/ -lco GEOMETRY=AS_XY -t_srs EPSG:4326 \
  -select name,class,rank -spat <west> <south> <east> <north> -spat_srs EPSG:4326 \
  glasgow-gb.pmtiles poi
```

## Highway junctions are in `transportation_name`

Motorway junctions and named interchanges are in the tiles already, as **point** features in the
`transportation_name` layer with `subclass=junction`. They aren't only motorway features: `class`
is `motorway` for numbered motorway junctions (`ref`="2", `name`="Robroyston"), and also
`primary`, `trunk` or `tertiary` for named interchanges that often have no number (`Cousland
Interchange` on the A899/A705 near Edinburgh).

An earlier search concluded the data wasn't in the schema, because it looked for a tag *key*
called `junction`. It is a `class`/`subclass` *value* on point features. That's why the tree is
`TreeId.HIGHWAY_JUNCTIONS` and not "motorway junctions". `extractHighwayJunctions` in
`MvtToGeoJson.kt` reads every one, whatever its class. `MvtTileTest.testHighwayJunctionParsing`
checks Robroyston and Cousland Interchange. Travel mode prefers the major classes and only falls
back to minor ones after a quiet spell (`GeoEngineHelpers.kt`).

If a junction callout is missing its road's name or number, look at the tiles first. The road
segments at an interchange are short, and a tile build without the `ref` backfill (see
[Mapping data]({% link developers/mapping.md %})) left many of them with no name and no ref. That
was fixed in the tile build, not in the app, and inferring refs app-side was tried and removed.

## POI `rank` is a per-tile ordinal

OpenMapTiles `rank` reaches the app on the `poi`, `place`, `park` and `mountain_peak` layers, in
`MvtFeature.properties["rank"]` (exposed as `omtRank` in `geoengine/utils/PoiRanking.kt`). It is
**not** a global importance score. It restarts in every z14 tile, in order of OpenMapTiles class
importance, with unnamed POIs pushed later. Measured on `glasgow-gb.pmtiles`, counting only
features inside each tile:

| Tile | POIs | Highest rank | Named | Median rank of named |
|---|---|---|---|---|
| Glasgow centre | 2647 | 379 | 1359 | 58 |
| Byres Road | 1167 | 286 | 238 | 14 |
| Milngavie | 586 | 138 | 192 | 20 |
| A park | 42 | 11 | 11 | 2 |

So the same kind of shop is rank 58 in the city centre and rank 2 in a park. A bench in a quiet
tile outranks a restaurant in a busy one. Dividing by the tile's highest rank (`rank / maxRank`)
puts those medians between 0.05 and 0.18, so that is comparable if a normalised value is ever
needed.

Two consequences:

1. The map style's label thresholds (rank below 7 at z14, below 20 at z15) are useless for
   callouts. Within AutoCallout's 50 m search, ordinary high-street POIs sit at rank 27-121, so
   everything in range lands in one bucket. At six real locations, fixed thresholds changed the
   chosen POI in none of them.
2. OpenMapTiles puts railway and bus at the top of every tile. Anything ranked over a tree that
   includes transit answers "bus stop" to everything, and `TreeId.POIS` includes the transit
   stops.

So rank POIs relative to the candidates in hand, not against fixed values, and leave transit and
user markers out of the ranking. Penalising low ranks also *promotes* anything left out of the
ranking. `PoiRankStrategy` and `PoiRankStrategyTest` compare the approaches.

## Which places survive at lower zooms

The settlement grid is `ProtomapsGridState(zoomLevel = 12, gridSize = 3)` (`GeoEngine.kt`). At
56°N that only guarantees about 4 km around the user, and the grid supports only 1-3 tiles a side.
More reach therefore means a lower zoom, but the `place` layer loses features as zoom drops. Here
is what survived, comparing 3x3 grids at each zoom on `glasgow-gb.pmtiles` (the lower-zoom grid
covers more ground, so a missing name is a real loss):

| | z12 to z11 | z12 to z10 |
|---|---|---|
| Rural hamlets | all kept | all lost |
| Rural villages | all kept | all kept |
| Urban suburbs (`place=suburb`) | 91 of 201 lost | 196 of 201 lost |
| Urban hamlets | all kept | all lost |
| Towns and cities | all kept | all kept |

The suburbs lost at z11 are exactly the Glasgow neighbourhood names that near-field naming relies
on: Cowcaddens, Garnethill, Dennistoun, Shawlands, Govanhill, Partick.
`testTravelCalloutSettlementSizeVariesWithRoadClass` expects "Cowcaddens". **Keep the z12 grid for
naming where the user is.** Anything that needs settlements further away, such as a lookahead for
villages and towns 10 km off, needs its own low-zoom grid. A z10 3x3 grid is about 66 km across,
holds about 166 features, and still has every real village.

## Addresses

### `addr:interpolation` needs nothing

In OSM, an interpolation line stands for a run of house numbers between two tagged end nodes. The
line isn't in our tiles, and doesn't need to be. Measured on the Ontario extract, in Sauble Beach
with 625 CanVec-imported interpolation ways: the end nodes carry `addr:housenumber` and
`addr:street`, so they are in the `housenumber` layer already. `StreetDescription` interpolates
along the same side of the road, and places numbers in the middle of a run 9-17 m from the true
point, which is just the setback from the road.

### When `addr:street` doesn't match the road

Houses are filed under `streetKey(addr:street)` and matched to roads by the same key
(`SearchNormalization.kt`). The key is the search-normalised name, without possessives, and with
every ordinal reduced to its number: "Fifth" and "5th" are both 5, and so are "1a" and "1ª". A
survey of 15 house-dense tiles in each of 13 test extracts found these mismatches:

* Accents, case and apostrophes: "Velez Sarsfield" against "Vélez", "St. Owen's" against
  "St. Owen", and in Persian a zero-width non-joiner against a space. The key takes care of case,
  accents and possessives through `normalizeForSearch`; check the Persian case against that
  function before relying on it.
* Ordinals written differently: "1a" against "1ª", "Rua 1 de Junho" against "1º", "5th" against
  "Fifth". Handled by the key.
* Shortened names, worst in Argentina ("Sarmiento" for "Domingo Faustino Sarmiento"; about 20% of
  addresses in Río Gallegos) and Tehran (without the "شهید" prefix). `isShortenedStreetKey` accepts
  a shortened form only where it is unambiguous across the whole grid. A rule that looked for the
  road within 250 m of each house placed about a third more of these houses, but made describing
  a street 2.6-8 times slower.
* Abbreviations ("Pje" for Pasaje) and typos: not handled.
* In Helsinki and Tallinn, most unmatched houses had no named road within 100 m at all (set-back
  estates).

A house placed by street name must also be within 250 m of that street
(`MAX_HOUSE_DISTANCE_FROM_STREET` in `StreetDescription.kt`). That costs at most 1% of placed
houses in any test extract, and the houses it drops had collapsed onto the end of the street
anyway. Sauble Beach roads also change spelling partway along ("Second" becomes "2nd Avenue
North"), so following a street uses `isSameStreet`.

When benchmarking search changes on a desktop, the noise is ±20-60% at 7 repeats. Use 21 or more
repeats before believing a difference.

### Japanese block addresses

Japanese addresses are mostly block-based. The ward is `addr:suburb`, the district
`addr:quarter`, the chōme `addr:neighbourhood`, the block `addr:block_number` and the building
`addr:housenumber`: written 北区梅田三丁目1-1. The tile build emits all of these in the
`housenumber` and `poi` layers, and `JapaneseAddress.kt` reads them.

Measured in the Kansai extract's `housenumber` layer: in central Osaka 94% of addresses have
`block_number`, 86% `neighbourhood` and only 3% a street. Kobe and Sakai are similar, while Kyoto
is mostly street-based (42% have a street). The chōme is tagged in three ways:

* `neighbourhood=梅田三丁目` alone, the most common;
* `quarter=豊崎` with `neighbourhood=3` (or `2丁`, `4丁目`);
* `neighbourhood=豊崎3`.

There is junk too: whole addresses with commas in `neighbourhood`, and floors such as
"フジタビル1BF" in `housenumber`.

Some addresses put the district in `addr:street` and pack the chōme, block and building into
`addr:housenumber` (神戸市中央区北長狭通 with "1-31-35"). `blockAddressTaggedAsStreet` in
`MvtToGeoJson.kt` rewrites those into block fields, **but only when the tile has no road of that
name**. 道頓堀 1-4-17 and 近鉄今里駅前通 4-11-12 are real street addresses with tests. Names ending
in 通り are roads, while official district names end in a bare 通, and Kyoto's 河原町通 are genuine
streets. Rural land-lot numbers (平岡町新在家 with "2214-57") can't be placed along any road.

OpenCage's address-format template for `JP_ja` had no `fallback_template`. An address with no road
and no postcode (most Japanese ones) therefore silently used the default smallest-first format.
One was added in `shared/src/commonMain/resources/address/worldwide.json`. Korean and Chinese
templates may have the same gap.
