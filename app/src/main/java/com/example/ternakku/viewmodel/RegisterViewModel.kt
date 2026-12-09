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

class RegisterViewModel(
    private val repositoriTernak: RepositoriTernak
) : ViewModel() {

    var uiStateRegister by mutableStateOf(UIStateRegister())
        private set

    fun updateUiState(
        username: String = uiStateRegister.username,
        email: String = uiStateRegister.email,
        password: String = uiStateRegister.password
    ) {
        uiStateRegister = uiStateRegister.copy(
            username = username, email = email, password = password, pesanError = null
        )
    }

    suspend fun register(): Boolean {
        if (!uiStateRegister.isEntryValid) return false
        uiStateRegister = uiStateRegister.copy(isLoading = true, pesanError = null)
        return try {
            val resp = repositoriTernak.register(
                RegisterRequest(
                    username = uiStateRegister.username.trim(),
                    email = uiStateRegister.email.trim().lowercase(),
                    password = uiStateRegister.password
                )
            )
            if (resp.isSuccessful) {
                uiStateRegister = uiStateRegister.copy(isLoading = false)
                true
            } else {
                uiStateRegister = uiStateRegister.copy(
                    isLoading = false,
                    pesanError = ambilPesan(resp.errorBody()?.string())
                )
                false
            }
        } catch (e: IOException) {
            uiStateRegister = uiStateRegister.copy(isLoading = false, pesanError = "Tidak dapat terhubung ke server")
            false
        } catch (e: Exception) {
            uiStateRegister = uiStateRegister.copy(isLoading = false, pesanError = "Terjadi kesalahan: ${e.message}")
            false
        }
    }

    private fun ambilPesan(body: String?): String {
        return try {
            val json = Json.parseToJsonElement(body ?: "").jsonObject
            json["message"]?.jsonPrimitive?.content
                ?: json["errors"]?.jsonArray?.firstOrNull()
                    ?.jsonObject?.get("msg")?.jsonPrimitive?.content
                ?: "Registrasi gagal"
        } catch (e: Exception) {
            "Registrasi gagal"
        }
    }
}