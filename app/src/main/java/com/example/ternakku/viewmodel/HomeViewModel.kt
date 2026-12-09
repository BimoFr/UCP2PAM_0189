package com.example.ternakku.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.repositori.RepositoriTernak
import kotlinx.coroutines.launch
import retrofit2.HttpException

sealed interface StatusUiHewan {
    data class Success(val hewan: List<DataHewan> = listOf()) : StatusUiHewan
    object Error : StatusUiHewan
    object Unauthorized : StatusUiHewan
    object Loading : StatusUiHewan
}

class HomeViewModel(
    private val repositoriTernak: RepositoriTernak
) : ViewModel() {

    var listHewan: StatusUiHewan by mutableStateOf(StatusUiHewan.Loading)
        private set

    var teksCari by mutableStateOf("")
        private set

    init {
        loadHewan()
    }

    fun loadHewan() {
        viewModelScope.launch {
            listHewan = StatusUiHewan.Loading
            listHewan = try {
                StatusUiHewan.Success(repositoriTernak.getHewan())
            } catch (e: HttpException) {
                Log.e("CEK_API", "HttpException ${e.code()}: ${e.message()}", e)
                if (e.code() == 401 || e.code() == 403) StatusUiHewan.Unauthorized
                else StatusUiHewan.Error
            } catch (e: Exception) {
                Log.e("CEK_API", "Exception: ${e.message}", e)
                StatusUiHewan.Error
            }
        }
    }

    fun updateCari(teks: String) {
        teksCari = teks
    }

    fun hasilCari(daftar: List<DataHewan>): List<DataHewan> =
        if (teksCari.isBlank()) daftar
        else daftar.filter {
            it.nama.contains(teksCari, ignoreCase = true) ||
                    it.jenis.contains(teksCari, ignoreCase = true)
        }

    fun logout() = repositoriTernak.logout()
}