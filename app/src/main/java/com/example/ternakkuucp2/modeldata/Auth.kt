package com.example.ternakkuucp2.modeldata

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegisterRequest(
    val username: String,
    val email: String,
    val password: String
)

data class User(
    val id: String,
    val username: String
)

data class LoginResponse(
    val message: String,
    val token: String,
    val user: User
)

data class RegisterResponse(
    val message: String,
    val data: User?
)