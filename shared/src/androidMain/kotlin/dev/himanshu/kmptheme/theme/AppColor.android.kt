package dev.himanshu.kmptheme.theme

import androidx.compose.ui.graphics.Color

actual class AppColor actual constructor(private val hex: Long) :
    PlatformColor {
    actual override fun toHex(): Long {
        return hex
    }

    fun toColor(): Color {
        return Color(hex.toInt())
    }

}