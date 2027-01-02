---
title: Release notes
layout: page
nav_order: 5
has_toc: false
lang: en-GB
permalink: /release-notes.html
---

# Release notes

Soundscape 2.0 is a big release and is now in production on Android. The headline change is that
Soundscape now has something useful to say when you're travelling by car, bus or train, rather than
only when you're on foot. However, there's also a great deal of smaller work on how places are described,
twenty-one new languages, and a long list of fixes.

Notes for older versions are on the [Release notes for 1.x]({% link v1.0-release-notes.md %}) page.

## Changes in 2.0.136

These are the changes since the previous production release, 2.0.120.

* **Soundscape warns you when you open it if location isn't working**, and says why it can't tell
  you what is around you: for example, because it isn't allowed to use your location, or because
  location is turned off on your phone. The warning is read by your screen reader, or spoken by
  Soundscape if you don't use one. On iPhone, it also warns you if callouts will stop when you lock
  your phone.
* **A new *Troubleshooting* screen in the main menu** shows whether Soundscape has the permissions
  and phone settings it needs, and tapping one that's wrong helps you put it right. The screen also
  shows how accurate your location is, plays a test message so that you can check the audio, and has
  *Contact support*. *Reset settings to defaults* has moved here from *Settings*.
* **When you're walking, Soundscape says which way you're going along the road ahead**, for example
  *Ahead Moor Road, heading north*.
* **Places are described more accurately.** A pub is no longer described as an *Off-licence*, or a
  charging point as a *Petrol Station*. Many more kinds of place are described, such as escape rooms
  and parcel lockers, and gates, stiles and barriers have clearer names.
* **Farms are called out.** On smaller roads, Soundscape tells you about farms with a name as you
  pass them in a vehicle. A farm without a name is now called *Farm*, both when you're walking and
  in *Around Me* and *Ahead of Me*.
* **A new *Directions mode* setting**, which replaces *Relative directions mode*. The default,
  *Compass points*, works as before: *Around Me*, *Ahead of Me* and *Nearby Markers* give compass
  points, and the automatic callouts use left, right and ahead. Choosing *Clock face*, *Degrees* or
  *Left/Right* now uses that for *Around Me*, *Ahead of Me* and *Nearby Markers* as well as for the
  automatic callouts. The direction you're travelling in is always given as a compass point.
* **Three sounds from the original Soundscape app are back**: a sound when Soundscape starts or
  wakes up, a sound when you mute the beacon, and a sound before Soundscape tells you which road is
  ahead of you, or which road you're travelling along.
* ***My Location* says a house number or nearby place from its direction**, rather than from where
  you're standing, so you can hear which side it's on.
* ***My Location* answers sooner** when the internet connection is slow and your phone already knows
  the address.
* **Beacon fixes.** A beacon that had gone silent now comes back when you unmute it, or after a
  phone call or a change of headphones. A new beacon or route always starts unmuted, even if you
  muted the previous one. Pressing next or previous quickly while following a route no longer leaves
  the wrong beacon playing, and *Stop Beacon* from a shortcut or voice assistant now removes the
  beacon from the home screen too.
* **On Android, callouts are no longer cut short** when a busy phone is slow to produce the speech.
  This could also stop the next callout from being spoken.
* **On Android, a callout is no longer lost** when the phone has just closed its speech engine to
  free memory and can restart it quickly.
* **On Android, callouts no longer stop for minutes at a time** when the phone's speech engine fails
  to start speaking.
* On Android, a crash that could happen when headphones or another audio device disconnected has
  been fixed.
* On iPhone, opening *Settings* no longer crashes after you've changed some of the switches there.
* ***Marker created* and *Route created* are spoken again** when you save a marker or a route.
* **Searching for a street address lists the nearest match first**, when several towns have the same
  address.
* **Place names.** A place is called by its name in your language, then by its English name if
  your language is written in Latin letters, and otherwise by its local name. Computer-generated
  spellings in Latin letters are no longer used.
* **Offline maps can be shared with other people**, who can install them without downloading
  anything. See [Sharing offline maps](#sharing-offline-maps) for why you might want to, and how.
* **The details of an offline map show the date it was created**, so you can compare the map on your
  phone with the latest one.
* **Offline maps say what they cover**: a city and its surrounding area, a whole state or province,
  or a whole country. Some, such as Quebec and New York, have the same name as a city in them.
* **Callouts and place names are clearer in most languages**, with many corrections to grammar and
  wording. Most of these were made with AI and haven't been checked by a native speaker, so please
  tell us about anything that sounds wrong through *Contact support*.

### Sharing offline maps

With an offline map, Soundscape works without an internet connection. Until now, everyone had to
download their own. Now one person can download a map and pass it on, which helps when:

* someone can't download maps, because their connection is slow or unreliable, or can't reach our
  server
* mobile data is expensive, or limited: a map can be sent straight to a phone nearby, without using
  any
* a group is going to the same place, and only one of them needs to download the map.

To share a map that you've downloaded:

1. Open the menu and select *Offline maps*.
2. Select the map under *Maps already downloaded*.
3. Select *Share offline map*, then choose how to send it. Maps are often too big for email, but many
   messaging apps can send them. To send one to a phone nearby, use Quick Share on Android or AirDrop
   on iPhone.

On Android, you can also select *Save a copy* to save the map where you choose, such as a USB drive.
On iPhone, choose *Save to Files* after selecting *Share offline map*.

To install a map that someone has sent you:

1. Save the file on your phone.
2. Open the menu and select *Offline maps*.
3. Select *Import offline map from file*, then choose the file.

You can also open the file with Soundscape, straight from the app you received it in. Maps can be
shared between Android and iPhone, but both people need this version of Soundscape or later.

## Changes between 2.0.95 and 2.0.120

We've fixed several problems that were reported since 2.0.95, with callouts being more dependable
and addresses more accurate:

* Walking callouts start sooner after you get off a bus or out of a car, and Soundscape is quicker
  to notice when your train has pulled out of a station.
* Intersection callouts are clearer and more accurate, including when you're walking on a pavement
  that's mapped separately from the road. Two junctions a few metres apart that lead to the same
  place are now called out only once.
* Soundscape tells you when a road ends at a gate you can't get through.
* Paths are described better around stations, for example *Path to Platform*, and shared-use paths
  such as canal towpaths are announced when you join them instead of being treated as a road's
  pavement.
* *My Location* no longer goes silent on a poor network connection.
* A problem with downloading offline maps has been fixed.
* The roads at an intersection are always described in order from left to right.
* House numbers are found more reliably when the address spells the street differently from the map,
  for example with or without accents, as a shortened name, or with *1st* written as *First*.
* Rivers that are mapped as an area of water are called by the river's name.
* Lithuanian has been added, and many translations now describe an unnamed railway or tram line
  correctly rather than naming the train or tram.

Some things work a little differently. Soundscape can now use your phone's step counter to tell when
you're walking, so it notices sooner that you've got out of a vehicle or stopped; you'll be asked
for a new *Physical activity* permission (*Motion & Fitness* on iPhone) when you first open this
version. Voices are now grouped by language, tapping one plays a sample, and choosing *Auto* uses
the default voice for your language. The *Share recording of travel* menu item has gone: with
*Enable recording of travel* turned on, *Contact support* asks whether to include your recorded
journey, which now always covers the last hour. You can choose the app's language in *Settings*
again. On iPhone, setup now asks for location access and the new permission up front, and explains
how to allow location access *Always*, which Soundscape needs to keep working in your pocket.

## What's new in 2.0

* **Callouts while travelling by car, bus or train.** Soundscape recognises when you're moving at
  speed and describes your journey instead of your immediate surroundings.
* **Told when you cross water and railways.** Rivers, canals, firths and railway lines are called
  out as you cross them, whether you're walking or travelling.
* **Choose how much Soundscape says.** A new *Callout Detail* setting makes Soundscape quieter in
  busy places, and *Places to Call Out* lets you choose which kinds of place you hear about. You
  can change the detail from your headphone buttons as you walk.
* **Know how far away the next intersection is.** Intersections are announced at a consistent
  distance as you approach, and the callout now says how far away the kerb is.
* **Search for a type of place, or a coordinate.** Search for "pharmacy" or "bus stop" to find the
  nearest ones, whatever they're called, or paste in coordinates, a map link or a plus code.
* **Separate Markers and Routes buttons.** The *Markers and Routes* screen and its two tabs have
  been split into a *Markers* screen and a *Routes* screen, each with its own button on the home
  screen. The Markers screen has a *New* button for saving your current location or a place nearby.
* **Open a place in another map app**, such as Google Maps, from Location Details or the lists.
* **More from the beacon on the home screen.** It now shows the distance and direction, and has
  screen reader actions to call out the beacon, hear more about it or save it as a marker.
* **Better addresses and place names.** Places that have no address of their own now get the street
  and area they're in, house numbers are matched to the correct side of the street, and bus stops
  in Great Britain use their official names.
* **Twenty-one new languages**, bringing the total to 47. The documentation website is translated too.
* **Wake On Leave.** When you put Soundscape to sleep, a new *Wake On Leave* button snoozes it
  instead, and it wakes up by itself when you leave.
* **Shorter, more natural distances**, using larger units when you're moving quickly.
* **A quicker way out.** *Exit Soundscape* is now at the top of the main menu.
* **Offline map improvements**, including updating a downloaded map in place and a map of the
  available regions on this website.
* **A lot of accessibility work** on TalkBack, particularly around the onboarding screens.
* **A great many crash and stability fixes.**

The voice control feature has been **removed** in 2.0. See [Things that have been
removed](#things-that-have-been-removed) below for what to do instead.

---

## In more detail

### Travelling by car, bus or train

This is the largest new feature for existing users. Previously Soundscape had very little to say
once you got into a vehicle - it carried on describing your immediate surroundings, which at speed
meant a stream of things you had already gone past.

Soundscape now notices when you're travelling faster than walking pace and changes what it tells
you. There's nothing to switch on, and it goes back to normal by itself once you slow down or get
out and walk.

While you're travelling you'll hear:

* **Where you are**, every so often - the road you're on and the direction you're going, for
  example "Travelling north along M8". Roads with a number are announced by their number, and
  Soundscape won't keep re-announcing the same road each time its street name changes. A road is
  only named once you've stayed on it for a short distance, so a run of turns through a housing
  estate doesn't bring a callout at every corner.
* **Towns and villages** you're heading towards, with the distance, as well as ones you're moving
  away from or simply passing.
* **Motorway junctions and exits** as you reach them, on the carriageway you're on - not ones on a
  road you're passing nearby, or on the other side of the motorway.
* **Large landmarks** as you pass them, such as parks, hospitals, stadiums and shopping centres.
* **Bus, tram and train stops** as you pass them. Soundscape only mentions the stops on your side
  of the road, since the ones on the far side serve the opposite direction.
* **Rivers, canals and railways you cross.**
* **Tunnels**, which mainly explains why Soundscape is about to go quiet - there's no GPS signal
  inside one.

On a **train**, Soundscape works out that you're on a railway rather than a road, and tells you
which towns you're passing and how far you've come since the last station. Working this out is
harder than it sounds, because motorways and railway lines are often built alongside each other for
miles at a time, so a good deal of the work in this release went into not mistaking one for the
other.

The ordinary walking callouts - nearby shops, road crossings and so on - are deliberately held back
while you're travelling, and the distances at which things are announced are stretched a long way so
that you hear about something before you've passed it.

### Intersections

The most common question about intersection callouts was how far away the junction actually is.
Soundscape now tells you: "Intersection in 30 metres". The distance is measured to the kerb of the
road you're about to cross, rather than to the middle of the junction, because that's where you'll
actually stop.

The callout also arrives at a more consistent point. Previously it could come 45 metres out or 10
metres out, with nothing to tell the two apart. It now waits until the junction is about 30 metres
away, so the distance means roughly the same thing every time.

### Crossing water and railways

Soundscape now tells you when you cross a river, canal, firth, bay or railway line. This works when
you're walking as well as when you're travelling, and it covers going underneath as well as over the
top, so a footbridge and an underpass are both described.

### Choosing how much Soundscape says

The most common thing we hear about Soundscape is that there's too much of it in busy places like a
city centre. The *Manage Callouts* section of *Settings* now has three settings in place of the old
list of switches:

* **Callout Detail** is Silent, Essential, Simplified or Detailed. *Detailed* is what Soundscape has
  always done, and is where you start. *Simplified* leaves out minor paths and service roads and
  repeats itself less often. *Essential* calls out only streets, junctions and landmarks. *Silent* makes
  no automatic callouts at all, while beacons, routes and the home screen buttons carry on working.
  It replaces the old *Allow Callouts* switch, and if you had that switched off you'll find
  Callout Detail set to Silent. The levels apply when you're travelling too: *Simplified*
  describes the road you're on less often, and *Essential* names only main and numbered roads and
  leaves out bus stops.
* **Streets and Junctions** turns the callouts for intersections and the road you're on on or off.
* **Places to Call Out** is a list you can tick: Everything, Landmarks, Public Transit, Food and
  Drink, Groceries, Banks or No Places. Tick as many as you like - for example landmarks and bus
  stops. Your markers are always called out.

The right amount of detail changes as you walk, so you don't have to go into Settings to change
it. Pressing *previous* on your headphones steps the Callout Detail down one level at a time,
from Detailed through Simplified and Essential to Silent, then round to Detailed again. It says the new
level each time. This works in both media control modes, and it means the headphone buttons have
changed a little:

* In *Original* mode, *next* now calls out *Around Me* when no route is playing, and *My Location*
  is no longer on the buttons. While a route is playing, *next* and *previous* still move between
  waypoints.
* In *Audio menu* mode, *previous* no longer steps backwards through the menu. *Next* still moves
  through it and *play/pause* still selects. Markers and routes in the menu are now listed by name,
  and after you start one the menu goes back to the top rather than leaving you deep in the list.

### Searching

The search bar now understands more than place names:

* **Types of place.** Search for "pharmacy", "toilet", "cash machine" and so on, in your own
  language, and Soundscape lists the nearest places of that type, whatever they're called. Places
  with no name, like most toilets and benches, are listed by what they are, with their address.
* **Coordinates, map links and plus codes.** Paste in a pair of numbers, degrees and minutes, a
  link from Google Maps, Apple Maps or OpenStreetMap, or a plus code, and Soundscape gives you that
  exact spot. A bare pair of numbers can be read either way round, so where both make sense you're
  offered both, nearest first.
* **Searching offline.** Search now always looks in your downloaded maps as well as online, which
  finds far more unnamed places. If you search without an internet connection and have no offline
  map of where you are, Soundscape says so instead of just finding nothing.

### Opening a place in another app

Location Details has a new **Open in Maps App** button, which lists the map and navigation apps on
your phone. Tick *Always use this app* and the button changes to, for example, *Open in Google
Maps*, opening it straight away; a long press brings the list back. The Places Nearby and Markers
lists have *Open in* and *Share* screen reader actions as well.

### Markers and Routes

Markers and routes used to share one screen, *Markers and Routes*, with a tab for each, and it was
easy to lose track of which tab you were on. They are now two separate screens, each with its own
button on the home screen: *Markers* and *Routes*, just below *Places Nearby*.

Each screen has a *New* button at the top right. On the Routes screen it creates a route, as before.
On the Markers screen it's new: it lists *Current Location* and the *Places Nearby* categories, so
you can save a marker without going back to the home screen to find the place first. Screen readers
announce the buttons as *New Marker* and *New Route*.

### The beacon and markers

* The beacon on the home screen now shows its **distance and direction**, and a screen reader reads
  it as, for example, "Beacon at Milngavie Library, 390 metres, south east". Routes show the distance
  to the current waypoint in the same way.
* The beacon has three **screen reader actions**: *Call out Beacon* says where it is, *More Info*
  adds the street address, and *Add to Markers* saves it.
* You can once again **move a marker** by dragging the map from the Edit Marker screen.

### Better addresses and place names

A lot of work has gone into Soundscape describing places the way a person would:

* Places with no address of their own are now described by the street and area they're in, rather
  than being left vague.
* House numbers are matched to the correct side of the street. Previously an address could be
  reported from the opposite pavement.
* A place's address no longer repeats the place's own name back to you.
* Bus stops in Great Britain use their official public transport names, which are usually the ones
  on the timetable and the sign at the stop.
* Unnamed footpaths that run along a river or canal are now named after the water they follow.
* Paths and roads with no name are described more sensibly, and the words used for them are
  properly translated rather than appearing in English.

### Languages

Twenty-one new languages have been added in 2.0: Arabic, Bengali, Bulgarian, Catalan, Croatian, Czech,
Hausa, Hungarian, Indonesian, Korean, Lithuanian, Marathi, Serbian, Slovak, Slovenian, Swahili, Tamil, Telugu,
Thai, Urdu and Vietnamese. These languages are all in alpha, and we're keen to get feedback on
their accuracy. In total Soundscape is now available in 47 languages, and this documentation
website has been translated too.

Egyptian Arabic has been folded into Arabic, and Luganda has been withdrawn, as neither had enough
translated text to be useful.

Translations are community work and we'd welcome your help with them, or corrections where something
reads badly. Any string can be improved at
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Sleep mode

Sleep mode has a new button, ***Wake On Leave***. Choosing it puts Soundscape into snooze mode: it
stays quiet until you leave the area and then wakes up by itself, which is useful when you arrive
somewhere and want it quiet until you next set off.

### Distances and speech

Spoken distances have been shortened and made more natural, and Soundscape now switches to larger
units when you're moving quickly - miles or kilometres rather than a long count of feet or metres.
Each language decides for itself how to say a fractional distance, which had been forced into an
English-shaped pattern before.

### Offline maps

Offline maps arrived in 1.0 and have been steadily improved:

* A downloaded map can now be updated in place when a newer version is available, from the extract's
  details screen.
* Maps that can't be used - a download that was corrupted, for instance - are now clearly marked
  rather than silently failing.
* Downloads are more reliable, and the screen shows what's happening while the list of available
  maps is being fetched instead of a full-screen spinner.
* A finished download only appears as finished once it's genuinely ready to use.
* There's a [map of the available regions]({{ "/users/help-offline-map-extracts.html" | relative_url }})
  on this website.

### Accessibility

A great deal of work has gone into screen reader behaviour, especially in the onboarding screens
where focus used to jump to the wrong place. Other improvements include better reading of file sizes
and decimal numbers, correct "double tap to..." hints in languages that put the verb last, and
sensible hints where none had been set at all.

### Menus and navigation

* **Exit Soundscape** is now the first item in the main menu, rather than being somewhere further
  down.
* The main menu no longer has a strip of the screen showing down one side, which had given screen
  reader users a confusing extra area to tap.
* The system back gesture no longer skips a level when you're browsing categories in Places Nearby.
* The *Audio Tutorial* has been renamed the **Guided Tutorial**.
* Settings has been tidied, and *Reset settings to defaults* now properly clears everything.

### Stability

2.0 includes a long list of crash and freeze fixes, among them the app freezing on the splash
screen, freezes when resetting settings, crashes when a downloaded map was damaged, crashes on
opening route details from the home screen, crashes when changing language, and several problems
reported automatically through the Play Store. Battery and start-up behaviour have also been made
more robust on phones that aggressively shut background apps down.

### Things that have been removed
{: #things-that-have-been-removed }

* **Voice control** has been removed. It never worked reliably enough to be worth keeping, and the
  media control buttons on headphones cover most of the same ground - see
  [Help using Media Controls]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape is also ready for voice commands through Gemini on Android 16 and later, but they
  won't work until Google releases support for them in Gemini.

## Telling us about problems

If something isn't right, we'd like to hear about it. Email the Help Desk at
<{{ site.support_email }}>, or ask on Slack if you're an STA member.

If a callout was wrong or didn't happen, a recording of your journey helps us enormously - we can
replay it and see exactly what Soundscape was working from. There are instructions for that under
[Providing a debug location trace]({% link testing/test-instructions.md %}#providing-a-debug-location-trace).

## A note on iPhone

Everything above is about the Android app, but it's worth knowing where the rest of the work in this
release went. Soundscape now runs on iPhone too, and both apps are built from the same shared code -
the same screens, the same wording, and the same callouts, so a new feature like the travel callouts
above arrives on both at once instead of being written twice. That shared foundation is why 2.0 took
as long as it did, and it's what should make future releases arrive more quickly on both. The iPhone
app is now in a public beta through Apple's TestFlight app, and anyone can join: install TestFlight
from the App Store, then open <https://testflight.apple.com/join/XFb7C5JN> on your iPhone.
