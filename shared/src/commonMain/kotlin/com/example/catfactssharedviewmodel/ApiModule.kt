package com.example.catfactssharedviewmodel

import com.example.catfactssharedviewmodel.catfact.CatFactRepository
import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val apiModule = module {
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
        }
    }
    single {
        Ktorfit.Builder()
            .httpClient(get<HttpClient>())
            .build()
    }
    single {
        get<Ktorfit>().createCatFactService()
    }
    single {
        CatFactRepository(get())
    }
}