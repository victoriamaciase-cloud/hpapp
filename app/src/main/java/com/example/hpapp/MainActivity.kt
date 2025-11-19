package com.example.hpapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.hpapp.ui.navigation.AppNavigation
import com.example.hpapp.viewmodel.CharacterListViewModel
import com.example.hpapp.ui.theme.HPAppTheme

class MainActivity : ComponentActivity() {

    private val viewModel: CharacterListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HPAppTheme {
                val characters by viewModel.characters.collectAsState()

                AppNavigation(characters)
            }
        }
    }
}
