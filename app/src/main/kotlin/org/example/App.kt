package org.example.animeapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.example.animeapp.ui.CatalogScreen
import org.example.animeapp.ui.CharactersScreen
import org.example.animeapp.ui.HomeScreen
import org.example.animeapp.viewmodel.CatalogViewModel
import org.example.animeapp.viewmodel.CharactersViewModel
import org.example.animeapp.viewmodel.TopAnimeViewModel

private const val StartRoute = "home"

private enum class BottomNavTab(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val iconContentDescription: String,
) {
    Home(StartRoute, "Home", Icons.Filled.Home, "Home"),
    Catalog("catalog", "Catalog", Icons.Filled.List, "Anime catalog"),
    Characters("characters", "Characters", Icons.Filled.Person, "Top characters"),
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeApp(
    topAnimeViewModel: TopAnimeViewModel,
    catalogViewModel: CatalogViewModel,
    charactersViewModel: CharactersViewModel,
) {
    val navController = rememberNavController()
    val animeUiState by topAnimeViewModel.uiState.collectAsState()

    val pinkBackground = Color(0xFFFFF1F7)
    val pinkCard = Color(0xFFFFD9E8)
    val pinkStrong = Color(0xFFE91E63)
    val pinkSoft = Color(0xFFF8BBD0)

    val navMuted = Color(0xFF8D7B8E)

    Scaffold(
        topBar = { TopAppBar(title = { Text("Anime Pink World", fontWeight = FontWeight.Bold) }) },
        bottomBar = {
            NavigationBar(
                containerColor = pinkCard,
                contentColor = pinkStrong,
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                BottomNavTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                tab.icon,
                                contentDescription = tab.iconContentDescription,
                            )
                        },
                        label = { Text(tab.label) },
                        alwaysShowLabel = true,
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = pinkStrong,
                            selectedTextColor = pinkStrong,
                            indicatorColor = pinkSoft.copy(alpha = 0.55f),
                            unselectedIconColor = navMuted,
                            unselectedTextColor = navMuted,
                        ),
                    )
                }
            }
        },
        containerColor = pinkBackground
    ) { padding ->
        NavHost(navController, StartRoute, Modifier.padding(padding)) {
            composable(BottomNavTab.Home.route) {
                HomeScreen(
                    animeUiState = animeUiState,
                    pinkStrong = pinkStrong,
                    pinkSoft = pinkSoft,
                    onRetry = { topAnimeViewModel.retryTopAnime() },
                )
            }
            composable(BottomNavTab.Catalog.route) {
                CatalogScreen(
                    viewModel = catalogViewModel,
                    pinkStrong = pinkStrong,
                )
            }
            composable(BottomNavTab.Characters.route) {
                CharactersScreen(
                    viewModel = charactersViewModel,
                    pinkStrong = pinkStrong,
                )
            }
        }
    }
}
