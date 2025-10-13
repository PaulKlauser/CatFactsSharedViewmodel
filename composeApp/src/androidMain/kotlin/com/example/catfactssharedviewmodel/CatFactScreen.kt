package com.example.catfactssharedviewmodel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.catfactssharedviewmodel.catfact.CatFact
import com.example.catfactssharedviewmodel.catfact.CatFactScreenViewModel
import com.example.catfactssharedviewmodel.catfact.CatFactScreenViewState
import org.koin.androidx.compose.koinViewModel

@Composable
fun CatFactScreen(
    modifier: Modifier = Modifier,
    viewModel: CatFactScreenViewModel = koinViewModel()
) {
    val viewState by viewModel.viewState.collectAsStateWithLifecycle()
    CatFactScreen(
        viewState = viewState,
        onLoadCatFactClick = viewModel::fetchCatFact,
        modifier = modifier
    )
}

@Composable
private fun CatFactScreen(
    viewState: CatFactScreenViewState,
    onLoadCatFactClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(modifier = modifier) {
        Column(modifier = Modifier.padding(it)) {
            Button(onClick = onLoadCatFactClick) {
                Text("Load cat fact")
            }
            Text(viewState.catFact?.fact.orEmpty())
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun Preview() {
    CatFactScreen(
        viewState = CatFactScreenViewState(
            catFact = CatFact(
                fact = "Cat's are neat"
            )
        ),
        onLoadCatFactClick = {}
    )
}
