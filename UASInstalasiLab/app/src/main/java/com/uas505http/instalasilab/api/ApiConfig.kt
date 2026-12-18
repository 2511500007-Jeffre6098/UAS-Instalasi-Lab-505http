package com.uas505http.instalasilab.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiConfig {
// http:/172.26.219.7/uts-instalasi-lab/api/
// http://192.168.100.86/pdcs-uts/uts-instalasi-lab/api/
// http://192.168.100.102/pdcs-uts/uts-instalasi-lab/api/

    private const val BASE_URL = "http://192.168.100.102/pdcs-uts/uts-instalasi-lab/api/"

    //Logging || Debugging
    fun getApiService(): ApiInterface {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        //mekanisme logging
        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()

        //Coverter
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()

        //Apiservice
        return retrofit.create(ApiInterface::class.java)
    }
}