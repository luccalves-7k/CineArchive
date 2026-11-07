package com.example.cinearchive.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cinearchive.data.FilmeStore
import com.example.cinearchive.screens.HomeScreen
import com.example.cinearchive.screens.CadastroScreen
import com.example.cinearchive.screens.DetalhesScreen
import com.example.cinearchive.screens.SobreScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val filmeStore = remember { FilmeStore() }

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        composable(Routes.HOME) {
            HomeScreen(
                filmeStore = filmeStore,
                onFilmeClick = { id ->
                    navController.navigate(Routes.detalhes(id))
                },
                onCadastroClick = {
                    navController.navigate(Routes.CADASTRO)
                },
                onSobreClick = {
                    navController.navigate(Routes.SOBRE)
                }
            )
        }

        composable(Routes.CADASTRO) {
            CadastroScreen(
                filmeStore = filmeStore,
                onVoltar = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Routes.DETALHES,
            arguments = listOf(
                navArgument("filmeId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val filmeId = backStackEntry.arguments?.getInt("filmeId")

            val filme = filmeId?.let {
                filmeStore.buscarFilme(it)
            }

            DetalhesScreen(
                filme = filme,
                onVoltar = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.SOBRE) {
            SobreScreen(
                onVoltar = {
                    navController.popBackStack()
                }
            )
        }
    }
}