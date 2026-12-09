package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ternakku.modeldata.DetailHewan
import com.example.ternakku.modeldata.UIStateHewan
import com.example.ternakku.modeldata.toDataHewan
import com.example.ternakku.repositori.RepositoriTernak

class EntryViewModel(
    private val repositoriTernak: RepositoriTernak
) : ViewModel() {

    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    var pesanError by mutableStateOf<String?>(null)
        private set

    fun updateUiState(detailHewan: DetailHewan) {
        pesanError = null
        uiStateHewan = UIStateHewan(
            detailHewan = detailHewan,
            isEntryValid = detailHewan.valid()
        )
    }

    suspend fun addHewan(): Boolean {
        if (!uiStateHewan.detailHewan.valid()) return false
        return try {
            val resp = repositoriTernak.postHewan(uiStateHewan.detailHewan.toDataHewan())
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