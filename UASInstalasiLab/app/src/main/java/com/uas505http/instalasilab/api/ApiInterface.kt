package com.uas505http.instalasilab.api

import com.uas505http.instalasilab.model.InstalasiPostResponse
import com.uas505http.instalasilab.model.InstalasiDetailResponse
import com.uas505http.instalasilab.model.InstalasiResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.Query

interface ApiInterface {

    @GET("instalasi.php")
    suspend fun getDaftarInstalasi():Response<InstalasiResponse>

    @GET("instalasi.php")
    suspend fun searchInstalasi (
        @Query("search") keyword: String
    ): Response<InstalasiResponse>

    @GET("instalasi.php")
    suspend fun getDetailInstalasi(
        @Query("no_instalasi") id: String
    ): Response<InstalasiDetailResponse>

    @POST("instalasi.php")
    suspend fun addInstalasi(
        @Body body: Map<String, String>
    ): Response<InstalasiPostResponse>

    @PUT("instalasi.php")
     suspend fun updateInstalasi(
    @Query("no_instalasi") id: String,
     @Body body: Map<String, String>
     ): Response<InstalasiPostResponse>

     @DELETE("instalasi.php")
     suspend fun deleteInstalasi(
         @Query("no_instalasi") id: String
     ): Response<InstalasiPostResponse>
}