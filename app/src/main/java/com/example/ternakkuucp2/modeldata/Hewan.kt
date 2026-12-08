package com.example.ternakkuucp2.modeldata

import com.google.gson.annotations.SerializedName

data class Hewan(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",

    @SerializedName("tanggal_lahir")
    val tanggalLahir: String? = null,

    val harga: Int = 0,
    val status: String = "tersedia"
)

data class HewanRequest(
    val nama: String,
    val jenis: String,

    @SerializedName("tanggal_lahir")
    val tanggalLahir: String?,

    val harga: Int,
    val status: String
)

data class HewanResponse(
    val success: Boolean,
    val message: String,
    val data: Hewan
)

data class ListHewanResponse(
    val success: Boolean,
    val message: String,
    val data: List<Hewan>
)

data class DeleteResponse(
    val success: Boolean,
    val message: String
)