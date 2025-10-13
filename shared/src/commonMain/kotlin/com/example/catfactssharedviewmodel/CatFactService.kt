package com.example.catfactssharedviewmodel

import com.example.catfactssharedviewmodel.catfact.CatFact
import de.jensklingenberg.ktorfit.http.GET

interface CatFactService {
    @GET("https://catfact.ninja/fact")
    suspend fun getCatFact(): CatFact
}