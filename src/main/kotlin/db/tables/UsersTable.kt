package com.backend.db.tables

import org.jetbrains.exposed.dao.id.IntIdTable

object UsersTable : IntIdTable() {
    val userName = varchar("userName", 50).uniqueIndex()
    val password = varchar("password", 50)
}