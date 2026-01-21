package com.example.greetingcard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DetailScreenArticle(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Top,
        modifier = modifier.fillMaxSize()
    ) {
        BannerImage(modifier = Modifier.fillMaxWidth())
        Title(text = stringResource(R.string.title_Text), modifier = Modifier.fillMaxWidth())
        TestDescription(
            text = stringResource(R.string.description),
            modifier = Modifier.fillMaxWidth()
        )
        TestDescription(
            text = stringResource(R.string.LongText), modifier = Modifier.fillMaxWidth()
        )
    }

}

@Composable
fun BannerImage(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)
    Box(modifier = modifier) {
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            contentScale = ContentScale.Crop

        )
    }
}

@Composable
fun Title(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        fontSize = 24.sp,
        textAlign = TextAlign.Start,
        modifier = modifier.padding(16.dp)
    )
}


@Composable
fun TestDescription(text: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.SpaceAround,
        modifier = modifier.padding(16.dp)
    ) {
        Text(
            text = text,
            textAlign = TextAlign.Justify,
            fontSize = 16.sp,
            modifier = Modifier.fillMaxWidth()

        )
    }
}
