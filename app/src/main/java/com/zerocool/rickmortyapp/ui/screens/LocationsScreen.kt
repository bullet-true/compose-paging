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
import com.zerocool.rickmortyapp.ui.common.ErrorMessage
import com.zerocool.rickmortyapp.ui.common.RetryButton
import com.zerocool.rickmortyapp.ui.locations.LocationItem
import com.zerocool.rickmortyapp.ui.locations.LocationViewModel
import com.zerocool.rickmortyapp.ui.navigation.BottomNavigationBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationsScreen(
    navController: NavHostController,
    viewModel: LocationViewModel = viewModel()
) {
    val locations = viewModel.locations.collectAsLazyPagingItems()
    val loadState = locations.loadState
    val pullToRefreshState = rememberPullToRefreshState()

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        PullToRefreshBox(
            state = pullToRefreshState,
            isRefreshing = loadState.refresh is LoadState.Loading,
            onRefresh = { locations.refresh() },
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
                        if (locations.itemCount == 0) {
                            Text(
                                text = "Загрузка локаций...",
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
                                message = error.message ?: "Не удалось загрузить локации",
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            RetryButton(
                                onClick = { locations.retry() },
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }

                    else -> {
                        if (locations.itemCount == 0) {
                            Text(
                                text = "Список локаций пуст",
                                modifier = Modifier.padding(16.dp)
                            )
                        } else {
                            LazyColumn {
                                items(locations.itemCount) { index ->
                                    locations[index]?.let { location ->
                                        LocationItem(
                                            location = location,
                                            onClick = { locationId ->

                                            }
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