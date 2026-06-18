package com.nikomangcahyasari0057.assesment3.network

import com.nikomangcahyasari0057.assesment3.model.Kuliner
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET

private const val BASE_URL =
    "https://vskutsrdarykwnopmgqr.supabase.co/rest/v1/"

private val client = OkHttpClient.Builder()
    .addInterceptor(AuthInterceptor())
    .build()

private val moshi = Moshi.Builder()
    .add(KotlinJsonAdapterFactory())
    .build()

private val retrofit = Retrofit.Builder()
    .client(client)
    .addConverterFactory(
        MoshiConverterFactory.create(moshi)
    )
    .baseUrl(BASE_URL)
    .build()

interface KulinerApiService {

    @GET("kuliner?select=*")
    suspend fun getKuliner(): List<Kuliner>
}

object KulinerApi {

    val service: KulinerApiService by lazy {
        retrofit.create(KulinerApiService::class.java)
    }

    fun getKulinerUrl(imageId: String): String {
        return "https://vskutsrdarykwnopmgqr.supabase.co/storage/v1/object/public/kuliner/$imageId"
    }
}
enum class ApiStatus { LOADING, SUCCESS, FAILED }