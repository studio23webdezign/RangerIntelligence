# Vehicle communication engine — initial contracts

Status: engineering foundation only. No physical adapter driver or real-vehicle validation is included in this change.

## Layer boundaries

1. **Android transport** — USB or Bluetooth byte stream. Implementations satisfy `ByteTransport`.
2. **Adapter driver** — translates a specific adapter's wire protocol to a higher-level interface. Adapter-specific framing, command queues, timeouts and recovery live here.
3. **CAN frame channel** — exposes arbitration IDs and Classical CAN payloads through `CanFrameChannel`. Only adapters that genuinely expose raw CAN frames may implement it.
4. **Transport protocols** — ISO-TP reassembles diagnostic payloads over CAN. UDS services will sit above this layer.
5. **Vehicle definitions** — module addresses, identifiers, scaling and applicability are sourced and versioned in the intelligence library.
6. **Application/UI** — orchestrates read-only sessions and displays evidence with provenance.

## Important adapter distinction

A Bluetooth or USB connection is only a physical transport. It does not establish that the connected adapter exposes raw CAN frames. A command-oriented ELM327 normally accepts AT/OBD commands and returns formatted responses; it is not interchangeable with a raw CAN interface. Implement separate drivers and advertise only the capabilities actually supported by each device.

## ISO-TP implementation scope

The first codec handles inbound ISO-TP over Classical CAN with normal addressing:
- SingleFrame payloads of 1–7 bytes.
- FirstFrame 12-bit lengths up to 4095 bytes.
- ConsecutiveFrame sequence checking and reassembly.
- FlowControl frames are identified but not acted upon here.

Not implemented: CAN FD, extended/mixed addressing, outbound segmentation, Flow Control generation, block-size/STmin scheduling, functional addressing, UDS services, security access or ECU programming.

## Safety and evidence

- Begin with passive capture and documented read-only requests.
- Do not send undocumented requests to a vehicle.
- Preserve raw frames, timestamps, adapter identity and vehicle configuration in future capture records.
- Do not label a function as supported until it is validated for a specific adapter + vehicle + module combination.
- No ECU write, coding, adaptation, security access or programming is part of this foundation.
