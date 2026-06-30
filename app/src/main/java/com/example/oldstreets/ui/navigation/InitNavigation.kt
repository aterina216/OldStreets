package com.example.oldstreets.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.oldstreets.domain.model.HistoricalPhoto
import com.example.oldstreets.ui.screen.FavoritesScreen
import com.example.oldstreets.ui.screen.HistoryScreen
import com.example.oldstreets.ui.screen.LocationScreen
import com.example.oldstreets.ui.screen.MapScreen
import com.example.oldstreets.ui.screen.PhotoDetailScreen
import com.example.oldstreets.ui.screen.SettingsScreen
import com.example.oldstreets.ui.viewmodel.FavoriteViewModel
import com.example.oldstreets.ui.viewmodel.HistoryViewModel
import com.example.oldstreets.ui.viewmodel.MainViewModel
import com.example.oldstreets.ui.viewmodel.SettingsViewModel
import com.example.oldstreets.utils.RequestNotificationPermission
import java.net.URLDecoder

@Composable
fun InitNavigation(viewModel: MainViewModel, historyViewModel: HistoryViewModel, favoriteViewModel: FavoriteViewModel,
                   settingsViewModel: SettingsViewModel) {

    RequestNotificationPermission()

    val navController = rememberNavController()
    val initStart by settingsViewModel.initialStart.collectAsStateWithLifecycle()

    if (initStart == null) {
        return
    }

    Scaffold (bottomBar = {BottomBar(navController)})
    { paddingValues ->

        NavHost(navController, startDestination = initStart!!, modifier = Modifier.padding(paddingValues)) {
            composable("home") {
                LocationScreen(viewModel, navController)
            }
            composable("history_photo") {
                val historyPhoto by historyViewModel.selectedPhoto.collectAsState()
                historyPhoto?.let {
                    PhotoDetailScreen(navController, it, viewModel)
                } ?: run {
                    LaunchedEffect(Unit) {
                        navController.navigate("home")
                    }
                }
            }
            composable("photo") {
                val photo by viewModel.selectedPhoto.collectAsState()
                photo?.let {
                    PhotoDetailScreen(navController, it, viewModel)
                } ?: run {
                    LaunchedEffect(Unit) {
                        navController.navigate("home")
                    }
                }
            }

            composable("favorites") {
                FavoritesScreen(
                    viewModel = favoriteViewModel,
                    mainViewModel = viewModel,
                    navController = navController
                )
            }
            composable("history") {
                HistoryScreen(historyViewModel, navController)
            }
            composable("settings") {
                SettingsScreen(settingsViewModel)
            }
            composable("map") {
                MapScreen(navController, onLocationSelected = {
                    lat, lon ->
                    viewModel.setCoordinatesFromMap(lat, lon)
                })
            }
        }
    }
}