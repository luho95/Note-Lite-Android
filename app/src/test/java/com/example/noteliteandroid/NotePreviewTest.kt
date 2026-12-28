package com.example.noteliteandroid

import com.example.noteliteandroid.extension.preview
import com.example.noteliteandroid.model.Note
import org.junit.Assert.assertEquals
import org.junit.Test

class NotePreviewTest {
    private fun note(content: String) = Note(1, "t", content, 0)

    @Test fun shortText_isUnchanged() =
        assertEquals("Buy milk", note("Buy milk").preview(10))

    @Test fun exactLength_isNotCut() =
        assertEquals("1234567890", note("1234567890").preview(10))

    @Test fun longText_isCutWithEllipsis() =
        assertEquals("12345…", note("1234567890").preview(5))

    @Test fun surroundingSpaces_areTrimmed() =
        assertEquals("abc", note("  abc  ").preview(10))

    @Test(expected = IllegalArgumentException::class)
    fun zeroMaxLen_throws() { note("abc").preview(0) }
}
