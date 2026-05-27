package com.example

import com.example.screens.banking.DemoBankingScreen
import com.example.screens.playground.PlaygroundDetailScreen
import com.example.screens.playground.PlaygroundHomeScreen
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.http.content.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main() {
    @OptIn(androidx.compose.remote.creation.compose.ExperimentalRemoteCreationComposeApi::class)
    androidx.compose.remote.creation.compose.RemoteComposeCreationComposeFlags.isEnforceCleanRecompositionEnabled = false
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module).start(wait = true)
}

fun Application.module() {
    install(CORS) {
        anyHost()
        allowHeader(HttpHeaders.ContentType)
    }
    routing {
        get("/bankdemo") {
            try {
                val density = call.request.queryParameters["density"]?.toFloatOrNull() ?: 2.625f
                val widthDp = call.request.queryParameters["width"]?.toIntOrNull() ?: 412
                val heightDp = call.request.queryParameters["height"]?.toIntOrNull() ?: 892
                val bytes = DemoBankingScreen(density).build(widthDp, heightDp)
                call.respondBytes(bytes, ContentType.Application.OctetStream)
            } catch (e: Exception) {
                application.log.error("Failed to generate screen", e)
                call.respond(HttpStatusCode.InternalServerError, "Error: ${e.message}")
            }
        }

        get("/v1/screen/playground") {
            try {
                val density = call.request.queryParameters["density"]?.toFloatOrNull() ?: 2.625f
                val widthDp = call.request.queryParameters["width"]?.toIntOrNull() ?: 412
                val heightDp = call.request.queryParameters["height"]?.toIntOrNull() ?: 892
                val bytes = PlaygroundHomeScreen(density).build(widthDp, heightDp)
                call.respondBytes(bytes, ContentType.Application.OctetStream)
            } catch (e: Exception) {
                application.log.error("Failed to generate playground screen", e)
                call.respond(HttpStatusCode.InternalServerError, "Error: ${e.message}")
            }
        }
        get("/v1/screen/typography") {
            try {
                val density = call.request.queryParameters["density"]?.toFloatOrNull() ?: 2.625f
                val widthDp = call.request.queryParameters["width"]?.toIntOrNull() ?: 412
                val heightDp = call.request.queryParameters["height"]?.toIntOrNull() ?: 892
                val bytes = PlaygroundDetailScreen("Typography", density).build(widthDp, heightDp)
                call.respondBytes(bytes, ContentType.Application.OctetStream)
            } catch (e: Exception) {
                application.log.error("Failed to generate typography screen", e)
                call.respond(HttpStatusCode.InternalServerError, "Error: ${e.message}")
            }
        }
        get("/v1/screen/layouts") {
            try {
                val density = call.request.queryParameters["density"]?.toFloatOrNull() ?: 2.625f
                val widthDp = call.request.queryParameters["width"]?.toIntOrNull() ?: 412
                val heightDp = call.request.queryParameters["height"]?.toIntOrNull() ?: 892
                val bytes = PlaygroundDetailScreen("Layouts", density).build(widthDp, heightDp)
                call.respondBytes(bytes, ContentType.Application.OctetStream)
            } catch (e: Exception) {
                application.log.error("Failed to generate layouts screen", e)
                call.respond(HttpStatusCode.InternalServerError, "Error: ${e.message}")
            }
        }
        get("/v1/screen/media") {
            try {
                val density = call.request.queryParameters["density"]?.toFloatOrNull() ?: 2.625f
                val widthDp = call.request.queryParameters["width"]?.toIntOrNull() ?: 412
                val heightDp = call.request.queryParameters["height"]?.toIntOrNull() ?: 892
                val bytes = PlaygroundDetailScreen("Media", density).build(widthDp, heightDp)
                call.respondBytes(bytes, ContentType.Application.OctetStream)
            } catch (e: Exception) {
                application.log.error("Failed to generate media screen", e)
                call.respond(HttpStatusCode.InternalServerError, "Error: ${e.message}")
            }
        }
        staticFiles("/static", java.io.File("/Users/daniyaramangeldy/Documents/compose_remote_demo/backend/src/main/resources/static"))
    }
}

