package com.nikomangcahyasari0057.assesment3.network

import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val request = chain.request().newBuilder()
            .addHeader("apikey", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InZza3V0c3JkYXJ5a3dub3BtZ3FyIiwicm9sZSI6ImFub24iLCJpYXQiOjE3ODE3MTM4MTUsImV4cCI6MjA5NzI4OTgxNX0.XQQvouIVtIaKBdmNmWjCvCY4-XUhvnNiBa8RY2lmOps")
            .addHeader("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InZza3V0c3JkYXJ5a3dub3BtZ3FyIiwicm9sZSI6ImFub24iLCJpYXQiOjE3ODE3MTM4MTUsImV4cCI6MjA5NzI4OTgxNX0.XQQvouIVtIaKBdmNmWjCvCY4-XUhvnNiBa8RY2lmOps")
            .build()

        return chain.proceed(request)
    }
}