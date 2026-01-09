package com.example.core

import com.example.model.DogInfo
import com.example.model.DogInfo2
import retrofit2.Response
import retrofit2.http.GET

interface DogApiService {
    @GET("/api/breeds/image/random")
    suspend fun getDogsInfo(): Response<DogInfo>
}

class NetworkRepository(private val service: DogApiService) {
    suspend fun getDogsInfo(): Response<DogInfo> =
        Response.success(DogInfo(message = "stub", status = "stub"))

    suspend fun getDogsInfo2(): Response<DogInfo2> =
        Response.success(DogInfo2(message = "stub", status = "stub"))
}
