package dev.himanshu.kmptheme.theme

import platform.UIKit.UIFont

private const val OUTFIT_BLACK = "Outfit-Black"
private const val OUTFIT_BOLD = "Outfit-Bold"
private const val OUTFIT_EXTRA_BOLD = "Outfit-ExtraBold"
private const val OUTFIT_EXTRA_LIGHT = "Outfit-ExtraLight"
private const val OUTFIT_LIGHT = "Outfit-Light"
private const val OUTFIT_MEDIUM = "Outfit-Medium"
private const val OUTFIT_REGULAR = "Outfit-Regular"
private const val OUTFIT_SEMI_BOLD = "Outfit-SemiBold"
private const val OUTFIT_THIN = "Outfit-Thin"

actual fun toPlatformFont(
    appFont: AppFont,
    size: Float?,
    context: Any?
): PlatformFont {
    val fontName = when (appFont) {
        AppFont.OutfitBlack -> OUTFIT_BLACK
        AppFont.OutfitBold -> OUTFIT_BOLD
        AppFont.OutfitExtraBold -> OUTFIT_EXTRA_BOLD
        AppFont.OutfitExtraLight -> OUTFIT_EXTRA_LIGHT
        AppFont.OutfitLight -> OUTFIT_LIGHT
        AppFont.OutfitMedium -> OUTFIT_MEDIUM
        AppFont.OutfitRegular -> OUTFIT_REGULAR
        AppFont.OutfitSemiBold -> OUTFIT_SEMI_BOLD
        AppFont.OutfitThin -> OUTFIT_THIN
    }
    return UIFont.fontWithName(fontName, requireNotNull(size).toDouble())
        ?: error("Font not found for $appFont")
}