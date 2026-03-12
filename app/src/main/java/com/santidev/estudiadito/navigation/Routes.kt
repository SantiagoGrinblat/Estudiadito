package com.santidev.estudiadito.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes : NavKey {
  
  @Serializable
  data object Initial : Routes()
  
  @Serializable
  data object Settings : Routes()
}