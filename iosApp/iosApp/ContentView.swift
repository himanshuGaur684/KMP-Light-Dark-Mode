import SwiftUI
import Shared

struct ContentView: View {

    var body: some View {
        VStack {
            Text("This is my center text")
                .font(AppFontOutfitBold().font(size: 42))
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .top)
        .padding()
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
