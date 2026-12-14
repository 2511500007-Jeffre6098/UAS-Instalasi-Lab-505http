package com.uas505http.instalasilab.model

import com.google.gson.annotations.SerializedName;

data class InstalasiResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String,

    @SerializedName("data")
    val data: List<Instalasi>


)

data class Instalasi(
    @SerializedName("id_instalasi")
    val id: Int,

    @SerializedName("id_mahasiswa")
    val id_mhs: Int,

    @SerializedName("id_software")
    val id_sfr: Int,

    @SerializedName("nama_mahasiswa")
    val nama: String,

    @SerializedName("nama_software")
    val software: String,

    @SerializedName("created_at")
    val date: String,

    @SerializedName("status")
    val status: String


)

data class InstalasiDetailResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: Instalasi? = null
)

data class InstalasiPostResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: PostId? = null
)

data class PostId(
    @SerializedName("id")
    val id: String? = null
)