package com.example.noteliteandroid.model

sealed interface NotesUiState {
    data object Loading : NotesUiState
    data object Empty : NotesUiState
    data class Success(val notes: List<Note>) : NotesUiState
    data class Error(val message: String) : NotesUiState
}

fun NotesUiState.describe(): String = when (this) {
    NotesUiState.Loading -> "Loading…"
    NotesUiState.Empty -> "Nothing"
    is NotesUiState.Success -> "${notes.size} notes"
    is NotesUiState.Error -> "Error: $message"
}