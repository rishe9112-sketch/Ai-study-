package com.example.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.data.api.Content
import com.example.data.api.GenerateContentRequest
import com.example.data.api.Part
import com.example.data.api.RetrofitClient
import com.example.data.db.ChatMessage
import com.example.data.repository.ChatRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ChatViewModel(private val repository: ChatRepository) : ViewModel() {
    val currentSessionId = MutableStateFlow<Long?>(null)
    
    val allSessions = repository.allSessions.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _isTyping = MutableStateFlow(false)
    val isTyping: StateFlow<Boolean> = _isTyping

    private val _streamingResponse = MutableStateFlow<String?>(null)
    val streamingResponse: StateFlow<String?> = _streamingResponse

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val currentMessages: StateFlow<List<ChatMessage>> = currentSessionId
        .flatMapLatest { sessionId ->
            if (sessionId != null) {
                repository.getMessagesForSession(sessionId)
            } else {
                MutableStateFlow(emptyList())
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun startNewSession() {
        viewModelScope.launch {
            val id = repository.createNewSession("New Chat")
            currentSessionId.value = id
        }
    }

    fun loadSession(id: Long) {
        currentSessionId.value = id
    }

    fun clearCurrentSession() {
        viewModelScope.launch {
            val sessionId = currentSessionId.value
            if (sessionId != null) {
                repository.clearMessagesForSession(sessionId)
            }
        }
    }

    fun deleteSession(id: Long) {
        viewModelScope.launch {
            repository.deleteSession(id)
            if (currentSessionId.value == id) {
                currentSessionId.value = null
            }
        }
    }

    fun sendMessage(text: String) {
        viewModelScope.launch {
            var sessionId = currentSessionId.value
            if (sessionId == null) {
                sessionId = repository.createNewSession(text.take(30))
                currentSessionId.value = sessionId
            }
            
            repository.addMessage(sessionId, text, "user")
            _isTyping.value = true
            
            try {
                val contextMessages = currentMessages.value.takeLast(10)
                val contents = contextMessages.map { msg ->
                    Content(
                        parts = listOf(Part(text = msg.content)),
                        role = if (msg.role == "user") "user" else "model"
                    )
                }.toMutableList()
                
                contents.add(Content(parts = listOf(Part(text = text)), role = "user"))
                
                val apiKey = BuildConfig.GEMINI_API_KEY
                val request = GenerateContentRequest(
                    contents = contents,
                    systemInstruction = Content(parts = listOf(Part(text = "You are Star AI. Please provide short, concise, and precise answers without fluff.")))
                )
                
                val response = RetrofitClient.service.generateContent(apiKey, request)
                val reply = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: "No response"
                
                _isTyping.value = false
                
                // Simulate typing animation
                _streamingResponse.value = ""
                val words = reply.split(" ")
                var currentText = ""
                for (word in words) {
                    currentText += "$word "
                    _streamingResponse.value = currentText
                    delay(30) // Simulate streaming word by word
                }
                
                repository.addMessage(sessionId, reply.trimEnd(), "model")
                _streamingResponse.value = null
            } catch (e: Exception) {
                _isTyping.value = false
                repository.addMessage(sessionId, "Sorry, I am having trouble connecting.", "model")
            }
        }
    }
}
