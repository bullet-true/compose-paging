package com.zerocool.rickmortyapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.zerocool.rickmortyapp.ui.characterdetails.CharacterDetailsViewModel
import com.zerocool.rickmortyapp.ui.common.ErrorMessage
import com.zerocool.rickmortyapp.ui.common.LoadingIndicator
import com.zerocool.rickmortyapp.ui.common.RetryButton


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailsScreen(
    characterId: Int,
    navController: NavHostController,
    viewModel: CharacterDetailsViewModel = viewModel()
) {
    val state by viewModel.state
    val configuration = LocalConfiguration.current
    val isLandscape =
        configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE

    LaunchedEffect(characterId) {
        viewModel.loadCharacter(characterId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Назад к списку персонажей") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.isLoading -> {
                    LoadingIndicator()
                }

                state.error != null -> {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        ErrorMessage(
                            message = state.error ?: "Не удалось загрузить данные персонажа",
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        RetryButton(
                            onClick = { viewModel.retry(characterId) },
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }

                state.character != null -> {
                    val character = state.character!!
                    if (isLandscape) {
                        // для альбомной ориентации
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp)
                                .wrapContentWidth(Alignment.CenterHorizontally),
                            shape = RoundedCornerShape(8.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 50.dp)
                                    .padding(4.dp),
                                verticalAlignment = Alignment.CenterVertically,

                                ) {
                                AsyncImage(
                                    model = character.image,
                                    contentDescription = character.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(220.dp)
                                        .clip(shape = CircleShape)
                                )
                                LazyColumn(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .padding(start = 20.dp),
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    item {
                                        Text(
                                            text = character.name,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(bottom = 8.dp)
                                        )
                                    }
                                    item {
                                        Text(
                                            text = "Status: ${character.status}",
                                            modifier = Modifier.padding(bottom = 4.dp)
                                        )
                                    }
                                    item {
                                        Text(
                                            text = "Species: ${character.species}",
                                            modifier = Modifier.padding(bottom = 4.dp)
                                        )
                                    }
                                    item {
                                        Text(
                                            text = "Gender: ${character.gender}",
                                            modifier = Modifier.padding(bottom = 4.dp)
                                        )
                                    }
                                    item {
                                        Text(
                                            text = "Location: ${character.location.name}",
                                            modifier = Modifier.padding(bottom = 4.dp)
                                        )
                                    }
                                    item {
                                        Text(
                                            text = "Origin: ${character.origin.name}",
                                            modifier = Modifier.padding(bottom = 8.dp)
                                        )
                                    }
                                    item {
                                        Text(
                                            text = "Episodes: ${character.episode.size}",
                                            modifier = Modifier.padding(bottom = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        // для портретной ориентации
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp)
                                .wrapContentWidth(Alignment.CenterHorizontally),
                            shape = RoundedCornerShape(8.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            LazyColumn(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                item {
                                    AsyncImage(
                                        model = character.image,
                                        contentDescription = character.name,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(260.dp)
                                            .clip(shape = CircleShape)
                                    )
                                }
                                item {
                                    Text(
                                        text = character.name,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )
                                }
                                item {
                                    Text(
                                        text = "Status: ${character.status}",
                                        modifier = Modifier.padding(bottom = 4.dp)
                                    )
                                }
                                item {
                                    Text(
                                        text = "Species: ${character.species}",
                                        modifier = Modifier.padding(bottom = 4.dp)
                                    )
                                }
                                item {
                                    Text(
                                        text = "Gender: ${character.gender}",
                                        modifier = Modifier.padding(bottom = 4.dp)
                                    )
                                }
                                item {
                                    Text(
                                        text = "Location: ${character.location.name}",
                                        modifier = Modifier.padding(bottom = 4.dp)
                                    )
                                }
                                item {
                                    Text(
                                        text = "Origin: ${character.origin.name}",
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )
                                }
                                item {
                                    Text(
                                        text = "Episodes: ${character.episode.size}",
                                        modifier = Modifier.padding(bottom = 16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}