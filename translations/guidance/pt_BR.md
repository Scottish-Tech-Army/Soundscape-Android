# Portuguese, Brazil (pt_BR) — translation decisions

| | |
|---|---|
| Weblate component | `androidkmp` (resource dir `values-pt-rBR`) |
| Corpus at last sweep | 1522 units (2026-09-24) |
| Baseline | Microsoft's professional pt-BR localisation (C14). 232 of 359 shared keys still verbatim, only 8 drifted |
| Last native-speaker input | **none recorded** since Microsoft |
| Register | «você», `confirmed` (baseline) |

Read with [`_common.md`](_common.md).

## Status of this file

A well-preserved Microsoft baseline, but Microsoft made two unusual term
choices (PTBR-T1) that are worth putting to a speaker. The hints compose
correctly. The Siri phrases (`pt-BR.lproj`) match the help text. Questions:
`docs/translation-questions/questions-pt_BR.md` (Q1…Q12).

## Glossary

| English | Brazilian Portuguese | Status | Note |
|---|---|---|---|
| Callout | notificação | `confirmed` | Microsoft. Collides with system notifications |
| Audio Beacon | Sinalizador Sonoro | `confirmed` | Microsoft |
| Marker | **Favoritos** | `confirmed` | Microsoft. See PTBR-T1 |
| Waypoint | **Localizador** | `confirmed` | Microsoft ("locator"). See PTBR-T1 |
| Intersection | cruzamento | `confirmed` | Microsoft |
| Sleep / Snooze | Suspensão ; Soneca | `agreed` (exception to C14 parity, Dave 2026-09-25) | Snooze drifted from Microsoft's «Em Ociosidade» ("idle") to «Em Soneca», which is the alarm-clock word and probably better |
| dead end | sem saída | `unconfirmed` | AI. See PTBR-G1 |

## Rules

### PTBR-G1 — «para sem saída» (`agreed` defect, `unconfirmed` wording)

`confect_name_dead_end` is the bare adjective «sem saída» ("with no exit"),
so `confect_name_to` gives «Caminho para sem saída». Candidate: «uma rua sem
saída». **2026-12-29:** the dead-end template is now «%1$s sem saída» (AI choice).

### PTBR-T1 — Microsoft's «Favoritos» and «Localizador» (`confirmed`, but ask once)

Marker = «Favoritos» (favourites) and Waypoint = «Localizador» (locator). Both
are professional choices that users have heard for years, but neither is
the obvious word: a marker isn't necessarily a favourite, and a route stop
isn't a locator. Ask whether they feel natural before defending them.

### PTBR-S1 — «vira à esquerda» can be heard as an instruction (`unconfirmed`)

`directions_name_goes_left` «%1$s, vira à esquerda» means "…, turns left",
with the road as subject. But colloquial Brazilian imperative «vira!» is
identical, so the listener may hear "turn left!" (C11). «segue à esquerda»
or «vai para a esquerda» would avoid it. **2026-12-29:** a blind reader did hear an
instruction, so it is now «%1$s, à esquerda» (AI choice).

### PTBR-R1 — «Você está pronto!» is masculine (`agreed` defect, `unconfirmed` wording)

Microsoft's «Tudo pronto!» was neutral (C15). Revert.

`first_launch_welcome_title` «Bem-vindo(a)!» has the same root problem, and a
screen reader reads the brackets aloud. «Boas-vindas!» or «Olá!» avoids both.

### PTBR-G1 — Article chosen from the name, not fixed feminine (`fixed` in code, 2026-09-25)

Same as PT-G1: «ao longo da %1$s», «Na %1$s» assumed a feminine type. 51 templates
now wrap the preposition, «{pt:da %1$s}», and `resolveGrammarMarkers()` (C18)
picks the article from the name: «ao longo do Parque Ibirapuera», «Na Av.
Paulista», «Próximo ao Mercado Municipal». Unknown names keep the template's
wording. Measured on the Rio Grande do Sul extract: 93% of Portuguese-language street names and about 35% of place names (the rest are business names and keep the template wording). Acronyms with a fixed gender are covered: «na UBS», «na EMEF», «no CAPS», «no CTG». **New templates must wrap map-name prepositions.**

## Rejected

«Em Ociosidade» for Snooze (Microsoft). It means "idle" and was replaced by
«Em Soneca». Don't restore it from Microsoft's file.

## Open questions

1. Marker «Favoritos» and Waypoint «Localizador»: natural? (PTBR-T1)
2. «Rua X, à esquerda» (since 2026-12-29): clear and natural? (PTBR-S1)
3. «Caminho sem saída» (since 2026-12-29): natural? (PTBR-G1)
4. The title is «Tudo pronto!» since 2026-09-30 (all-language review). Natural? And «Boas-vindas!» for `first_launch_welcome_title` «Bem-vindo(a)!», and a bracket-free `first_launch_prompt_message` for «Você está pronto(a)…»? (PTBR-R1)
5. Callout «notificação»: confused with phone notifications?
6. Siri phrases «Soundscape arredores / rota / sinalizador / parar sinalizador…»: natural?
7. Articles are now chosen from the name («ao longo do Parque Ibirapuera»). Right? (PTBR-G1)
8. **The four detail levels** (Detalhado / Simplificado / Essencial / Silencioso), renamed 2026-09-30 (C22) and retranslated literally: distinct by ear? Better names for the middle two?
9. «Indo para o norte» and the 39 strings like it took the article on 2026-12-30, against Microsoft's «Indo para norte». More natural in Brazil, or no difference?
10. The travelling phrase «Movendo-se para o nordeste ao longo da M80» (Microsoft's): natural in a vehicle, or «Seguindo para o nordeste pela M80»?
11. `osm_cowshed` «Curral» is an open pen, and the tag is a building; «Estábulo» is `osm_stable` (horses). Two names that stay apart?
12. Anything else.

## Provenance

**2024-12 — Microsoft baseline** (`pt-BR.lproj`). **2025 → 2026 — AI
passes.** **2026-09-24 — corpus sweep.** Nothing uploaded.

**2026-09-25 — Sleep/Snooze iOS parity.** Dave kept «Em Soneca» as the one exception to the Microsoft-parity restore, because «Em Ociosidade» doesn't describe the mode.

**2026-09-25 — Microsoft drift pass (C14), approved by Dave.** Of the strings whose English is unchanged from Microsoft's but whose translation had drifted, 4 were restored to Microsoft's wording and 4 kept (Microsoft errors, recorded decisions, or unifications of Microsoft's own inconsistent terms). 4 uploaded and verified live.

**2026-09-25 — truncation repaired (C16).** `faq_holding_phone_flat_answer` had been cut down to a fragment by an AI pass on 2026-08-19 → 22. Restored from the complete pre-damage translation in git history (English unchanged since), uploaded and verified live.

**2026-09-28 — JJ's English rewording and UI-name markup (33 help/FAQ strings).** The existing translations were edited to follow the new English, not retranslated: 28 changed. Each whole string was checked against its English (C16). Where an edited sentence named a button differently from its real label, the text now uses the label. The UI names in `help_text_assistant_commands`, `help_text_assistant_commands_ios` and `help_text_remote_control_how` are now wrapped in `*…*` like the English (commit 2842d5a00). `help_config_voices_content_ios` keeps the localized iOS menu names this translation already used and drops JJ's "(In iOS versions prior to 26…)" note (`unconfirmed`: check the iOS 26 menu name on a device in this language). Uploaded and validated.

**2026-09-28 — Weblate checks pass.** `settings_theme_contrast_regular` → «Normal», `osm_village` → «Povoado» (it had been «Vila», same as town). Uploaded live.

**2026-09-29 — full review (1586 units).** 26 flagged, and 25 were uploaded and verified live. Six were
Microsoft's own errors, fixed under C14: «quatro quarteirões» (city blocks) → «quadrantes»,
«wayfinding» left in English (×2), «obter as localizações» → «chegar aos locais próximos», «o que escuto
quando ouço», «linguagem» → «idioma», «e para de se mover» → «e parar». Also fixed: Around Me «vários» →
«quatro», typo «trÊs», «à caminho», «Pesquisar idioma» → «Idioma da pesquisa», the double «para para» and
the imperative hint that broke the TalkBack template, lost `*…*` in the routes help, «chamadas» →
«notificações», «Colocar em Soneca» → «Soneca», «Lixeira de Reciclagem». Word order was fixed in 4 named
stations/terminals, and {pt:…} markers were added in 4 templates (railway, tunnel, both entrances,
which had a fixed «do»). Held: `first_launch_prompt_message` «pronto(a)» (with Q4).

**2026-09-30 — all-language review, no speaker involved.** All 1598 units read by `/translation-review-all`; 35 flagged, 28 applied in `8354b2eab`. Findings: `translations/review/2026-09-30-all-languages/pt_BR-findings.json`.
Most serious fixed:
- `help_text_my_location_how`: «na direção para a qual você estava voltado antes de pressionar» says "the direction you WERE facing before pressing";
- `help_text_nearby_markers_how`: «na direção para a qual você estava voltado antes de pressionar» says "the direction you WERE facing before pressing";
- `help_text_around_me_how`: «na direção para a qual você estava voltado antes de pressionar» says "the direction you WERE facing before pressing";
Also changed the same day:
- `ecf310fc7`: the clock-position template and the twelve `relative_clock_hour_*` words were fixed together so every hour agrees (see `_common.md` C20).
- `f4fd7a092`: `relative_degrees_direction` is a plural now, and this language's forms differ by angle (C25).

**2026-11-27 — unnamed train/tram line (C30), no speaker involved.** `directions_generic_train` / `directions_generic_tram` named the vehicle; now «linha férrea» / «linha do bonde», the line, as the English comment asks. Checked against this language's «On %1$s» and «along %1$s» templates (and the grammar markers, where they apply). AI choice, `unconfirmed`.

**2026-12-04 — full review (1697 units), no speaker involved.** 25 flagged, all applied in `601dbd639`: «Classificar» → «Avaliar» for Rate (it is also the sort verb), missing «a» before distances, the unmarked «a» in `confect_name_joins`, English left in `osm_rugby_league` and `osm_kissing_gate`, «o ajude» → «ajude você», and mistranslated OSM types («Cancela», «Mata-burro», «Gesseiro», «Marmoraria» and others).

**2026-12-28 — `osm_track` stays «Pista» (Dave's decision), no speaker involved.** The app speaks it for unnamed farm and forest tracks (`highway=track`), alone or in phrases like "Track to Moor Road". «Estrada de terra» was tried the same day and undone: Dave wants this word replaced only where it is misleading.

**2026-12-28 — full review, no speaker involved.** All 1759 units read by `/translation-review`; 37 flagged, 36 applied. All word choices are AI, `unconfirmed`. Microsoft's wording was judged by the four checks in C14. Most serious:
- `osm_raceway` was the same as Running Track → «Circuito de corridas»; `osm_sump_buster` said low height, not low clearance → «Barreira para veículos rebaixados»; `osm_tax` → «Consultoria tributária»; `osm_pylon` was the same as Tower → «Torre de alta tensão».
- `settings_voice_command_listening_prompt` and `_description` now say what is announced, with «reconhecimento de fala» as in the messages.
- `settings_head_tracking_description` was an order to the user → «Posiciona».
- `relative_left_right_direction_left`/`_right` → «À esquerda»/«À direita», like the other positions.

Words made consistent: «aplicativo» (not «app») in `settings_mix_audio_description` and `tour_beacon_demo_locked`, bus stop «ponto de ônibus». Glosses in brackets, which are read aloud, removed from `osm_contact_line` «Fiação aérea», `osm_table_soccer`, `osm_dojo`, `osm_greenhouse`, `osm_bungalow` «Casa térrea», `osm_kindergarten`, `osm_scuba_diving`, `osm_bowls`, `osm_swingerclub`, `osm_sinkhole` and `osm_kent_carriage_gap`. Also changed: `menu_manage_locale` «Idioma e região», `osm_gas` (Microsoft's «Posto de Gasolina»), `osm_ferry_terminal`, `osm_kiln`, `osm_water`, `osm_block`, `osm_religion`, `osm_rc_car`, `osm_climbing_adventure`, `osm_jersey_barrier`, `osm_unmanaged_crossing` «Faixa de Pedestres sem Semáforo», and paragliding and estate agent names that differed for the same English.

Not changed: `osm_prep_school` «Curso preparatório», which is what the map tag means.

Left for a speaker: `beacon_styles_drop` «Queda» (Microsoft's, "a fall"): «Gota»?

**2026-12-28 — motorway exits, no speaker involved.** `directions_junction_with_ref` and `directions_junction_with_ref_and_name` always follow a preposition, and had no article: «em Saída 12» → «A saída …», giving «na saída 12». Keep the capital «A»: the grammar code only joins a capitalised article to the preposition. AI choice, `unconfirmed`.

**2026-12-28 — findings of `scripts/check-translations.py`, no speaker involved.** Names that two different features shared, or that differed for the same English, compared with the names in OpenStreetMap's editor where it has them. All `unconfirmed`.
- `osm_running` «Pista de corrida» → «Pista de Corrida»
- `osm_clothing_store` «Loja de roupas» → «Loja de Roupas»
- `osm_motocross` «Pista de motocross» → «Pista de Motocross»
- `osm_climbing` «Área de escalada» → «Área de Escalada»
- `osm_beachvolleyball` «Quadra de vôlei de praia» → «Quadra de Vôlei de Praia»
- `osm_athletics` «Pista de atletismo» → «Pista de Atletismo»

**2026-12-29 — map names whose English was misleading, no speaker involved.** Nineteen English names were changed to say what the feature is, and the comment of `osm_beach_resort` was corrected: it is a managed bathing beach, not a holiday resort. All `unconfirmed`.
- `osm_access_point` «Ponto de acesso» → «Ponto de localização de emergência»
- `osm_sun_protection` «Loja de proteção solar» → «Loja de toldos»
- `osm_coffee` «Cafeteria» → «Loja de café»
- `osm_diving` «Mergulho» → «Saltos ornamentais»
- `osm_fireplace` «Lareira» → «Loja de lareiras»
- `osm_craft` «Loja de Artesanato» → «Loja de Materiais para Artesanato»
- `osm_chemist` «Drogaria» → «Loja de Produtos de Higiene»
- `osm_rigger` «Especialista em Montagem de Equipamentos» → «Oficina de Cabos para Veleiros»
- `osm_beauty` «Loja de beleza» → «Salão de beleza»
- `osm_food` «Estabelecimento Alimentício» → «Loja de Alimentos»
- `osm_insulation` «Isolamento» → «Empresa de isolamento térmico»
- `osm_airfield` «Aeródromo» → «Aeródromo Militar»
- `osm_transit` «Rota de Transporte Público» → «Linha de bonde ou metrô»
- `osm_navigationaid` «Auxílio à navegação» → «Auxílio à navegação aérea»
- `osm_training_area` «Área de Treinamento» → «Área de Treinamento Militar»
- `osm_signal` «Sinal» → «Sinal ferroviário»
- `osm_energy` «Empresa de Energia» → «Loja de Equipamentos de Energia»
- `osm_beach_resort` «Resort de Praia» → «Praia com estrutura»

**2026-12-29 — serious faults from the review against the corrected English comments, no speaker involved.** All `unconfirmed`.
- `osm_tinsmith` «Oficina de funileiro» → «Oficina de artigos de lata». In Brazil a «funileiro» repairs car bodywork, so this is heard as a car body shop rather than a tinware workshop.
- `osm_table_soccer` «Futebol de Mesa» → «Pebolim». In Brazil «futebol de mesa» is button football, a different game; foosball is «pebolim» (or «totó»).
- `osm_motel` «Motel» → «Hotel de estrada». In Brazil a «motel» is a short-stay hotel for couples, not roadside lodging for travellers.
- `osm_toboggan` «Tobogã» → «Pista de trenó». In Brazil a «tobogã» is a playground or water slide, not a slope for sledging.
- `osm_gambling` «Local de Jogos» → «Local de Jogos de Azar». Says only a place for games and is easily confused with the amusement arcade «Salão de jogos»; nothing says gambling.
- `osm_sailmaker` «Confeccionador de Velas» → «Fabricante de Velas Náuticas». «Velas» also means candles, so this is heard as a candle maker.
- `osm_college` «Faculdade» → «Escola Técnica». «Faculdade» is university-level education in Brazil, which the comment rules out; OpenStreetMap's editor also uses «Escola técnica».
- `osm_hamlet` «Aldeia» → «Lugarejo». In Brazil «aldeia» is mainly understood as an indigenous village; the everyday word for a tiny settlement is «lugarejo».

**2026-12-29 — 20 more map names whose English was vague, no speaker involved.** The English now says what each feature is. `osm_free_flying` has the name of `osm_pitch_free_flying`, the same places. All `unconfirmed`.
- `osm_surveillance` «Vigilância» → «Câmera de vigilância»
- `osm_handicraft` «Loja de artesanato» → «Ateliê de artesanato»
- `osm_range` «Campo de tiro» → «Campo de tiro militar»
- `osm_apartment` «Apartamento» → «Apartamento de temporada»
- `osm_chalet` «Chalé» → «Casa de temporada»
- `osm_covered_pavilion` «Pavilhão Coberto» → «Área Coberta»
- `osm_multi` «Uso múltiplo» → «Espaço poliesportivo»
- `osm_turntable` «Plataforma giratória» → «Plataforma giratória ferroviária»
- `osm_forestry` «Gestão florestal» → «Escritório florestal»
- `osm_climbing_adventure` «Parque de escalada» → «Parque de arvorismo»
- `osm_educational_institution` «Instituição de ensino» → «Escritório de instituição de ensino»
- `osm_free_flying` «Voo Livre» → «Rampa de Parapente»
- `osm_vacant` «Imóvel vago» → «Loja vazia»
- `osm_terminal` «Terminal» → «Terminal de aeroporto»
- `osm_games` «Loja de jogos» → «Loja de jogos de tabuleiro»
- `osm_jeweller` «Joalheria» → «Oficina de joias»
- `osm_retail` «Loja de varejo» → «Prédio de lojas»
- `osm_music` «Loja de música» → «Loja de discos»
- `osm_beacon` «Baliza» → «Baliza Náutica»
- `osm_art` «Loja de arte e materiais artísticos» → «Loja de obras de arte»

**2026-12-29 — obstacles, "via" phrases, distances and crossings, no speaker involved.** Medium findings of the review in `translations/review/2026-12-28-corrected-comments/`. In English, `osm_hampshire_gate` is now "Wire Fence Gate" and `osm_swing_gate` "Swing Barrier". All `unconfirmed`.
- `osm_hampshire_gate` «Portão estilo Hampshire» → «Portão de arame».
- `osm_swing_gate` «Portão de Abrir» → «Cancela Giratória».
- `osm_horse_stile` «Passagem para Cavalos» → «Passagem com Barreira Baixa para Cavalos».

**2026-12-29 — map names whose English was vague or wrong, no speaker involved.** Eight English names changed, and the comment of `osm_water_tap`: it is any public tap, so its name must not promise that the water is safe. All `unconfirmed`.
- `osm_water_tap` «Torneira de água potável» → «Torneira de água»
- `osm_works` «Complexo Industrial» → «Fábrica»
- `osm_stand_builder` «Montador de estandes» → «Montador de estandes para feiras»
- `osm_ses_station` «Estação de serviços de emergência» → «Posto da defesa civil»
- `osm_public` «Instalação pública» → «Edifício Público»

**2026-12-29 — two more vague English map names, no speaker involved.** `osm_nuclear_explosion_site` is now "Nuclear Test Site" (a weapon was tested there, it is not an accident) and `osm_apartments` "Apartment Building" (one building, not flats to rent). All `unconfirmed`.
- `osm_nuclear_explosion_site` «Local de Explosão Nuclear» → «Local de Teste Nuclear»
- `osm_apartments` «Apartamentos» → «Prédio de Apartamentos»

**2026-12-29 — the medium findings of the review against the corrected comments, no speaker involved.** Each was judged a second time by AI, and these held up. All `unconfirmed`.
- `osm_love_hotel` «Love hotel» → «Motel»
- `osm_water_tank` «Reservatório de água» → «Reservatório de água para combate a incêndio»
- `osm_shed` «Galpão» → «Pequeno depósito»
- `osm_sailing` «Vela» → «Iatismo»
- `osm_bowls` «Bowls» → «Campo de Bocha na Grama»
- `osm_second_hand` «Brechó» → «Loja de Usados»
- `osm_bed` «Loja de camas e móveis para quarto» → «Loja de camas e colchões»
- `osm_wreck` «Destroços» → «Naufrágio»
- `osm_services` «Área de Serviço» → «Parada de Estrada»
- `osm_bus_station` «Rodoviária» → «Terminal de Ônibus»
- `osm_danger_area` «Área perigosa» → «Área militar perigosa»
- `osm_shelter` «Abrigo» → «Abrigo contra Chuva»
- `osm_town` «Vila» → «Cidade Pequena»

**2026-12-29 — blind review of the spoken callouts, no speaker involved.** A reader who saw only the translation wrote down what the callouts mean, and that was compared with the English. The high-confidence faults were changed. All `unconfirmed`.
- `directions_name_goes_left` (and 1 like it): «%1$s, vira à esquerda» → «%1$s, à esquerda». Heard as: Turn left / turn right (an instruction), or the path bends left.
- `stationary_on_way`: «Sem movimento {pt:em %1$s}» → «Você está {pt:na %1$s}, sem se mover». Heard as: Main Street is quiet: no traffic or people on it.
- `confect_name_to_dead_end` (and 1 like it): «%1$s {pt:para sem saída}» → «%1$s sem saída». Heard as: Street to without exit.
- `directions_cardinal_north_bound` (and 9 like it): «Indo para norte» → «sentido norte». Heard as: Bus stop X, going north: I, the bus or the stop is going north.
- `street_description_relative_after` (and 5 like it): «{pt:Em %1$s}, logo {pt:após %2$s}» → «{pt:Na %1$s}, logo {pt:após %2$s}». Heard as: In Rupert Street / In M80, as if it were a town.

**2026-12-29 — medium-confidence findings of the blind callout review, no speaker involved.** Checked a second time, then changed. All `unconfirmed`.
- `directions_on_road_and_settlement_since`: «{pt:Na %1$s} e perto {pt:de %2$s}, %3$s {pt:desde %4$s}» → «{pt:Na %1$s} e perto {pt:de %2$s}, %3$s depois {pt:de %4$s}». Heard as: 630 metres since / starting from X.
- `osm_steps`: «Degraus» → «Escada». Heard as: Path by way of stair treads.
- `directions_facing_n` (and 15 like it): «Voltado para norte» → «De frente para o norte». Heard as: Facing north lengthwise along the street; the speaker is a man.
- `street_description_intersection`: «Perto do cruzamento de %1$s» → «Perto do cruzamento {pt:de %1$s}». Heard as: Near the junction of Main Street, Station Road.

**2026-12-30 — full review and blind callout review, no speaker involved.** All 1719 units read by `/translation-review` and 334 callouts by `/callout-review`; 32 and 9 findings, and the 44 strings of the high and medium ones applied. All AI choices, `unconfirmed`. No European vocabulary or constructions were found in the corpus.
- `directions_name_continues_ahead`: «%1$s, continua à frente» → «%1$s, à frente». Heard as: keep going straight ahead (PTBR-S1, the third of the three strings).
- 40 strings, `directions_heading_*`, `directions_ahead_road_heading_*`, `directions_along_heading_*`, `directions_traveling_*` and `directions_along_traveling_*`: «para norte» → «para o norte». Only the article is added, as `directions_facing_*` has had since 2026-12-29. This departs from Microsoft's «Indo para norte» / «Movendo-se para norte» (C14 check 4).
- `callouts_audio_beacon_distance`: «O sinalizador está atualmente a…» → «O sinalizador está a…», as its two Microsoft siblings say.
- `callouts_verbosity_description`: «rodovias principais e numeradas» → «vias principais e numeradas». «Rodovias» are highways between towns.
- `osm_doctors` «Clínica Médica» → «Consultório Médico»: one word from `osm_clinic`, and also a medical specialty.

Left out: the iOS button names in `first_launch_permissions_location_always` (not checked on a device); «Bem-vindo(a)!» and «pronto(a)» (PTBR-R1, Q4); «Movendo-se … ao longo da» against «Seguindo … pela» (a question for a speaker). The blind reader did not understand «localizador» (PTBR-T1) or «Detalhe das notificações»: evidence for open questions 1 and 5. The app's own words got no article after «para» («para Plataforma», «para Caixa de Correio»): fixed in code, the word table in `GrammarMarkers.kt` now has the first words of the unnamed-place names (not sports or trades, which take no article as a label).

**2026-12-31 — low findings of the 2026-12-30 review applied, no speaker involved.** All AI choices, `unconfirmed`. 25 strings.
- Phone is «telefone» everywhere (seven strings said «celular» or «aparelho»).
- Gender: `routes_no_routes_hint_1` drops «mesmo»; `ios_permission_motion` «a direção em que você está de frente».
- Read as a button's name, so labels: `location_detail_full_screen_hint` «Exibir o mapa em tela cheia», `location_detail_exit_full_screen_hint`, `text_field_clear_text` «Limpar texto».
- `settings_reset_button` «Restaurar Ajustes Padrão» (was "redefine the defaults"); `settings_explanation` says «ajustes»; `routes_no_routes_hint_2` «quando você chega a ele»; `directions_near_road_and_settlement` «Próximo a … e perto de …».
- Map names: `osm_estate_agent` «Imobiliária», `osm_optician` «Ótica», `osm_internet_cafe` «Lan house», `osm_roofer` «Telhadista», `osm_cliff_diving` «Salto de Penhasco», `osm_field_hockey` «Hóquei sobre Grama», `osm_netball` «Netball», `osm_paddle_tennis` «Padel», `osm_boules` «Petanca».

Not changed: `osm_cowshed` (Q11).
