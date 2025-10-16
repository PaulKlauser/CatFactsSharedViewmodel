package com.example.catfactssharedviewmodel

import com.example.catfactssharedviewmodel.catfact.catFactScreenViewModelModule

class KoinInitializer {
    fun startKoin() {
        org.koin.core.context.startKoin {
            modules(
                catFactScreenViewModelModule,
                apiModule,
                dataModule,
            )
        }
    }
}