package com.example.semana04_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.semana04_2.ui.theme.Semana042Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Semana042Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ContadorComparacion(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ContadorComparacion(modifier: Modifier = Modifier) {
    var contadorRemember by remember { mutableStateOf(0) } // No persiste
    var contadorSaveable by rememberSaveable { mutableStateOf(0) } // Persiste
    var bloqueado by rememberSaveable { mutableStateOf(false) }
    var mensaje by rememberSaveable { mutableStateOf("") }

    val morado = Color(0xFF6A1B9A)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Comparando estados", style = MaterialTheme.typography.titleLarge)

        // Contador con remember
        ContadorItem(
            titulo = "Ephemeral (remember)",
            valor = contadorRemember,
            onIncrement = {
                if (!bloqueado) {
                    contadorRemember++
                    mensaje = ""
                } else {
                    mensaje = "⚠ Contador bloqueado"
                }
            },
            color = morado
        )

        // Contador con rememberSaveable
        ContadorItem(
            titulo = "Persistente (rememberSaveable)",
            valor = contadorSaveable,
            onIncrement = {
                if (!bloqueado) {
                    contadorSaveable++
                    mensaje = ""
                } else {
                    mensaje = "Contador bloqueado"
                }
            },
            color = morado
        )

        // Botón de bloqueo
        Button(
            onClick = { bloqueado = !bloqueado },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = morado,
                contentColor = Color.White
            )
        ) {
            Text(if (bloqueado) "Desbloquear" else "Bloquear")
        }

        // Mensaje de bloqueo
        if (bloqueado || mensaje.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE0D7F7))
                    .border(1.dp, Color.Gray)
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (mensaje.isNotEmpty()) mensaje else "🔒 Contador bloqueado",
                    color = Color.Red
                )
            }
        }
    }
}

@Composable
fun ContadorItem(
    titulo: String,
    valor: Int,
    onIncrement: () -> Unit,
    color: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("$titulo: $valor")
        Button(
            onClick = onIncrement,
            colors = ButtonDefaults.buttonColors(
                containerColor = color,
                contentColor = Color.White
            )
        ) {
            Text("+1")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Semana042Theme {
        ContadorComparacion()
    }
}