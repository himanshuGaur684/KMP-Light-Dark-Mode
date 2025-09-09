package dev.himanshu.kmptheme.theme

sealed interface AppFont {
    data object OutfitBold : AppFont
    data object OutfitBlack : AppFont
    data object OutfitExtraBold : AppFont
    data object OutfitExtraLight : AppFont
    data object OutfitLight : AppFont
    data object OutfitMedium : AppFont
    data object OutfitRegular : AppFont
    data object OutfitSemiBold : AppFont
    data object OutfitThin : AppFont
}