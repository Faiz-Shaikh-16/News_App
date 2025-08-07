package com.example.newsapp3.screens

import android.R.attr.title
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.newsapp3.screens.nav.Routes
import com.example.newsapp3.viewModels.NewsViewModel
import okhttp3.Route

@Composable
fun HomeScreen(viewModel: NewsViewModel, navController: NavController) {

    val res = viewModel.res.value?.articles ?: emptyList() //if null then give emptylist - elvis op

    val loading = viewModel.loading.value

    Column(modifier = Modifier.fillMaxSize()) {

        when (loading) {
            true -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center

                ) {
                    CircularProgressIndicator()
                }
            }

            false -> {
                LazyColumn {
                    items(res) {
                        NewsCard(title = it.title, imageUrl = it.urlToImage,
                            onClick = {
//                                if(it.title != null && it.description != null && it.url != null && it.content != null) {

                                    navController.navigate(
                                        Routes.DetailsScreenRoutes(
                                            title = it.title,
                                            description = it.description,
                                            url = it.url,
                                            imageUrl = it.urlToImage,
                                            content = it.content

                                        )
                                    )
//                                }
                            })
                    }
                }
            }
        }


        /* if (loading) {
             Box(
                 modifier = Modifier.fillMaxSize(),
                 contentAlignment = Alignment.Center
             ) {
                 CircularProgressIndicator()
             }
         } else {
             LazyColumn {
                 items(res) {
                     NewsCard(title = it.title, imageUrl = it.urlToImage)
                 }
             }
         }*/

    }

}

@Composable
fun NewsCard(
    onClick: () -> Unit, title: String?, imageUrl: String?
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable(onClick = onClick)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically, modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(8.dp)
        ) {

            if (imageUrl != null) {

                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(150.dp)
                        .clip(RoundedCornerShape(8.dp))

                )
            } else {
                Image(
                    imageVector = Icons.Default.Face,
                    contentDescription = null,
                    Modifier.size(150.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column {

                if (title != null) {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Text(text = "Title is not found")
                }
            }

        }
    }
}