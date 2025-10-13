package com.example.catfactssharedviewmodel

import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.catfactssharedviewmodel.catfact.CatFactScreenViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class CatFactScreenViewModelFactory : KoinComponent {
    val vm: CatFactScreenViewModel by inject()

    val factory = viewModelFactory {
        initializer {
            vm
        }
    }

}
