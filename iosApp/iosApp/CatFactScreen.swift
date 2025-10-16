import SwiftUI
import Shared

struct CatFactScreen: View {
    @EnvironmentObject var viewModelStoreOwner: IOSViewModelStoreOwner
    
    var body: some View {
        let viewModel: CatFactScreenViewModel = viewModelStoreOwner.viewModel(
            factory: CatFactScreenViewModelFactory().factory
        )
        
        Observing(viewModel.state){ state in
            CatFactView(state: state) {
                viewModel.fetchCatFact()
            }
        }
    }
}

struct CatFactView: View {
    @State var state: CatFactScreenViewModelState
    @State var isHidden: Bool = true
    var onClick: (() -> Void)?
    
    var body: some View {
        VStack{
            Button("Get Fact"){
                //
                isHidden.toggle()
            }
            if !isHidden {
                Text(state.catFact?.fact ?? "no fact")
            }
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        CatFactView(state: CatFactScreenViewModelState(catFact: CatFact(fact: "Cat fur is so soft!")), onClick: nil)
    }
}
