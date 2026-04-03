package org.example.animeapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.example.animeapp.model.AnimeUi
import org.example.animeapp.model.CharacterUi

@Composable
fun AnimeCard(anime: AnimeUi, pinkCard: Color, pinkStrong: Color) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(6.dp)) {
        Column(Modifier.padding(14.dp)) {
            AsyncImage(model = anime.imageUrl, contentDescription = null, modifier = Modifier.fillMaxWidth().aspectRatio(16f/9f).clip(RoundedCornerShape(18.dp)), contentScale = ContentScale.Crop)
            Spacer(Modifier.height(12.dp))
            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = pinkCard)) {
                Column(Modifier.padding(14.dp)) {
                    Text(anime.title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = pinkStrong)
                    Text("Genre: ${anime.genresText}", fontSize = 15.sp)
                    Text("Year: ${anime.yearText}", fontSize = 15.sp)
                }
            }
        }
    }
}

@Composable
fun CharacterCard(character: CharacterUi, pinkCard: Color, pinkStrong: Color) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(6.dp)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(model = character.imageUrl, contentDescription = null, modifier = Modifier.size(100.dp).clip(RoundedCornerShape(18.dp)), contentScale = ContentScale.Crop)
            Spacer(Modifier.width(14.dp))
            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = pinkCard)) {
                Column(Modifier.padding(14.dp)) {
                    Text(character.name, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = pinkStrong)
                    Text("Popular character", fontSize = 14.sp, color = Color.Gray)
                }
            }
        }
    }
}