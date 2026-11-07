package com.example.cinearchive.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SobreScreen(
    onVoltar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Sobre o CineArchive",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "O CineArchive é um aplicativo de catálogo de filmes."
        )

        Text(
            text = "Com ele, você pode visualizar filmes, consultar informações e cadastrar novos títulos."
        )

        Text(
            text = "Como utilizar:",
            style = MaterialTheme.typography.titleLarge
        )

        Text("• Na tela inicial, consulte os filmes cadastrados.")
        Text("• Toque em um filme para ver seus detalhes.")
        Text("• Utilize o botão de cadastro para adicionar novos filmes.")

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}