package org.scottishtecharmy.soundscape.i18n

import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.PluralStringResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.getPluralString
import org.jetbrains.compose.resources.getString
import org.scottishtecharmy.soundscape.geoengine.utils.ResourceMapper
import org.scottishtecharmy.soundscape.screens.onboarding.language.getAppLocale
import org.scottishtecharmy.soundscape.screens.onboarding.language.getSystemLocale
import org.scottishtecharmy.soundscape.resources.Res
import org.scottishtecharmy.soundscape.resources.action_at_route_end
import org.scottishtecharmy.soundscape.resources.action_at_route_start
import org.scottishtecharmy.soundscape.resources.action_beacon_started
import org.scottishtecharmy.soundscape.resources.action_beacon_stopped
import org.scottishtecharmy.soundscape.resources.action_no_such_callout_detail
import org.scottishtecharmy.soundscape.resources.action_item_not_found
import org.scottishtecharmy.soundscape.resources.action_no_location
import org.scottishtecharmy.soundscape.resources.action_no_map_data
import org.scottishtecharmy.soundscape.resources.location_detail_unknown_location
import org.scottishtecharmy.soundscape.resources.action_no_markers_saved
import org.scottishtecharmy.soundscape.resources.action_no_other_waypoints
import org.scottishtecharmy.soundscape.resources.action_no_route_active
import org.scottishtecharmy.soundscape.resources.action_no_such_marker
import org.scottishtecharmy.soundscape.resources.action_no_such_route
import org.scottishtecharmy.soundscape.resources.action_route_started
import org.scottishtecharmy.soundscape.resources.action_service_not_running
import org.scottishtecharmy.soundscape.resources.action_route_stopped
import org.scottishtecharmy.soundscape.resources.bytes_format_b
import org.scottishtecharmy.soundscape.resources.bytes_format_b_a11y
import org.scottishtecharmy.soundscape.resources.bytes_format_gb
import org.scottishtecharmy.soundscape.resources.bytes_format_gb_a11y
import org.scottishtecharmy.soundscape.resources.bytes_format_kb
import org.scottishtecharmy.soundscape.resources.bytes_format_kb_a11y
import org.scottishtecharmy.soundscape.resources.bytes_format_mb
import org.scottishtecharmy.soundscape.resources.bytes_format_mb_a11y
import org.scottishtecharmy.soundscape.resources.bytes_format_tb
import org.scottishtecharmy.soundscape.resources.bytes_format_tb_a11y
import org.scottishtecharmy.soundscape.resources.callouts_audio_beacon
import org.scottishtecharmy.soundscape.resources.callouts_audio_beacon_distance
import org.scottishtecharmy.soundscape.resources.callouts_no_beacon_active
import org.scottishtecharmy.soundscape.resources.directions_name_is_currently
import org.scottishtecharmy.soundscape.resources.directions_name_is_currently_street_address
import org.scottishtecharmy.soundscape.resources.callouts_no_nearby_markers
import org.scottishtecharmy.soundscape.resources.callouts_nothing_to_call_out_now
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_level_balanced
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_level_detailed
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_level_quiet
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_level_silent
import org.scottishtecharmy.soundscape.resources.callouts_verbosity_set
import org.scottishtecharmy.soundscape.resources.confect_name_joins
import org.scottishtecharmy.soundscape.resources.confect_name_pavement
import org.scottishtecharmy.soundscape.resources.confect_name_next_to
import org.scottishtecharmy.soundscape.resources.confect_name_pavement_next_to
import org.scottishtecharmy.soundscape.resources.confect_name_to
import org.scottishtecharmy.soundscape.resources.confect_name_to_dead_end
import org.scottishtecharmy.soundscape.resources.confect_name_to_dead_end_via
import org.scottishtecharmy.soundscape.resources.confect_name_to_locked_gate
import org.scottishtecharmy.soundscape.resources.confect_name_to_locked_gate_via
import org.scottishtecharmy.soundscape.resources.confect_name_locked_gate
import org.scottishtecharmy.soundscape.resources.confect_name_to_no_access_gate
import org.scottishtecharmy.soundscape.resources.confect_name_to_no_access_gate_via
import org.scottishtecharmy.soundscape.resources.confect_name_via_steps
import org.scottishtecharmy.soundscape.resources.confect_name_via_tunnel
import org.scottishtecharmy.soundscape.resources.confect_name_via_bridge
import org.scottishtecharmy.soundscape.resources.confect_name_to_via_steps
import org.scottishtecharmy.soundscape.resources.confect_name_to_via_tunnel
import org.scottishtecharmy.soundscape.resources.confect_name_to_via_bridge
import org.scottishtecharmy.soundscape.resources.confect_name_to_dead_end_via_steps
import org.scottishtecharmy.soundscape.resources.confect_name_to_dead_end_via_tunnel
import org.scottishtecharmy.soundscape.resources.confect_name_to_dead_end_via_bridge
import org.scottishtecharmy.soundscape.resources.confect_name_to_locked_gate_via_steps
import org.scottishtecharmy.soundscape.resources.confect_name_to_locked_gate_via_tunnel
import org.scottishtecharmy.soundscape.resources.confect_name_to_locked_gate_via_bridge
import org.scottishtecharmy.soundscape.resources.confect_name_to_no_access_gate_via_steps
import org.scottishtecharmy.soundscape.resources.confect_name_to_no_access_gate_via_tunnel
import org.scottishtecharmy.soundscape.resources.confect_name_to_no_access_gate_via_bridge
import org.scottishtecharmy.soundscape.resources.confect_name_no_access_gate
import org.scottishtecharmy.soundscape.resources.confect_name_to_via
import org.scottishtecharmy.soundscape.resources.confect_name_via
import org.scottishtecharmy.soundscape.resources.directions_along_facing_e
import org.scottishtecharmy.soundscape.resources.directions_along_facing_n
import org.scottishtecharmy.soundscape.resources.directions_along_facing_ne
import org.scottishtecharmy.soundscape.resources.directions_along_facing_nw
import org.scottishtecharmy.soundscape.resources.directions_along_facing_s
import org.scottishtecharmy.soundscape.resources.directions_along_facing_se
import org.scottishtecharmy.soundscape.resources.directions_along_facing_sw
import org.scottishtecharmy.soundscape.resources.directions_along_facing_w
import org.scottishtecharmy.soundscape.resources.directions_along_heading_e
import org.scottishtecharmy.soundscape.resources.directions_along_heading_n
import org.scottishtecharmy.soundscape.resources.directions_along_heading_ne
import org.scottishtecharmy.soundscape.resources.directions_along_heading_nw
import org.scottishtecharmy.soundscape.resources.directions_along_heading_s
import org.scottishtecharmy.soundscape.resources.directions_along_heading_se
import org.scottishtecharmy.soundscape.resources.directions_along_heading_sw
import org.scottishtecharmy.soundscape.resources.directions_along_heading_w
import org.scottishtecharmy.soundscape.resources.directions_along_traveling_e
import org.scottishtecharmy.soundscape.resources.directions_along_traveling_n
import org.scottishtecharmy.soundscape.resources.directions_along_traveling_ne
import org.scottishtecharmy.soundscape.resources.directions_along_traveling_nw
import org.scottishtecharmy.soundscape.resources.directions_along_traveling_s
import org.scottishtecharmy.soundscape.resources.directions_along_traveling_se
import org.scottishtecharmy.soundscape.resources.directions_along_traveling_sw
import org.scottishtecharmy.soundscape.resources.directions_along_traveling_w
import org.scottishtecharmy.soundscape.resources.directions_at_poi
import org.scottishtecharmy.soundscape.resources.directions_cardinal_east
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north_east
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north_west
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south_east
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south_west
import org.scottishtecharmy.soundscape.resources.directions_cardinal_west
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north_abb
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north_east_abb
import org.scottishtecharmy.soundscape.resources.directions_cardinal_east_abb
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south_east_abb
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south_abb
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south_west_abb
import org.scottishtecharmy.soundscape.resources.directions_cardinal_west_abb
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north_west_abb
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north_bound
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north_east_bound
import org.scottishtecharmy.soundscape.resources.directions_cardinal_east_bound
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south_east_bound
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south_bound
import org.scottishtecharmy.soundscape.resources.directions_cardinal_south_west_bound
import org.scottishtecharmy.soundscape.resources.directions_cardinal_west_bound
import org.scottishtecharmy.soundscape.resources.directions_cardinal_north_west_bound
import org.scottishtecharmy.soundscape.resources.directions_transit_stop_street_locality
import org.scottishtecharmy.soundscape.resources.directions_transit_stop_street_locality_bound
import org.scottishtecharmy.soundscape.resources.directions_transit_stop_common_name_bound
import org.scottishtecharmy.soundscape.resources.directions_transit_stop_with_landmark
import org.scottishtecharmy.soundscape.resources.directions_ahead_road
import org.scottishtecharmy.soundscape.resources.directions_ahead_road_heading_n
import org.scottishtecharmy.soundscape.resources.directions_ahead_road_heading_ne
import org.scottishtecharmy.soundscape.resources.directions_ahead_road_heading_e
import org.scottishtecharmy.soundscape.resources.directions_ahead_road_heading_se
import org.scottishtecharmy.soundscape.resources.directions_ahead_road_heading_s
import org.scottishtecharmy.soundscape.resources.directions_ahead_road_heading_sw
import org.scottishtecharmy.soundscape.resources.directions_ahead_road_heading_w
import org.scottishtecharmy.soundscape.resources.directions_ahead_road_heading_nw
import org.scottishtecharmy.soundscape.resources.directions_facing_e
import org.scottishtecharmy.soundscape.resources.directions_facing_n
import org.scottishtecharmy.soundscape.resources.directions_facing_ne
import org.scottishtecharmy.soundscape.resources.directions_facing_nw
import org.scottishtecharmy.soundscape.resources.directions_facing_s
import org.scottishtecharmy.soundscape.resources.directions_facing_se
import org.scottishtecharmy.soundscape.resources.directions_facing_sw
import org.scottishtecharmy.soundscape.resources.directions_facing_w
import org.scottishtecharmy.soundscape.resources.directions_generic_tram
import org.scottishtecharmy.soundscape.resources.directions_generic_train
import org.scottishtecharmy.soundscape.resources.directions_crossing_waterway
import org.scottishtecharmy.soundscape.resources.directions_crossing_railway_generic
import org.scottishtecharmy.soundscape.resources.directions_entering_tunnel
import org.scottishtecharmy.soundscape.resources.directions_entering_tunnel_named
import org.scottishtecharmy.soundscape.resources.directions_entering_tunnel_named_vehicle
import org.scottishtecharmy.soundscape.resources.directions_entering_tunnel_vehicle
import org.scottishtecharmy.soundscape.resources.directions_going_under_railway
import org.scottishtecharmy.soundscape.resources.directions_going_under_railway_generic
import org.scottishtecharmy.soundscape.resources.directions_heading_e
import org.scottishtecharmy.soundscape.resources.directions_heading_n
import org.scottishtecharmy.soundscape.resources.directions_heading_ne
import org.scottishtecharmy.soundscape.resources.directions_heading_nw
import org.scottishtecharmy.soundscape.resources.directions_heading_s
import org.scottishtecharmy.soundscape.resources.directions_heading_se
import org.scottishtecharmy.soundscape.resources.directions_heading_sw
import org.scottishtecharmy.soundscape.resources.directions_heading_w
import org.scottishtecharmy.soundscape.resources.directions_junction_with_ref
import org.scottishtecharmy.soundscape.resources.directions_junction_with_ref_and_name
import org.scottishtecharmy.soundscape.resources.directions_name_continues_ahead
import org.scottishtecharmy.soundscape.resources.directions_name_goes_left
import org.scottishtecharmy.soundscape.resources.directions_name_goes_right
import org.scottishtecharmy.soundscape.resources.directions_near_name
import org.scottishtecharmy.soundscape.resources.directions_street_settlement
import org.scottishtecharmy.soundscape.resources.directions_near_road_and_settlement
import org.scottishtecharmy.soundscape.resources.directions_transit_stop_near_settlement
import org.scottishtecharmy.soundscape.resources.directions_transit_stop_near_poi
import org.scottishtecharmy.soundscape.resources.directions_road_with_ref_and_name
import org.scottishtecharmy.soundscape.resources.directions_on_road
import org.scottishtecharmy.soundscape.resources.directions_on_road_and_settlement
import org.scottishtecharmy.soundscape.resources.directions_on_road_and_settlement_since
import org.scottishtecharmy.soundscape.resources.directions_on_road_at_junction
import org.scottishtecharmy.soundscape.resources.directions_approaching_name
import org.scottishtecharmy.soundscape.resources.distance_format_km_fraction
import org.scottishtecharmy.soundscape.resources.distance_format_miles_fraction
import org.scottishtecharmy.soundscape.resources.distance_and_compass_north
import org.scottishtecharmy.soundscape.resources.distance_and_compass_north_east
import org.scottishtecharmy.soundscape.resources.distance_and_compass_east
import org.scottishtecharmy.soundscape.resources.distance_and_compass_south_east
import org.scottishtecharmy.soundscape.resources.distance_and_compass_south
import org.scottishtecharmy.soundscape.resources.distance_and_compass_south_west
import org.scottishtecharmy.soundscape.resources.distance_and_compass_west
import org.scottishtecharmy.soundscape.resources.distance_and_compass_north_west
import org.scottishtecharmy.soundscape.resources.directions_approaching_transit_stop
import org.scottishtecharmy.soundscape.resources.directions_at_junction_inline
import org.scottishtecharmy.soundscape.resources.directions_road_then_inline
import org.scottishtecharmy.soundscape.resources.directions_towards_settlement
import org.scottishtecharmy.soundscape.resources.directions_away_from_settlement
import org.scottishtecharmy.soundscape.resources.directions_near_settlement_inline
import org.scottishtecharmy.soundscape.resources.directions_close_to_settlement_inline
import org.scottishtecharmy.soundscape.resources.directions_traveling_e
import org.scottishtecharmy.soundscape.resources.directions_traveling_n
import org.scottishtecharmy.soundscape.resources.directions_traveling_ne
import org.scottishtecharmy.soundscape.resources.directions_traveling_nw
import org.scottishtecharmy.soundscape.resources.directions_traveling_s
import org.scottishtecharmy.soundscape.resources.directions_traveling_se
import org.scottishtecharmy.soundscape.resources.directions_traveling_sw
import org.scottishtecharmy.soundscape.resources.directions_traveling_w
import org.scottishtecharmy.soundscape.resources.distance_format_feet
import org.scottishtecharmy.soundscape.resources.distance_format_km
import org.scottishtecharmy.soundscape.resources.distance_format_km_a11y
import org.scottishtecharmy.soundscape.resources.distance_format_meters
import org.scottishtecharmy.soundscape.resources.distance_format_miles
import org.scottishtecharmy.soundscape.resources.general_error_location_services_find_location_error
import org.scottishtecharmy.soundscape.resources.intersection_approaching_intersection
import org.scottishtecharmy.soundscape.resources.intersection_approaching_intersection_distance
import org.scottishtecharmy.soundscape.resources.markers_generic_name
import org.scottishtecharmy.soundscape.resources.menu_no_routes
import org.scottishtecharmy.soundscape.resources.voice_cmd_markers_list
import org.scottishtecharmy.soundscape.resources.voice_cmd_routes_list
import org.scottishtecharmy.soundscape.resources.markers_marker_with_name
import org.scottishtecharmy.soundscape.resources.number_decimal_separator
import org.scottishtecharmy.soundscape.resources.number_decimal_separator_a11y
import org.scottishtecharmy.soundscape.resources.last_entry_in_list
import org.scottishtecharmy.soundscape.resources.list_separator
import org.scottishtecharmy.soundscape.resources.osm_bus_stop
import org.scottishtecharmy.soundscape.resources.osm_bus_stop_named
import org.scottishtecharmy.soundscape.resources.osm_entrance
import org.scottishtecharmy.soundscape.resources.osm_entrance_named_with_destination
import org.scottishtecharmy.soundscape.resources.osm_entrance_with_destination
import org.scottishtecharmy.soundscape.resources.osm_ferry_terminal
import org.scottishtecharmy.soundscape.resources.osm_ferry_terminal_named
import org.scottishtecharmy.soundscape.resources.osm_main_entrance
import org.scottishtecharmy.soundscape.resources.osm_subway
import org.scottishtecharmy.soundscape.resources.osm_subway_named
import org.scottishtecharmy.soundscape.resources.osm_train_station
import org.scottishtecharmy.soundscape.resources.osm_train_station_named
import org.scottishtecharmy.soundscape.resources.osm_tram_stop
import org.scottishtecharmy.soundscape.resources.osm_tram_stop_named
import org.scottishtecharmy.soundscape.resources.relative_clock_direction
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_1
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_2
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_3
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_4
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_5
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_6
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_7
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_8
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_9
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_10
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_11
import org.scottishtecharmy.soundscape.resources.relative_clock_hour_12
import org.scottishtecharmy.soundscape.resources.relative_degrees_direction
import org.scottishtecharmy.soundscape.resources.relative_left_right_direction_ahead
import org.scottishtecharmy.soundscape.resources.relative_left_right_direction_ahead_left
import org.scottishtecharmy.soundscape.resources.relative_left_right_direction_ahead_right
import org.scottishtecharmy.soundscape.resources.relative_left_right_direction_behind
import org.scottishtecharmy.soundscape.resources.relative_left_right_direction_behind_left
import org.scottishtecharmy.soundscape.resources.relative_left_right_direction_behind_right
import org.scottishtecharmy.soundscape.resources.relative_left_right_direction_left
import org.scottishtecharmy.soundscape.resources.relative_left_right_direction_right
import org.scottishtecharmy.soundscape.resources.stationary_on_way
import org.scottishtecharmy.soundscape.resources.street_description_between
import org.scottishtecharmy.soundscape.resources.street_description_intersection
import org.scottishtecharmy.soundscape.resources.street_description_relative_after
import org.scottishtecharmy.soundscape.resources.street_description_relative_near
import org.scottishtecharmy.soundscape.resources.street_description_relative_before
import org.scottishtecharmy.soundscape.resources.street_description_since
import org.scottishtecharmy.soundscape.resources.street_description_until

/**
 * Languages whose CLDR `one` category covers an integer part of 0 or 1, so a fractional amount
 * takes the singular - French "1,4 kilomètre", Portuguese "1,4 quilómetro". Every other language
 * we ship puts a fraction in the same category as 2 ("1.4 kilometres", "1,4 километра"). Regional
 * variants come along for free: fr_CA and pt_BR both report their base language here.
 */
private val singularFractionLanguages = setOf("bn", "fa", "fr", "hi", "mr", "pt")

class ComposeLocalizedStrings : LocalizedStrings {
    override fun get(key: StringKey, vararg args: Any?): String =
        runBlocking {
            val names = protectNames(args)
            resolveGrammarMarkersWithTowns(
                getString(resId(key), *names),
                towns = names.filterIsInstance<TownName>()
            )
        }

    override fun getOrNull(key: StringKey, vararg args: Any?): String? =
        runCatching { get(key, *args) }.getOrNull()

    override fun template(key: StringKey): String? =
        runCatching { runBlocking { getString(resId(key)) } }.getOrNull()

    override fun getPlural(key: PluralKey, quantity: Int, vararg args: Any?): String =
        runBlocking {
            resolveGrammarMarkers(
                getPluralString(pluralResId(key), quantity, *protectNames(args))
            )
        }

    override val fractionalPluralQuantity: Int
        get() {
            val language = (getAppLocale() ?: getSystemLocale()).language
            return if (language in singularFractionLanguages) 1 else 2
        }

    override val decimalMarkSpokenAsWord: Boolean
        get() = (getAppLocale() ?: getSystemLocale()).language == "lt"

    override val listSeparator: String
        get() = listSeparatorFromMark(get(StringKey.ListSeparator))

    override val nameThenWhere: String
        get() =
            if ((getAppLocale() ?: getSystemLocale()).language == "el") NAME_THEN_WHERE_GREEK
            else NAME_THEN_WHERE

    override fun resolveFeatureClass(key: String): String? =
        ResourceMapper.getStringResource(key)?.let {
            runBlocking { getString(it) }
        }

    private fun pluralResId(key: PluralKey): PluralStringResource = when (key) {
        PluralKey.DistanceMeters -> Res.plurals.distance_format_meters
        PluralKey.RelativeDegreesDirection -> Res.plurals.relative_degrees_direction
        PluralKey.DistanceFeet -> Res.plurals.distance_format_feet
        PluralKey.DistanceKm -> Res.plurals.distance_format_km
        PluralKey.DistanceKmA11y -> Res.plurals.distance_format_km_a11y
        PluralKey.DistanceMiles -> Res.plurals.distance_format_miles
        PluralKey.BytesFormatB -> Res.plurals.bytes_format_b
        PluralKey.BytesFormatBA11y -> Res.plurals.bytes_format_b_a11y
        PluralKey.BytesFormatKb -> Res.plurals.bytes_format_kb
        PluralKey.BytesFormatKbA11y -> Res.plurals.bytes_format_kb_a11y
        PluralKey.BytesFormatMb -> Res.plurals.bytes_format_mb
        PluralKey.BytesFormatMbA11y -> Res.plurals.bytes_format_mb_a11y
        PluralKey.BytesFormatGb -> Res.plurals.bytes_format_gb
        PluralKey.BytesFormatGbA11y -> Res.plurals.bytes_format_gb_a11y
        PluralKey.BytesFormatTb -> Res.plurals.bytes_format_tb
        PluralKey.BytesFormatTbA11y -> Res.plurals.bytes_format_tb_a11y
    }

    private fun resId(key: StringKey): StringResource = when (key) {
        StringKey.ConfectNameTo -> Res.string.confect_name_to
        StringKey.ConfectNameToVia -> Res.string.confect_name_to_via
        StringKey.ConfectNameVia -> Res.string.confect_name_via
        StringKey.ConfectNameJoins -> Res.string.confect_name_joins
        StringKey.ConfectNameToDeadEnd -> Res.string.confect_name_to_dead_end
        StringKey.ConfectNameToDeadEndVia -> Res.string.confect_name_to_dead_end_via
        StringKey.ConfectNameToLockedGate -> Res.string.confect_name_to_locked_gate
        StringKey.ConfectNameToLockedGateVia -> Res.string.confect_name_to_locked_gate_via
        StringKey.ConfectNameLockedGate -> Res.string.confect_name_locked_gate
        StringKey.ConfectNameToNoAccessGate -> Res.string.confect_name_to_no_access_gate
        StringKey.ConfectNameToNoAccessGateVia -> Res.string.confect_name_to_no_access_gate_via
        StringKey.ConfectNameViaSteps -> Res.string.confect_name_via_steps
        StringKey.ConfectNameViaTunnel -> Res.string.confect_name_via_tunnel
        StringKey.ConfectNameViaBridge -> Res.string.confect_name_via_bridge
        StringKey.ConfectNameToViaSteps -> Res.string.confect_name_to_via_steps
        StringKey.ConfectNameToViaTunnel -> Res.string.confect_name_to_via_tunnel
        StringKey.ConfectNameToViaBridge -> Res.string.confect_name_to_via_bridge
        StringKey.ConfectNameToDeadEndViaSteps -> Res.string.confect_name_to_dead_end_via_steps
        StringKey.ConfectNameToDeadEndViaTunnel -> Res.string.confect_name_to_dead_end_via_tunnel
        StringKey.ConfectNameToDeadEndViaBridge -> Res.string.confect_name_to_dead_end_via_bridge
        StringKey.ConfectNameToLockedGateViaSteps -> Res.string.confect_name_to_locked_gate_via_steps
        StringKey.ConfectNameToLockedGateViaTunnel -> Res.string.confect_name_to_locked_gate_via_tunnel
        StringKey.ConfectNameToLockedGateViaBridge -> Res.string.confect_name_to_locked_gate_via_bridge
        StringKey.ConfectNameToNoAccessGateViaSteps -> Res.string.confect_name_to_no_access_gate_via_steps
        StringKey.ConfectNameToNoAccessGateViaTunnel -> Res.string.confect_name_to_no_access_gate_via_tunnel
        StringKey.ConfectNameToNoAccessGateViaBridge -> Res.string.confect_name_to_no_access_gate_via_bridge
        StringKey.ConfectNameNoAccessGate -> Res.string.confect_name_no_access_gate
        StringKey.ConfectNamePavementNextTo -> Res.string.confect_name_pavement_next_to
        StringKey.ConfectNamePavement -> Res.string.confect_name_pavement
        StringKey.ConfectNameNextTo -> Res.string.confect_name_next_to
        StringKey.CalloutsAudioBeacon -> Res.string.callouts_audio_beacon
        StringKey.CalloutsAudioBeaconDistance -> Res.string.callouts_audio_beacon_distance
        StringKey.CalloutsNoBeaconActive -> Res.string.callouts_no_beacon_active
        StringKey.DirectionsNameIsCurrently -> Res.string.directions_name_is_currently
        StringKey.DirectionsNameIsCurrentlyStreetAddress ->
            Res.string.directions_name_is_currently_street_address
        StringKey.DirectionsAtPoi -> Res.string.directions_at_poi
        StringKey.DirectionsAheadRoad -> Res.string.directions_ahead_road
        StringKey.DirectionsAheadRoadHeadingN -> Res.string.directions_ahead_road_heading_n
        StringKey.DirectionsAheadRoadHeadingNE -> Res.string.directions_ahead_road_heading_ne
        StringKey.DirectionsAheadRoadHeadingE -> Res.string.directions_ahead_road_heading_e
        StringKey.DirectionsAheadRoadHeadingSE -> Res.string.directions_ahead_road_heading_se
        StringKey.DirectionsAheadRoadHeadingS -> Res.string.directions_ahead_road_heading_s
        StringKey.DirectionsAheadRoadHeadingSW -> Res.string.directions_ahead_road_heading_sw
        StringKey.DirectionsAheadRoadHeadingW -> Res.string.directions_ahead_road_heading_w
        StringKey.DirectionsAheadRoadHeadingNW -> Res.string.directions_ahead_road_heading_nw
        StringKey.IntersectionApproachingIntersection -> Res.string.intersection_approaching_intersection
        StringKey.IntersectionApproachingIntersectionDistance -> Res.string.intersection_approaching_intersection_distance
        StringKey.DirectionsNameGoesLeft -> Res.string.directions_name_goes_left
        StringKey.DirectionsNameGoesRight -> Res.string.directions_name_goes_right
        StringKey.DirectionsNameContinuesAhead -> Res.string.directions_name_continues_ahead
        StringKey.NumberDecimalSeparator -> Res.string.number_decimal_separator
        StringKey.NumberDecimalSeparatorA11y -> Res.string.number_decimal_separator_a11y
        StringKey.ListSeparator -> Res.string.list_separator
        StringKey.LastEntryInList -> Res.string.last_entry_in_list
        StringKey.RelativeClockDirection -> Res.string.relative_clock_direction
        StringKey.RelativeClockHour1 -> Res.string.relative_clock_hour_1
        StringKey.RelativeClockHour2 -> Res.string.relative_clock_hour_2
        StringKey.RelativeClockHour3 -> Res.string.relative_clock_hour_3
        StringKey.RelativeClockHour4 -> Res.string.relative_clock_hour_4
        StringKey.RelativeClockHour5 -> Res.string.relative_clock_hour_5
        StringKey.RelativeClockHour6 -> Res.string.relative_clock_hour_6
        StringKey.RelativeClockHour7 -> Res.string.relative_clock_hour_7
        StringKey.RelativeClockHour8 -> Res.string.relative_clock_hour_8
        StringKey.RelativeClockHour9 -> Res.string.relative_clock_hour_9
        StringKey.RelativeClockHour10 -> Res.string.relative_clock_hour_10
        StringKey.RelativeClockHour11 -> Res.string.relative_clock_hour_11
        StringKey.RelativeClockHour12 -> Res.string.relative_clock_hour_12
        StringKey.RelativeLeftRightDirectionAhead -> Res.string.relative_left_right_direction_ahead
        StringKey.RelativeLeftRightDirectionAheadRight -> Res.string.relative_left_right_direction_ahead_right
        StringKey.RelativeLeftRightDirectionRight -> Res.string.relative_left_right_direction_right
        StringKey.RelativeLeftRightDirectionBehindRight -> Res.string.relative_left_right_direction_behind_right
        StringKey.RelativeLeftRightDirectionBehind -> Res.string.relative_left_right_direction_behind
        StringKey.RelativeLeftRightDirectionBehindLeft -> Res.string.relative_left_right_direction_behind_left
        StringKey.RelativeLeftRightDirectionLeft -> Res.string.relative_left_right_direction_left
        StringKey.RelativeLeftRightDirectionAheadLeft -> Res.string.relative_left_right_direction_ahead_left
        StringKey.DistanceAndCompassNorth -> Res.string.distance_and_compass_north
        StringKey.DistanceAndCompassNorthEast -> Res.string.distance_and_compass_north_east
        StringKey.DistanceAndCompassEast -> Res.string.distance_and_compass_east
        StringKey.DistanceAndCompassSouthEast -> Res.string.distance_and_compass_south_east
        StringKey.DistanceAndCompassSouth -> Res.string.distance_and_compass_south
        StringKey.DistanceAndCompassSouthWest -> Res.string.distance_and_compass_south_west
        StringKey.DistanceAndCompassWest -> Res.string.distance_and_compass_west
        StringKey.DistanceAndCompassNorthWest -> Res.string.distance_and_compass_north_west
        StringKey.DistanceKmFraction -> Res.string.distance_format_km_fraction
        StringKey.DistanceMilesFraction -> Res.string.distance_format_miles_fraction
        StringKey.DirectionsCardinalNorth -> Res.string.directions_cardinal_north
        StringKey.DirectionsCardinalNorthEast -> Res.string.directions_cardinal_north_east
        StringKey.DirectionsCardinalEast -> Res.string.directions_cardinal_east
        StringKey.DirectionsCardinalSouthEast -> Res.string.directions_cardinal_south_east
        StringKey.DirectionsCardinalSouth -> Res.string.directions_cardinal_south
        StringKey.DirectionsCardinalSouthWest -> Res.string.directions_cardinal_south_west
        StringKey.DirectionsCardinalWest -> Res.string.directions_cardinal_west
        StringKey.DirectionsCardinalNorthWest -> Res.string.directions_cardinal_north_west
        StringKey.DirectionsCardinalNorthAbb -> Res.string.directions_cardinal_north_abb
        StringKey.DirectionsCardinalNorthEastAbb -> Res.string.directions_cardinal_north_east_abb
        StringKey.DirectionsCardinalEastAbb -> Res.string.directions_cardinal_east_abb
        StringKey.DirectionsCardinalSouthEastAbb -> Res.string.directions_cardinal_south_east_abb
        StringKey.DirectionsCardinalSouthAbb -> Res.string.directions_cardinal_south_abb
        StringKey.DirectionsCardinalSouthWestAbb -> Res.string.directions_cardinal_south_west_abb
        StringKey.DirectionsCardinalWestAbb -> Res.string.directions_cardinal_west_abb
        StringKey.DirectionsCardinalNorthWestAbb -> Res.string.directions_cardinal_north_west_abb
        StringKey.DirectionsCardinalNorthBound -> Res.string.directions_cardinal_north_bound
        StringKey.DirectionsCardinalNorthEastBound -> Res.string.directions_cardinal_north_east_bound
        StringKey.DirectionsCardinalEastBound -> Res.string.directions_cardinal_east_bound
        StringKey.DirectionsCardinalSouthEastBound -> Res.string.directions_cardinal_south_east_bound
        StringKey.DirectionsCardinalSouthBound -> Res.string.directions_cardinal_south_bound
        StringKey.DirectionsCardinalSouthWestBound -> Res.string.directions_cardinal_south_west_bound
        StringKey.DirectionsCardinalWestBound -> Res.string.directions_cardinal_west_bound
        StringKey.DirectionsCardinalNorthWestBound -> Res.string.directions_cardinal_north_west_bound
        StringKey.MarkersMarkerWithName -> Res.string.markers_marker_with_name
        StringKey.MarkersGenericName -> Res.string.markers_generic_name
        StringKey.OsmBusStopNamed -> Res.string.osm_bus_stop_named
        StringKey.OsmBusStop -> Res.string.osm_bus_stop
        StringKey.OsmTrainStationNamed -> Res.string.osm_train_station_named
        StringKey.OsmTrainStation -> Res.string.osm_train_station
        StringKey.OsmTramStopNamed -> Res.string.osm_tram_stop_named
        StringKey.OsmTramStop -> Res.string.osm_tram_stop
        StringKey.OsmSubwayNamed -> Res.string.osm_subway_named
        StringKey.OsmSubway -> Res.string.osm_subway
        StringKey.OsmFerryTerminalNamed -> Res.string.osm_ferry_terminal_named
        StringKey.OsmFerryTerminal -> Res.string.osm_ferry_terminal
        StringKey.OsmMainEntrance -> Res.string.osm_main_entrance
        StringKey.OsmEntrance -> Res.string.osm_entrance
        StringKey.OsmEntranceNamedWithDestination -> Res.string.osm_entrance_named_with_destination
        StringKey.OsmEntranceWithDestination -> Res.string.osm_entrance_with_destination
        StringKey.DirectionsNearName -> Res.string.directions_near_name
        StringKey.DirectionsApproachingName -> Res.string.directions_approaching_name
        StringKey.DirectionsApproachingTransitStop -> Res.string.directions_approaching_transit_stop
        StringKey.DirectionsStreetSettlement -> Res.string.directions_street_settlement
        StringKey.DirectionsNearRoadAndSettlement -> Res.string.directions_near_road_and_settlement
        StringKey.DirectionsTransitStopNearSettlement -> Res.string.directions_transit_stop_near_settlement
        StringKey.DirectionsTransitStopNearPoi -> Res.string.directions_transit_stop_near_poi
        StringKey.DirectionsTransitStopStreetLocality -> Res.string.directions_transit_stop_street_locality
        StringKey.DirectionsTransitStopStreetLocalityBound -> Res.string.directions_transit_stop_street_locality_bound
        StringKey.DirectionsTransitStopCommonNameBound -> Res.string.directions_transit_stop_common_name_bound
        StringKey.DirectionsTransitStopWithLandmark -> Res.string.directions_transit_stop_with_landmark
        StringKey.DirectionsJunctionWithRef -> Res.string.directions_junction_with_ref
        StringKey.DirectionsJunctionWithRefAndName -> Res.string.directions_junction_with_ref_and_name
        StringKey.DirectionsRoadWithRefAndName -> Res.string.directions_road_with_ref_and_name
        StringKey.DirectionsOnRoad -> Res.string.directions_on_road
        StringKey.DirectionsOnRoadAndSettlement -> Res.string.directions_on_road_and_settlement
        StringKey.DirectionsOnRoadAtJunction -> Res.string.directions_on_road_at_junction
        StringKey.DirectionsAtJunctionInline -> Res.string.directions_at_junction_inline
        StringKey.DirectionsRoadThenInline -> Res.string.directions_road_then_inline
        StringKey.DirectionsOnRoadAndSettlementSince -> Res.string.directions_on_road_and_settlement_since
        StringKey.DirectionsTowardsSettlement -> Res.string.directions_towards_settlement
        StringKey.DirectionsAwayFromSettlement -> Res.string.directions_away_from_settlement
        StringKey.DirectionsNearSettlementInline -> Res.string.directions_near_settlement_inline
        StringKey.DirectionsCloseToSettlementInline -> Res.string.directions_close_to_settlement_inline
        StringKey.DirectionsGenericTrain -> Res.string.directions_generic_train
        StringKey.DirectionsGenericTram -> Res.string.directions_generic_tram
        StringKey.DirectionsCrossingWaterway -> Res.string.directions_crossing_waterway
        StringKey.DirectionsCrossingRailwayGeneric -> Res.string.directions_crossing_railway_generic
        StringKey.DirectionsGoingUnderRailway -> Res.string.directions_going_under_railway
        StringKey.DirectionsGoingUnderRailwayGeneric -> Res.string.directions_going_under_railway_generic
        StringKey.DirectionsEnteringTunnel -> Res.string.directions_entering_tunnel
        StringKey.DirectionsEnteringTunnelNamed -> Res.string.directions_entering_tunnel_named
        StringKey.DirectionsEnteringTunnelVehicle -> Res.string.directions_entering_tunnel_vehicle
        StringKey.DirectionsEnteringTunnelNamedVehicle -> Res.string.directions_entering_tunnel_named_vehicle
        StringKey.StreetDescriptionIntersection -> Res.string.street_description_intersection
        StringKey.StreetDescriptionRelativeBefore -> Res.string.street_description_relative_before
        StringKey.StreetDescriptionRelativeAfter -> Res.string.street_description_relative_after
        StringKey.StreetDescriptionRelativeNear -> Res.string.street_description_relative_near
        StringKey.StreetDescriptionBetween -> Res.string.street_description_between
        StringKey.StreetDescriptionUntil -> Res.string.street_description_until
        StringKey.StreetDescriptionSince -> Res.string.street_description_since

        StringKey.DirectionsFacingN -> Res.string.directions_facing_n
        StringKey.DirectionsFacingNE -> Res.string.directions_facing_ne
        StringKey.DirectionsFacingE -> Res.string.directions_facing_e
        StringKey.DirectionsFacingSE -> Res.string.directions_facing_se
        StringKey.DirectionsFacingS -> Res.string.directions_facing_s
        StringKey.DirectionsFacingSW -> Res.string.directions_facing_sw
        StringKey.DirectionsFacingW -> Res.string.directions_facing_w
        StringKey.DirectionsFacingNW -> Res.string.directions_facing_nw

        StringKey.DirectionsHeadingN -> Res.string.directions_heading_n
        StringKey.DirectionsHeadingNE -> Res.string.directions_heading_ne
        StringKey.DirectionsHeadingE -> Res.string.directions_heading_e
        StringKey.DirectionsHeadingSE -> Res.string.directions_heading_se
        StringKey.DirectionsHeadingS -> Res.string.directions_heading_s
        StringKey.DirectionsHeadingSW -> Res.string.directions_heading_sw
        StringKey.DirectionsHeadingW -> Res.string.directions_heading_w
        StringKey.DirectionsHeadingNW -> Res.string.directions_heading_nw

        StringKey.DirectionsTravelingN -> Res.string.directions_traveling_n
        StringKey.DirectionsTravelingNE -> Res.string.directions_traveling_ne
        StringKey.DirectionsTravelingE -> Res.string.directions_traveling_e
        StringKey.DirectionsTravelingSE -> Res.string.directions_traveling_se
        StringKey.DirectionsTravelingS -> Res.string.directions_traveling_s
        StringKey.DirectionsTravelingSW -> Res.string.directions_traveling_sw
        StringKey.DirectionsTravelingW -> Res.string.directions_traveling_w
        StringKey.DirectionsTravelingNW -> Res.string.directions_traveling_nw

        StringKey.DirectionsAlongFacingN -> Res.string.directions_along_facing_n
        StringKey.DirectionsAlongFacingNE -> Res.string.directions_along_facing_ne
        StringKey.DirectionsAlongFacingE -> Res.string.directions_along_facing_e
        StringKey.DirectionsAlongFacingSE -> Res.string.directions_along_facing_se
        StringKey.DirectionsAlongFacingS -> Res.string.directions_along_facing_s
        StringKey.DirectionsAlongFacingSW -> Res.string.directions_along_facing_sw
        StringKey.DirectionsAlongFacingW -> Res.string.directions_along_facing_w
        StringKey.DirectionsAlongFacingNW -> Res.string.directions_along_facing_nw

        StringKey.DirectionsAlongHeadingN -> Res.string.directions_along_heading_n
        StringKey.DirectionsAlongHeadingNE -> Res.string.directions_along_heading_ne
        StringKey.DirectionsAlongHeadingE -> Res.string.directions_along_heading_e
        StringKey.DirectionsAlongHeadingSE -> Res.string.directions_along_heading_se
        StringKey.DirectionsAlongHeadingS -> Res.string.directions_along_heading_s
        StringKey.DirectionsAlongHeadingSW -> Res.string.directions_along_heading_sw
        StringKey.DirectionsAlongHeadingW -> Res.string.directions_along_heading_w
        StringKey.DirectionsAlongHeadingNW -> Res.string.directions_along_heading_nw

        StringKey.DirectionsAlongTravelingN -> Res.string.directions_along_traveling_n
        StringKey.DirectionsAlongTravelingNE -> Res.string.directions_along_traveling_ne
        StringKey.DirectionsAlongTravelingE -> Res.string.directions_along_traveling_e
        StringKey.DirectionsAlongTravelingSE -> Res.string.directions_along_traveling_se
        StringKey.DirectionsAlongTravelingS -> Res.string.directions_along_traveling_s
        StringKey.DirectionsAlongTravelingSW -> Res.string.directions_along_traveling_sw
        StringKey.DirectionsAlongTravelingW -> Res.string.directions_along_traveling_w
        StringKey.DirectionsAlongTravelingNW -> Res.string.directions_along_traveling_nw

        StringKey.GeneralErrorFindLocationError -> Res.string.general_error_location_services_find_location_error
        StringKey.StationaryOnWay -> Res.string.stationary_on_way
        StringKey.CalloutsNothingToCallOutNow -> Res.string.callouts_nothing_to_call_out_now
        StringKey.CalloutsNoNearbyMarkers -> Res.string.callouts_no_nearby_markers
        StringKey.ActionRouteStarted -> Res.string.action_route_started
        StringKey.ActionRouteStopped -> Res.string.action_route_stopped
        StringKey.ActionBeaconStarted -> Res.string.action_beacon_started
        StringKey.ActionBeaconStopped -> Res.string.action_beacon_stopped
        StringKey.CalloutDetailSet -> Res.string.callouts_verbosity_set
        StringKey.ActionNoSuchCalloutDetail -> Res.string.action_no_such_callout_detail
        StringKey.CalloutDetailSilent -> Res.string.callouts_verbosity_level_silent
        StringKey.CalloutDetailQuiet -> Res.string.callouts_verbosity_level_quiet
        StringKey.CalloutDetailBalanced -> Res.string.callouts_verbosity_level_balanced
        StringKey.CalloutDetailDetailed -> Res.string.callouts_verbosity_level_detailed
        StringKey.ActionNoSuchRoute -> Res.string.action_no_such_route
        StringKey.ActionNoSuchMarker -> Res.string.action_no_such_marker
        StringKey.ActionItemNotFound -> Res.string.action_item_not_found
        StringKey.ActionNoMarkersSaved -> Res.string.action_no_markers_saved
        StringKey.ActionNoLocation -> Res.string.action_no_location
        StringKey.ActionNoMapData -> Res.string.action_no_map_data
        StringKey.UnknownLocation -> Res.string.location_detail_unknown_location
        StringKey.ActionNoRouteActive -> Res.string.action_no_route_active
        StringKey.ActionAtRouteStart -> Res.string.action_at_route_start
        StringKey.ActionAtRouteEnd -> Res.string.action_at_route_end
        StringKey.ActionNoOtherWaypoints -> Res.string.action_no_other_waypoints
        StringKey.ActionServiceNotRunning -> Res.string.action_service_not_running
        StringKey.MenuNoRoutes -> Res.string.menu_no_routes
        StringKey.VoiceCmdRoutesList -> Res.string.voice_cmd_routes_list
        StringKey.VoiceCmdMarkersList -> Res.string.voice_cmd_markers_list
    }
}
