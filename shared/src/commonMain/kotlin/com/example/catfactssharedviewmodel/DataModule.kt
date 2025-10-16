package com.example.catfactssharedviewmodel

import CatRepository
import DefaultCatRepository
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val dataModule = module {
    single<CatRepository> {
       DefaultCatRepository(get())
    }
}
