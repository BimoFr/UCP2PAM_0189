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