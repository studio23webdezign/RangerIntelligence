package com.rangerintelligence.can

/**
 * Adapter-driver boundary for interfaces capable of exchanging raw CAN frames.
 *
 * A command-oriented ELM327 in ordinary OBD mode is not automatically a raw
 * CAN-frame interface and must not be advertised as implementing this contract.
 */
interface CanFrameChannel {
    suspend fun open()

    suspend fun send(frame: CanFrame)

    /** Returns null when no frame arrives before the timeout. */
    suspend fun receive(timeoutMs: Long): CanFrame?

    suspend fun close()
}
