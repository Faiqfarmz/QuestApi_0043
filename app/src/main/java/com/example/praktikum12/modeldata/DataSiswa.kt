package com.example.praktikum12.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataSiswa(
    val id: Int = 0,
    val nama: String = "",
    val alamat: String = "",
    @SerialName("telepon")
    val telepon: String = ""
)