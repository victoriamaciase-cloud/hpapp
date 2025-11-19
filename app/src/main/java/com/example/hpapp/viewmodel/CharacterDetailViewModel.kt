package com.example.hpapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.hpapp.data.model.CharacterItem

class CharacterDetailViewModel : ViewModel() {

    fun getCharacterByName(
        characters: List<CharacterItem>,
        name: String
    ): CharacterItem? {
        return characters.firstOrNull { it.name == name }
    }
}

