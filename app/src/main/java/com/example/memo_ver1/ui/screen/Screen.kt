package com.example.memo_ver1

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MemoScreen(viewModel: MemoViewModel) {
    val titleState = remember { mutableStateOf("") }
    val contentState = remember { mutableStateOf("") }
    // ★ 選択中メモ（nullなら一覧画面）
    val selectedMemo = remember { mutableStateOf<MemoEntity?>(null) }

    // ★ 編集モードかどうか
    val isEditing = remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadMemos()
    }
    Column(modifier = Modifier.padding(16.dp)) {
        if (selectedMemo.value == null) {
            TextField(
                value = titleState.value,
                onValueChange = { titleState.value = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("タイトル") }
            )
            TextField(
                value = contentState.value,
                onValueChange = { contentState.value = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                placeholder = { Text("内容") }
            )

            Button(
                onClick = {
                    if (titleState.value.isNotBlank()) {
                        viewModel.addMemo(
                            titleState.value,
                            contentState.value
                        )
                        titleState.value = ""
                        contentState.value = ""
                    }
                },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("追加")
            }

            LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
                items(viewModel.memoList) { memo ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp), // ← カード同士の間隔
                        elevation = CardDefaults.cardElevation(4.dp) // ← 影
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable {
                                        // ★ タップで詳細へ
                                        selectedMemo.value = memo
                                    }
                            ) {
                                Text(
                                    text = memo.title,
                                    maxLines = 1,
                                )
                                if (memo.content.isNotBlank()) {
                                    Text(
                                        text = memo.content,
                                        modifier = Modifier.padding(top = 4.dp),
                                        maxLines = 2 // ← 長すぎる場合は省略
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    viewModel.deleteMemo(memo.id)
                                }
                            ) {
                                Text("削除")
                            }
                        }
                    }
                }
            }
        } else {

            val memo = selectedMemo.value!!

            // ---------------------------
            // 表示モード
            // ---------------------------
            if (!isEditing.value) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = memo.title,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Text(
                        text = memo.content,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = {
                            // ★ 編集開始
                            titleState.value = memo.title
                            contentState.value = memo.content
                            isEditing.value = true
                        },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text("編集")
                    }

                    Button(
                        onClick = {
                            selectedMemo.value = null
                        },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text("戻る")
                    }
                }
            }
            // ---------------------------
            // 編集モード
            // ---------------------------
            else {
                Column(modifier = Modifier.weight(1f)) {
                    TextField(
                        value = titleState.value,
                        onValueChange = { titleState.value = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("タイトル") }
                    )

                    TextField(
                        value = contentState.value,
                        onValueChange = { contentState.value = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        placeholder = { Text("内容") }
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = {
                            viewModel.updateMemo(
                                memo.id,
                                titleState.value,
                                contentState.value
                            )

                            isEditing.value = false
                            selectedMemo.value = null
                        },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text("保存")
                    }

                    Button(
                        onClick = {
                            isEditing.value = false
                        },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text("キャンセル")
                    }
                }
            }
        }
    }
}