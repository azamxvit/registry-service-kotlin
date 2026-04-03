package org.example.animeapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.example.animeapp.model.AnimeUi
import org.example.animeapp.model.CharacterUi

@Composable
fun HomeScreen(animeList: List<AnimeUi>, isLoading: Boolean, errorText: String, pinkStrong: Color, pinkSoft: Color) {
    val welcomeImage = animeList.firstOrNull()?.imageUrl
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color(0xFFFFF1F7)).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { Text("Welcome to Anime Pink World 🌸", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = pinkStrong) }
        item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Box(modifier = Modifier.fillMaxWidth().height(250.dp).background(Brush.verticalGradient(listOf(pinkSoft, Color.White))), contentAlignment = Alignment.Center) {
                    if (isLoading) CircularProgressIndicator(color = pinkStrong)
                    else if (welcomeImage != null) AsyncImage(model = welcomeImage, contentDescription = null, modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(24.dp)), contentScale = ContentScale.Crop)
                }
            }
        }
        item { /* Добавь сюда карточку "About" или другие элементы из старого кода */ }
    }
}

@Composable
fun CatalogScreen(animeList: List<AnimeUi>, isLoading: Boolean, errorText: String, pinkCard: Color, pinkStrong: Color) {
    if (isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = pinkStrong) }
    } else {
        LazyColumn(Modifier.fillMaxSize().background(Color(0xFFFFF1F7)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item { Text("Anime Catalog 💖", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = pinkStrong) }
            items(animeList) { anime -> AnimeCard(anime, pinkCard, pinkStrong) }
        }
    }
}

@Composable
fun CharactersScreen(characterList: List<CharacterUi>, isLoading: Boolean, errorText: String, pinkCard: Color, pinkStrong: Color) {
    if (isLoading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = pinkStrong) }
    } else {
        LazyColumn(Modifier.fillMaxSize().background(Color(0xFFFFF1F7)).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item { Text("Anime Characters ✨", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = pinkStrong) }
            items(characterList) { char -> CharacterCard(char, pinkCard, pinkStrong) }
        }
    }
}