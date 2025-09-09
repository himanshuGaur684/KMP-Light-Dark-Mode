package dev.himanshu.kmptheme.theme

import android.content.Context
import android.graphics.Typeface
import androidx.compose.ui.text.font.FontFamily

object Fonts {
    fun getFontFamily(appFont: AppFont, context: Context): FontFamily {
        return FontFamily(toPlatformFont(appFont, null, context) as Typeface)
    }
}