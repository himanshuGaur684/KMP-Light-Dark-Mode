package dev.himanshu.kmptheme.theme

object KMPTheme {

    fun getPalette(): MaterialThemeColorPalette {
        return if (isDarkMode()) {
            DarkMaterialColors
        } else {
            LightMaterialColors
        }
    }

}