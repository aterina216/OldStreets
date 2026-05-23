package com.example.oldstreets.ui.navigation

import android.R
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import coil.compose.AsyncImagePainter.State.Empty.painter
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraph.Companion.findStartDestination

@Composable
fun BottomBar(navController: NavController) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val items = listOf<BottomNavItem>(BottomNavItem.Home, BottomNavItem.History, BottomNavItem.Favorite,
        BottomNavItem.Settings)

    NavigationBar {

        items.forEach {
            item ->
            var isSelected = currentRoute == item.route
            NavigationBarItem(
                icon = { if (isSelected) Icon(item.isSelectedPicture, item.name)
                    else Icon(item.picture, contentDescription = item.name) },
                label = { Text(item.name) },
                selected = currentRoute == item.route,
                onClick = {
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                colors = NavigationBarItemDefaults.colors()
            )
        }
    }
}