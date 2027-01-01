package com.sumizuri.sync.server

import com.sumizuri.sync.core.ApiError
import com.sumizuri.sync.core.ErrorCodes
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.ApplicationCall
import io.ktor.server.application.install
import io.ktor.server.plugins.bodylimit.RequestBodyLimit
import io.ktor.server.request.path
import io.ktor.server.response.respond

// The most any request but a library may weigh. They are short texts, and the largest carries a few locked keys.
private const val SmallMost = 1024L * 1024

// A batch of rows is base64 inside JSON, so it is a third bigger than the rows it carries.
internal fun batchMost(maxBytes: Long): Long = maxBytes * 4 / 3 + 65_536

// Stops reading a request once it is bigger than its address takes, also one that does not say how big it is, so nobody can fill the memory of the server.
internal fun Application.limitBodies(maxBytes: Long) {
    install(RequestBodyLimit) {
        bodyLimit { call -> if (call.carriesLibrary()) batchMost(maxBytes) else SmallMost }
    }
}

private fun ApplicationCall.carriesLibrary(): Boolean =
    request.path().let { it.endsWith("/rows") || it.endsWith("/snapshot") }

internal suspend fun ApplicationCall.respondTooLarge() = respond(
    HttpStatusCode.PayloadTooLarge,
    ApiError(ErrorCodes.TooLarge, "The request is bigger than this server takes."),
)
