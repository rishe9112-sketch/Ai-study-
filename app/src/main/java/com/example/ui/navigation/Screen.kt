package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val selectedIcon: ImageVector, val unselectedIcon: ImageVector) {
    object Chat : Screen("chat", "Chat", Icons.Filled.Send, Icons.Filled.Send)
    object Explore : Screen("explore", "Explore", Icons.Filled.Search, Icons.Filled.Search)
    object History : Screen("history", "History", Icons.Filled.List, Icons.Filled.List)
    object Profile : Screen("profile", "Profile", Icons.Filled.Person, Icons.Filled.Person)
}
