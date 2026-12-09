package com.example.ternakku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DetailHewan
import com.example.ternakku.modeldata.UIStateHewan
import com.example.ternakku.modeldata.toDataHewan
import com.example.ternakku.modeldata.toUiStateHewan
import com.example.ternakku.repositori.RepositoriTernak
import com.example.ternakku.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriTernak: RepositoriTernak
) : ViewModel() {

    var uiStateHewan by mutableStateOf(UIStateHewan())
        private set

    var pesanError by mutableStateOf<String?>(null)
        private set

    private val idHewan: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    init {
        viewModelScope.launch {
            try {
                uiStateHewan = repositoriTernak.getSatuHewan(idHewan).toUiStateHewan(true)
            } catch (e: Exception) {
                pesanError = pesanDariException(e)
            }
        }
    }

    fun updateUiState(detailHewan: DetailHewan) {
        pesanError = null
        uiStateHewan = UIStateHewan(
            detailHewan = detailHewan,
            isEntryValid = detailHewan.valid()
        )
    }

    suspend fun editHewan(): Boolean {
        if (!uiStateHewan.detailHewan.valid()) return false
        return try {
            val resp = repositoriTernak.editSatuHewan(idHewan, uiStateHewan.detailHewan.toDataHewan())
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