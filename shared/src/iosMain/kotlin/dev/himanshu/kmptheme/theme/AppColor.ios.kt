package dev.himanshu.kmptheme.theme

import platform.UIKit.UIColor

actual class AppColor actual constructor(private val hex: Long) :
    PlatformColor {
    actual override fun toHex(): Long {
        return hex
    }

    fun toUiColor(): UIColor {
        return UIColor(
            red = ((hex shr 16) and 0xFF).toDouble() / 255.0,
            green = ((hex shr 8) and 0xFF).toDouble() / 255.0,
            blue = (hex and 0xFF).toDouble() / 255.0,
            alpha = ((hex shr 24) and 0xFF).toDouble() / 255.0
        )
    }

}