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
