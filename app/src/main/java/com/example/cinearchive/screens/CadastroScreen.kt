package com.example.cinearchive.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinearchive.data.FilmeStore

@Composable
fun CadastroScreen(
    filmeStore: FilmeStore,
    onVoltar: () -> Unit
) {
    var titulo by remember { mutableStateOf("") }
    var diretor by remember { mutableStateOf("") }
    var ano by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var sinopse by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Cadastrar filme",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = diretor,
            onValueChange = { diretor = it },
            label = { Text("Diretor") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = ano,
            onValueChange = { ano = it },
            label = { Text("Ano de lançamento") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = genero,
            onValueChange = { genero = it },
            label = { Text("Gênero") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = sinopse,
            onValueChange = { sinopse = it },
            label = { Text("Sinopse") },
            modifier = Modifier.fillMaxWidth()
        )

        if (erro.isNotEmpty()) {
            Text(
                text = erro,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {
                val anoNumero = ano.toIntOrNull()

                if (
                    titulo.isBlank() ||
                    diretor.isBlank() ||
                    ano.isBlank() ||
                    genero.isBlank() ||
                    sinopse.isBlank()
                ) {
                    erro = "Preencha todos os campos."
                } else if (anoNumero == null || anoNumero !in 1888..2026) {
                    erro = "Digite um ano válido entre 1888 e 2026."
                } else {
                    filmeStore.adicionarFilme(
                        titulo,
                        diretor,
                        anoNumero,
                        genero,
                        sinopse
                    )
                    onVoltar()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar filme")
        }

        Button(
            onClick = onVoltar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Voltar")
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}