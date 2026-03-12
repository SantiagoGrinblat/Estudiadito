package com.santidev.estudiadito.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.santidev.estudiadito.ui.screens.QuizScreen

@Composable
fun NavWrapper() {
  val backStack = remember { mutableStateListOf<Any>(Routes.Initial)  }
  
  NavDisplay(
    backStack = backStack,
    onBack = { backStack.removeLastOrNull() },
    entryProvider = entryProvider {
      entry<Routes.Initial> {
        QuizScreen()
      }
    }
  )
}