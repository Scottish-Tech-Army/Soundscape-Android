# Portuguese, European (pt) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional pt-PT localisation (C14). 233 of 359 shared keys still verbatim, only 7 drifted |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | Formal third person («Está…»), consistent with Microsoft, `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

A well-preserved Microsoft baseline. Microsoft's Title Case style («Sinal de
Áudio», «Ponto de Passagem») is carried through, which is a house style and
not an error. The hints compose correctly («Toque duas vezes para desativar
o Sinal de Áudio»), and the Siri phrases (`pt.lproj`) match the help text.
Questions: `docs/translation-questions/questions-pt.md` (Q1…Q11).

## Glossary

| English | Portuguese | Status | Note |
|---|---|---|---|
| Callout | aviso | `confirmed` | Microsoft |
| Audio Beacon | Sinal de Áudio | `confirmed` | Microsoft |
| Marker | marco | `confirmed` | Microsoft |
| Waypoint | ponto de passagem | `confirmed` | Microsoft |
| Intersection | cruzamento | `confirmed` | Microsoft |
| Sleep / Snooze | Suspensão ; Pausa | `confirmed` | Microsoft |
| Traveling / Heading | A viajar / A caminhar | `confirmed` | Microsoft. The vehicle/walking split |
| Detailed / Simplified / Essential / Silent | Detalhado / Simplificado / Essencial / Silencioso | `unconfirmed` | English renamed 2026-09-30 (C22), names retranslated to match. Was Detalhado / Equilibrado / Discreto / Silencioso |
| dead end | beco sem saída | `unconfirmed` | AI. See PT-G1 |

## Rules

### PT-G1 — «para beco sem saída» (`agreed` defect, `unconfirmed` wording)

`confect_name_to` «%1$s para %2$s» gives «Caminho para beco sem saída», with
no article. Candidate: dead end → «um beco sem saída».
**2026-12-29:** a blind reader heard a road to some separate cul-de-sac, so the template is now
«%1$s sem saída» (AI choice).

### PT-R1 — Drift introduced a gender (`agreed` defect, `unconfirmed` wording)

Microsoft's «Está tudo pronto!» was neutral. It is now «Está pronto!»
(masculine), following our English change (C15). Reverting to «Está tudo
pronto!» is the obvious fix.

### PT-G1 — Article chosen from the name, not fixed feminine (`fixed` in code, 2026-09-25)

Templates wrote «na %1$s» / «da %1$s», right for «Rua», wrong for every masculine
type («na Largo do Carmo»). 51 templates now wrap the preposition, «{pt:na %1$s}»,
and `resolveGrammarMarkers()` (C18) picks no/na, do/da, ao/à, pelo/pela from the
name's first word («no Largo do Carmo», «da Praça do Comércio», «ao Mercado da
Ribeira»); «Em %1$s» gains its article too («Na Rua Augusta»). A name it doesn't
recognise keeps the template's wording. Measured on the Lisbon extract: the type words open 98% of 27,946 street names; place names are about 38% (the rest are business names and keep the template wording). Plural types («Escadinhas», «Escadas») take «nas» / «das». **New templates must wrap map-name
prepositions.**

## Rejected

Nothing yet.

## Open questions

1. «Caminho sem saída», since 2026-12-29: natural? (PT-G1)
2. «Está tudo pronto!» (title and the message under it): applied 2026-09-30 by the all-language review. Natural? (PT-R1)
3. The four detail levels (Detalhado / Simplificado / Essencial / Silencioso), renamed 2026-09-30 (C22): clear by ear? Better names for the middle two?
4. Siri phrases «Soundscape arredores / rota / sinal / parar sinal…»: natural?
5. Articles are now chosen from the name («no Largo do Carmo», «na Rua Augusta»). Right? (PT-G1)
6. Landmark vs Marker: «marco» is the Marker term, but Microsoft also used it for
   "landmark" in `callouts_places_and_landmarks` («Locais e Marcos», which reads as
   "Places and Markers") and `help_text_destination_beacons_when` («um marco
   familiar»). Elsewhere landmark is «Ponto de Referência». Should both become
   «Pontos de Referência» / «ponto de referência»? Both are held unchanged under
   C14 (iOS users have heard Microsoft's wording) until Dave or a reviewer decides.
7. Help heading `help_basics_direction_heading` «A Direção em Que Está de Frente» sounds awkward. The obvious «Para Onde Está Virado» is masculine (C15). A gender-free title?
8. «De frente para norte» (16 `directions_facing_*` / `directions_along_facing_*` strings, changed 2026-12-30 from Microsoft's masculine «Virado para norte»): natural? Would the generic masculine have been accepted?
9. `osm_helipad` «Heliponto» is the Brazilian term and one sound from `osm_heliport` «Heliporto». A European name for a bare landing pad?
10. `help_config_voices_content` quotes Android's setting as «Saída de texto para voz»; it may be «Saída de síntese de voz» on a pt-PT phone. Needs checking on a device.
11. Anything else.

## Provenance

**2024-07 → 2024-09 — Microsoft baseline** (`pt-PT.lproj`). **2025 → 2026 —
AI passes.** **2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 4 were restored to Microsoft's wording and 2 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 4 uploaded and verified live.

**2026-09-25 — truncation repaired (C16).** `terms_of_use_medical_safety_disclaimer`, `faq_mobile_data_use_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 26 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `settings_theme_contrast_regular` → «Normal». Uploaded live.

**2026-09-29 — full review (1586 units).** 29 flagged, and 27 were uploaded and verified live.
Checked against Microsoft's pt-PT first. Four Microsoft errors were fixed: `help_text_around_me_how`
(Microsoft copied Ahead of Me's "several points roughly ahead"), "Bluetooth com ou sem fios" → "com fios
ou Bluetooth", typo «utiliza», agreement «anunciadas». Two drifted strings were restored to Microsoft's
wording. Also fixed: the button names «Desativar Sinal» and «OK», the lost `*…*` in
`help_text_routes_content_how_1`, and the {pt:…} markers in 4 templates (railway, tunnel, both
entrance strings; the entrances had a fixed «do»). Brazilian and pre-reform forms were replaced:
«balsas»/«Barcas» → «Terminal de ferry» (4 strings), «Chaveiro» → «Serralheiro»,
«Rinha» → «Luta de galos», «Boliche» → «Bowling», «afastando-se» → «a afastar-se»,
«Eléctrico» → «elétrico», «arquitectura» → «arquitetura». Held: Q6 (Landmark as «marco»).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 37 flagged, 31 applied in `656611873`. Findings: `translations/review/2026-09-30-all-languages/pt-findings.json`.
Most serious fixed:
- `faq_when_to_use_soundscape_answer`: "situational awareness" is rendered «deteção situacional» ("situational detection");
- `settings_voice_command_listening_prompt_description`: "Speak a listening prompt" became «Reproduzir um aviso sonoro» ("play a sound");
- `osm_biergarten`: «Jardim de cerveja» is a word-for-word calque with no meaning in Portuguese;
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).
- `f4fd7a092`: `relative_degrees_direction` is a plural now, and this language's forms differ by angle (C25).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «linha férrea» / «linha do elétrico», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 27 flagged, 23 applied in `601dbd639`: missing «a» before distances, «vindo de» in the entrance template, gendered tour wording («guiá-lo», «informa-o»), Brazilian forms («Configurações», «Ateliê», subject «Ele»), and mistranslated OSM types (garages, shed, ridge, roofer, floorer and others). Held: `help_basics_direction_heading` (Q7); `osm_gas` «Posto de gasolina» and `osm_sawmill` «Serraria», which are also used in Portugal; «Aprimoradas» in `help_config_voices_content_ios`, which needs the pt-PT iOS label checked on a device.

**2026-12-28 — `osm_track` stays «Pista» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Estrada de terra» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 41 flagged, 39 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- `osm_driving_school` «Autoescola» is Brazilian → «Escola de condução».
- `osm_lift_gate` was a gate that rises → «Cancela»; `osm_sump_buster` said low height, not low clearance → «Barreira para veículos rebaixados»; `osm_raceway` was the same as Running Track → «Circuito de corridas»; `osm_tax` → «Consultoria fiscal»; `osm_contact_line` → «Catenária»; `osm_pylon` → «Poste de alta tensão».
- `settings_theme_contrast_medium`/`_high` were feminine → «Médio», «Alto».
- `location_detail_action_beacon_hint` addressed a man → «guiar até esta localização» (C15).

Words made consistent: phone «telemóvel» (not «telefone»), holding the phone flat «na horizontal», quotes «…». Glosses in brackets, which are read aloud, removed from `osm_10pin`, `osm_bowls`, `osm_rigger`, `osm_bandy`, `osm_sailmaker` and `osm_kent_carriage_gap`. Also changed: `menu_manage_locale` «Idioma e região», `osm_gas` and `osm_gas_station` (both Microsoft's «Posto de combustível»), `osm_firepit`, `osm_kiln`, `osm_water`, `osm_block`, `osm_religion`, `osm_sport`, `osm_rc_car`, `osm_climbing_adventure`, `osm_jersey_barrier`, `osm_unmanaged_crossing` «Passadeira sem semáforo», and swimming, climbing and estate agent names that differed for the same English.

Left for a speaker: `beacon_styles_drop` «Queda» (Microsoft's, "a fall"): «Gota»? `terms_of_use_medical_safety_disclaimer` (Microsoft's) leaves out "or judgment" twice; legal text, for a person to decide.

**2026-12-28 — motorway exits, no speaker involved.** `directions_junction_with_ref` and `directions_junction_with_ref_and_name` always follow a preposition, and had no article: «em Saída 12» → «A saída …», giving «na saída 12». Keep the capital «A»: the grammar code only joins a capitalised article to the preposition. AI choice, `unconfirmed`.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_fountain` «Fonte» → «Fonte decorativa»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Ponto de acesso» → «Ponto de localização de emergência»
- `osm_sun_protection` «Loja de proteção solar» → «Loja de toldos e estores»
- `osm_coffee` «Café» → «Loja de café»
- `osm_diving` «Mergulho» → «Saltos para a água»
- `osm_fireplace` «Lareira» → «Loja de lareiras»
- `osm_craft` «Loja de artesanato» → «Loja de materiais para trabalhos manuais»
- `osm_chemist` «Parafarmácia» → «Drogaria»
- `osm_rigger` «Montador de equipamentos» → «Oficina de cabos e mastros para veleiros»
- `osm_food` «Estabelecimento alimentar» → «Loja de produtos alimentares»
- `osm_insulation` «Isolamento» → «Empresa de isolamentos»
- `osm_airfield` «Aeródromo» → «Aeródromo militar»
- `osm_transit` «Rota de transporte público» → «Linha de elétrico ou metro»
- `osm_navigationaid` «Auxílio à navegação» → «Auxílio à navegação aérea»
- `osm_training_area` «Área de treino» → «Área de treino militar»
- `osm_signal` «Sinal» → «Sinal ferroviário»
- `osm_energy` «Empresa de energia» → «Loja de equipamentos de energia»
- `osm_beach_resort` «Estância balnear» → «Praia concessionada»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_covered_pavilion` «Pavilhão coberto» → «Telheiro». «Pavilhão» is a sports or exhibition hall, so this sounds like an indoor hall; the feature is an open-sided roof on posts, which is a «telheiro».
- `osm_busway` «Corredor para Autocarros» → «Estrada exclusiva para autocarros». «Corredor» for buses is the usual Portuguese term for a bus lane on an ordinary road, which the comment rules out.
- `osm_dormitory` «Dormitório» → «Residência de estudantes». «Dormitório» is a room with many beds, which the comment rules out; the feature is a residential building, usually for students.
- `osm_college` «Faculdade» → «Escola pós-secundária». «Faculdade» is a faculty of a university, and the comment says that this is not a university.
- `osm_department_store` «Grande armazém» → «Grandes armazéns». The singular «grande armazém» is heard as a large warehouse; a department store is always the plural «grandes armazéns».
- `osm_horse_stile` «Passagem para Cavalos» → «Barreira baixa para passagem de cavalos». «Passagem para cavalos» sounds like a road crossing, as in «passagem para peões», which the comment rules out; it is a low barrier to step over.

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Vigilância» → «Câmara de vigilância»
- `osm_handicraft` «Loja de artesanato» → «Oficina de artesanato»
- `osm_range` «Campo de tiro» → «Campo de tiro militar»
- `osm_apartment` «Apartamento» → «Apartamento de férias»
- `osm_chalet` «Chalé» → «Casa de férias»
- `osm_multi` «Multiusos» → «Polidesportivo»
- `osm_turntable` «Plataforma giratória» → «Plataforma giratória ferroviária»
- `osm_forestry` «Gestão florestal» → «Serviços florestais»
- `osm_climbing_adventure` «Parque de escalada» → «Parque de arborismo»
- `osm_educational_institution` «Instituição de ensino» → «Escritório de instituição de ensino»
- `osm_free_flying` «Voo livre» → «Local de parapente»
- `osm_vacant` «Imóvel devoluto» → «Loja vazia»
- `osm_terminal` «Terminal» → «Terminal do aeroporto»
- `osm_games` «Loja de jogos» → «Loja de jogos de tabuleiro»
- `osm_jeweller` «Joalharia» → «Oficina de joalharia»
- `osm_retail` «Loja de retalho» → «Edifício de lojas»
- `osm_music` «Loja de música» → «Loja de discos»
- `osm_beacon` «Baliza» → «Baliza de navegação»
- `osm_art` «Loja de arte» → «Loja de obras de arte»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Portão estilo Hampshire» → «Portão de arame».
- `osm_swing_gate` «Portão de abrir» → «Cancela giratória».
- `osm_cattle_grid` «Grade para gado» → «Grelha no chão para gado». «Grade para gado» sounds like a railing or fence for cattle, not a grid of bars in the ground that is uneven to walk on.
- `osm_sump_buster` «Barreira para veículos rebaixados» → «Barreira para automóveis ligeiros». It says a barrier for lowered vehicles, but it stops all ordinary cars and lets only buses or lorries through.
- `osm_stile` «Escada de passagem» → «Passagem na vedação». «Escada de passagem» sounds like an ordinary staircase, with nothing about getting over or through a fence.

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Torneira de água potável» → «Torneira de água»
- `osm_works` «Instalações industriais» → «Fábrica»
- `osm_stand_builder` «Empresa de montagem de stands» → «Empresa de montagem de stands para feiras»
- `osm_ses_station` «Estação de serviços de emergência» → «Posto da proteção civil»
- `osm_public` «Instalação pública» → «Edifício público»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_apartments` «Apartamentos» → «Prédio de apartamentos»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_waste_disposal` «Eliminação de resíduos» → «Contentores de lixo»
- `osm_cabin` «Choupana» → «Casa de madeira»
- `osm_bunker` «Abrigo subterrâneo» → «Bunker militar»
- `osm_toboggan` «Pista de tobogã» → «Pista de trenós»
- `osm_stable` «Estábulo» → «Cavalariça»
- `osm_stonemason` «Canteiro» → «Oficina de cantaria»
- `osm_reservoir` «Reservatório» → «Albufeira»
- `osm_wreck` «Destroços» → «Navio naufragado»

Left for a speaker:
- `osm_water_fountain`: would «Fonte de água potável» be clearer than Microsoft's «Fonte», which can be an ornamental fountain?
- `osm_construction`: would «Estaleiro de obras» be clearer than Microsoft's «Construção»?

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `stationary_on_way`: «Sem movimento {pt:em %1$s}» → «Está {pt:na %1$s}, sem se mover». Heard as: There is no traffic or activity on Main Street: the street is quiet.
- `directions_name_goes_left` (and 4 like it): «%1$s, continua à esquerda» → «%1$s, à esquerda». Heard as: 'Path to Lennox Park, keep going left', or that the path itself carries on to the left.
- `confect_name_to_dead_end` (and 1 like it): «%1$s {pt:para beco sem saída}» → «%1$s sem saída». Heard as: A road leading to some particular, separate cul-de-sac; 208 sounds like a journey from Haymarket to one.
- `street_description_relative_after` (and 5 like it): «{pt:Em %1$s}, pouco depois {pt:de %2$s}» → «{pt:Na %1$s}, pouco depois {pt:de %2$s}». Heard as: Understood, but with the article missing: "In Rupert Street", "In M80".

The two `first_launch_callouts_example_*` texts changed with «continua à esquerda», so that onboarding matches what is spoken.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_on_road_and_settlement_since`: «{pt:Na %1$s} e perto {pt:de %2$s}, %3$s {pt:desde %4$s}» → «{pt:Na %1$s} e perto {pt:de %2$s}, %3$s depois {pt:de %4$s}». Heard as: On the M80, 630 metres measured from, or travelled since, the park; the listener has to guess.
- `directions_ahead_road` (and 8 like it): «Em frente %1$s» → «À frente, %1$s». Heard as: 'Opposite Main Street', or 'straight on!', then somebody walking north.
- `confect_name_via` (and 3 like it): «%1$s via %2$s» → «%1$s {pt:por %2$s}». Heard as: 'Path to Main Street via Escadas', as if Steps were the name of a place on the way.
- `directions_transit_stop_street_locality_bound` (and 10 like it): «%1$s, %2$s %3$s» → «%1$s, %2$s, %3$s». Heard as: 'Haymarket towards west near Roseberry Crescent': unclear whether the stop or the destination is near it.
- `directions_entering_tunnel_named` (and 1 like it): «A entrar {pt:em %1$s}» → «A entrar {pt:no %1$s}». Heard as: Understood, but the article is missing: "entering in Clyde Tunnel".
- `street_description_intersection`: «Perto do cruzamento de %1$s» → «Perto do cruzamento {pt:de %1$s}». Heard as: Near the junction of Main Street, Station Road; the list sounds unfinished.
- `action_no_location`: «O Soundscape ainda não sabe onde está» → «O Soundscape ainda não sabe a sua localização». Heard as: 'Soundscape doesn't yet know where it is'.
- `callouts_no_beacon_active` (and 2 like it): «Nenhum sinal ativo» → «Nenhum Sinal de Áudio ativo». Heard as: 'No active signal', like no phone or GPS signal; 'a stationary signal'.

**2026-12-30 — full review and blind callout review, no speaker involved.** All 1719 units read by `/translation-review` and 334 callouts by `/callout-review`; 66 and 12 findings, and the 22 strings of the medium ones applied. All AI choices, `unconfirmed`.
- `directions_facing_*` and `directions_along_facing_*` (16 strings): «Virado para norte» → «De frente para norte». Masculine (C15). This departs from Microsoft's wording; ask a speaker whether the generic masculine would have been accepted.
- `directions_at_junction_inline`: «{pt:em %1$s}» → «junto {pt:a %1$s}»; `directions_on_road_at_junction`: «{pt:Na %1$s} {pt:em %2$s}» → «{pt:Na %1$s}, junto {pt:a %2$s}». Heard as: on exit 5, as if leaving the motorway. Gives «junto à saída 5».
- `callouts_audio_beacon_distance`: «O sinal está atualmente a…» → «O Sinal de Áudio está atualmente a…». Heard as: a traffic or phone signal.
- `confect_name_joins`: «%1$s que liga %2$s e %3$s» → «%1$s que liga %2$s {pt:a %3$s}». Heard as: three things joined by «e».
- `faq_controlling_what_you_hear_answer`: «*Silencioso* para todos os avisos» → «*Silencioso* interrompe todos os avisos». After a label «para» is read as the preposition.
- `osm_watering_place` «Abrevadouro» → «Bebedouro para animais»: the old word is Spanish, not Portuguese.

Left out: the iOS button names in `first_launch_permissions_location_always` (they look like the Brazilian labels; not checked on a pt-PT device). Two faults were in code and are fixed there: the app's own words got no article after «para» («para Plataforma», «para Marco do correio»), so the word table in `GrammarMarkers.kt` now has the first words of the unnamed-place names (not sports or trades, which take no article as a label); and the on-foot «À frente, M80, a caminhar em direção a nordeste» was spoken on a motorway below vehicle speed, where the callout is now just «À frente, M80».

**2026-12-31 — low findings of the 2026-12-30 review applied, no speaker involved.** All AI choices, `unconfirmed`. 55 strings.
- U+2011 non-breaking hyphens replaced by ordinary hyphens in 19 strings («adicioná-lo», «encontra-se»); some speech engines pause at them.
- European names for Brazilian ones: `osm_pier` «Pontão», `osm_gallows` «Forca», `osm_car_wash` «Lavagem de automóveis», `osm_bbq` «Grelhador», `osm_hostel` «Hostel», `osm_newsagent` «Loja de jornais e revistas», `osm_police` «Esquadra de polícia», `osm_rescue_station` «Posto de salvamento», `osm_cave_entrance` «Entrada de gruta», `osm_scaffolder` «Montador de andaimes», `osm_charity` «Loja solidária», `osm_estate_agent` «Imobiliária», `osm_rugby_union` «Râguebi», `osm_rugby_league` «Râguebi de treze», `osm_boules` «Petanca», `osm_billiards` «Bilhar», `osm_ambulance_station` «Base de ambulâncias».
- Explicit «você» removed from four help texts («a escolha do caminho é sua»); masculine «ajuda-o», «o ajude», «virado» removed from three (C15). `first_launch_callouts_message` departs from Microsoft's wording for that reason.
- `directions_towards_settlement` «rumo a %1$s»: «em direção a» was heard twice in «A viajar em direção a nordeste na M80 em direção a Cumbernauld».
- `confect_name_to_locked_gate`, `_no_access_gate` and their `_via` forms take «um» («para um portão trancado»).
- `relative_left_right_direction_ahead` «À frente»; the two scavenger-hunt callouts say «Sinal de Áudio definido em»; the three full-screen map buttons are labels with a capital; `location_detail_action_edit_hint` «notas»; `faq_why_not_every_business_question` «estabelecimentos».

Not changed: `osm_helipad` (Q9), `help_config_voices_content` (Q10).

**2027-01-02 — one-off faults heard on the test farm's phones, no speaker involved.** `action_no_route_active` «Não está nenhuma rota em reprodução» → «Nenhuma rota em reprodução», matching «Nenhum Sinal de Áudio ativo». AI, `unconfirmed`.
