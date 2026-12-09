package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.repositori.RepositoriTernak
import com.example.ternakku.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import retrofit2.HttpException

sealed interface StatusUIDetail {
    data class Success(val satuhewan: DataHewan) : StatusUIDetail
    object Error : StatusUIDetail
    object Unauthorized : StatusUIDetail
    object Loading : StatusUIDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriTernak: RepositoriTernak
) : ViewModel() {

    private val idHewan: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    var pesanError by mutableStateOf<String?>(null)
        private set

    init {
        getSatuHewan()
    }

    fun getSatuHewan() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading
            statusUIDetail = try {
                StatusUIDetail.Success(satuhewan = repositoriTernak.getSatuHewan(idHewan))
            } catch (e: HttpException) {
                if (e.code() == 401 || e.code() == 403) StatusUIDetail.Unauthorized
                else StatusUIDetail.Error
            } catch (e: Exception) {
                StatusUIDetail.Error
            }
        }
    }

    suspend fun hapusHewan(): Boolean {
        return try {
            val resp = repositoriTernak.hapusSatuHewan(idHewan)
            if (resp.isSuccessful) {
                true
            } else {
                pesanError = pesanDariKode(resp.code())
                false
            }
        } catch (e: Exception) {
            pesanError = pesanDariException(e)
            false
        }
    }
}