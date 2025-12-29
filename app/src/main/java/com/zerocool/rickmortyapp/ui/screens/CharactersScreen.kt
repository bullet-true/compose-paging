package com.zerocool.rickmortyapp.ui.screens


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.zerocool.rickmortyapp.ui.characters.CharacterItem
import com.zerocool.rickmortyapp.ui.characters.CharacterViewModel
import com.zerocool.rickmortyapp.ui.common.ErrorMessage
import com.zerocool.rickmortyapp.ui.common.RetryButton
import com.zerocool.rickmortyapp.ui.navigation.BottomNavigationBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(
    navController: NavHostController,
    onCharacterClick: (Int) -> Unit,
    viewModel: CharacterViewModel = viewModel()
) {
    val characters = viewModel.characters.collectAsLazyPagingItems()
    val loadState = characters.loadState
    val pullToRefreshState = rememberPullToRefreshState()

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        PullToRefreshBox(
            state = pullToRefreshState,
            isRefreshing = loadState.refresh is LoadState.Loading,
            onRefresh = { characters.refresh() },
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when (loadState.refresh) {
                    is LoadState.Loading -> {
                        if (characters.itemCount == 0) {
                            Text(
                                text = "Загрузка персонажей...",
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    is LoadState.Error -> {
                        val error = (loadState.refresh as LoadState.Error).error
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            ErrorMessage(
                                message = error.message ?: "Не удалось загрузить персонажей",
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            RetryButton(
                                onClick = { characters.retry() },
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }

                    else -> {
                        if (characters.itemCount == 0) {
                            Text(
                                text = "Список персонажей пуст",
                                modifier = Modifier.padding(16.dp)
                            )
                        } else {
                            LazyColumn {
                                items(characters.itemCount) { index ->
                                    characters[index]?.let { character ->
                                        CharacterItem(
                                            character = character,
                                            onClick = onCharacterClick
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
}