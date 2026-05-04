package com.example.contadordecafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaCafe()
                }
            }
        }
    }
}

@Composable
fun PantallaCafe() {
    var contador by remember { mutableStateOf(0) }

    fun incrementar() {
        contador++
    }

    fun reiniciar() {
        contador = 0
    }

    ContadorCafe(
        contador = contador,
        onIncrementar = { incrementar() },
        onReiniciar = { reiniciar() }
    )
}
@Composable
fun ContadorCafe(
    contador: Int,
    onIncrementar: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = " CONTADOR\nDE CAFÉ ",
            fontSize = 30.sp,
            color = Color(0xFF6D4C41),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 110.dp),
            textAlign = TextAlign.Center,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        )

        Text(
            text = "$contador",
            fontSize = 96.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            modifier = Modifier.padding(top = 80.dp)
        )

        Button(
            onClick = { onIncrementar() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3)),
            modifier = Modifier.padding(top = 40.dp)
        ) {
            Text("➕ Añadir taza (+1)", color = Color.White)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { onReiniciar() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            Text("🔄 Reiniciar", color = Color.White)
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (contador > 10) {
            Text(
                text = "⚠️ ¡Exceso de cafeína! ⚠️",
                color = Color.Red,
                fontSize = 25.sp
            )
        } else if (contador == 10) {
            Text(
                text = " ¡ALTO!\nEstas en el límite ",
                color = Color(0xFFFFA500),
                fontSize = 18.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorCafePreview() {
    MaterialTheme {
        ContadorCafe(
            contador = 5,
            onIncrementar = {},
            onReiniciar = {}
        )
    }
}