package com.backend.db

import com.backend.db.tables.UsersTable
import io.ktor.server.application.Application
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction


fun Application.initDb() {
    val url = environment.config.property("database.url").getString()
    val user = environment.config.property("database.user").getString()
    val driver = environment.config.property("database.driver").getString()
//    val password =
//        System.getenv("ktor_blog_api_database_password") //we will add password in environment variable... which is 123456

  val password = "123456"


    val db = Database.connect(
        url = url,
        user = user,
        driver = driver ,
        password = password
    )

    //we have started mySql server and from workbench we have created database and create user on that database with privilige to all on this particular db whose password is 123456
    transaction(db) {
        SchemaUtils.create(UsersTable)
    }

}