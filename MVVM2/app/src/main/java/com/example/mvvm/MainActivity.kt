package com.example.mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.mvvm.view.TasksScreen
import com.example.mvvm.presentation.ui.theme.MeuTheme
import androidx.activity.compose.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            MeuTheme{
                Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                // Chame sua tela aqui!
                TasksScreen()
            }
            }
        }
    }
}