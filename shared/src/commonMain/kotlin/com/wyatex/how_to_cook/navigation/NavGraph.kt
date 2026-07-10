package com.wyatex.how_to_cook.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.navigation.compose.composable
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.navArgument
import com.wyatex.how_to_cook.ui.*

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    SharedTransitionLayout(modifier = modifier) {
        CompositionLocalProvider(
            LocalSharedTransitionScope provides this@SharedTransitionLayout
        ) {
            NavHost(
                navController = navController,
                startDestination = "Home",
                modifier = Modifier,
                enterTransition = {
                    scaleIn(initialScale = 0.9f, animationSpec = tween(300)) + fadeIn(animationSpec = tween(300))
                },
                exitTransition = {
                    scaleOut(targetScale = 0.9f, animationSpec = tween(300)) + fadeOut(animationSpec = tween(300))
                },
                popEnterTransition = {
                    scaleIn(initialScale = 0.9f, animationSpec = tween(300)) + fadeIn(animationSpec = tween(300))
                },
                popExitTransition = {
                    scaleOut(targetScale = 0.9f, animationSpec = tween(300)) + fadeOut(animationSpec = tween(300))
                }
            ) {
                composable("Home") {
                    CompositionLocalProvider(LocalAnimatedVisibilityScope provides this@composable) {
                        HomeScreen(
                            onItemClick = { route -> navController.navigate(route) }
                        )
                    }
                }
                composable("CookingTips") {
                    CompositionLocalProvider(LocalAnimatedVisibilityScope provides this@composable) {
                        TipsScreen(
                            onItemClick = { route -> navController.navigate(route) }
                        )
                    }
                }
                composable("AllRecipes") {
                    CompositionLocalProvider(LocalAnimatedVisibilityScope provides this@composable) {
                        RecipesScreen(
                            onItemClick = { route -> navController.navigate(route) }
                        )
                    }
                }
                composable(
                    route = "RecipeDetail/{path}",
                    arguments = listOf(navArgument("path") { type = NavType.StringType })
                ) { backStackEntry ->
                    val path = backStackEntry.arguments?.let { NavType.StringType.get(it, "path") } ?: ""
                    CompositionLocalProvider(LocalAnimatedVisibilityScope provides this@composable) {
                        RecipeDetailScreen(encodedPath = path)
                    }
                }
                composable("Settings") {
                    CompositionLocalProvider(LocalAnimatedVisibilityScope provides this@composable) {
                        SettingsScreen()
                    }
                }
            }
        }
    }
}
