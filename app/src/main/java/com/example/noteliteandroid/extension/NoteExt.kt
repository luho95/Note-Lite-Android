package com.example.noteliteandroid.extension

import com.example.noteliteandroid.model.Note
import com.example.noteliteandroid.model.NotesUiState

fun Note.preview(maxLen: Int = 50): String {
    require(maxLen > 0) { "maxLen > 0" }
    return content.trim().let { text ->
        if (text.length <= maxLen) text
        else text.take(maxLen).trimEnd() + "…"
    }
}

inline fun <reified T : NotesUiState> List<NotesUiState>.only(): List<T> =
    filterIsInstance<T>()