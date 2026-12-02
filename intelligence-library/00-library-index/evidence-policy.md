# Evidence and source policy

## Evidence statuses
- VERIFIED: confirmed by authoritative documentation and/or repeatable tests. State exactly what was verified and on which configuration.
- DOCUMENTED: explicitly stated by an identifiable credible source but not independently tested on our target vehicle/adapter.
- PROVISIONAL: a lead, hypothesis, generic convention or incomplete match requiring confirmation.
- UNSUPPORTED: evidence is absent, contradictory or the capability is not established.

## Required metadata
Every record should include:
- Stable record ID and title.
- Evidence status and date reviewed.
- Source ID(s), publisher, exact URL, publication/revision date where available.
- Applicable market, model year, vehicle platform, engine, trim and VIN constraints.
- ECU/module and software/calibration identity where applicable.
- Adapter model, hardware revision, firmware and connection transport where applicable.
- Test setup, raw evidence location and repeatability notes.
- Limitations, uncertainty and safety classification.

## Source hierarchy
1. Ford service information, official Ford manuals, wiring diagrams, bulletins and parts/service publications.
2. Official standards from SAE, ISO and other standards bodies.
3. Adapter manufacturer specifications, protocol documentation and firmware notes.
4. Android Developers and chipset/interface vendor documentation.
5. Peer-reviewed technical papers and reputable engineering references.
6. Community reports as leads only; never sole proof of vehicle support.

## Copyright and licensing
- Store bibliographic metadata, URLs, short factual notes and permitted excerpts.
- Do not commit full copyrighted manuals, paid standards or proprietary calibration files without explicit rights.
- Track licence/access restrictions and avoid publishing VINs, personal data, security secrets or immobilizer/key data.
- Prefer original summaries and implementation notes.

## Safety
- Never test undocumented or write-capable commands on a customer vehicle.
- Keep read-only discovery separate from ECU writes, coding, adaptations, security access and programming.
- Any future destructive or write operation requires a separate safety review, exact vehicle applicability, user confirmation and recovery procedure.
