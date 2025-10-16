package com.example.catfactssharedviewmodel.catfact

import CatRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatFactScreenViewModel(
    private val repository: CatRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CatFactScreenViewModelState.Empty)
    val state = _state.asStateFlow()

    fun fetchCatFact() {
        viewModelScope.launch {
            _state.update { currentState ->
                currentState.copy(catFact = repository.getCatFact())
            }
        }
    }
}