package com.antonio.blanca_duarte_antonio_aplicaciones.viewmodel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.Source
import androidx.lifecycle.ViewModel
import com.antonio.blanca_duarte_antonio_aplicaciones.model.SitioWeb

class WebViewModel : ViewModel() {
    //Usamos mutableStateList para que se actualice automáticamente al borrar
    private val _listaWebs = mutableListOf(
        SitioWeb(
            1,
            "Android Developers",
            "developer.android.com",
            "Documentación oficial de Android.",
            "contact@android.com",
            Icons.Default.Android
        ),
        SitioWeb(
            2,
            "Kotlin Lang",
            "kotlinlang.org",
            "Página oficial del lenguaje kotlin.",
            "info@kotlin.org",
            Icons.Default.Code
        ),
        SitioWeb(
            3,
            "StackOverflow",
            "stackoverflow.com",
            "Foro de preguntas y respuestas para programadores.",
            "team@stackoverflow.com",
            Icons.Default.QuestionAnswer
        ),
        SitioWeb(
            4,
            "Github",
            "github.com",
            "Plataforma de desarrollor colaborativo.",
            "support@github.com",
            Icons.Default.Source
        ),
        SitioWeb(
            5,
            "Medium Android",
            "medium.com/androiddevelopers",
            "Artículos y blogs de expertos en Android.",
            "editor@medium.com",
            Icons.Default.Article
        )
    )
    val listaWebs: List<SitioWeb> get() = _listaWebs

    fun eliminarSitio(sitio: SitioWeb) {
        _listaWebs.remove(sitio)
    }

    fun getSitioPorId(id: Int): SitioWeb? {
        return _listaWebs.find { it.id == id }
    }
}