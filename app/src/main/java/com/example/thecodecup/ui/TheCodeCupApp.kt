package com.example.thecodecup.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.example.thecodecup.TheCodeCupApplication
import com.example.thecodecup.ui.theme.TheCodeCupTheme

@Composable
fun TheCodeCupApp() {
    val app = LocalContext.current.applicationContext as TheCodeCupApplication
    TheCodeCupTheme {
        MainScaffold(appContainer = app.container)
    }
}
