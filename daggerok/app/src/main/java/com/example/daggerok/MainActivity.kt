package com.example.daggerok

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.daggerok.ui.navigation.RootNavigator
import com.example.daggerok.ui.theme.DaggerokTheme
import com.example.daggerokprocessor.annotations.GeneratedToString

@GeneratedToString
class Temp(val a: String, val b: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DaggerokTheme {
                RootNavigator()
                println(Temp(a = "str", b = 42).generatedToString())
            }
        }
    }
}
