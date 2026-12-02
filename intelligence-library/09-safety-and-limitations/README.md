# Safety and limitations

Initial software scope is read-only.

Not included:
- ECU programming, flashing or calibration writes.
- Coding, adaptations, actuator routines or security access.
- Immobilizer/key programming.
- DTC clearing or service resets.
- Commands with unknown side effects.

Before any future write-capable feature, require a separate engineering and safety review, exact ECU applicability, verified recovery process, stable power requirements and explicit informed user confirmation.

Always label simulated data. Never present an unverified inference as a confirmed fault or recommend replacing a component based solely on a generic DTC.
