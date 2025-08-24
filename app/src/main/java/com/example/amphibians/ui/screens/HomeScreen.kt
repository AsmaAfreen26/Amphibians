package com.example.amphibians.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.amphibians.R
import com.example.amphibians.model.Amphibian
import com.example.amphibians.ui.theme.AmphibiansTheme

@Composable
fun HomeScreen(
    amphibiansUiState: AmphibiansUiState,
    retryButton: ()->Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
){
    when(amphibiansUiState){
        is AmphibiansUiState.Loading -> LoadingScreen()
        is AmphibiansUiState.Success -> ResultScreen(information = amphibiansUiState.information,modifier = modifier.fillMaxSize())
        is AmphibiansUiState.Error -> ErrorScreen(retryButton = { retryButton() })
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier){
    Image(
        painter = painterResource(R.drawable.loading_svg),
        contentDescription = stringResource(R.string.loading),
        modifier = modifier.size(50.dp)
    )
}
@Composable
fun ResultScreen(
    modifier: Modifier = Modifier,
    information: List<Amphibian>,
    contentPadding: PaddingValues = PaddingValues(0.dp)
){
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        items(items = information){amphibian->
            AmphibianCard(modifier = modifier.padding(4.dp).fillMaxWidth(),
                amphibian = amphibian)
        }
    }
}

@Composable
fun AmphibianCard(
    modifier: Modifier = Modifier,
    amphibian: Amphibian
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp).fillMaxWidth()
        ) {
            Text(text = "${amphibian.name} (${amphibian.type})")
            AsyncImage(
                model = ImageRequest.Builder(context = LocalContext.current)
                    .data(amphibian.imgSrc)
                    .crossfade(true)
                    .placeholder(R.drawable.loading_image)
                    .error(R.drawable.falied_loading)
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = modifier.fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .aspectRatio(1.5f)
            )
            Text(text = amphibian.description)
        }
    }
}

@Composable
fun ErrorScreen(
    modifier: Modifier = Modifier,
    retryButton: ()-> Unit
){
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            modifier = modifier.size(100.dp),
            painter = painterResource(R.drawable.falied_loading),
            contentDescription = null,
            contentScale = ContentScale.Fit
        )
        Text(text = stringResource(R.string.error_loading),
            modifier = modifier.padding(8.dp))
        Button(onClick = retryButton,
            modifier = modifier.padding(8.dp)){
            Text(text = stringResource(R.string.retry))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoadingScreenPreview() {
    AmphibiansTheme {
        LoadingScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun ResultScreenPreview() {
    AmphibiansTheme {
        val mockData = List(10) {
            Amphibian("$it", "", "","")
        }
        ResultScreen(information = mockData)
    }
}
@Preview(showBackground = true)
@Composable
fun AmphibianCardPreview() {
    AmphibiansTheme {
        AmphibianCard(amphibian = Amphibian("test", "test", "test", "test"))
    }
}