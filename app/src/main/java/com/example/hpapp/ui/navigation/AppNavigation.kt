package com.example.hpapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.hpapp.data.model.CharacterItem
import com.example.hpapp.ui.screens.CharacterDetailScreen
import com.example.hpapp.ui.screens.CharacterListScreen

@Composable
fun AppNavigation(characters: List<CharacterItem>) {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            CharacterListScreen(characters) { selectedName ->
                navController.navigate("detail/$selectedName")
            }
        }

        composable(
            "detail/{name}",
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ) {
            val name = it.arguments?.getString("name") ?: ""
            CharacterDetailScreen(name, characters, navController)
        }
    }
}
