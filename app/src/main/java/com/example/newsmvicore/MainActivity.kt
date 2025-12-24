package com.example.newsmvicore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.newsmvicore.ui.NewsScreen
import com.example.newsmvicore.ui.theme.NewsMVICoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsMVICoreTheme {
                NewsScreen()
            }
        }
    }
}