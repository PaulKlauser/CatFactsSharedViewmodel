package com.example.catfactssharedviewmodel.catfact

import kotlinx.serialization.Serializable

@Serializable
data class CatFactResponse(
    val fact: String
)