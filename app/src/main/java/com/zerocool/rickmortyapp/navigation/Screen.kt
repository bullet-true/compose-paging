package com.zerocool.rickmortyapp.navigation

sealed class Screen(val route: String) {
    data object Characters : Screen("characters")
    data object Locations : Screen("locations")
    data object CharacterDetails : Screen("character_details/{characterId}") {
        fun createRoute(characterId: Int) = "character_details/$characterId"
    }
}