package com.example.gradle_basics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.core.networkRepository
import com.example.feature1.Feature1Screen
import com.example.feature2.Feature2Screen
import com.example.gradle_basics.ui.theme.GradlebasicsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController =
                rememberNavController()

            val networkRepository = networkRepository()

            GradlebasicsTheme {
                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier
                                    .padding(innerPadding)
                                    .fillMaxSize()
                            ) {
                                Button(onClick = { navController.navigate("feature1") }) {
                                    Text("To feature1")
                                }
                                Button(onClick = { navController.navigate("feature2") }) {
                                    Text("To feature2")
                                }
                            }

                        }
                    }

                    composable("feature1") {
                        Feature1Screen(repository = networkRepository)
                    }

                    if (BuildConfig.PAID) {
                        composable("feature2") {
                            Feature2Screen(repository = networkRepository)
                        }
                    }

                }
            }
        }
    }
}
