package com.example.noteliteandroid

import com.example.noteliteandroid.extension.only
import com.example.noteliteandroid.extension.preview
import com.example.noteliteandroid.model.Note
import com.example.noteliteandroid.model.NotesUiState
import org.junit.Test

/** Scratch file for trying out Kotlin features. It prints results and asserts nothing. */
class Playground {
    @Test fun dataClass() {
        val a = Note(1, "Shopping", "Milk", 0)
        val b = a.copy(title = "Groceries")
        println(a)                  // generated toString
        println(a == a.copy())      // true: compares values
        println(a == b)             // false
        val (id, title) = b         // componentN
        println("$id $title")

        val maybe: Note? = null
        println(maybe?.title ?: "(no note)")
    }

    @Test fun scopeFunctions() {
        val n = Note(1, "A", "Some fairly long content to cut", 0)
        val len = n.content.let { it.length }           // let: returns the lambda result
        val sb = StringBuilder().apply {                // apply: configures, returns the object
            append(n.title); append(" - "); append(n.preview(10))
        }
        n.also { println("Log: $it") }                  // also: side effect, returns the object
        val s = with(n) { "$title ($id)" }              // with/run: uses this
        println("$len | $sb | $s")
    }

    @Test fun reified() {
        val states = listOf(
            NotesUiState.Loading,
            NotesUiState.Error("offline"),
            NotesUiState.Error("low battery"),
        )
        println(states.only<NotesUiState.Error>().map { it.message })
    }

    @Test fun listVsSequence() {
        println("--- List ---")
        val a = (1..5).map { println("map $it"); it * 2 }
            .filter { println("filter $it"); it > 4 }
            .first()
        println("=> $a")

        println("--- Sequence ---")
        val b = (1..5).asSequence().map { println("map $it"); it * 2 }
            .filter { println("filter $it"); it > 4 }
            .first()
        println("=> $b")
    }
}
