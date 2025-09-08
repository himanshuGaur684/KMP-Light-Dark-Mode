package dev.himanshu.kmptheme.theme

import android.content.res.Configuration
import android.content.res.Resources
import androidx.compose.runtime.Composable

actual fun isDarkMode(): Boolean {
    val uiMode = Resources.getSystem().configuration.uiMode
    return (uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

}