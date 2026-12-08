package com.example.ternakkuucp2.repositori

import com.example.ternakkuucp2.apiservice.ApiService
import com.example.ternakkuucp2.modeldata.*

interface RepositoryTernak {

    suspend fun login(
        request: LoginRequest
    ): LoginResponse

    suspend fun register(
        request: RegisterRequest
    ): RegisterResponse

    suspend fun getHewan(): List<Hewan>

    suspend fun getDetailHewan(id: Int): Hewan

    suspend fun tambahHewan(
        hewan: HewanRequest
    ): HewanResponse

    suspend fun editHewan(
        id: Int,
        hewan: HewanRequest
    ): HewanResponse

    suspend fun hapusHewan(
        id: Int
    ): DeleteResponse
}

class JaringanRepositoryTernak(
    private val apiService: ApiService
) : RepositoryTernak {

    override suspend fun login(
        request: LoginRequest
    ): LoginResponse {
        return apiService.login(request)
    }

    override suspend fun register(
        request: RegisterRequest
    ): RegisterResponse {
        return apiService.register(request)
    }

    override suspend fun getHewan(): List<Hewan> {
        return apiService.getHewan().data
    }

    override suspend fun getDetailHewan(
        id: Int
    ): Hewan {
        return apiService.getDetailHewan(id).data
    }

    override suspend fun tambahHewan(
        hewan: HewanRequest
    ): HewanResponse {
        return apiService.tambahHewan(hewan)
    }

    override suspend fun editHewan(
        id: Int,
        hewan: HewanRequest
    ): HewanResponse {
        return apiService.editHewan(id, hewan)
    }

    override suspend fun hapusHewan(
        id: Int
    ): DeleteResponse {
        return apiService.hapusHewan(id)
    }
}