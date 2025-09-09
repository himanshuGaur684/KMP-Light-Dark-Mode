//
//  Font+Ext.swift
//  iosApp
//
//  Created by Himanshu Gaur on 10/09/25.
//

import Shared
import SwiftUI

extension AppFont{
    func font(size:Float ) -> Font{
        let font =  Fonts.shared.getUIFont(appFont: self, size: size)
        return Font(font)
    }
}


