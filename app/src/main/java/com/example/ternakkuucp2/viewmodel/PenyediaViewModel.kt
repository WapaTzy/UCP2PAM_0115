package com.example.ternakkuucp2.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ternakkuucp2.repositori.AplikasiTernak

object PenyediaViewModel {

    val Factory = viewModelFactory {

        initializer {

            val aplikasi =
                this[
                    ViewModelProvider
                        .AndroidViewModelFactory
                        .APPLICATION_KEY
                ] as AplikasiTernak

            TernakViewModel(
                repository =
                    aplikasi.container.repositoryTernak,

                tokenManager =
                    aplikasi.container.tokenManager
            )
        }
    }
}