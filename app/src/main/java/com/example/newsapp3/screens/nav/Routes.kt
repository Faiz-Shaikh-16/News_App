package com.example.newsapp3.screens.nav

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    object MainScreenRoutes

    @Serializable
    data class DetailsScreenRoutes(
        val title : String?,
        val description: String?,
        val url: String?,
        val imageUrl: String?,
        val content: String?,
    )
}