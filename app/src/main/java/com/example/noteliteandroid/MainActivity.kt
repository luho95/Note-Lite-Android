package com.example.noteliteandroid

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.LifecycleEventObserver
import com.example.noteliteandroid.ui.EditorScreen
import com.example.noteliteandroid.ui.theme.NoteLiteAndroidTheme

class MainActivity : ComponentActivity() {
    init {
        lifecycle.addObserver(LifecycleEventObserver { _, event ->
            Log.d(TAG, "$event  activity=${hashCode()}")
        })
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "restored=${savedInstanceState != null}")
        enableEdgeToEdge()
        setContent {
            NoteLiteAndroidTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    EditorScreen()
                }
            }
        }
    }

    private companion object {
        const val TAG = "Lifecycle"
    }
}
