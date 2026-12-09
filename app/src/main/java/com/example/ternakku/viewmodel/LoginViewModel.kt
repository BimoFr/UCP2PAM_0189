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

class LoginViewModel(
    private val repositoriTernak: RepositoriTernak
) : ViewModel() {

    var uiStateLogin by mutableStateOf(UIStateLogin())
        private set

    fun updateUiState(email: String = uiStateLogin.email, password: String = uiStateLogin.password) {
        uiStateLogin = uiStateLogin.copy(email = email, password = password, pesanError = null)
    }

    fun sudahLogin(): Boolean = repositoriTernak.sudahLogin()

    suspend fun login(): Boolean {
        uiStateLogin = uiStateLogin.copy(isLoading = true, pesanError = null)
        return try {
            repositoriTernak.login(uiStateLogin.email.trim().lowercase(), uiStateLogin.password)
            uiStateLogin = uiStateLogin.copy(isLoading = false)
            true
        } catch (e: HttpException) {
            val pesan = if (e.code() == 401) "Email atau password salah"
            else "Terjadi kesalahan pada server (${e.code()})"
            uiStateLogin = uiStateLogin.copy(isLoading = false, pesanError = pesan)
            false
        } catch (e: IOException) {
            uiStateLogin = uiStateLogin.copy(isLoading = false, pesanError = "Tidak dapat terhubung ke server")
            false
        } catch (e: Exception) {
            uiStateLogin = uiStateLogin.copy(isLoading = false, pesanError = "Terjadi kesalahan: ${e.message}")
            false
        }
    }
}