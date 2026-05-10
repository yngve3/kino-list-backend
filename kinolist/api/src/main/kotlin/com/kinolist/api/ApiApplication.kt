package com.kinolist.api

import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.callid.CallId
import io.ktor.server.plugins.calllogging.CallLogging
import io.ktor.server.plugins.compression.Compression
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.defaultheaders.DefaultHeaders
import io.ktor.server.plugins.forwardedheaders.ForwardedHeaders
import io.ktor.server.plugins.forwardedheaders.XForwardedHeaders
import io.ktor.server.plugins.hsts.HSTS
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.plugins.swagger.swaggerUI
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import java.util.UUID

fun main() {
    embeddedServer(
        factory = Netty,
        host = environmentValue("HOST", default = "0.0.0.0"),
        port = environmentPort("PORT", default = 8080),
    ) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    val app = this

    install(DefaultHeaders)
    install(ForwardedHeaders)
    install(XForwardedHeaders)
    install(HSTS)
    install(Compression)
    install(ContentNegotiation) {
        json()
    }
    install(CallId) {
        retrieveFromHeader(HttpHeaders.XRequestId)
        generate { UUID.randomUUID().toString() }
        verify { it.isNotBlank() }
    }
    install(CallLogging)
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            app.environment.log.error("Unhandled API error", cause)
            call.respond(HttpStatusCode.InternalServerError, mapOf("error" to "internal_error"))
        }
    }

    routing {
        swaggerUI("docs", "documentation.yaml")

        get("/health") {
            call.respond(mapOf("status" to "ok"))
        }
    }
}

private fun environmentValue(name: String, default: String): String =
    System.getenv(name)?.takeIf { it.isNotBlank() } ?: default

private fun environmentPort(name: String, default: Int): Int =
    environmentValue(name, default.toString()).toIntOrNull() ?: default
