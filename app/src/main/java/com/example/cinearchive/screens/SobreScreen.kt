
package com.example.cinearchive.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val Fundo = Color(0xFF171717)
private val Dourado = Color(0xFFD4AF37)
private val Cartao = Color(0xFF292929)
private val TextoClaro = Color(0xFFF5F5F5)

@Composable
fun SobreScreen(
    onVoltar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Sobre o CineArchive",
            style = MaterialTheme.typography.headlineMedium,
            color = Dourado
        )

        Text(
            text = "Seu catálogo pessoal de filmes.",
            style = MaterialTheme.typography.titleMedium,
            color = TextoClaro
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "O que é o CineArchive?",
            style = MaterialTheme.typography.titleLarge,
            color = Dourado
        )

        Text(
            text = "O CineArchive é um aplicativo desenvolvido para organizar e consultar informações sobre filmes.",
            color = TextoClaro
        )

        Text(
            text = "Como utilizar?",
            style = MaterialTheme.typography.titleLarge,
            color = Dourado
        )

        Text(
            text = "• Consulte os filmes disponíveis na tela inicial.",
            color = TextoClaro
        )

        Text(
            text = "• Toque em um filme para visualizar seus detalhes.",
            color = TextoClaro
        )

        Text(
            text = "• Utilize o botão de cadastro para adicionar novos filmes.",
            color = TextoClaro
        )

        Text(
            text = "• Compartilhe informações dos filmes com outros aplicativos.",
            color = TextoClaro
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onVoltar,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Cartao,
                contentColor = Dourado
            )
        ) {
            Text("Voltar")
        }
    }
}
