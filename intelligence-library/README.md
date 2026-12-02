# Ranger Intelligence Technical Library

Version: 0.1.0 (initial structure)  
Status: Research foundation — not a validated vehicle diagnostic database.

## Mission
Build a traceable technical knowledge base to engineer safe, reliable Android diagnostics for Next-Generation Ford Ranger P703 vehicles across markets, model years, engine variants and supported modules.

## Confirmed scope
- All P703 engine and market variants are research targets. Applicability must be established per market, model year, trim and VIN/configuration; no engine is assumed to exist in every market.
- Workshop manuals are indexed by source. We record metadata, permitted extracts and links; full copyrighted manuals are not copied into this repository without redistribution permission.
- USB and Bluetooth adapter paths have equal priority.
- Android is the diagnostic host. The phone-to-adapter link and adapter-to-vehicle link are documented separately.

## Evidence labels
- **VERIFIED** — validated against authoritative documentation and/or repeatable tests on the stated vehicle/adapter combination.
- **DOCUMENTED** — supported by an identifiable credible source, but not independently tested on the target combination.
- **PROVISIONAL** — research lead or hypothesis requiring confirmation.
- **UNSUPPORTED** — contradicted, unavailable or not established. Do not implement based on this status.

Every technical claim must record its source, date accessed, market, model year, engine, module, adapter and test conditions where applicable.

## Library map
| Area | Location |
|---|---|
| Index, source register, research status | `00-library-index/` |
| P703 platform and market applicability | `01-ford-vehicle-platform/` |
| Engine families | `02-engines/` |
| Manual and document index | `03-workshop-manuals/` |
| Vehicle networks and protocols | `04-vehicle-networks/` |
| OBD adapters, connectors and transports | `05-adapters-and-hardware/` |
| DTCs, modules, PIDs and sensors | `06-diagnostic-database/` |
| Android USB/Bluetooth integration | `07-android-integration/` |
| Vehicle/adapter test evidence | `08-validation/` |
| Safety boundaries | `09-safety-and-limitations/` |

## Engineering rules
1. Never infer full module access from generic OBD-II compliance.
2. Never infer P703 compatibility from an adapter's support for older Ford networks or generic protocols.
3. Do not transmit undocumented requests to a real vehicle.
4. Begin with read-only identification and supported live data. No ECU writes, coding, adaptations, security access or programming in the initial product.
5. Preserve raw request/response bytes, timestamps, adapter identity and vehicle identity for validation.
6. Keep source documents, extracted facts and app-ready structured data traceable to one another.
7. A diagnostic conclusion must distinguish confirmed facts, possible causes and recommended tests.

## First milestones
1. Confirm platform/model-year/market and engine applicability.
2. Build the official document index and acquire lawful access to workshop information.
3. Document generic diagnostic protocols and Ford-specific information separately.
4. Catalogue candidate USB and Bluetooth adapters and their real Android interfaces.
5. Build structured DTC, module, PID and sensor datasets only from traceable sources.
6. Validate with real vehicle/adapter combinations before marking support verified.

See [research status](00-library-index/research-status.md), [source register](00-library-index/source-register.csv) and [evidence policy](00-library-index/evidence-policy.md).
