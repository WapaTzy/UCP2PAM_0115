package com.example.ternakkuucp2.repositori

import android.content.Context
import com.example.ternakkuucp2.apiservice.ApiService
import com.example.ternakkuucp2.utility.TokenManager
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface ContainerApp {

    val repositoryTernak: RepositoryTernak

    val tokenManager: TokenManager
}

class DefaultContainerApp(
    context: Context
) : ContainerApp {

    companion object {

        private const val BASE_URL =
            "http://10.0.2.2:3000/api/v1/"
    }

    override val tokenManager =
        TokenManager(context)

    private val client =
        OkHttpClient.Builder()
            .addInterceptor { chain ->

                val request = chain.request()
                val token = tokenManager.getToken()

                val isAuthEndpoint =
                    request.url.encodedPath.contains("/auth/")

                val newRequest =
                    if (!token.isNullOrBlank() && !isAuthEndpoint) {

                        request.newBuilder()
                            .header(
                                "Authorization",
                                "Bearer $token"
                            )
                            .build()

                    } else {
                        request
                    }

                chain.proceed(newRequest)
            }
            .build()

    private val retrofit =
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()

    private val apiService: ApiService by lazy {

        retrofit.create(ApiService::class.java)
    }

    override val repositoryTernak:
            RepositoryTernak by lazy {

        JaringanRepositoryTernak(apiService)
    }
}