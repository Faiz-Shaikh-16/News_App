package com.example.newsapp3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.newsapp3.ui.theme.NewsApp3Theme
import com.example.newsapp3.network.RetrofitClient
import com.example.newsapp3.screens.HomeScreen
import com.example.newsapp3.screens.nav.NavApp
import com.example.newsapp3.viewModels.NewsViewModel
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val viewModel : NewsViewModel by viewModels()
//        val viewModel = NewsViewModel()

        setContent {
            NewsApp3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavApp(viewModel = viewModel)
                }
            }
        }
    }
}

