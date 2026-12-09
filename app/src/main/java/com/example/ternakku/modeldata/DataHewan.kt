package com.example.ternakku.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class DataHewan(
    val id: Int = 0,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String? = null,
    val harga: Int,
    val status: String = "tersedia"
)

@Serializable
data class ResponseListHewan(
    val success: Boolean = false,
    val message: String = "",
    val data: List<DataHewan> = emptyList()
)

@Serializable
data class ResponseSatuHewan(
    val success: Boolean = false,
    val message: String = "",
    val data: DataHewan
)

data class UIStateHewan(
    val detailHewan: DetailHewan = DetailHewan(),
    val isEntryValid: Boolean = false
)

data class DetailHewan(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    val tanggal_lahir: String = "",
    val harga: String = "",
    val status: String = "tersedia"
)

fun DetailHewan.toDataHewan(): DataHewan = DataHewan(
    id = id,
    nama = nama,
    jenis = jenis,
    tanggal_lahir = tanggal_lahir.ifBlank { null },
    harga = harga.toIntOrNull() ?: 0,
    status = status
)

fun DataHewan.toDetailHewan(): DetailHewan = DetailHewan(
    id = id,
    nama = nama,
    jenis = jenis,
    tanggal_lahir = tanggal_lahir ?: "",
    harga = harga.toString(),
    status = status
)

fun DataHewan.toUiStateHewan(isEntryValid: Boolean = false): UIStateHewan = UIStateHewan(
    detailHewan = this.toDetailHewan(),
    isEntryValid = isEntryValid
)