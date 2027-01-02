---
title: Junction callouts
layout: page
parent: Claude memories
grand_parent: Information for developers
has_toc: true
---

# Junction callouts

When someone is walking, the most useful thing Soundscape says is what the next junction is like:
"Moor Road goes left, Strathblane Road continues ahead". This page covers how that junction is
chosen, which paths count, the decisions behind the current behaviour, and how to test a change.
Most of the code is in `IntersectionUtils.kt` and `AlongWay.kt` under
`shared/src/commonMain/kotlin/org/scottishtecharmy/soundscape/geoengine/`. The comments there
are detailed, so read them alongside this page.

* TOC
{:toc}

## Who the callouts are for

Soundscape's users are blind or have low vision. On foot, a junction callout is how they learn
the shape of the street ahead. That is why most of the work below is about saying the right thing
rather than saying more. A callout about the wrong junction, or one repeated every few metres
where a footpath network is drawn in detail, is worse than none.

In a vehicle the user is always a passenger, never the driver. A slower callout there is a gap in
awareness, not a missed decision, so travel mode favours naming the right road over naming it
sooner.

## Finding the next junction

With a map match, and outside Street Preview, `walkForIntersection` walks the way graph ahead of
the user's matched position, using a `WayCursor` on the matched way. It takes the nearest junction
along that walk that is worth announcing. The distance is the walk's own distance along the
network, not a straight line.

* The walk follows only the ways the user would take by not turning (`AlongWay.kt`): each arm
  that continues the road, which means both carriageways where a road splits, or else the arm
  nearest straight on. Side roads aren't walked, because a junction down one is only reached by
  turning, so it is never the next one ahead.
* It explores pending ways nearest first, with a shared visited set and an overall budget
  (`MAX_WAYS_WALKED`). Nearest first matters: depth first, one branch could go round a loop and
  use up the budget before reaching the junction on the direct route.
* It never steps from a road onto a pavement or crossing, only across tile-edge joiners. A walk
  that starts on a path does follow paths.
* The field-of-view triangle still decides which junctions are candidates. Without it, an
  unrelated cluster of junctions a short hop away along the network could beat the one ahead.

Street Preview, and the rare case with no map-matched way, use the older tree search plus
Dijkstra (`legacyIntersectionSearch`). Street Preview steps from node to node, and a cursor
walking forwards would step straight past the node it is standing on.

`junctionSearchTrace` (test-only) reports every candidate the walk considers. Use it rather than
the callout's polygon centroid to see where a decision was made.

**Inside a building** (`InsideBuilding`) no junction is announced, nor the road ahead, nor any place
outside the building. The exception is a user matched to a path that is itself in the building, as
in Edinburgh Waverley, who still hears the junctions along it. The user counts as inside from the
first position 10 m in from the outline until the first one outside it. A position that is only just
inside is as likely to come from somebody on the pavement: walking past St Joseph's Church in
Milngavie, seven in a row were.

## Which junctions are worth announcing

`checkWhetherIntersectionIsOfInterest` (`FovAndIntersections.kt`) scores a candidate, and the
nearest one scoring above zero is chosen. A junction with no new name can still be announced:

* if it has an unnamed arm the user could take, such as a path or a service road
  (`hasUnnamedArm`);
* or if the road the user is on stops there, so they must turn (`roadEnds`). "Minerva Street goes
  left, Minerva Street goes right" names nothing new, but the user still needs to know.

What doesn't count as an arm:

* **Passing through the same road.** An arm counts as the user's own road when it is the same
  road as the one they arrived on. That includes the same OSM way continuing across a tile-edge
  joiner (`sameOsmWay`).
* **Pavements, crossings and joiners.** These never score. A short unnamed stub joining a road to
  its own pavement is detected by `isSidewalkConnector`, which checks every way at the far node.
* A road `ref` counts as a name.

## Pavements and cycle paths

A way is treated as pavement (`Way.isSidewalkOrCrossing`) when any of these hold:

* it is tagged `footway=sidewalk` or `footway=crossing`;
* it is an untagged path found running beside a road (`markUntaggedPavements`, run as the grid
  is built);
* it is a **cycle-only path**: a cycleway, or `bicycle=designated`, without `foot=designated`.
  Bears Way beside Milngavie Road is the example. Described as a path in its own right, it gave
  very confusing directions.

A **shared-use path** (`foot=designated`), such as the Forth and Clyde Canal towpath, is a real
path and is called out. The exception is an unnamed one beside a road, which
`markUntaggedPavements` still treats as pavement. The tag decides, not distance from the road: a
distance rule was considered and rejected.

**Pavements are never destinations.** When an unnamed way is named after where it goes ("Service
to Park Road"), pavements and crossings are skipped. Bears Way stubs had been coming out as
"Service to Bears Way". The naming walk can also go *through* a node where only pavements and
crossings join, if exactly one other way carries on (`Way.followWays(throughPavements = true)`). A
driveway off Milngavie Road crosses Bears Way 4 m in, and it is where the driveway goes after that
which names it. This changed callouts on about 15 of the recorded walks, and those changes were
accepted.

## Platforms

Railway and bus platforms mapped as areas arrive in the OpenMapTiles `transportation` layer as
`class=path`, `subclass=platform`. They are kept in `TreeId.PLATFORMS` so that a path leading to
one can be named "Path to Platform" (`addPoiDestinations`). They are deliberately **not** POIs:
putting them in the POI tree produced "Platform" and "At Platform" callouts. The callout says
plain "Platform", not "&lt;Station&gt; Platform".

## Not repeating footpath junctions

Footpath networks are drawn in much more detail than roads. The clusters of short paths beside
Milngavie station were announced again and again, word for word. Two rules stop that, and both
apply **only where every arm is a footpath** (`Intersection.onlyFootpaths`). Where roads meet, a
repeat is correct even when it is annoying.

* **Nothing new since the last junction** (`repeatsAnnouncedJunction`). A junction is skipped when
  the junction at the other end of the arriving path was announced, is no more than 20 m back, and
  already named everywhere each turning arm here leads, on the same side.
* **Waiting near a junction** (`AutoCallout`). The same description of the same footpath junction
  isn't repeated while the user stays near it. On the platform at Westerton, 10-25 m from the
  footbridge junction, it was announced every time its history expired. Approaching from another
  direction gives a different description, which is still spoken.

Repeated station names at the Detailed callout level (about every 60 s while lingering) are
accepted, and not suppressed.

## Behaviour that has been decided

These were weighed against their effect across all the recorded walks. Change them only with new
evidence, such as a user report.

* Walking along a way, once no junction is ahead to describe, the callout is "Ahead Moor Road,
  heading north": the road first, as before, then the compass direction along it, from the
  heading snapped to the way. The original app said "Heading north along Moor Road"; keeping the
  road first was a choice. Standing still, or with no heading, it is plain "Ahead Moor Road".
  Repeats are judged on the "Ahead" text alone, so a winding road isn't announced again as its
  direction changes (`addIntersectionCalloutFromDescription` in `IntersectionUtils.kt`).
* Unnamed ways with nothing more specific to say are still called out with their class:
  "Ahead Road", "Ahead Track". In one full replay that was about 10% of "Ahead" callouts. Dropping
  them, or keeping them only when the class changes, was considered and not taken.
* Travel-mode junction callouts say "at Junction 17, St George's Cross" from up to 500 m ahead to
  200 m behind (`highwayJunctionOnRoad` in `GeoEngineHelpers.kt`). "Approaching" wording was
  considered and not taken.
* Repeat suppression stays limited to footpath junctions (above). It is not extended to roads or
  POIs.

## Open questions

* **Cutting a corner.** Turning from Strathblane Road onto Moor Road, a user cutting the corner at
  about 45° was map-matched to neither road. The callouts coped, but every downstream piece
  (callouts, the junction walk, along-way features) then has to make up for the gap. The aim is
  for the matcher never to leave a gap at a corner. Matching to the junction node itself is one
  idea, but the representation is open: the walk cursor needs a way.
* The walk's shared visited set can record an arrival by a longer route than the shortest one.
  The `MAX_WAYS_WALKED` budget can run out, though raising it to 1000 changed no callout.

## Testing a change

Junction changes shift callouts in many places at once, so measure them across the recorded walks,
not only where the problem was seen.

1. **Iterate on the clips.** `MvtTileTest.testJunctionClips` replays short stretches of recorded
   walks through the hardest places: the Moor Road / Strathblane Road junction, Milngavie's
   pedestrian precinct (Douglas Street, Station Road, Main Street), and Craigdhu Road with its
   separately mapped pavements. It takes well under a minute. Each clip writes, under
   `app/build/test-output/gpxFiles/clips/`:
   * `<clip>.txt`, the callouts;
   * `<clip>-junctions.txt`, a `JunctionTracer` report that checks each junction callout against
     the next junction the user actually reached. It flags junctions spoken out of order, passed
     before they were announced, or announced and never reached.
   * `<clip>-search.txt`, the walk's candidate trace.

   Set `JUNCTION_CLIP=<substring>` to run only matching clips.
2. **Then replay everything.** `MvtTileTest.testCallouts` replays every recording in
   `app/src/test/res/.../gpxFiles/` (about 8 minutes). Run it before and after the change, and
   diff the per-walk `.txt` outputs. Both tests are in the nightly category:

   ```
   ./gradlew :app:nightlyUnitTest --tests '*MvtTileTest.testJunctionClips'
   ./gradlew :app:nightlyUnitTest --tests '*MvtTileTest.testCallouts'
   ```

Replay output for an unnamed feature reads "OSM Feature path platform" and similar, because unit
tests run without the app's strings. That is the no-translation fallback, not a bug in the
callout. To check real wording, use the resource-name tests (`MvtFeatureTypeTextTest`).
