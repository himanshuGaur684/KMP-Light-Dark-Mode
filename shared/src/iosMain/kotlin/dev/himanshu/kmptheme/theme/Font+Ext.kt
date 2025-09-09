package dev.himanshu.kmptheme.theme

import platform.UIKit.UIFont

object Fonts {
    fun getUIFont(appFont: AppFont, size: Float): UIFont {
        return toPlatformFont(appFont, size, null) as UIFont
    }
}