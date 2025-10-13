import SwiftUI
import Shared

struct CatFactScreen: View {
    @EnvironmentObject var viewModelStoreOwner: IOSViewModelStoreOwner
    
    var body: some View {
        let viewModel: CatFactScreenViewModel = viewModelStoreOwner.viewModel(
            factory: CatFactScreenViewModelFactory().factory
        )
        
        Observing(viewModel.viewState) { viewState in
            CatFactScreenContent(
                viewState: viewState,
                onFetchCatFact: viewModel.fetchCatFact
            )
        }
    }
}

struct CatFactScreenContent: View {
    let viewState: CatFactScreenViewState
    let onFetchCatFact: () -> Void

    var body: some View {
        VStack {
            Button("Load cat fact", action: onFetchCatFact)
            Text(viewState.catFact?.fact ?? "")
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        CatFactScreenContent(
            viewState: CatFactScreenViewState(
                catFact: CatFact(fact: "Cats are neat")
            ),
            onFetchCatFact: {}
        )
    }
}
