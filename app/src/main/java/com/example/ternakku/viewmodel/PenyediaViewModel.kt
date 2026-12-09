package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ternakku.repositori.AplikasiTernak

fun CreationExtras.aplikasiTernak(): AplikasiTernak = (
        this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiTernak
        )

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { LoginViewModel(aplikasiTernak().container.repositoriTernak) }
        initializer { RegisterViewModel(aplikasiTernak().container.repositoriTernak) }
    }
}