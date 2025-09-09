package dev.himanshu.kmptheme.theme

import android.content.Context
import android.graphics.Typeface


lateinit var androidFontProvider: (Context, AppFont) -> Typeface?

actual fun toPlatformFont(appFont: AppFont, size: Float?, context: Any?): PlatformFont {
    check(context is Context)
    return androidFontProvider(context, appFont) ?: error("Font not found for $appFont")
}

