package com.example.ternakku.viewmodel

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ternakku.modeldata.RegisterRequest
import com.example.ternakku.repositori.RepositoriTernak
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.IOException

data class UIStateRegister(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val pesanError: String? = null
) {
    val isEntryValid: Boolean
        get() = username.length >= 3 &&
                !username.contains(" ") &&
                Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() &&
                password.length >= 8
}