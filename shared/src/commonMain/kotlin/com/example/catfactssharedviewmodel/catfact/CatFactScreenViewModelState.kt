package com.example.catfactssharedviewmodel.catfact

import com.example.catfactssharedviewmodel.CatFact

data class CatFactScreenViewModelState(
    val catFact: CatFact?
) {
    companion object {
        val Empty = CatFactScreenViewModelState(catFact = null)
    }
}