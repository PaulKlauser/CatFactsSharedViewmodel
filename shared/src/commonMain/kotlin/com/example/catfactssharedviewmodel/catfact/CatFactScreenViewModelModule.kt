package com.example.catfactssharedviewmodel.catfact

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val catFactScreenViewModelModule = module {
    viewModel { CatFactScreenViewModel(get()) }
}
