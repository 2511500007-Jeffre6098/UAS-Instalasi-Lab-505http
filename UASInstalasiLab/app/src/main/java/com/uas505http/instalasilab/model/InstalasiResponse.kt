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
    @SerializedName("no_instalasi")
    val id: String,

    @SerializedName("id_mahasiswa")
    val id_mhs: String,

    @SerializedName("id_software")
    val id_sfwr: String,

    @SerializedName("nama_mahasiswa")
    val nm_mhs: String,

    @SerializedName("nama_software")
    val nm_sfwr: String,

    @SerializedName("status")
    val status: String,

    @SerializedName("created_at")
    val created: String
)

data class InstalasiDetailResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: Instalasi? = null
)

// TAMBAHAN POST: untuk POST, data = {"id": ...}, bukan list
data class InstalasiPostResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: InstalasiPostId? = null
)

data class InstalasiPostId(
    @SerializedName("id")
    val id: String? = null
)