package com.example.catfactssharedviewmodel.catfact

import kotlinx.serialization.Serializable

@Serializable
data class CatFact(
    val fact: String
)