package com.example.ternakku.apiservice

import com.example.ternakku.modeldata.*
import retrofit2.Response
import retrofit2.http.*

interface ServiceApiTernak {
    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<Void>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("hewan")
    suspend fun getHewan(): ResponseListHewan

    @GET("hewan/{id}")
    suspend fun getSatuHewan(@Path("id") id: Int): ResponseSatuHewan

    @POST("hewan")
    suspend fun postHewan(@Body dataHewan: DataHewan): Response<Void>

    @PUT("hewan/{id}")
    suspend fun editSatuHewan(@Path("id") id: Int, @Body dataHewan: DataHewan): Response<Void>

    @DELETE("hewan/{id}")
    suspend fun hapusSatuHewan(@Path("id") id: Int): Response<Void>
}