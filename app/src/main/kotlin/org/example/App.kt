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
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.compose.*
import org.example.animeapp.model.AnimeUi
import org.example.animeapp.model.CharacterUi
import org.example.animeapp.network.api.ApiClient
import org.example.animeapp.ui.CatalogScreen
import org.example.animeapp.ui.CharactersScreen
import org.example.animeapp.ui.HomeScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeApp() {
    val navController = rememberNavController()
    var animeList by remember { mutableStateOf<List<AnimeUi>>(emptyList()) }
    var characterList by remember { mutableStateOf<List<CharacterUi>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorText by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        try {
            val animeRes = ApiClient.api.getTopAnime()
            val charRes = ApiClient.api.getTopCharacters()
            animeList = animeRes.data.map { AnimeUi(it.title, it.images.jpg.image_url, it.genres.take(2).joinToString(", ") { g -> g.name }, it.episodes?.toString() ?: "?", it.year?.toString() ?: "?") }
            characterList = charRes.data.map { CharacterUi(it.character.name, it.character.images.jpg.image_url) }
            isLoading = false
        } catch (e: Exception) {
            errorText = "Error loading data"
            isLoading = false
        }
    }

    val pinkBackground = Color(0xFFFFF1F7)
    val pinkCard = Color(0xFFFFD9E8)
    val pinkStrong = Color(0xFFE91E63)
    val pinkSoft = Color(0xFFF8BBD0)

    Scaffold(
        topBar = { TopAppBar(title = { Text("Anime Pink World", fontWeight = FontWeight.Bold) }) },
        bottomBar = {
            NavigationBar(containerColor = pinkCard) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                
                val items = listOf("home" to Icons.Default.Home, "catalog" to Icons.Default.List, "characters" to Icons.Default.Person)
                items.forEach { (route, icon) ->
                    NavigationBarItem(
                        selected = currentRoute == route,
                        onClick = { navController.navigate(route) { popUpTo("home"); launchSingleTop = true } },
                        icon = { Icon(icon, contentDescription = route) },
                        label = { Text(route.replaceFirstChar { it.uppercase() }) }
                    )
                }
            }
        },
        containerColor = pinkBackground
    ) { padding ->
        NavHost(navController, "home", Modifier.padding(padding)) {
            composable("home") { HomeScreen(animeList, isLoading, errorText, pinkStrong, pinkSoft) }
            composable("catalog") { CatalogScreen(animeList, isLoading, errorText, pinkCard, pinkStrong) }
            composable("characters") { CharactersScreen(characterList, isLoading, errorText, pinkCard, pinkStrong) }
        }
    }
}