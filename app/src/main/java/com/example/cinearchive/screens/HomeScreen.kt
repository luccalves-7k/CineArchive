package com.example.cinearchive.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinearchive.data.FilmeStore

@Composable
fun HomeScreen(
    filmeStore: FilmeStore,
    onFilmeClick: (Int) -> Unit,
    onCadastroClick: () -> Unit,
    onSobreClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "CineArchive",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Seu catálogo pessoal de filmes"
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onCadastroClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cadastrar filme")
        }

        Button(
            onClick = onSobreClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sobre / Ajuda")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(filmeStore.filmes) { filme ->
                Card(
                    onClick = { onFilmeClick(filme.id) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = filme.titulo,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text("Diretor: ${filme.diretor}")
                        Text("Ano: ${filme.ano}")
                        Text("Gênero: ${filme.genero}")
                    }
                }
            }
        }
    }
}