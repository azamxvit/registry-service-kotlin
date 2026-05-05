package org.example.animeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import org.example.animeapp.network.NetworkModule
import org.example.animeapp.viewmodel.CatalogViewModel
import org.example.animeapp.viewmodel.CharactersViewModel
import org.example.animeapp.viewmodel.TopAnimeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = NetworkModule.animeRepository
        val topAnimeViewModel = ViewModelProvider(
            this,
            TopAnimeViewModel.factory(repository),
        )[TopAnimeViewModel::class.java]
        val catalogViewModel = ViewModelProvider(
            this,
            CatalogViewModel.factory(repository),
        )[CatalogViewModel::class.java]
        val charactersViewModel = ViewModelProvider(
            this,
            CharactersViewModel.factory(repository),
        )[CharactersViewModel::class.java]

        setContent {
            AnimeApp(
                topAnimeViewModel = topAnimeViewModel,
                catalogViewModel = catalogViewModel,
                charactersViewModel = charactersViewModel,
            )
        }
    }
}
