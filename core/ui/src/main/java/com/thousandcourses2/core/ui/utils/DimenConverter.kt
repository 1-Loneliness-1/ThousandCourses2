package com.thousandcourses2.core.ui.utils

import android.content.Context
import android.util.TypedValue

object DimenConverter {

    fun dpToPx(dp: Float, context: Context): Int {
        return TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            dp,
            context.resources.displayMetrics
        ).toInt()
    }

}