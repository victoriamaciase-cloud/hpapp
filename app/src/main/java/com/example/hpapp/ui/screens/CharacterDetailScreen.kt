package com.example.hpapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hpapp.data.model.CharacterItem
import com.example.hpapp.viewmodel.CharacterDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(
    name: String,
    characters: List<CharacterItem>,
    navController: NavController,
    viewModel: CharacterDetailViewModel = viewModel()
) {
    val character = viewModel.getCharacterByName(characters, name)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(character?.name ?: "Detalle") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = rememberAsyncImagePainter(
                                "https://cdn-icons-png.flaticon.com/512/93/93634.png"
                            ),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        character?.let {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {

                Image(
                    painter = rememberAsyncImagePainter(it.image),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text("Nombre: ${it.name}", style = MaterialTheme.typography.titleLarge)
                Text("Casa: ${it.house ?: "Desconocida"}")
                Text("Especie: ${it.species ?: "?"}")
            }
        }
    }
}
