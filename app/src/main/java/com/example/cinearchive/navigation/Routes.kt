package com.example.cinearchive.navigation

object Routes {
    const val HOME = "home"
    const val CADASTRO = "cadastro"
    const val DETALHES = "detalhes/{filmeId}"
    const val SOBRE = "sobre"

    fun detalhes(id: Int) = "detalhes/$id"
}