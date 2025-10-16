package com.example.catfactssharedviewmodel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.catfactssharedviewmodel.catfact.CatFactScreenViewModel
import com.example.catfactssharedviewmodel.catfact.CatFactScreenViewModelState
import org.koin.androidx.compose.koinViewModel

@Composable
fun CatFactScreen(
    modifier: Modifier = Modifier,
    viewModel: CatFactScreenViewModel = koinViewModel()
) {
    val viewState by viewModel.state.collectAsStateWithLifecycle()


    CatFactScreen(
        modifier = modifier,
        viewState = viewState,
        onCatFactClick = {viewModel.fetchCatFact()}
    )
}

@Composable
private fun CatFactScreen(
    // ...
    onCatFactClick: () -> Unit,
    viewState: CatFactScreenViewModelState,
    modifier: Modifier
) {
    Column(
        modifier = modifier.statusBarsPadding()
    ) {
        Button(
            onClick = onCatFactClick,
        ) {
            Text(text = "New Cat Fact")
        }
        Text(
            text = viewState.catFact?.fact.orEmpty(),
        )
    }


}

@Preview(showSystemUi = true)
@Composable
private fun Preview() {
    CatFactScreen()
}
