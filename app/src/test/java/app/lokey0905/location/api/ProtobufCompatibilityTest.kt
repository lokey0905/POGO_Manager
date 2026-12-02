package app.lokey0905.location.api

import AerilateHello
import com.google.protobuf.InvalidProtocolBufferException
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import tessellate.PolygonXHello

class ProtobufCompatibilityTest {
    // Synthetic fixtures derived from the existing schemas, not captured server responses.
    private fun bytes(vararg values: Int): ByteArray = values.map { it.toByte() }.toByteArray()

    private val aerilateResponse = bytes(
        0x1a, 0x08, 0x08, 0x07, 0x12, 0x04, 0x68, 0x61, 0x73, 0x68, // scriptUpdate: 7, "hash"
        0x30, 0x09, // latestAerilate: 9
        0x38, 0x80, 0x80, 0x80, 0x80, 0x10 // latestGamemaster: 2^32
    )
    private val polygonResponse = bytes(
        0x08, 0x01, // success: true
        0x28, 0x07, // latestVersionNumber: 7
        0x32, 0x05, 0x31, 0x2e, 0x32, 0x2e, 0x33, // latestVersionCode: "1.2.3"
        0x38, 0x04, // forcedVersionNumber: 4
        0x40, 0x80, 0x80, 0x80, 0x80, 0x10 // latestGamemasterAvailable: 2^32
    )

    @Test
    fun aerilateRequestKeepsItsExistingWireFormat() {
        val request = AerilateHello.HelloAPIRequest.newBuilder()
            .setAerilateVersion("a")
            .setAerilateVersionNumber(7L)
            .setPogoVersion("p")
            .setPogoVersionNumber(9L)
            .setDebug(false)
            .setLocalizationLocale("en_US")
            .setLocalizationTimestamp(4_294_967_296L)
            .setGamemasterBatchId(0L)
            .build()
        val expected = bytes(
            0x0a, 0x01, 0x61, 0x10, 0x07, 0x1a, 0x01, 0x70, 0x20, 0x09,
            0x32, 0x05, 0x65, 0x6e, 0x5f, 0x55, 0x53,
            0x38, 0x80, 0x80, 0x80, 0x80, 0x10
        )
        assertArrayEquals(expected, request.toByteArray())
        assertEquals(request, AerilateHello.HelloAPIRequest.parseFrom(expected))
    }

    @Test
    fun polygonRequestKeepsItsExistingWireFormat() {
        val request = PolygonXHello.PolygonXHelloAPIRequest.newBuilder()
            .setVersionNumber(7)
            .setLocalizationLocale("en_US")
            .setLocalizationTimestamp(4_294_967_296L)
            .build()
        val expected = bytes(
            0x08, 0x07, 0x1a, 0x05, 0x65, 0x6e, 0x5f, 0x55, 0x53,
            0x20, 0x80, 0x80, 0x80, 0x80, 0x10
        )
        assertArrayEquals(expected, request.toByteArray())
        assertEquals(request, PolygonXHello.PolygonXHelloAPIRequest.parseFrom(expected))
    }

    @Test
    fun aerilateResponsePreservesNestedUpdatePresenceAndVersions() {
        val response = AerilateHello.HelloAPIResponse.parseFrom(aerilateResponse)
        assertTrue(response.hasScriptUpdate())
        assertFalse(response.hasAerilateUpdate())
        assertEquals(7, response.scriptUpdate.versionNumber)
        assertEquals("hash", response.scriptUpdate.fileDigest)
        assertEquals(9, response.latestAerilate)
        assertEquals(4_294_967_296L, response.latestGamemaster)
        assertArrayEquals(aerilateResponse, response.toByteArray())
        assertFalse(AerilateHello.HelloAPIResponse.parseFrom(byteArrayOf()).hasScriptUpdate())
    }

    @Test
    fun polygonResponsePreservesVersionFieldsAndLongValues() {
        val response = PolygonXHello.PolygonXHelloAPIResponse.parseFrom(polygonResponse)
        assertTrue(response.success)
        assertEquals(7, response.latestVersionNumber)
        assertEquals("1.2.3", response.latestVersionCode)
        assertEquals(4, response.forcedVersionNumber)
        assertEquals(4_294_967_296L, response.latestGamemasterAvailable)
        assertFalse(response.hasGlobalConfigs())
        assertArrayEquals(polygonResponse, response.toByteArray())
    }

    @Test
    fun unknownResponseFieldsRemainReadableAndArePreserved() {
        val unknownField = bytes(0x98, 0x06, 0x2a) // field 99, varint 42
        val aerilateWire = aerilateResponse + unknownField
        val aerilate = AerilateHello.HelloAPIResponse.parseFrom(aerilateWire)
        assertEquals(9, aerilate.latestAerilate)
        assertArrayEquals(aerilateWire, aerilate.toByteArray())

        val polygonWire = polygonResponse + unknownField
        val polygon = PolygonXHello.PolygonXHelloAPIResponse.parseFrom(polygonWire)
        assertEquals("1.2.3", polygon.latestVersionCode)
        assertArrayEquals(polygonWire, polygon.toByteArray())
    }

    @Test
    fun truncatedResponseFieldsAreRejected() {
        assertThrows(InvalidProtocolBufferException::class.java) {
            AerilateHello.HelloAPIResponse.parseFrom(bytes(0x1a, 0x02, 0x08))
        }
        assertThrows(InvalidProtocolBufferException::class.java) {
            PolygonXHello.PolygonXHelloAPIResponse.parseFrom(bytes(0x32, 0x05, 0x31))
        }
    }
}
