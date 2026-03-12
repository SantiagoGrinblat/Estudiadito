package com.santidev.estudiadito.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class Question(
  val id: Int,
  val text: String,
  val options: List<String>,
  val correctAnswer: String,
  val explanation : String = "",
  val category: String,
) : Parcelable

enum class QuestionCategory(val displayName: String) {
  OPERATING_SYSTEMS("Sistemas Operativos"),
  MATHEMATICS("Matematica"),
  BUSINESS_ORGANIZATION("Organizacion empresarial"),
  PROGRAMMING_1("Programación 1"),
}