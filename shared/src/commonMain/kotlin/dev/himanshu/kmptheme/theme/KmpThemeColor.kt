package dev.himanshu.kmptheme.theme

object KmpThemeColor {
    fun getPalette(): MaterialThemeColorPalette {
        return if (isDarkMode()) {
            DarkMaterialColors
        } else {
            LightMaterialColors
        }
    }
}