package dev.himanshu.kmptheme

import android.content.Context
import android.graphics.Typeface
import androidx.core.content.res.ResourcesCompat
import dev.himanshu.kmptheme.theme.AppFont
import dev.himanshu.kmptheme.theme.androidFontProvider

fun initFontProvider() {
    androidFontProvider = createAndroidFontProvider()
}

private fun createAndroidFontProvider(): (Context, AppFont) -> Typeface? =
    { context: Context, font: AppFont ->
        val resId = when (font) {
            AppFont.OutfitBlack -> R.font.outfit_black
            AppFont.OutfitBold -> R.font.outfit_black
            AppFont.OutfitExtraBold -> R.font.outfit_extra_bold
            AppFont.OutfitExtraLight -> R.font.outfit_extra_light
            AppFont.OutfitLight -> R.font.outfit_light
            AppFont.OutfitMedium -> R.font.outfit_medium
            AppFont.OutfitRegular -> R.font.outfit_regular
            AppFont.OutfitSemiBold -> R.font.outfit_semi_bold
            AppFont.OutfitThin -> R.font.outfit_thin
        }
        ResourcesCompat.getFont(context, resId)
    }
