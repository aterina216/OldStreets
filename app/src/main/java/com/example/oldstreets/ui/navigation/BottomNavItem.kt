package com.example.oldstreets.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.AccessTimeFilled
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.twotone.Favorite
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import com.example.oldstreets.R

sealed class BottomNavItem(val name: String, val route: String, val picture: ImageVector,
    val isSelectedPicture: ImageVector
    ) {

    object Home: BottomNavItem("Домашняя", "home", Icons.Outlined.Home,
        Icons.Rounded.Home
    )

    object Favorite: BottomNavItem("Избранное", "favorites",
        Icons.TwoTone.Favorite, Icons.Outlined.Favorite
    )

    object History: BottomNavItem("История", "history",
        Icons.Rounded.AccessTime, Icons.Rounded.AccessTimeFilled
    )

    object Settings: BottomNavItem("Настройки", "settings",
        Icons.Outlined.Settings, Icons.Rounded.Settings
    )

}