package com.example.hpapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.hpapp.data.model.CharacterItem

@Composable
fun CharacterListScreen(
    characters: List<CharacterItem>,
    onItemClick: (String) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(characters) { character ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable { onItemClick(character.name) }
            ) {
                Row(modifier = Modifier.padding(16.dp)) {

                    Image(
                        painter = rememberAsyncImagePainter(character.image),
                        contentDescription = null,
                        modifier = Modifier.size(64.dp)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(character.name, style = MaterialTheme.typography.titleMedium)
                        Text(character.house ?: "Sin casa", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
