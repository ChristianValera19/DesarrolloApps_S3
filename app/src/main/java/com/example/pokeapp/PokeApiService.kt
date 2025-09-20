package com.example.pokeapp.data.remote

import com.example.pokeapp.PokemonResponse
import retrofit2.http.GET

interface PokeApiService {
    @GET("pokemon?limit=50")  // carga solo los primeros 50 Pokémon
    suspend fun getPokemons(): PokemonResponse

}
