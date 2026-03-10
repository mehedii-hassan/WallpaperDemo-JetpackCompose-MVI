package com.example.wallpaperdemocompose.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import com.example.wallpaperdemocompose.R
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.airbnb.lottie.compose.*
import com.example.wallpaperdemocompose.ui.theme.SplashBG

@Composable
fun SplashScreen(
    onAnimationFinished: () -> Unit
) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.cycle))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = 1, // play only once
        speed = 1.0f,
        restartOnPlay = false,
        isPlaying = true
    )

    // Check if animation finished
    LaunchedEffect(progress) {
        if (progress == 1f) {
            onAnimationFinished()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
            .background(SplashBG),
        contentAlignment = Alignment.Center
    ) {
        LottieAnimation(
            composition = composition,
            progress = progress
        )
    }
}


@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen({})
}