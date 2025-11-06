package com.thousandcourses2.feature.auth.ui.login

import android.text.InputFilter
import android.text.Spanned

class LatinInputFilter : InputFilter {
    override fun filter(
        p0: CharSequence?,
        p1: Int,
        p2: Int,
        p3: Spanned?,
        p4: Int,
        p5: Int
    ): CharSequence? {
        return p0?.toString()?.filter { char ->
            char in 'a'..'z' ||
                    char in 'A'..'Z' ||
                    char in '0'..'9' ||
                    "!@#$%^&*()_+-=[]{}|;:',.<>?/~`\"\\ ".contains(char)
        }
    }

}