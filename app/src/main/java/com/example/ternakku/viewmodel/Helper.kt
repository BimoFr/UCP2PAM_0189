package com.example.ternakku.viewmodel

import com.example.ternakku.modeldata.DetailHewan
import retrofit2.HttpException
import java.io.IOException

fun pesanDariKode(kode: Int): String = when (kode) {
    400 -> "Data yang dikirim tidak valid"
    401, 403 -> "Sesi berakhir, silakan login ulang"
    404 -> "Data tidak ditemukan"
    else -> "Terjadi kesalahan pada server ($kode)"
}

fun pesanDariException(e: Exception): String = when (e) {
    is HttpException -> pesanDariKode(e.code())
    is IOException -> "Tidak dapat terhubung ke server"
    else -> "Terjadi kesalahan: ${e.message}"
}

fun DetailHewan.valid(): Boolean =
    nama.isNotBlank() &&
            jenis.isNotBlank() &&
            (harga.toIntOrNull() ?: -1) >= 0 &&
            (tanggal_lahir.isBlank() || Regex("""\d{4}-\d{2}-\d{2}""").matches(tanggal_lahir))