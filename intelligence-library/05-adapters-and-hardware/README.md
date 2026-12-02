# Adapter and hardware catalogue

USB and Bluetooth are equal-priority paths. Record phone-to-adapter and adapter-to-vehicle capabilities separately.

## Candidate reference products
- OBDLink EX: manufacturer documents USB 2.0, Android use with USB OTG, and support for listed legislated OBD protocols plus Ford MS-CAN. This is a candidate for evaluation, not a confirmed P703 compatibility claim.
- OBDLink MX+: manufacturer documents Bluetooth Classic and Android support, plus listed legislated OBD protocols and Ford MS-CAN. This is a candidate for evaluation, not a confirmed P703 compatibility claim.

## Required comparison fields
Manufacturer/model; hardware revision; firmware; vehicle-side connector; Android transport; Bluetooth profile/service or USB VID/PID; chipset; serial/command interface; supported protocols and buses; voltage range; power/sleep behaviour; Android permissions; driver/library needs; security; firmware update method; limitations; source; test vehicle; evidence status.

## Important distinction
A USB-C OTG adapter is only the phone's host connection. It is not a vehicle diagnostic interface. The OBD adapter contains the vehicle-network interface and performs electrical/protocol interfacing.

Do not assume a cheap ELM327-labelled clone implements the complete ELM command set or supports Ford-specific networks. Identify actual chipset, firmware and behaviour.
