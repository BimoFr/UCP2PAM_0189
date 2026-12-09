package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ternakku.repositori.RepositoriTernak
import retrofit2.HttpException
import java.io.IOException

data class UIStateLogin(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val pesanError: String? = null
) {
    val isEntryValid: Boolean
        get() = email.isNotBlank() && password.isNotBlank()
}