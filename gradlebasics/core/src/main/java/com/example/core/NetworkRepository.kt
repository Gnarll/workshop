package com.example.core

import com.example.model.DogInfo
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface DogApiService {
    @GET("/api/breeds/image/random")
    suspend fun getDogsInfo(): Response<DogInfo>
}

class NetworkRepository(private val service: DogApiService) {
    suspend fun getDogsInfo(): Response<DogInfo> = service.getDogsInfo()
}

fun networkRepository() = NetworkRepository(
    Retrofit.Builder()
        .baseUrl("https://dog.ceo/")
        .addConverterFactory(
            GsonConverterFactory.create()
        )
        .build()
        .create(DogApiService::class.java)
)