package com.rangerintelligence.can

/**
 * A Classical CAN data frame. CAN FD is deliberately not represented yet.
 * The payload is copied on construction to prevent callers mutating a frame
 * after it has been queued for transmission.
 */
class CanFrame(
    val arbitrationId: Int,
    val isExtendedId: Boolean,
    data: ByteArray
) {
    val data: ByteArray = data.copyOf()

    init {
        val maximumId = if (isExtendedId) 0x1FFFFFFF else 0x7FF
        require(arbitrationId in 0..maximumId) {
            "CAN arbitration ID is outside the selected identifier format"
        }
        require(data.size in 0..8) {
            "Classical CAN payload must contain between 0 and 8 bytes"
        }
    }

    override fun toString(): String =
        "CanFrame(id=0x${arbitrationId.toString(16)}, extended=$isExtendedId, data=${data.joinToString(" ") { "%02X".format(it) }})"
}
