package com.example.ternakkuucp2.utility

import android.content.Context

class TokenManager(context: Context) {

    private val preferences =
        context.getSharedPreferences(
            "ternakku_session",
            Context.MODE_PRIVATE
        )

    fun saveToken(token: String) {
        preferences.edit()
            .putString("JWT_TOKEN", token)
            .apply()
    }

    fun getToken(): String? {
        return preferences.getString("JWT_TOKEN", null)
    }

    fun saveUsername(username: String) {
        preferences.edit()
            .putString("USERNAME", username)
            .apply()
    }

    fun getUsername(): String {
        return preferences.getString(
            "USERNAME",
            ""
        ) ?: ""
    }

    fun clearToken() {
        preferences.edit().clear().apply()
    }

    fun isLoggedIn(): Boolean {
        return !getToken().isNullOrBlank()
    }
}