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
| P703 engine/market matrix | PROVISIONAL | Confirm each engine by official market/model-year sources |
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
