package com.example.ternakku.repositori

import android.content.Context

class TokenManager(context: Context) {
    private val pref = context.getSharedPreferences("ternakku", Context.MODE_PRIVATE)

    fun simpan(token: String) = pref.edit().putString("token", token).apply()
    fun ambil(): String? = pref.getString("token", null)
    fun hapus() = pref.edit().remove("token").apply()
}