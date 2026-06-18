package com.nikomangcahyasari0057.assesment3.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.GET

private const val BASE_URL =
    "https://vskutsrdarykwnopmgqr.supabase.co/rest/v1/"

private val client = OkHttpClient.Builder()
    .addInterceptor(AuthInterceptor())
    .build()

private val retrofit = Retrofit.Builder()
    .client(client)
    .addConverterFactory(
        ScalarsConverterFactory.create()
    )
    .baseUrl(BASE_URL)
    .build()

interface KulinerApiService {

    @GET("kuliner?select=*")
    suspend fun getKuliner(): String
}

object KulinerApi {

    val service: KulinerApiService by lazy {
        retrofit.create(KulinerApiService::class.java)
    }
}