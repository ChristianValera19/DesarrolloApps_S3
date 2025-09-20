package com.example.pokeapp.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokeapp.PokemonCard
import com.example.pokeapp.Pokemon
import com.example.pokeapp.ui.viewmodel.PokemonViewModel

@Composable
fun PokemonListScreen(pokemonViewModel: PokemonViewModel = viewModel()) {
    val pokemons by pokemonViewModel.pokemonList.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        if (pokemons.isEmpty()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(pokemons) { pokemon ->
                    PokemonCard(pokemon = pokemon)
                }
            }
        }
    }
}
