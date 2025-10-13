package com.example.catfactssharedviewmodel.catfact

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatFactScreenViewModel(
    private val catFactRepository: CatFactRepository
) : ViewModel() {

    private val _viewModelState = MutableStateFlow(CatFactScreenViewModelState(catFact = null))

    val viewState = _viewModelState.map { viewModelState ->
        CatFactScreenViewState(catFact = viewModelState.catFact)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        CatFactScreenViewState(catFact = null)
    )

    fun fetchCatFact() {
        viewModelScope.launch {
            _viewModelState.update {
                it.copy(catFact = catFactRepository.getCatFact())
            }
        }
    }
}