import SwiftUI
import Shared

struct CatFactScreen: View {
    @EnvironmentObject var viewModelStoreOwner: IOSViewModelStoreOwner
    
    var body: some View {
        let viewModel: CatFactScreenViewModel = viewModelStoreOwner.viewModel(
            factory: CatFactScreenViewModelFactory().factory
        )
    }
}

struct CatFactScreenContent: View {
    var body: some View {
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        CatFactScreenContent()
    }
}
