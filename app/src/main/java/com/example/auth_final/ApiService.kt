package com.example.auth_final

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("api/Account/Register") // Remove the leading slash
    suspend fun createUser(
        @Body request: CreateUserRequest
    ): Response<Void>
}

data class CreateUserRequest(
    val email: String,
    val displayName: String,
    val phone: String,
    val password: String
)