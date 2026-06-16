package com.example

import android.app.Application
import androidx.room.Room
import com.example.data.db.AppDatabase

class StarAIApplication : Application() {
    lateinit var database: AppDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "star_ai_database"
        ).build()
    }
}
