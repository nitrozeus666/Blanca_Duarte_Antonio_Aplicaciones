package com.antonio.blanca_duarte_antonio_aplicaciones.model

import androidx.compose.ui.graphics.vector.ImageVector

data class SitioWeb(
    val id: Int,
    val nombre: String,
    val enlace: String,
    val descripcion: String,
    val email: String,
    val icono: ImageVector
)
