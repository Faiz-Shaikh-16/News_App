package com.example.newsapp3.screens.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.newsapp3.screens.DetailsScreen
import com.example.newsapp3.screens.HomeScreen
import com.example.newsapp3.viewModels.NewsViewModel

@Composable
fun NavApp(viewModel : NewsViewModel) {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.MainScreenRoutes){

        composable<Routes.MainScreenRoutes> {
            HomeScreen(viewModel = viewModel, navController = navController)

        }

        composable<Routes.DetailsScreenRoutes> {

            val data = it.toRoute<Routes.DetailsScreenRoutes>()

            DetailsScreen(
                title = data.title,
                description = data.description,
                url = data.url,
                imageUrl = data.imageUrl,
                content = data.content
            )

        }
    }
}