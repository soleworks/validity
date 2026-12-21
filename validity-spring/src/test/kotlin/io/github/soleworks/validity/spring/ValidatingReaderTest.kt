package io.github.soleworks.validity.spring

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.springframework.boot.WebApplicationType
import org.springframework.core.ResolvableType
import org.springframework.http.MediaType
import org.springframework.http.ReactiveHttpInputMessage
import org.springframework.http.codec.HttpMessageReader
import org.springframework.http.server.reactive.ServerHttpRequest
import org.springframework.http.server.reactive.ServerHttpResponse
import org.springframework.mock.http.server.reactive.MockServerHttpRequest
import org.springframework.mock.http.server.reactive.MockServerHttpResponse
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

class ValidatingReaderTest {
    @Nested
    @DisplayName("When readMono is called")
    inner class ReadMono {
        @Test
        fun `given a valid registration should accept it`() {
            val registration = VALID_REGISTRATION

            val result = replyTo(path = "/registrations", json = registration, stack = WebApplicationType.REACTIVE)

            result shouldBe Reply(status = 201, body = NO_BODY)
        }

        @Test
        fun `given a registration with an invalid email and a short password should report both violations`() {
            val registration = INVALID_REGISTRATION

            val result = replyTo(path = "/registrations", json = registration, stack = WebApplicationType.REACTIVE)

            result shouldBe Reply(status = 400, body = BOTH_VIOLATIONS)
        }
    }

    @Nested
    @DisplayName("When getReadableMediaTypes is called")
    inner class GetReadableMediaTypes {
        @Test
        fun `given a reader with media types of its own for a type should give them`() {
            val reader = ValidatingReader(readerWithItsOwnDefaults)

            val result = reader.getReadableMediaTypes(STRING_TYPE)

            result shouldBe listOf(MediaType.APPLICATION_JSON)
        }
    }

    @Nested
    @DisplayName("When read is called")
    inner class Read {
        @Test
        fun `given a reader that reads a server request its own way should read it that way`() {
            val reader = ValidatingReader(readerWithItsOwnDefaults)
            val request = MockServerHttpRequest.post("/registrations").build()

            val result = reader.read(
                actualType = STRING_TYPE,
                elementType = STRING_TYPE,
                request = request,
                response = MockServerHttpResponse(),
                hints = emptyMap()
            )

            result.blockFirst() shouldBe "server"
        }
    }
}

private val STRING_TYPE = ResolvableType.forClass(String::class.java)

private val readerWithItsOwnDefaults = object : HttpMessageReader<String> {
    override fun getReadableMediaTypes(): List<MediaType> = listOf(MediaType.ALL)

    override fun getReadableMediaTypes(
        elementType: ResolvableType
    ): List<MediaType> = listOf(MediaType.APPLICATION_JSON)

    override fun canRead(
        elementType: ResolvableType,
        mediaType: MediaType?
    ): Boolean = true

    override fun read(
        elementType: ResolvableType,
        message: ReactiveHttpInputMessage,
        hints: Map<String, Any>
    ): Flux<String> = Flux.just("client")

    override fun read(
        actualType: ResolvableType,
        elementType: ResolvableType,
        request: ServerHttpRequest,
        response: ServerHttpResponse,
        hints: Map<String, Any>
    ): Flux<String> = Flux.just("server")

    override fun readMono(
        elementType: ResolvableType,
        message: ReactiveHttpInputMessage,
        hints: Map<String, Any>
    ): Mono<String> = Mono.just("client")
}
