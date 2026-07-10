package com.wyatex.how_to_cook

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.wyatex.how_to_cook.navigation.AppNavGraph
import com.wyatex.how_to_cook.theme.AppTheme
import com.wyatex.how_to_cook.theme.LocalThemeSettings
import com.wyatex.how_to_cook.theme.ThemeSettings

data class TopLevelRoute(val name: String, val route: String, val icon: ImageVector)

val topLevelRoutes = listOf(
    TopLevelRoute("主页", "Home", Icons.Filled.Home),
    TopLevelRoute("烹饪技巧", "CookingTips", Icons.Filled.Info),
    TopLevelRoute("所有菜谱", "AllRecipes", Icons.AutoMirrored.Filled.List)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onThemeChange: (Boolean) -> Unit = {}
) {
    val themeSettings = remember { mutableStateOf(ThemeSettings(isDarkMode = darkTheme)) }

    LaunchedEffect(themeSettings.value.isDarkMode) {
        onThemeChange(themeSettings.value.isDarkMode)
    }

    CompositionLocalProvider(LocalThemeSettings provides themeSettings) {
        AppTheme {
            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            val scrollBehavior = key(navBackStackEntry?.id) { TopAppBarDefaults.pinnedScrollBehavior() }

            BoxWithConstraints {
                val isWideScreen = maxWidth > 600.dp
                val isTopLevel = topLevelRoutes.any { it.route == currentDestination?.route }
                val showBackButton = currentDestination != null && !isTopLevel

                Scaffold(
                    modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
                    topBar = {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                scrolledContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            ),
                            title = {
                                val route = currentDestination?.route ?: ""
                                if (route.startsWith("RecipeDetail")) {
                                    val path = navBackStackEntry?.arguments?.let { NavType.StringType.get(it, "path") } ?: ""
                                    val recipeName = path.substringAfterLast("___").removeSuffix(".md")
                                    
                                    val isScrolled = scrollBehavior.state.contentOffset < -100f || scrollBehavior.state.overlappedFraction > 0.01f
                                    androidx.compose.animation.Crossfade(targetState = isScrolled) { scrolled ->
                                        if (scrolled) {
                                            Text(recipeName)
                                        } else {
                                            Text("做饭指南")
                                        }
                                    }
                                } else {
                                    Text("做饭指南")
                                }
                            },
                            scrollBehavior = scrollBehavior,
                            navigationIcon = {
                                if (showBackButton) {
                                    IconButton(onClick = { navController.navigateUp() }) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回")
                                    }
                                }
                            },
                            actions = {
                                if (currentDestination?.route != "Settings") {
                                    IconButton(onClick = { navController.navigate("Settings") }) {
                                        Icon(Icons.Filled.Settings, contentDescription = "设置")
                                    }
                                }
                            }
                        )
                    },
                    bottomBar = {
                        if (!isWideScreen && isTopLevel) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                topLevelRoutes.forEach { topLevelRoute ->
                                    NavigationBarItem(
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                        ),
                                        icon = { Icon(topLevelRoute.icon, contentDescription = topLevelRoute.name) },
                                        label = { Text(topLevelRoute.name) },
                                        selected = currentDestination?.hierarchy?.any { it.route == topLevelRoute.route } == true,
                                        onClick = {
                                            navController.navigate(topLevelRoute.route) {
                                                popUpTo(navController.graph.startDestinationRoute ?: "Home") { saveState = true }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    )
                                }
                            }
                        } else {
                            Spacer(Modifier.height(0.dp))
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (isWideScreen && isTopLevel) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                topLevelRoutes.forEach { topLevelRoute ->
                                    NavigationRailItem(
                                        colors = NavigationRailItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary,
                                            indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                                            unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                            unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                        ),
                                        icon = { Icon(topLevelRoute.icon, contentDescription = topLevelRoute.name) },
                                        label = { Text(topLevelRoute.name) },
                                        selected = currentDestination?.hierarchy?.any { it.route == topLevelRoute.route } == true,
                                        onClick = {
                                            navController.navigate(topLevelRoute.route) {
                                                popUpTo(navController.graph.startDestinationRoute ?: "Home") { saveState = true }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    )
                                }
                            }
                        }
                        AppNavGraph(
                            navController = navController,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}