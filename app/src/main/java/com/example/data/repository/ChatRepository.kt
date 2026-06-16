package com.example.data.repository

import com.example.data.db.ChatDao
import com.example.data.db.ChatSession
import com.example.data.db.ChatMessage
import kotlinx.coroutines.flow.Flow

class ChatRepository(private val chatDao: ChatDao) {
    val allSessions: Flow<List<ChatSession>> = chatDao.getAllSessions()

    suspend fun getSessionById(id: Long) = chatDao.getSessionById(id)

    suspend fun createNewSession(title: String): Long {
        return chatDao.insertSession(ChatSession(title = title))
    }

    suspend fun deleteSession(id: Long) {
        chatDao.deleteSession(id)
    }

    fun getMessagesForSession(sessionId: Long): Flow<List<ChatMessage>> {
        return chatDao.getMessagesForSession(sessionId)
    }

    suspend fun addMessage(sessionId: Long, content: String, role: String) {
        chatDao.insertMessage(ChatMessage(sessionId = sessionId, content = content, role = role))
    }
    
    suspend fun clearMessagesForSession(sessionId: Long) {
        chatDao.clearMessagesForSession(sessionId)
    }
}
