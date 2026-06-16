package com.example.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.StarAIApplication
import com.example.ui.screens.ChatViewModel
import com.example.data.repository.ChatRepository

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val database = starAiApplication().database
            val repository = ChatRepository(database.chatDao())
            ChatViewModel(repository)
        }
    }
}

fun CreationExtras.starAiApplication(): StarAIApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as StarAIApplication)
