import SwiftUI
import Shared

struct ContentView: View {
    var body: some View {
        VStack {
            Text("This is my center text")
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .top)
        .background(KmpThemeColor.shared.getPalette().primaryContainer.toColor())
        .padding()
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
