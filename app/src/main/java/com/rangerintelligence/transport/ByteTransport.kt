package com.rangerintelligence.transport

/**
 * Physical phone-to-interface byte stream.
 *
 * This layer knows nothing about CAN, ELM327, UDS or vehicle models. USB and
 * Bluetooth implementations must preserve byte order and document framing.
 */
interface ByteTransport {
    val transportId: String

    suspend fun connect()

    suspend fun write(bytes: ByteArray)

    /**
     * Reads up to [maxBytes]. Returns an empty array when [timeoutMs] expires.
     * Implementations must not return more than [maxBytes].
     */
    suspend fun read(maxBytes: Int, timeoutMs: Long): ByteArray

    suspend fun close()
}
