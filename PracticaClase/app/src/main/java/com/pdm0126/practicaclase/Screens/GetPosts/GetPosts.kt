package com.pdm0126.practicaclase.Screens.GetPosts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pdm0126.practicaclase.AppScaffold

@Composable
fun GetPost(viewModel: GetPostsViewModel = viewModel()){
    val loading by viewModel.loading.collectAsState()
    val posts by viewModel.post.collectAsState()
    val error by viewModel.error.collectAsState()
    val refresh by viewModel.refresh.collectAsState()


    if (loading){
        AppScaffold(title = "Posts") { padding ->
            Column(modifier = Modifier.padding(padding).fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator()
            }
        }
        return
    }

    if (error!=null){
        AppScaffold(title = "Movies") { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
                    .background(Color.White),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
            ) {
                Text(
                    text = "$error"
                )
                Button(onClick = { viewModel.loadPosts() }) {
                    Text(
                        text = "Reintentar",
                        color = Color.Black
                    )

                }
            }
        }
        return
    }


    LazyColumn(Modifier.fillMaxSize()) {
        posts.forEach {
            post ->
            item{
                Card(Modifier.fillMaxWidth().padding(15.dp)){
                    Text(post.title)
                    Text(post.body)
                }
            }
        }
    }
}

@Preview (showBackground = true)
@Composable
fun PreviewGetPost () {
    GetPost()
}