
package com.example.cinearchive.screens

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.cinearchive.model.Filme

private val Fundo = Color(0xFF171717)
private val Dourado = Color(0xFFD4AF37)
private val Cartao = Color(0xFF292929)
private val TextoClaro = Color(0xFFF5F5F5)

@Composable
fun DetalhesScreen(
    filme: Filme?,
    onVoltar: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (filme != null) {
            Text(
                text = filme.titulo,
                style = MaterialTheme.typography.headlineMedium,
                color = Dourado
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Cartao
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Diretor: ${filme.diretor}", color = TextoClaro)
                    Text("Ano: ${filme.ano}", color = TextoClaro)
                    Text("Gênero: ${filme.genero}", color = TextoClaro)
                }
            }

            Text(
                text = "Sinopse",
                style = MaterialTheme.typography.titleLarge,
                color = Dourado
            )

            Text(
                text = filme.sinopse,
                color = TextoClaro
            )

            Spacer(modifier = Modifier.height(8.dp))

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
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Dourado,
                    contentColor = Color.Black
                )
            ) {
                Text("Compartilhar filme")
            }

        } else {
            Text(
                text = "Filme não encontrado.",
                color = TextoClaro
            )
        }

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
