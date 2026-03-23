package com.example.memo_ver1

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MemoViewModel(private val dao: MemoDao) : ViewModel() {

    val memoList = mutableStateListOf<MemoEntity>()

    // ★ 今編集中のメモID（null = 新規）
    val editingMemoId = mutableStateOf<Int?>(null)
    fun loadMemos() {
        viewModelScope.launch {
            memoList.clear()
            memoList.addAll(dao.getAll())
        }
    }

    fun addMemo(title: String, content: String) {
        viewModelScope.launch {
            dao.insert(MemoEntity(title = title, content = content))
            loadMemos()
        }
    }

    fun updateMemo(id: Int, title: String, content: String) {
        viewModelScope.launch {
            dao.update(id, title, content)
            loadMemos()
        }
    }

    fun deleteMemo(id: Int) {
        viewModelScope.launch {
            dao.deleteById(id)
            loadMemos()
        }
    }
}