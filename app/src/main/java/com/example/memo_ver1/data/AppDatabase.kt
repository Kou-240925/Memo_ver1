package com.example.memo_ver1

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.memo_ver1.MemoDao
import com.example.memo_ver1.MemoEntity

@Database(entities = [MemoEntity::class], version = 2)
abstract class MemoDatabase : RoomDatabase() {
    abstract fun memoDao(): MemoDao
}