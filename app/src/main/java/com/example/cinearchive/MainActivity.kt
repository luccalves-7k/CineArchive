package com.example.cinearchive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cinearchive.navigation.AppNavigation
import com.example.cinearchive.ui.theme.CineArchiveTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CineArchiveTheme {
                AppNavigation()
            }
        }
    }
}