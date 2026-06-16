package com.example.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.ChatScreen

@Composable
fun AppNavigation() {
    Surface(modifier = Modifier.fillMaxSize()) {
        ChatScreen(viewModel = viewModel(factory = com.example.ui.AppViewModelProvider.Factory))
    }
}
