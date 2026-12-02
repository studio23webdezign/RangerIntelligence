# South African P703 VIN and build-data acquisition

Last reviewed: 2026-12-02

## Purpose

Define a safe, evidence-led method for resolving an individual Next-Generation Ranger's exact configuration. This document is a research workflow, not a VIN decoder. No VIN character positions or engine-code mappings are inferred here.

## What Ford South Africa publicly confirms

- Ford SA describes a VIN as exactly 17 characters and provides a public recall/field-service-action lookup that accepts the VIN.
- Ford SA says the VIN can be found at the base of the windscreen or on vehicle build/compliance labels in the right-hand (driver-side) front or rear door openings. It advises checking the relevant owner's manual for the location and contacting a Ford dealer or customer relations centre for more details about an applicable field service action.
- Ford's general VIN-location page also lists a floor-panel stamping, instrument-panel location, right-hand door-aperture identification plate and registration document, but explicitly warns that the international model shown may differ from local specifications. Treat the vehicle's own manual and labels as authoritative for physical location.

## What VIN-based Ford service data can provide — market caveat

A Ford UK/Europe customer privacy notice explains that Ford uses the VIN to identify information including vehicle model, age, software and technical specifications. It describes technicians transferring VIN and diagnostic state information into a Ford system to access vehicle-specific repair, maintenance and diagnostic information, including wiring diagrams and software updates.

This is useful evidence that Ford's service workflow is VIN-contextual. It is **not** proof that the same system, fields, access route, subscription or data availability applies to Ford South Africa or every P703 market. Obtain South African confirmation before designing an integration around it.

## Required identity fields

Keep these as distinct data fields; do not conflate them:

| Field | Meaning | Preferred evidence |
|---|---|---|
| VIN | 17-character vehicle identity | Vehicle stamping/label and registration document; exact-match validation |
| Build date | Vehicle production date | Vehicle-specific build/compliance label or authorised Ford build record |
| Model year | Manufacturer's model-year designation | Authorised build record or exact market/model-year documentation |
| Model / series / derivative | Ford's vehicle line and derivative identity | VIN-specific Ford build/parts lookup |
| Body and drive configuration | Cab/body, 4x2/4x4 and related build attributes | VIN-specific build record and vehicle label |
| Engine designation / family | Engine type fitted | VIN-specific Ford build/parts data plus physical engine identification |
| Engine serial number | Unique identifier stamped on the individual engine | Physical engine stamping and registration authority/dealer confirmation |
| Transmission designation | Gearbox fitted | VIN-specific build data and physical/diagnostic identification |
| PCM/TCM hardware number | Module hardware/service part identity | Module identification and authorised parts/service records |
| Calibration / strategy ID | Installed ECU software identity | Diagnostic identification or authorised Ford service data |
| Market / homologation | Original destination and regulatory specification | Authorised build record and market-specific documentation |

## Acquisition workflow

1. Ask the vehicle owner for permission before collecting or processing a VIN. Do not place an unredacted customer VIN in public GitHub issues, commits, logs or research fixtures.
2. Verify the 17-character VIN against at least two physical/document locations where practical. Do not silently correct ambiguous characters.
3. Retrieve the correct owner's manual through Ford SA's VIN or year/model portal; retain the source URL, document title, edition and relevant section.
4. Use Ford SA's public VIN-based recall/field-action lookup for its stated purpose only. A recall result is not a complete build sheet.
5. For exact build configuration, engine designation, transmission and part applicability, request a VIN-specific lookup from an authorised Ford dealer or authorised service/parts information route. Ask for the build/vehicle specification record and applicable parts/service references.
6. Where available and authorised, record the diagnostic identification read from the vehicle (module address/name, hardware number, software/calibration identifier and protocol response). Keep raw responses and interpretation separate.
7. Cross-check physical engine/transmission labels or stampings against the build record. Record discrepancies; do not overwrite one source with another.
8. Store a redacted VIN token or synthetic fixture in development data. Store customer-identifying VINs only in a properly secured, consented local/private workflow if the product later requires them.

## Questions to resolve with Ford South Africa / dealer

- Can a dealer provide a VIN-specific vehicle build/specification printout for a Next-Generation Ranger?
- Which fields are included: build date, model year, series/derivative, body, drive, engine designation, transmission, axle and market?
- What is the official South African source for engine type codes versus stamped engine serial numbers?
- Can PCM/TCM engineering part numbers and calibration/strategy identifiers be retrieved from the VIN-specific service record?
- Which authorised service-information product provides wiring diagrams, connector views, module topology, diagnostic procedures and calibration applicability for P703?
- Are imported Ranger Raptors represented in the same lookup system, and how are market/plant differences represented?

## Evidence boundaries

- Ford SA's 17-character VIN guidance and field-action lookup are DOCUMENTED.
- Ford SA's public guidance does not publish a P703 VIN character decoder or a complete VIN-to-engine mapping.
- The Ford UK/Europe privacy notice is DOCUMENTED for the described Ford UK/Europe service workflow only; applying it to South Africa is PROVISIONAL until confirmed.
- US-market Ford owner-manual examples that show engine/transmission/axle/model/calibration codes on a vehicle plate are not evidence that South African P703 labels contain the same fields or use the same code positions.
- Older Ranger VIN decoders and third-party engine-code lists must not be reused as P703 decoding specifications.

## Sprint 1 exit criteria

Sprint 1 cannot be closed until the team has:
- an authoritative South African P703 build-data field definition or a documented authorised lookup process;
- verified South African engine type/family codes and production cut-in evidence;
- confirmed how imported and locally assembled variants are represented;
- a redacted/synthetic test fixture grounded in the authoritative specification; and
- a normalized matrix with every CSV row structurally valid and every claim linked to a source.

## Additional South African service-information evidence

Ford South Africa states that dealer-performed service records are added to the customer's Ford account and can be viewed by the owner through the Ford website or app. This is a VIN-linked service-history route, not a complete engineering build sheet.

Ford South Africa also states that only Ford dealers can verify warranty, recall and the latest repair information directly from Ford. This makes an authorised dealer the best documented South African route for resolving vehicle-specific repair applicability at this stage. It does not prove that independent developers can access Ford's internal technical systems.

Ford's official Service Information help guide describes the Professional Technician System (PTS), VIN-based vehicle selection and technical-information subscriptions in the Ford service-information environment. The guide is not proof of South African account eligibility, regional content coverage or P703 support. Treat it as a lead to verify with Ford SA, not an integration dependency.

## Refined access decision

Do not design the MVP around scraping or automating a Ford dealer portal. First establish whether Ford SA offers an authorised independent-repairer subscription or a documented API/data-access agreement. Until confirmed, use:
- public Ford brochures and owner manuals for published model/owner information;
- customer-authorised dealer build/specification printouts for exact build identity;
- diagnostic identification read directly from the vehicle for module hardware/software identity; and
- licensed technical documentation for repair procedures, wiring and connector data.

