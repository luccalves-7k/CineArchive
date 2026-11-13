
package com.example.cinearchive.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.cinearchive.data.FilmeStore

private val Fundo = Color(0xFF171717)
private val Dourado = Color(0xFFD4AF37)
private val Cartao = Color(0xFF292929)
private val TextoClaro = Color(0xFFF5F5F5)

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
            .background(Fundo)
            .padding(16.dp)
    ) {
        Text(
            text = "CineArchive",
            style = MaterialTheme.typography.headlineLarge,
            color = Dourado
        )

        Text(
            text = "Seu catálogo pessoal de filmes",
            color = TextoClaro
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onCadastroClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Dourado,
                contentColor = Color.Black
            )
        ) {
            Text("Cadastrar filme")
        }

        Button(
            onClick = onSobreClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Cartao,
                contentColor = Dourado
            )
        ) {
            Text("Sobre / Ajuda")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Minha coleção",
            style = MaterialTheme.typography.titleLarge,
            color = Dourado
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filmeStore.filmes) { filme ->
                Card(
                    onClick = { onFilmeClick(filme.id) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Cartao
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = filme.titulo,
                            style = MaterialTheme.typography.titleLarge,
                            color = Dourado
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Diretor: ${filme.diretor}",
                            color = TextoClaro
                        )

                        Text(
                            text = "Ano: ${filme.ano}",
                            color = TextoClaro
                        )

                        Text(
                            text = "Gênero: ${filme.genero}",
                            color = TextoClaro
                        )
                    }
                }
            }
        }
    }
}
