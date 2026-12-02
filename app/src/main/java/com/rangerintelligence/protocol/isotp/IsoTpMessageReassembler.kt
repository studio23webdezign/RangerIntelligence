package com.rangerintelligence.protocol.isotp

import com.rangerintelligence.can.CanFrame

/**
 * Reassembles inbound ISO-TP payloads carried by Classical CAN frames.
 *
 * This class does not transmit Flow Control frames. The channel/session layer
 * must send an appropriate Flow Control response after FirstFrame before the
 * sender continues. CAN FD and extended addressing are not implemented.
 */
class IsoTpMessageReassembler {
    sealed class Result {
        data class Complete(val payload: ByteArray) : Result()
        data class InProgress(val expectedBytes: Int, val receivedBytes: Int) : Result()
        data class Rejected(val reason: String) : Result()
        object FlowControlFrame : Result()
    }

    private var expectedLength: Int? = null
    private var nextSequenceNumber: Int = 1
    private val buffer = ArrayList<Byte>()

    fun reset() {
        expectedLength = null
        nextSequenceNumber = 1
        buffer.clear()
    }

    fun accept(frame: CanFrame): Result {
        val bytes = frame.data
        if (bytes.isEmpty()) return Result.Rejected("ISO-TP frame has no PCI byte")

        return when ((bytes[0].toInt() and 0xF0) ushr 4) {
            0x0 -> acceptSingleFrame(bytes)
            0x1 -> acceptFirstFrame(bytes)
            0x2 -> acceptConsecutiveFrame(bytes)
            0x3 -> Result.FlowControlFrame
            else -> Result.Rejected("Unsupported ISO-TP PCI type")
        }
    }

    private fun acceptSingleFrame(bytes: ByteArray): Result {
        reset()
        val length = bytes[0].toInt() and 0x0F
        if (length == 0) return Result.Rejected("Zero-length or extended-length SingleFrame is unsupported")
        if (length > bytes.size - 1) return Result.Rejected("SingleFrame length exceeds available payload")
        return Result.Complete(bytes.copyOfRange(1, 1 + length))
    }

    private fun acceptFirstFrame(bytes: ByteArray): Result {
        if (bytes.size < 3) {
            reset()
            return Result.Rejected("FirstFrame is too short")
        }
        val length = ((bytes[0].toInt() and 0x0F) shl 8) or (bytes[1].toInt() and 0xFF)
        if (length <= 6 || length > 4095) {
            reset()
            return Result.Rejected("FirstFrame declares an unsupported payload length")
        }

        reset()
        expectedLength = length
        for (index in 2 until bytes.size) {
            if (buffer.size < length) buffer.add(bytes[index])
        }
        if (buffer.size >= length) return complete()
        return Result.InProgress(length, buffer.size)
    }

    private fun acceptConsecutiveFrame(bytes: ByteArray): Result {
        val expected = expectedLength
            ?: return Result.Rejected("ConsecutiveFrame received without an active FirstFrame")
        if (bytes.size < 2) {
            reset()
            return Result.Rejected("ConsecutiveFrame is too short")
        }

        val sequence = bytes[0].toInt() and 0x0F
        if (sequence != nextSequenceNumber) {
            reset()
            return Result.Rejected("Unexpected ConsecutiveFrame sequence number")
        }

        nextSequenceNumber = (nextSequenceNumber + 1) and 0x0F
        for (index in 1 until bytes.size) {
            if (buffer.size < expected) buffer.add(bytes[index])
        }
        return if (buffer.size >= expected) complete()
        else Result.InProgress(expected, buffer.size)
    }

    private fun complete(): Result.Complete {
        val payload = ByteArray(buffer.size) { index -> buffer[index] }
        reset()
        return Result.Complete(payload)
    }
}
