# Research status

Last updated: 2026-12-02  
Library release: 0.1.0

## Confirmed project decisions
- [x] Cover all P703 engine and market variants as research targets.
- [x] Index manuals and authoritative sources; do not bulk-copy copyrighted manuals.
- [x] Give USB and Bluetooth equal priority.
- [x] Keep the library separate from Android application source.

## Current status
| Workstream | Status | Next action |
|---|---|---|
| Repository structure and evidence policy | DOCUMENTED | Maintain as research grows |
| South African Ford owner-manual entry points | DOCUMENTED | Resolve exact Ranger RA/RB year and VIN-specific manuals |
| P703 engine/market matrix | PARTIALLY DOCUMENTED | South African 2024 and 2026 engine families sourced from official Ford brochures/releases; 2022/2023/2025 and VIN-level fitment remain open |
| Workshop manual index | NOT STARTED | Identify lawful Ford workshop-information access |
| Wiring and connector documentation | NOT STARTED | Locate variant-specific diagrams and pinouts |
| OBD-II / CAN / ISO-TP / UDS reference | PROVISIONAL | Select exact standards, editions and licensed references |
| USB adapter research | DOCUMENTED at product level | Test Android USB host, chipset/driver and adapter revision |
| Bluetooth adapter research | DOCUMENTED at product level | Verify Classic vs BLE transport and Android API behaviour |
| P703 module map | NOT STARTED | Source module topology and validate per vehicle |
| DTC / PID / sensor database | NOT STARTED | Populate only with sourced definitions |
| Vehicle/adapter validation | NOT STARTED | Requires actual vehicle and candidate adapters |

## Critical unknowns
1. Exact engine availability by market, model year, trim and VIN.
2. P703 diagnostic connector pin assignments and network topology for each configuration.
3. Which modules are reachable through generic OBD-II versus Ford-specific diagnostics.
4. Which diagnostic services and identifiers are supported by each ECU software/calibration.
5. Which USB and Bluetooth adapters expose documented, stable interfaces to a third-party Android app.
6. Whether candidate adapters' advertised Ford network support applies to the specific P703 configuration.

## Next research sequence
1. Build P703 market/year/engine applicability matrix from official Ford sources.
2. Index owner manuals and identify professional workshop-information access.
3. Map network topology, connector pinout and module identities from licensed service documentation.
4. Create adapter comparison matrix including interface, chipset, protocol, Android support, firmware and limitations.
5. Select exact protocol standards and editions; write concise original implementation notes.
6. Only then define app support claims and implement real read-only communication.

Do not mark a feature supported because it appears in a product brochure or generic protocol reference.


## Sprint 1 — South African P703 applicability (initial evidence pass)

### Documented from official Ford South Africa sources
- 2024 brochure: South African range includes 2.0L single-turbo diesel, 2.0L bi-turbo diesel and 3.0L V6 turbo-diesel variants. The technical table identifies 2.0L Bi-Turbo Wildtrak variants and 3.0L V6 Lion diesel Wildtrak/Platinum variants.
- MY2026 Ford SA range announcements and brochure: 2.0L diesel, 2.3L EcoBoost petrol and 3.0L V6 diesel variants are listed across specific trims/body styles. The Raptor continues with a 3.0L twin-turbo V6 EcoBoost petrol engine.
- Current Ford SA specifications page also lists these engine families, but a live page is not sufficient evidence for historical model-year fitment.

### Not yet established
- Exact platform engineering code for every South African VIN; do not assume a market code from third-party sources.
- Complete 2022, 2023 and 2025 South African trim/engine matrices.
- Exact engine codes, PCM part numbers, calibration identifiers and production cut-in dates.
- Whether every 2024 engine/trim combination remained available for every 2024 build month.
- VIN-specific transmission, emissions, ECU and network differences.
- Global market coverage outside South Africa.

### Sprint 1 evidence rule
The matrix currently records family-level engine fitment only where an official Ford SA source supports it. Blank engine-code fields are intentional. Marketing engine names are not treated as engineering engine codes. A model-year brochure does not prove the configuration of an individual vehicle; VIN/build data and service information are still required.

### Next tasks
1. Obtain official Ford SA 2022, 2023 and 2025 brochures or dated model specification records.
2. Extract exact variant/trim/body/driveline combinations from the 2024 and 2026 brochures into separate detailed tables.
3. Locate Ford VIN/build-data guidance and engine identification references.
4. Determine the South African engineering platform code from authoritative Ford service/parts information rather than secondary summaries.
5. Only after South Africa is well sourced, repeat the same process for Australia, Europe, Thailand and other target markets.


## Sprint 1 — South African model-year evidence expansion (2023 and 2025)

### New official sources recorded
- February 2023 Next-Generation Ranger brochure: confirms South African P703/Next-Generation range families of 2.0L single-turbo diesel, 2.0L bi-turbo diesel and 3.0L V6 turbo-diesel, and lists derivative combinations.
- September 2025 Ranger specifications brochure: documents 2.0L SiT, 2.0L BiT and 3.0L V6 diesel derivatives, with trim/body/transmission tables.
- Ford SA press release dated 6 November 2025: states the 2.0L Bi-Turbo will be phased out in the revised range, 2.3L EcoBoost will be introduced, 3.0L V6 diesel expanded, and revised lineup expected in H1 2026. This is an announcement, not a VIN production cut-in record.
- July 2022 Q3 Ranger brochure lists older-generation derivatives including 3.2 TDCi and a 2.0L Bi-Turbo Raptor. It is retained as exclusion/control evidence and is NOT evidence of P703 fitment.

### Important correction and caution
The 2022 South African brochure found in this search is not the Next-Generation P703 brochure. Do not automatically include every vehicle registered or sold in calendar year 2022 as P703. Platform applicability must be determined by VIN/build data and official model identity. Ford's owner-manual sitemap has separate Ranger-RA and Ranger-RB year entries for 2022–2026, but those labels alone do not establish the engineering platform or powertrain mapping.

### Current Sprint 1 coverage
- 2023: official Next-Generation brochure located.
- 2024: official Ford SA brochure already registered in the matrix.
- 2025: September brochure and November powertrain transition announcement located.
- 2026: official Ford SA line-up and brochure sources already registered.
- 2022: previous-generation brochure found; South African P703 applicability remains unconfirmed.

### Remaining Sprint 1 gaps
1. Establish whether any South African P703 vehicles were built/sold in calendar 2022 and their VIN/model-year cut-in.
2. Obtain official 2022/2023/2024/2025 build or VIN identification guidance and engine codes.
3. Extract all trim/body/drive/transmission combinations into normalized records, not just engine-family summaries.
4. Confirm production cut-in dates for the revised MY2026 powertrains and distinguish them from announcement dates.
5. Validate the engineering platform code from Ford service/parts information; avoid assuming RA/RB are the platform engineering code.


## Sprint 1 — VIN identity and South African generation transition

### Confirmed from official Ford South Africa sources
- Ford states the VIN is a structured 17-character identifier and lists locations: right-side floor panel beside the front seat, left side of instrument panel, vehicle identification plate in the right-hand door aperture, and registration document. Ford cautions that the international model shown may differ from local specification; the relevant owner's manual should be checked for exact location.
- Ford's engine-code guidance says the engine number is unique to each engine/vehicle and advises owners to obtain it through the registration authority or Ford dealer. Some engine numbers may require technical work to view. This is not the same thing as a public engine-family code, engine type code, ECU part number or calibration identifier.
- Ford SA confirms previous-generation Ranger production at Silverton ended on 10 November 2022.
- Ford's Next-Generation overview says Double Cab models launched in December 2022, with Single Cab and Rap Cab models scheduled for early 2023. The initial SA engine families included 2.0L Single Turbo, 2.0L Bi-Turbo and 3.0L V6 turbodiesel.
- Ford's July 2023 plant update confirms Next-Gen Ranger production started in mid-November 2022; Double Cab ramped first, followed by Single Cab and Super Cab early in 2023. It explicitly excludes fully imported Next-Gen Ranger Raptors from the local production count.
- Ford's owner-manual portal accepts VIN or year/model to retrieve the relevant owner manual.

### Matrix correction
The earlier 2022 row treated the July 2022 previous-generation brochure as the only 2022 evidence and left P703 availability unestablished. That is now corrected: South African P703 production began mid-November 2022 and Double Cab customer launch occurred in December 2022. The older 2022 brochure remains an exclusion/control source only. Calendar-year 2022 still spans both generations, so registration year alone cannot identify platform.

### Identity data model — do not conflate identifiers
- VIN: 17-character vehicle identity; use as the primary lookup key when authorised Ford build data is available.
- Engine serial/number: unique stamped engine identifier; Ford directs owners to dealer/registration authority for retrieval.
- Engine family/type: engineering-level engine classification; exact P703 South African codes still need official parts/service data.
- ECU hardware/part number and calibration/strategy ID: separate identifiers to obtain from diagnostic identification or Ford service/build records; not established by brochures.
- Transmission/axle/body/trim build codes: separate build attributes; obtain from VIN-specific build data or correct vehicle identification plate documentation.

### Privacy and data handling
Do not put a customer's full VIN, registration number, engine serial number or personal owner data in the public GitHub research library. Store only redacted examples or synthetic test VINs. A future app should process a VIN locally where possible and explain any external lookup before sending it to a service.

### Remaining Sprint 1 work
1. Obtain an authoritative South African P703 VIN decoder/build-data field definition or Ford dealer/service parts lookup reference.
2. Determine the exact engine type/family codes and production-date cut-ins from Ford service/parts data.
3. Identify local/imported Raptor build origin and VIN-specific configuration separately.
4. Build a synthetic VIN test fixture only after a licensed/authoritative decoding specification is sourced; do not infer engine from a guessed VIN character map.

## Sprint 1 — VIN-led build-data acquisition workflow

### New sources registered
- Ford South Africa field-service-action guidance: confirms the 17-character VIN is used for its public recall/field-action lookup, identifies windscreen and driver-side front/rear door-opening label locations, and directs owners to a Ford dealer or customer relations centre for further field-action details.
- Ford UK/Europe customer privacy notice: describes Ford's VIN-linked service workflow, including model/age/software/technical specification context and technician access to vehicle-specific repair, maintenance, wiring-diagram and software-update information. This is evidence for the described UK/Europe workflow only; South African system access and data fields remain to be confirmed.

### New library document
- `01-ford-vehicle-platform/vin-build-data-acquisition.md` defines the VIN-led research workflow, distinct identity fields, privacy rules, dealer questions and Sprint 1 exit criteria.

### Important technical conclusions
- A public Ford SA VIN recall lookup is not a complete vehicle build sheet and must not be represented as a VIN decoder.
- Ford SA public support pages establish the VIN length and practical locations, but do not publish a P703 VIN character map or a complete VIN-to-engine mapping.
- A Ford UK/Europe notice describes Ford's service system using VIN-linked vehicle-specific technical information. Do not assume the same product, permissions, data fields or availability in South Africa without confirmation.
- US-market Ford owner-manual examples showing engine, transmission, axle and calibration fields on vehicle plates are market-specific examples only. They are not proof of South African P703 label layout or code semantics.
- Engine serial number, engine family/type, ECU hardware number and ECU calibration/strategy ID remain separate identifiers.

### Sprint 1 status
**OPEN — not ready to close.**

Next actions:
1. Obtain a VIN-specific South African P703 build/specification record through an authorised Ford dealer or service/parts information route.
2. Ask Ford SA/dealer which authorised service-information product provides P703 wiring diagrams, connector views, module topology and diagnostic procedures.
3. Verify exact engine type codes, transmission designations and PCM/TCM hardware/calibration identities from VIN-specific records and vehicle diagnostics.
4. Confirm how imported Raptor variants are represented in the South African build/parts information.
5. Validate the existing applicability CSV structurally and normalize detailed trim/body/drive/transmission rows only when supported by dated official sources.

No VIN decoding algorithm, synthetic VIN fixture or all-module coverage claim is approved yet.

### Further Ford South Africa service-access findings
- Ford SA says dealer-performed service records are linked to the vehicle/VIN and viewable through the owner's Ford account or app. This is service history, not a complete factory build sheet.
- Ford SA states that only Ford dealers can verify warranty, recall and the latest repair information directly from Ford. This is the clearest public South African statement about access to current vehicle-specific repair information found in this pass.
- Ford's official PTS/service-information guide describes VIN-based vehicle selection and technical-information subscriptions in the Ford service-information environment. Regional access and coverage are not established for South Africa; do not assume the US/other-market subscription route applies locally.
- The acquisition document now recommends authorised dealer build/specification printouts, direct diagnostic identification, and licensed technical documentation. It explicitly rejects scraping/automating dealer portals as an assumed integration route.

## Sprint 1 — South African technical-information access route

### Major new finding: final aftermarket guidelines
- Located the Competition Commission's September 2024 final *Guidelines for Competition in the South African Automotive Aftermarket*, issued by Government Gazette 51352, Notice 5385, on 4 October 2024.
- Section 13.1 states the final guideline became effective on 27 March 2025.
- Section 12.2.1 describes OEM technical information access for independent service providers on reasonable terms, including fees and conditions no less favourable than those for approved dealers and approved motor-body repairers, where applicable.
- Section 12.2.3 explicitly lists vehicle identification, service records, technical manuals, component/diagnosis information, wiring diagrams, manufacturer DTCs, calibration IDs, proprietary tool information, data-record/two-directional test data, operational software and part numbers.
- Section 12.2.2 makes security-related access subject to OEM IP/privacy rights and OEM accreditation requirements. Section 12.2.4 permits reasonable confidentiality conditions.
- The guideline's preface says it is not binding on the Commission, Tribunal or Appeal Court in the exercise of their discretion. It is a documented basis for a formal access request, not a guarantee of unrestricted credentials, free data, public APIs or security access.

### Ford-specific route
- Ford SA's Right To Repair stakeholder page acknowledges ISP access to OEM technical information on reasonable terms.
- Ford SA's technical-information support page is recorded as the relevant contact/entry point, but its current subscription offer, pricing and eligibility must be confirmed directly.
- Ford's vehicle-issues page still says only Ford dealers can verify warranty, recall and latest repair information directly from Ford. Do not assume this negates or fully describes the ISP technical-information access process; obtain Ford's written clarification.
- The new `03-workshop-manuals/south-africa-technical-information-access.md` records the evidence, limitations and a detailed request list for Ford.

### Ford Ranger BEMM candidate
- Added Ford's June 2024 Version 6 Ranger Body and Equipment Mounting Manual (BEMM) as source `FORD-RANGER-BEMM-2024`.
- It contains useful body-conversion/electrical material (battery and grounding, fuses/relays, auxiliary wiring, alternator information) and says further service/maintenance material is available by Motorcraft Service subscription or through the local National Sales Company/dealer.
- Scope warning: its page footers say "FORD RANGER 2021"; it covers global models/variants and warns some catalogues/versions may not apply to every market. No P703 string or explicit South African P703 VIN applicability was found. It is DOCUMENTED as a Ford BEMM, but its use as P703 South African technical evidence remains PROVISIONAL. It is not a full workshop manual or wiring-diagram set.

### Sprint 1 next actions
1. Send a written request to Ford SA for ISP/developer access route, pricing, eligibility and terms for P703 technical information.
2. Obtain a redacted, authorised South African P703 build/specification example.
3. Confirm the BEMM's precise vehicle/market applicability before using its electrical details for the app.
4. Keep the engine-code and calibration-ID fields blank until Ford build/parts/service data or validated module identification supports them.
5. Continue detailed model/trim/body/drive/transmission extraction from dated SA brochures; do not turn BEMM/global data into local fitment claims.

