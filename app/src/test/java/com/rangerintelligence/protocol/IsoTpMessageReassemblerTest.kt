package com.rangerintelligence.protocol

import com.rangerintelligence.can.CanFrame
import com.rangerintelligence.protocol.isotp.IsoTpMessageReassembler
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class IsoTpMessageReassemblerTest {
    private fun frame(vararg bytes: Int) =
        CanFrame(0x7E8, false, ByteArray(bytes.size) { bytes[it].toByte() })

    @Test
    fun reassemblesSingleFrame() {
        val result = IsoTpMessageReassembler().accept(frame(0x03, 0x41, 0x0C, 0x1A))
        assertTrue(result is IsoTpMessageReassembler.Result.Complete)
        assertArrayEquals(byteArrayOf(0x41, 0x0C, 0x1A), (result as IsoTpMessageReassembler.Result.Complete).payload)
    }

    @Test
    fun reassemblesFirstAndConsecutiveFrames() {
        val reassembler = IsoTpMessageReassembler()
        val first = reassembler.accept(frame(0x10, 0x0A, 1, 2, 3, 4, 5, 6))
        assertEquals(IsoTpMessageReassembler.Result.InProgress(10, 6), first)

        val result = reassembler.accept(frame(0x21, 7, 8, 9, 10))
        assertTrue(result is IsoTpMessageReassembler.Result.Complete)
        assertArrayEquals(byteArrayOf(1,2,3,4,5,6,7,8,9,10), (result as IsoTpMessageReassembler.Result.Complete).payload)
    }

    @Test
    fun rejectsUnexpectedSequenceNumberAndResets() {
        val reassembler = IsoTpMessageReassembler()
        reassembler.accept(frame(0x10, 0x08, 1, 2, 3, 4, 5, 6))
        val result = reassembler.accept(frame(0x22, 7, 8))
        assertTrue(result is IsoTpMessageReassembler.Result.Rejected)
        assertTrue(reassembler.accept(frame(0x21, 7, 8)) is IsoTpMessageReassembler.Result.Rejected)
    }
}
