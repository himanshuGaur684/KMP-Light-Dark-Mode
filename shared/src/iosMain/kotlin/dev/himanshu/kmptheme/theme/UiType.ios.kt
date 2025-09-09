package dev.himanshu.kmptheme.theme

import platform.UIKit.UIScreen
import platform.UIKit.UIUserInterfaceStyle

actual fun isDarkMode(): Boolean {
    return UIScreen.mainScreen.traitCollection.userInterfaceStyle == UIUserInterfaceStyle.UIUserInterfaceStyleDark
}