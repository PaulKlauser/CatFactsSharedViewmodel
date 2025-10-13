package com.example.catfactssharedviewmodel

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.catfactssharedviewmodel.catfact.CatFactScreenViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun CatFactScreen(
    modifier: Modifier = Modifier,
    viewModel: CatFactScreenViewModel = koinViewModel()
) {
    CatFactScreen(
        modifier = modifier
    )
}

@Composable
private fun CatFactScreen(
    // ...
    modifier: Modifier = Modifier
) {

}

@Preview(showSystemUi = true)
@Composable
private fun Preview() {
    CatFactScreen()
}
