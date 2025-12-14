package com.antonio.blanca_duarte_antonio_aplicaciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.antonio.blanca_duarte_antonio_aplicaciones.navigation.AppNavigation
import com.antonio.blanca_duarte_antonio_aplicaciones.ui.theme.Blanca_Duarte_Antonio_AplicacionesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Blanca_Duarte_Antonio_AplicacionesTheme {
                AppNavigation()
            }
        }
    }
}