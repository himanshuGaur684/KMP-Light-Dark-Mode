//
//  Color+Ext.swift
//  iosApp
//
//  Created by Himanshu Gaur on 06/09/25.
//

import Shared
import SwiftUI

extension AppColor{
    
    func toColor() -> Color{
        Color(uiColor: self.toUiColor())
    }
}
