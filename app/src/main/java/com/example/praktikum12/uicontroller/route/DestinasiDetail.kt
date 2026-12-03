package com.example.praktikum12.uicontroller.route

import com.example.praktikum12.R
object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArgs = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArgs}"
}