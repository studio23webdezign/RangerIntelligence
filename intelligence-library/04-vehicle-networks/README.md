# Vehicle networks and diagnostic protocols

Keep protocol layers distinct:
- Physical/electrical network: CAN transceivers, wiring, termination, connector pins and bus speed.
- Data link: CAN frame format and arbitration.
- Transport: ISO-TP segmentation, flow control and addressing.
- Diagnostic application: legislated OBD services and UDS services.
- Adapter command interface: ELM/STN/vendor-specific command sets.

Initial standards research targets (exact parts and editions must be selected and recorded):
- SAE J1979 family — legislated emissions-related diagnostic services.
- ISO 15765 family — diagnostics on CAN, including transport and OBD-related parts.
- ISO 14229 family — Unified Diagnostic Services.
- ISO 11898 family — CAN data link and physical-layer specifications.
- SAE J1962 — diagnostic connector requirements.

Standards are copyrighted. Store catalogue references, licensed access details and original implementation notes; do not reproduce full standards text.

No CAN bitrate, address, service, DID or routine should be treated as P703-specific until supported by a source or validated test.
