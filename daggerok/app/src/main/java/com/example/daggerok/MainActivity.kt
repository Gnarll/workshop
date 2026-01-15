package com.example.daggerok

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.daggerok.ui.navigation.RootNavigator
import com.example.daggerok.ui.theme.DaggerokTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DaggerokTheme {
                RootNavigator()
            }
        }
    }
}
