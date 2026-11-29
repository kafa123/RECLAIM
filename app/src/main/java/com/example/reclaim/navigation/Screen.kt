package com.example.reclaim.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val label: String,
    val icon: ImageVector
){
    data object Home : Screen(
        route = "Home",
        label = "Home",
        icon = Icons.Outlined.Home
    )
    data object Habits : Screen(
        route = "Habits",
        label = "Habits",
        icon = Icons.Outlined.CheckCircle
    )
    data object Analytics : Screen(
        route = "Analytics",
        label = "Analytics",
        icon = Icons.Outlined.Analytics
    )
    data object Profile : Screen(
        route = "Profile",
        label = "Profile",
        icon = Icons.Outlined.Person
    )
    companion object{
        val bottomNavigationItems = listOf(
            Home,
            Habits,
            Analytics,
            Profile
        )
    }

}