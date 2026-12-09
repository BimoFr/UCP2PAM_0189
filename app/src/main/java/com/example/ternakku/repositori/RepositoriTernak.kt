package com.example.ternakku.repositori

import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.*
import retrofit2.Response

interface RepositoriTernak {
    suspend fun login(email: String, password: String)
    suspend fun register(request: RegisterRequest): Response<Void>
    fun sudahLogin(): Boolean
    fun logout()

    suspend fun getHewan(): List<DataHewan>
    suspend fun getSatuHewan(id: Int): DataHewan
    suspend fun postHewan(dataHewan: DataHewan): Response<Void>
    suspend fun editSatuHewan(id: Int, dataHewan: DataHewan): Response<Void>
    suspend fun hapusSatuHewan(id: Int): Response<Void>
}

class JaringanRepositoriTernak(
    private val serviceApiTernak: ServiceApiTernak,
    private val tokenManager: TokenManager
) : RepositoriTernak {

    override suspend fun login(email: String, password: String) {
        val hasil = serviceApiTernak.login(LoginRequest(email, password))
        tokenManager.simpan(hasil.token)
    }

    override suspend fun register(request: RegisterRequest): Response<Void> =
        serviceApiTernak.register(request)

    override fun sudahLogin(): Boolean = tokenManager.ambil() != null
    override fun logout() = tokenManager.hapus()

    override suspend fun getHewan(): List<DataHewan> = serviceApiTernak.getHewan().data
    override suspend fun getSatuHewan(id: Int): DataHewan = serviceApiTernak.getSatuHewan(id).data
    override suspend fun postHewan(dataHewan: DataHewan): Response<Void> = serviceApiTernak.postHewan(dataHewan)
    override suspend fun editSatuHewan(id: Int, dataHewan: DataHewan): Response<Void> = serviceApiTernak.editSatuHewan(id, dataHewan)
    override suspend fun hapusSatuHewan(id: Int): Response<Void> = serviceApiTernak.hapusSatuHewan(id)
}