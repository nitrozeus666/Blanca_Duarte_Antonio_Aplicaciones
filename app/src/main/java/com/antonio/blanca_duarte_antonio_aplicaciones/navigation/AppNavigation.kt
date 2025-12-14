package com.antonio.blanca_duarte_antonio_aplicaciones.navigation

import Ejercicio1Screen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.antonio.blanca_duarte_antonio_aplicaciones.screens.MenuPrincipal
import com.antonio.blanca_duarte_antonio_aplicaciones.screens.ejercicio2.Ejercicio2Screen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "menu") {
        composable("menu") {
            MenuPrincipal(navController)
        }

        composable("ejercicio1") {
            Ejercicio1Screen()
        }

        composable("ejercicio2") {
            Ejercicio2Screen()
        }
    }
}