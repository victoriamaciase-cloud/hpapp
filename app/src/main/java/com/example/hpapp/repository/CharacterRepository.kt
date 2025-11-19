package com.example.hpapp.repository

import com.example.hpapp.data.model.CharacterItem
import com.example.hpapp.data.remote.ApiClient
import com.example.hpapp.data.remote.HarryPotterApi

class CharacterRepository {

    private val api = ApiClient.retrofit.create(HarryPotterApi::class.java)

    suspend fun getCharacters(): List<CharacterItem> {
        return api.getCharacters()
    }
}
