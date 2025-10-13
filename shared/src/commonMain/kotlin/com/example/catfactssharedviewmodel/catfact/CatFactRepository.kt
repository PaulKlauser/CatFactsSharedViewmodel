package com.example.catfactssharedviewmodel.catfact

import com.example.catfactssharedviewmodel.CatFactService

class CatFactRepository(
    private val catFactService: CatFactService
) {

    suspend fun getCatFact(): CatFact {
        return catFactService.getCatFact()
    }

}