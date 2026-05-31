package com.example.oldstreets.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.bumptech.glide.integration.ktx.isValidGlideDimension
import com.example.oldstreets.ui.components.HistoricalPhotoCard
import com.example.oldstreets.ui.viewmodel.FavoriteViewModel
import com.example.oldstreets.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    viewModel: FavoriteViewModel,
    mainViewModel: MainViewModel,
    navController: NavController
) {
    val photos by viewModel.photos.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadFavorites()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Избранное") },
                actions = {
                    if(photos.isEmpty()) {
                        IconButton(onClick = {viewModel.clearAll()}) {
                            Icon(
                                imageVector = Icons.Default.DeleteSweep,
                                contentDescription = "Очистить изьранное"
                            )
                        }
                    }
                }
            )
        }
    ) {
        padding ->
        if (photos.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center) {
                Text("Нет избранных фото")
            }
        }
        else {
            LazyColumn(
                modifier = Modifier.padding(padding)
            ) {
                items(photos, key = {it.id}) {
                    photo ->
                    val dimissState = rememberSwipeToDismissBoxState(
                        confirmValueChange = {
                            dissmissValue ->
                            if (dissmissValue == SwipeToDismissBoxValue.EndToStart) {
                                viewModel.deleteFavorite(photo.id)
                                true
                            }
                            else {
                                false
                            }
                        }
                    )
                    SwipeToDismissBox(
                        state = dimissState,
                        backgroundContent = {
                            Box(
                                modifier = Modifier.fillMaxSize()
                                    .background(MaterialTheme.colorScheme.error,
                                        RoundedCornerShape(12.dp))
                                    .padding(horizontal = 20.dp),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Удалить из избранного",
                                    tint = Color.White
                                )
                            }
                        },
                        enableDismissFromStartToEnd = false,
                        enableDismissFromEndToStart = true
                    ) {
                        HistoricalPhotoCard(
                            photo = photo,
                            onClick = {
                                mainViewModel.selectPhoto(photo)
                                navController.navigate("photo")
                            }
                        )
                    }
                }
            }
        }
    }

}