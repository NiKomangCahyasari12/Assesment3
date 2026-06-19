package com.nikomangcahyasari0057.assesment3.network

import com.nikomangcahyasari0057.assesment3.model.Kuliner
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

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
    suspend fun getKuliner(
        @Query("user_email") userEmail: String
    ): List<Kuliner>

    @Headers("Prefer:return=representation")
    @POST("kuliner")
    suspend fun postKuliner(
        @Body kuliner: Kuliner
    ): List<Kuliner>

    @Headers(
        "Prefer:return=representation"
    )
    @PATCH("kuliner")
    suspend fun updateKuliner(
        @Query("id") id: String,
        @Body kuliner: Kuliner
    ): List<Kuliner>

    @DELETE("kuliner")
    suspend fun deleteKuliner(
        @Query("id") id: String
    )

    @Multipart
    @PUT("/storage/v1/object/kuliner/{filename}")
    suspend fun uploadImage(
        @Path("filename") filename: String,
        @Part image: MultipartBody.Part
    )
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