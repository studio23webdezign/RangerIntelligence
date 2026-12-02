# South African Ford technical-information access route

Last reviewed: 2026-12-02

## Why this matters to Ranger Intelligence

The South African automotive aftermarket guidelines give us a documented route to request technical information as an independent service provider (ISP). This is materially more promising than assuming that an overseas Ford service portal or dealer-only login is the only route.

The guidelines are not a substitute for a licence, security accreditation or legal advice. They are policy guidance from the Competition Commission and expressly state that they are not binding on the Commission, Competition Tribunal or Competition Appeal Court in the exercise of their discretion.

## Primary source: September 2024 final guidelines

The Competition Commission's final *Guidelines for Competition in the South African Automotive Aftermarket* were issued in Government Gazette 51352, Notice 5385, on 4 October 2024. Section 13.1 of the final guideline states that it became effective on 27 March 2025.

Section 12.2.1 says OEMs must make available their vehicle-related technical information to ISPs on reasonable terms, including usage, confidentiality and fees no less favourable than those offered to approved dealers and approved motor-body repairers, where applicable.

Section 12.2.3 lists the technical information covered, including:
- unequivocal motor-vehicle identification;
- vehicle service books and electronic/cloud equivalents;
- technical manuals;
- component and diagnosis information;
- wiring diagrams;
- diagnostic trouble codes, including manufacturer-specific codes;
- software calibration identification numbers applicable to a vehicle type;
- information delivered through proprietary tools and equipment;
- data-record information and two-directional monitoring/test data;
- operational software; and
- part numbers on quotations and invoices.

Section 12.2.2 says security-related access (including coding/programming, software and safety systems) is subject to OEM intellectual-property and data-privacy rights and the ISP meeting OEM accreditation requirements. Section 12.2.4 allows reasonable conditions for proprietary information, including confidentiality undertakings.

The preface expressly says the guidelines are not binding on the Commission, Tribunal or Appeal Court in their exercise of discretion. Treat the guideline as a formal, documented basis for an information request and escalation path, not as an automatic entitlement to unrestricted credentials, free data, security access or a public API.

## Ford's own South African position

Ford SA's Right To Repair stakeholder page says ISPs should have access to OEM technical information on reasonable terms and conditions. Ford's vehicle-issues support page also says only Ford dealers can verify warranty, recall and latest repair information directly from Ford. These statements should be read together: Ford identifies dealer capabilities, while the national aftermarket guideline sets out the technical-information access framework for ISPs.

Ford's public *How Can I Get Technical Information?* page is a relevant Ford SA contact/entry point. The page's current process, subscription offer, pricing and eligibility must be confirmed directly; do not invent details from the page title.

## Ford Ranger BEMM — useful candidate, not yet approved as P703 repair data

Ford South Africa hosts a June 2024 Version 6 *Ford Ranger Body and Equipment Mounting Manual* (BEMM). The document:
- identifies itself in page footers as FORD RANGER 2021;
- says it contains global models and variants and warns that some catalogues/versions may not apply to a given market;
- states that the live dealer version is available through Ford's dealer connection;
- says further servicing and maintenance information is available through a subscription service at Motorcraft Service or via the National Sales Company/local Ford dealer;
- includes body-conversion and electrical installation material, including battery/grounding, fuse/relay, auxiliary wiring and alternator information; and
- includes powertrain-family references, but does not publish a South African P703 VIN decoder or prove exact applicability to every P703 build.

**Classification:** DOCUMENTED as a Ford global Ranger BEMM; P703 and South African derivative applicability remains PROVISIONAL. It is not a substitute for the workshop manual, full wiring diagrams, connector pinouts or VIN-specific repair procedures. Use a BEMM section only after confirming that its vehicle/market/variant applicability matches the target Ranger.

## Formal information request to Ford South Africa

Request access as an independent service provider / automotive diagnostic software developer. Ask Ford to identify the correct access channel, terms and prerequisites for the following P703 material:

1. VIN-based vehicle identification and build specification fields for South African Next-Generation Ranger variants.
2. Workshop repair and maintenance manuals for model years 2022 onward, including revisions and market applicability.
3. Electrical wiring diagrams, connector views, splice/ground locations, fuse/relay layouts and network topology.
4. Module list and network/gateway architecture, including diagnostic connector pinout and supported physical networks.
5. DTC definitions and diagnostic test procedures, including manufacturer-specific codes.
6. ECU/module identification fields, hardware/engineering part numbers and calibration/strategy IDs.
7. Data parameters, supported read-only diagnostic services, and the proprietary tools/interfaces required to retrieve them.
8. Training options and any ISP accreditation required for security-related functions.
9. Subscription pricing, access duration, permitted users, licensing, confidentiality requirements and restrictions on storing derived metadata in an independent application.
10. Whether a recognised intermediary can obtain information on behalf of multiple ISPs.

Ask for written confirmation of whether the material covers locally assembled Rangers and imported Raptor derivatives separately.

## Proposed evidence and access workflow

- Submit a written request through Ford SA's technical-information support route and retain the correspondence.
- Identify the requesting legal entity/workshop status accurately. Do not claim to be an accredited workshop if not accredited.
- Ask Ford to clarify whether the information can be purchased directly by an individual developer, whether an ISP business registration is required, and whether a recognised intermediary route exists.
- Do not share a customer's full VIN until Ford explains the privacy/security process and the customer has authorised the lookup.
- Record the offered catalogue, product name, terms, pricing, supported model years/markets, update cadence and permitted use.
- Keep licensed source material within the licence. Public GitHub should contain source metadata, independently authored notes and non-confidential facts only, not copied manuals, wiring diagrams or restricted data.
- Separate access to general technical information from security-critical functions. The MVP remains read-only; no coding, programming, immobiliser, key-learning or safety-system operations are in scope.

## Sprint 1 conclusion from this research pass

There is now a concrete South African route to pursue technical information: the final 2024 Competition Commission automotive aftermarket guideline, effective 27 March 2025, plus Ford SA's own Right To Repair and technical-information support entry points.

This does not yet supply the Ranger's actual build sheet or technical data. Sprint 1 remains OPEN until Ford's current access process is confirmed and we obtain at least one authorised, redacted P703 build/specification example with engine, transmission, build date, market and relevant module/calibration identifiers.
