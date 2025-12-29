package com.zerocool.rickmortyapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.compose.NavHost
import androidx.navigation.navArgument
import com.zerocool.rickmortyapp.navigation.Screen
import com.zerocool.rickmortyapp.ui.screens.CharacterDetailsScreen
import com.zerocool.rickmortyapp.ui.screens.CharactersScreen
import com.zerocool.rickmortyapp.ui.screens.LocationsScreen


@Composable
fun NavHostContainer(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Characters.route,
        modifier = modifier
    ) {
        composable(route = Screen.Characters.route) {
            CharactersScreen(
                navController = navController,
                onCharacterClick = { characterId ->
                    navController.navigate(Screen.CharacterDetails.createRoute(characterId))
                }
            )
        }

        composable(route = Screen.Locations.route) {
            LocationsScreen(navController = navController)
        }

        composable(
            route = Screen.CharacterDetails.route,
            arguments = listOf(
                navArgument("characterId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val characterId = backStackEntry.arguments?.getInt("characterId") ?: 0
            CharacterDetailsScreen(
                characterId = characterId,
                navController = navController
            )
        }
    }
}