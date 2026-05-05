package org.example.animeapp.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.example.animeapp.model.AnimeUiModel
import org.example.animeapp.viewmodel.TopAnimeUiState

@Composable
fun HomeScreen(
    animeUiState: TopAnimeUiState,
    pinkStrong: Color,
    pinkSoft: Color,
    onRetry: () -> Unit,
) {
    when (animeUiState) {
        TopAnimeUiState.Loading -> HomeLoading(pinkStrong)
        is TopAnimeUiState.Error -> HomeError(
            message = animeUiState.message,
            pinkStrong = pinkStrong,
            pinkSoft = pinkSoft,
            onRetry = onRetry,
        )
        is TopAnimeUiState.Success -> HomeContent(
            animeList = animeUiState.data,
            pinkStrong = pinkStrong,
        )
    }
}

@Composable
private fun HomeLoading(pinkStrong: Color) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SakuraColors.ScreenBackground),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = pinkStrong)
    }
}

@Composable
private fun HomeError(
    message: String,
    pinkStrong: Color,
    pinkSoft: Color,
    onRetry: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SakuraColors.ScreenBackground)
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = message,
                color = SakuraColors.TextMuted,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
            )
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    containerColor = pinkStrong,
                    contentColor = Color.White,
                ),
                shape = RoundedCornerShape(16.dp),
            ) {
                Text("Повторить")
            }
        }
    }
}

@Composable
private fun HomeContent(
    animeList: List<AnimeUiModel>,
    pinkStrong: Color,
) {
    val hero = animeList.take(5)
    val rest = animeList.drop(5)

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .background(SakuraColors.ScreenBackground),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Text(
                text = "Anime Pink World 🌸",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = pinkStrong,
                modifier = Modifier.padding(bottom = 8.dp),
            )
        }

        if (hero.isNotEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                HeroCarousel(heroList = hero)
            }
        }

        if (rest.isNotEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    text = "Популярное",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SakuraColors.TextBerry,
                    modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                )
            }
            items(
                items = rest,
                key = { it.id },
            ) { anime ->
                AestheticAnimeGridCard(anime = anime)
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun HeroCarousel(heroList: List<AnimeUiModel>) {
    val pagerState = rememberPagerState(pageCount = { heroList.size })
    Column {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 4.dp),
            pageSpacing = 12.dp,
        ) { page ->
            AestheticAnimeHeroCard(
                anime = heroList[page],
                modifier = Modifier.fillMaxWidth(),
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            repeat(heroList.size) { index ->
                val active = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(horizontal = 3.dp)
                        .size(if (active) 8.dp else 6.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (active) Color(0xFFFF6699) else Color(0x33FF6699),
                        ),
                )
            }
        }
    }
}

@Composable
fun AestheticAnimeHeroCard(
    anime: AnimeUiModel,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = anime.imageUrl,
                contentDescription = anime.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                SakuraColors.GradientScrimBottom,
                            ),
                            startY = 120f,
                        ),
                    ),
            )
            ScoreGlassBadge(
                score = anime.score,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp),
            )
            Text(
                text = anime.title,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
            )
        }
    }
}
