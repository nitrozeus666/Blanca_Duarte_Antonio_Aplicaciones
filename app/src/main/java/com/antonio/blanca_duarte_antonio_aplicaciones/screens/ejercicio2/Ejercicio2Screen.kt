package com.antonio.blanca_duarte_antonio_aplicaciones.screens.ejercicio2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.antonio.blanca_duarte_antonio_aplicaciones.ui.theme.GrayBackground
import com.antonio.blanca_duarte_antonio_aplicaciones.ui.theme.PurpleButton
import kotlin.math.sqrt

@Composable
fun Ejercicio2Screen() {
    // estados: Guardamos lo que escribe el usuario y el resultado final
    var numero1 by remember { mutableStateOf("") }
    var numero2 by remember { mutableStateOf("") }
    var mensajeResultado by remember { mutableStateOf("") }
    var esError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(modifier = Modifier.fillMaxWidth(0.75f)) {
            // --- Campo de texto 1 ---
            Text(
                text = "Número 1",
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 4.dp),
                color = Color.Gray
            )
            TextField(
                value = numero1,
                onValueChange = { numero1 = it },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = GrayBackground,
                    unfocusedContainerColor = GrayBackground,
                    focusedIndicatorColor = PurpleButton,
                    cursorColor = PurpleButton
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(modifier = Modifier.fillMaxWidth(0.75f)) {
            // --- CAMPO DE TEXTO 2 ---
            Text(
                text = "Número 2",
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 4.dp),
                color = PurpleButton
            )
            TextField(
                value = numero2,
                onValueChange = { numero2 = it },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = GrayBackground,
                    unfocusedContainerColor = GrayBackground,
                    focusedIndicatorColor = PurpleButton,
                    cursorColor = PurpleButton
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

        // --- Botón Calcular ---
        Button(
            onClick = {
                //Lógica de control de erroes
                try {
                    //1. Intentamos convertir el texto a números enteros
                    val n1 = numero1.toInt()
                    val n2 = numero2.toInt()

                    //2. Ordenamos por si el usuario pone primero el mayor
                    val menor = minOf(n1, n2)
                    val mayor = maxOf(n1, n2)

                    //3. Calculamos los cuadrados perfectos
                    val cuadradosPerfectos = mutableListOf<Int>()

                    // Recorremos desde el menor hasta el mayor
                    for (i in menor..mayor) {
                        if (esCuadradoPerfecto(i)) {
                            cuadradosPerfectos.add(i)
                        }
                    }

                    //4. Mostramos resultado
                    if (cuadradosPerfectos.isEmpty()) {
                        mensajeResultado = "No hay cuadrados perfectos entre $menor y $mayor."
                    } else {
                        mensajeResultado = "Cuadrados perfectos entre $menor y $mayor: ${
                            cuadradosPerfectos.joinToString(", ")
                        }"
                    }
                    esError = false
                } catch (e: NumberFormatException) {
                    mensajeResultado = "Error: Por favor, introduce números enteros válidos."
                    esError = true
                } catch (e: Exception) {
                    mensajeResultado = "Error inesperado: ${e.message}"
                    esError = true
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = PurpleButton),
            shape = MaterialTheme.shapes.small,
            modifier = Modifier
                .width(200.dp)
                .height(50.dp)
        ) {
            Text("Calcular", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(30.dp))

        // --- Texto Resultado ---
        if (mensajeResultado.isNotEmpty()) {
            Text(
                text = mensajeResultado,
                color = if (esError) Color.Red else Color.Black,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

// Función matemática
fun esCuadradoPerfecto(numero: Int): Boolean {
    if (numero < 0) return false
    val raiz = sqrt(numero.toDouble())
    return (raiz % 1) == 0.0
}