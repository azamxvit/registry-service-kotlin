package org.example.animeapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.animeapp.model.CharacterUiModel
import org.example.animeapp.viewmodel.CharactersUiState
import org.example.animeapp.viewmodel.CharactersViewModel

@Composable
fun CharactersScreen(
    viewModel: CharactersViewModel,
    pinkStrong: Color,
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SakuraColors.ScreenBackground),
    ) {
        Text(
            text = "Топ Персонажей 🌸",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = pinkStrong,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            CharactersBody(
                uiState = uiState,
                pinkStrong = pinkStrong,
                onRetry = viewModel::retryTopCharacters,
            )
        }
    }
}

@Composable
private fun CharactersBody(
    uiState: CharactersUiState,
    pinkStrong: Color,
    onRetry: () -> Unit,
) {
    when (uiState) {
        CharactersUiState.Loading -> CharactersLoadingState(pinkStrong)
        is CharactersUiState.Error -> CharactersErrorState(
            message = uiState.message,
            pinkStrong = pinkStrong,
            onRetry = onRetry,
        )
        is CharactersUiState.Success -> CharactersSuccessGrid(characters = uiState.data)
    }
}

@Composable
private fun CharactersLoadingState(pinkStrong: Color) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = pinkStrong)
    }
}

@Composable
private fun CharactersErrorState(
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
private fun CharactersSuccessGrid(
    characters: List<CharacterUiModel>,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(
            items = characters,
            key = { it.id },
        ) { character ->
            AestheticCharacterCard(character = character)
        }
    }
}
