package com.uas505http.instalasilab.api

import com.uas505http.instalasilab.model.InstalasiDetailResponse
import com.uas505http.instalasilab.model.InstalasiResponse
import retrofit2.Response
import retrofit2.http.GET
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
}