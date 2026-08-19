package br.edu.ifsp.scl.sc3045757.trucoscoreboardcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3045757.trucoscoreboardcompose.ui.theme.TrucoScoreBoardComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrucoScoreBoardComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ContadorComposeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ContadorComposeScreen(modifier: Modifier = Modifier) {
    var pontosA by remember { mutableIntStateOf(0) }
    var pontosB by remember { mutableIntStateOf(0) }

    val status = when {
        pontosA >= 12 -> "Equipe A Venceu!"
        pontosB >= 12 -> "Equipe B Venceu!"
        pontosA == 11 && pontosB == 11 -> "Mão de 11 para ambas!"
        pontosA == 11 -> "Mão de 11: Equipe A"
        pontosB == 11 -> "Mão de 11: Equipe B"
        else -> "Jogo em andamento"
    }

    val jogoTerminado = pontosA >= 12 || pontosB >= 12

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = status,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Equipe A", fontSize = 20.sp)
                Text(text = pontosA.toString(), fontSize = 48.sp)
                Button(
                    enabled = !jogoTerminado,
                    onClick = { pontosA += 1 }
                ) {
                    Text(text = "+1")
                }
                Button(
                    enabled = !jogoTerminado,
                    onClick = { pontosA += 3 }
                ) {
                    Text(text = "+3")
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Equipe B", fontSize = 20.sp)
                Text(text = pontosB.toString(), fontSize = 48.sp)
                Button(
                    enabled = !jogoTerminado,
                    onClick = { pontosB += 1 }
                ) {
                    Text(text = "+1")
                }
                Button(
                    enabled = !jogoTerminado,
                    onClick = { pontosB += 3 }
                ) {
                    Text(text = "+3")
                }
            }
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                pontosA = 0
                pontosB = 0
            }
        ) {
            Text(text = "Reiniciar Partida")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContadorScreenPreview() {
    TrucoScoreBoardComposeTheme {
        ContadorComposeScreen()
    }
}