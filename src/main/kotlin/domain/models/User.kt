package com.backend.domain.models

import kotlinx.serialization.Serializable


//*
// This class act as a table which exposed kotlin utilized to create tabl into defined database.
// We have basically 2 working ways DSL and DAO from kotlin exposed.
// */

@Serializable
data class User(
    val id: Int,
    val userName: String
)