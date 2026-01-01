package com.backend

import com.backend.db.initDb
import com.backend.di.configureKoin
import io.ktor.server.application.*
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)

    /*    embeddedServer(
            Netty,
            port = 8080, // This is the port on which Ktor is listening
            host = "0.0.0.0",
            module = Application::module
        ).start(wait = true)*/
}

fun Application.module() {
    configureKoin()
    initDb()
}
