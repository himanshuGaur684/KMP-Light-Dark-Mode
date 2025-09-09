package dev.himanshu.kmptheme.theme



object DarkMaterialColors : MaterialThemeColorPalette {

    override val primary: AppColor = AppColor(0xFFD0BCFF)
    override val onPrimary: AppColor = AppColor(0xFF381E72)
    override val primaryContainer: AppColor = AppColor(0xFF4F378B)
    override val onPrimaryContainer: AppColor = AppColor(0xFFEADDFF)
    override val inversePrimary: AppColor = AppColor(0xFF6750A4)

    override val secondary: AppColor = AppColor(0xFFCCC2DC)
    override val onSecondary: AppColor = AppColor(0xFF332D41)
    override val secondaryContainer: AppColor = AppColor(0xFF4A4458)
    override val onSecondaryContainer: AppColor = AppColor(0xFFE8DEF8)

    override val tertiary: AppColor = AppColor(0xFFEFB8C8)
    override val onTertiary: AppColor = AppColor(0xFF492532)
    override val tertiaryContainer: AppColor = AppColor(0xFF633B48)
    override val onTertiaryContainer: AppColor = AppColor(0xFFFFD8E4)

    override val background: AppColor = AppColor(0xFF1C1B1F)
    override val onBackground: AppColor = AppColor(0xFFE6E1E5)

    override val surface: AppColor = AppColor(0xFF1C1B1F)
    override val onSurface: AppColor = AppColor(0xFFE6E1E5)

    override val surfaceVariant: AppColor = AppColor(0xFF49454F)
    override val onSurfaceVariant: AppColor = AppColor(0xFFCAC4D0)

    override val surfaceTint: AppColor = primary

    override val inverseSurface: AppColor = AppColor(0xFFE6E1E5)
    override val inverseOnSurface: AppColor = AppColor(0xFF313033)

    override val error: AppColor = AppColor(0xFFF2B8B5)
    override val onError: AppColor = AppColor(0xFF601410)
    override val errorContainer: AppColor = AppColor(0xFF8C1D18)
    override val onErrorContainer: AppColor = AppColor(0xFFF9DEDC)

    override val outline: AppColor = AppColor(0xFF938F99)
    override val outlineVariant: AppColor = AppColor(0xFF49454F)

    override val scrim: AppColor = AppColor(0xFF000000)

    // Surface Containers (Material3 tonal roles)
    override val surfaceBright: AppColor = AppColor(0xFF3B383E)
    override val surfaceDim: AppColor = AppColor(0xFF141218)
    override val surfaceContainer: AppColor = AppColor(0xFF211F26)
    override val surfaceContainerHigh: AppColor = AppColor(0xFF2B2930)
    override val surfaceContainerHighest: AppColor = AppColor(0xFF36343B)
    override val surfaceContainerLow: AppColor = AppColor(0xFF1D1B20)
    override val surfaceContainerLowest: AppColor = AppColor(0xFF0F0D13)
}
