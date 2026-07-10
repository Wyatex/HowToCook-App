package com.wyatex.how_to_cook.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.wyatex.how_to_cook.ui.*

@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = "Home",
        modifier = modifier
    ) {
        composable("Home") {
            HomeScreen(
                onItemClick = { route -> navController.navigate(route) }
            )
        }
        composable("CookingTips") {
            TipsScreen(
                onItemClick = { route -> navController.navigate(route) }
            )
        }
        composable("AllRecipes") {
            RecipesScreen(
                onItemClick = { route -> navController.navigate(route) }
            )
        }
        composable(
            route = "RecipeDetail/{path}",
            arguments = listOf(navArgument("path") { type = NavType.StringType })
        ) { backStackEntry ->
            val path = backStackEntry.arguments?.let { NavType.StringType.get(it, "path") } ?: ""
            RecipeDetailScreen(encodedPath = path)
        }
        composable("Settings") {
            SettingsScreen()
        }
    }
}
