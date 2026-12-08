package com.example.ternakkuucp2.apiservice

import com.example.ternakkuucp2.modeldata.*
import retrofit2.http.*

interface ApiService {

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse

    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): RegisterResponse

    @GET("hewan")
    suspend fun getHewan(): ListHewanResponse

    @GET("hewan/{id}")
    suspend fun getDetailHewan(
        @Path("id") id: Int
    ): HewanResponse

    @POST("hewan")
    suspend fun tambahHewan(
        @Body hewan: HewanRequest
    ): HewanResponse

    @PUT("hewan/{id}")
    suspend fun editHewan(
        @Path("id") id: Int,
        @Body hewan: HewanRequest
    ): HewanResponse

    @DELETE("hewan/{id}")
    suspend fun hapusHewan(
        @Path("id") id: Int
    ): DeleteResponse
}