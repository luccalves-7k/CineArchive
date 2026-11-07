
package com.example.cinearchive.data

import androidx.compose.runtime.mutableStateListOf
import com.example.cinearchive.model.Filme

class FilmeStore {

    val filmes = mutableStateListOf(

        Filme(
            1,
            "Interestelar",
            "Christopher Nolan",
            2014,
            "Ficção científica",
            "Uma equipe viaja pelo espaço em busca de um novo lar para a humanidade."
        ),

        Filme(
            2,
            "O Poderoso Chefão",
            "Francis Ford Coppola",
            1972,
            "Drama",
            "A história da família Corleone e seu envolvimento com o crime organizado."
        ),

        Filme(
            3,
            "A Origem",
            "Christopher Nolan",
            2010,
            "Ficção científica",
            "Um especialista em invasão de sonhos recebe uma missão extraordinária."
        )
    )

    fun adicionarFilme(
        titulo: String,
        diretor: String,
        ano: Int,
        genero: String,
        sinopse: String
    ) {
        val novoId = (filmes.maxOfOrNull { it.id } ?: 0) + 1

        val novoFilme = Filme(
            id = novoId,
            titulo = titulo,
            diretor = diretor,
            ano = ano,
            genero = genero,
            sinopse = sinopse
        )

        filmes.add(novoFilme)
    }

    fun buscarFilme(id: Int): Filme? {
        return filmes.find { it.id == id }
    }
}
