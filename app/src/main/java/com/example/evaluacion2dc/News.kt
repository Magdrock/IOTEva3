package com.example.evaluacion2dc

import java.text.SimpleDateFormat
import java.util.*

data class News(
    val id: String = "",
    val title: String = "",
    val summary: String = "",
    val content: String = "",
    val author: String = "",
    val date: String = ""
) {
    companion object {
        fun getCurrentDate(): String {
            val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            return sdf.format(Date())
        }
    }
}