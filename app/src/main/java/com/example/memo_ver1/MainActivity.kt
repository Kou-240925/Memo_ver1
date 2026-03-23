package com.example.memo_ver1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import kotlinx.coroutines.Dispatchers.Main

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            MemoDatabase::class.java,
            "memo.db"
        ).fallbackToDestructiveMigration().build()

        val viewModel = MemoViewModel(db.memoDao())

        setContent {

            MemoScreen(viewModel)

        }
    }
}
