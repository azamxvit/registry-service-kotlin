package org.example.animeapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.animeapp.model.AnimeUiModel
import org.example.animeapp.viewmodel.CatalogUiState
import org.example.animeapp.viewmodel.CatalogViewModel

@Composable
fun CatalogScreen(
    viewModel: CatalogViewModel,
    pinkStrong: Color,
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SakuraColors.ScreenBackground),
    ) {
        CatalogSearchField(
            query = searchQuery,
            onQueryChange = viewModel::updateQuery,
            onSearch = viewModel::performSearch,
            pinkStrong = pinkStrong,
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            CatalogBody(
                uiState = uiState,
                pinkStrong = pinkStrong,
                onRetry = viewModel::retrySearch,
            )
        }
    }
}

@Composable
private fun CatalogSearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    pinkStrong: Color,
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        placeholder = {
            Text(
                text = "Название аниме…",
                color = SakuraColors.TextMuted.copy(alpha = 0.7f),
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = null,
                tint = pinkStrong.copy(alpha = 0.85f),
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White.copy(alpha = 0.92f),
            disabledContainerColor = Color.White.copy(alpha = 0.92f),
            focusedIndicatorColor = pinkStrong,
            unfocusedIndicatorColor = SakuraColors.TextMuted.copy(alpha = 0.35f),
            cursorColor = pinkStrong,
            focusedTextColor = SakuraColors.TextBerry,
            unfocusedTextColor = SakuraColors.TextBerry,
            focusedLeadingIconColor = pinkStrong,
            unfocusedLeadingIconColor = SakuraColors.TextMuted,
        ),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(
            onSearch = { onSearch() },
        ),
    )
}

@Composable
private fun CatalogBody(
    uiState: CatalogUiState,
    pinkStrong: Color,
    onRetry: () -> Unit,
) {
    when (uiState) {
        CatalogUiState.Idle -> CatalogIdleState()
        CatalogUiState.Loading -> CatalogLoadingState(pinkStrong)
        is CatalogUiState.Error -> CatalogErrorState(
            message = uiState.message,
            pinkStrong = pinkStrong,
            onRetry = onRetry,
        )
        CatalogUiState.EmptyList -> CatalogEmptyState()
        is CatalogUiState.Success -> CatalogResultsGrid(animeList = uiState.data)
    }
}

@Composable
private fun CatalogIdleState() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "🌸",
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
            )
            Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = null,
                tint = SakuraColors.TextMuted.copy(alpha = 0.4f),
                modifier = Modifier.size(72.dp),
            )
            Text(
                text = "Введите название аниме для поиска",
                color = SakuraColors.TextMuted,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun CatalogLoadingState(pinkStrong: Color) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = pinkStrong)
    }
}

@Composable
private fun CatalogErrorState(
    message: String,
    pinkStrong: Color,
    onRetry: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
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
                textAlign = TextAlign.Center,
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
private fun CatalogEmptyState() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "Ничего не найдено 🌸",
            color = SakuraColors.TextMuted,
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun CatalogResultsGrid(
    animeList: List<AnimeUiModel>,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(
            items = animeList,
            key = { it.id },
        ) { anime ->
            AestheticAnimeGridCard(anime = anime)
        }
    }
}
