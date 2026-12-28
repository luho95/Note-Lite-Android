package com.example.noteliteandroid.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow

/** Keeps the draft in [SavedStateHandle] so it survives both rotation and process death. */
class NoteEditorViewModel(
    private val handle: SavedStateHandle,
) : ViewModel() {
    val draft: StateFlow<String> = handle.getStateFlow(KEY_DRAFT, "")

    fun onDraftChange(text: String) {
        handle[KEY_DRAFT] = text
    }

    private companion object {
        const val KEY_DRAFT = "draft"
    }
}
