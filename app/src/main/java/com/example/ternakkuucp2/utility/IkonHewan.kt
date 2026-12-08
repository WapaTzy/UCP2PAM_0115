package com.example.ternakkuucp2.utility

fun ikonHewan(jenis: String): String {

    val kategori = jenis.trim().lowercase()

    return when {

        kategori.contains("sapi") -> "🐄"

        kategori.contains("kambing") -> "🐐"

        kategori.contains("domba") -> "🐑"

        kategori.contains("kerbau") -> "🐃"

        kategori.contains("ayam") -> "🐓"

        kategori.contains("bebek") -> "🦆"

        kategori.contains("kelinci") -> "🐇"

        kategori.contains("kuda") -> "🐎"

        kategori.contains("angsa") -> "🪿"

        kategori.contains("burung") -> "🐦"

        else -> "🐾"
    }
}