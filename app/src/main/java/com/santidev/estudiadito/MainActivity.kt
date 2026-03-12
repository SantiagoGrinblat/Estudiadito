package com.santidev.estudiadito

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.santidev.estudiadito.navigation.NavWrapper
import com.santidev.estudiadito.ui.theme.EstudiaditoTheme
import com.santidev.estudiadito.utils.components.hideSystemBars

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    hideSystemBars()
    enableEdgeToEdge()
    setContent {
      EstudiaditoTheme {
        NavWrapper()
      }
    }
  }
}
