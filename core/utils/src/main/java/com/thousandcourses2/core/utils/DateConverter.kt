package com.thousandcourses2.core.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DateConverter {

    private val apiFormat = SimpleDateFormat(API_DATE_FORMAT, Locale.getDefault())
    private val displayFormat = SimpleDateFormat(DISPLAY_DATE_FORMAT, Locale.getDefault())

    fun getDateInDisplayFormat(dateFromApi: String): String {
        val prepDateForDisplayFormat = displayFormat.format(parseStringToDate(dateFromApi))
        val arrayWithDayMonthAndYear = prepDateForDisplayFormat.split(" ")
        return String.format(
            "%s %s %s",
            arrayWithDayMonthAndYear[0],
            getFullMonthName(arrayWithDayMonthAndYear[1]),
            arrayWithDayMonthAndYear[2]
        )
    }

    private fun parseStringToDate(dateFromApi: String): Date {
        return try {
            apiFormat.parse(dateFromApi) ?: Date()
        } catch (_: Exception) {
            Date()
        }
    }

    private fun getFullMonthName(monthDigit: String): String {
        return when (monthDigit) {
            "01" -> "Января"
            "02" -> "Февраля"
            "03" -> "Марта"
            "04" -> "Апреля"
            "05" -> "Мая"
            "06" -> "Июня"
            "07" -> "Июля"
            "08" -> "Августа"
            "09" -> "Сентября"
            "10" -> "Октября"
            "11" -> "Ноября"
            "12" -> "Декабря"
            else -> ""
        }
    }

    companion object {
        private const val API_DATE_FORMAT = "yyyy-MM-dd"
        private const val DISPLAY_DATE_FORMAT = "dd MM yyyy"
    }

}