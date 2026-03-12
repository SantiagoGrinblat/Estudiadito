package com.santidev.estudiadito.utils.components.componentsQuiz

import com.santidev.estudiadito.data.QuestionCategory


data class GridItemWithDrawable(
  val name: String,
  val drawableResId: Int,
  val category : QuestionCategory
)