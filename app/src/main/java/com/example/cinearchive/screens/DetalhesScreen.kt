package com.example.cinearchive.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.cinearchive.model.Filme

@Composable
fun DetalhesScreen(
    filme: Filme?,
    onVoltar: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (filme != null) {
            Text(
                text = filme.titulo,
                style = MaterialTheme.typography.headlineMedium
            )

            Text("Diretor: ${filme.diretor}")
            Text("Ano: ${filme.ano}")
            Text("Gênero: ${filme.genero}")

            Text(
                text = "Sinopse",
                style = MaterialTheme.typography.titleLarge
            )

            Text(filme.sinopse)

            Button(
                onClick = {
                    val texto = """
                        Filme: ${filme.titulo}
                        Diretor: ${filme.diretor}
                        Ano: ${filme.ano}
                        Gênero: ${filme.genero}
                        
                        Sinopse: ${filme.sinopse}
                        
                        Compartilhado pelo CineArchive!
                    """.trimIndent()

                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, texto)
                    }

                    try {
                        context.startActivity(
                            Intent.createChooser(intent, "Compartilhar filme")
                        )
                    } catch (e: ActivityNotFoundException) {
                        Toast.makeText(
                            context,
                            "Nenhum aplicativo disponível para compartilhar.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            ) {
                Text("Compartilhar filme")
            }

        } else {
            Text("Filme não encontrado.")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}