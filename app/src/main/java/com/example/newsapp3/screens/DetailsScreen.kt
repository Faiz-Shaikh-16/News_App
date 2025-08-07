package com.example.newsapp3.screens

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import coil3.compose.SubcomposeAsyncImage

@Composable
fun DetailsScreen(
    title: String?,
    description: String?,
    url: String?,
    imageUrl: String?,
    content: String?,
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {


        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState(), enabled = true)
                .padding(10.dp)
        ) {

            if (title != null) {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 30.sp)
            }else{
                Text(text = "Title is not found")
            }

            SubcomposeAsyncImage(
                model = imageUrl,
                loading = {
                    CircularProgressIndicator()
                },
                contentDescription = null,
                error = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            imageVector = Icons.Default.Face,
                            contentDescription = null,
                            modifier = Modifier.size(200.dp)
                        )
                    }
                }
            )

            if (description != null) {
                Text(text = description, fontWeight = FontWeight.Medium, fontSize = 20.sp)
            }else{
                Text(text = "Description is not found")
            }

            if (content != null) {
                Text(text = content, fontSize = 16.sp)
            }else{
                Text(text = "Content is not found")

            }

            val context = LocalContext.current

            ElevatedButton(
                onClick = {
                    val urlIntent = Intent(Intent.ACTION_VIEW).apply {
                        data = url?.toUri()
                    }

                    context.startActivity(urlIntent)
                },
                modifier = Modifier.padding(0.dp)
            ) {
                Text(text = "Read more")
            }


        }
    }
}