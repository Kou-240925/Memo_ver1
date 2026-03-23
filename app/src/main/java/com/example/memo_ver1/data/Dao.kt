package com.example.memo_ver1

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query


@Dao
interface MemoDao {
    @Query("SELECT * FROM memo ORDER BY id DESC")
    suspend fun getAll(): List<MemoEntity>

    @Insert
    suspend fun insert(memo: MemoEntity)

    @Query("UPDATE memo SET title = :title, content = :content WHERE id = :id")
    suspend fun update(id: Int, title: String, content: String)

    @Query("DELETE FROM memo WHERE id = :id")
    suspend fun deleteById(id: Int)
}