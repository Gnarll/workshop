package com.example.feature2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.core.NetworkRepository
import com.example.model.DogInfo
import kotlinx.coroutines.runBlocking


@Composable
fun Feature2Screen(repository: NetworkRepository) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        var text by remember { mutableStateOf("") }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {

            Text(text = "Feature2")
            Button(onClick = {
                val dogInfo: DogInfo = runBlocking {
                    try {
                        repository.getDogsInfo().body() ?: DogInfo(
                            message = "stub",
                            status = "stub"
                        )
                    } catch (e: Exception) {
                        println(e)
                        DogInfo(message = "Error", status = "Error")
                    }
                }

                text = "info: $dogInfo"
            }) {
                Text(text = "get data")
            }
            Text("Result")
            Text(text)
        }

    }
}