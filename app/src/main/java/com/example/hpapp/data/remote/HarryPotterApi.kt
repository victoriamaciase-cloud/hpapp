package com.example.hpapp.data.remote

import com.example.hpapp.data.model.CharacterItem
import retrofit2.http.GET

interface HarryPotterApi {

    @GET("characters")
    suspend fun getCharacters(): List<CharacterItem>
}
