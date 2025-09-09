package dev.himanshu.kmptheme.theme

typealias PlatformFont = Any

expect fun toPlatformFont(appFont: AppFont, size: Float?, context: Any? = null): PlatformFont