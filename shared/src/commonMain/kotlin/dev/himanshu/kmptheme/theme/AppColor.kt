package dev.himanshu.kmptheme.theme

expect class AppColor(hex: Long) : PlatformColor {
    override fun toHex(): Long
}
