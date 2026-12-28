package com.example.noteliteandroid.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun EditorScreen(vm: NoteEditorViewModel = viewModel()) {
    val draft by vm.draft.collectAsStateWithLifecycle()
    Column(Modifier.safeDrawingPadding().padding(16.dp)) {
        OutlinedTextField(
            value = draft,
            onValueChange = vm::onDraftChange,
            label = { Text("Content") },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
