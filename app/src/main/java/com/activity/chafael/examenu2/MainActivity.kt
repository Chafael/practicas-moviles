package com.activity.chafael.examenu2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.activity.chafael.examenu2.navigation.AppNavigation
import com.activity.chafael.examenu2.ui.theme.ExamenU2Theme
import com.activity.chafael.examenu2.viewmodel.ThemeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MainApp()
        }
    }
}

@Composable
fun MainApp() {
    val themeViewModel: ThemeViewModel = viewModel()
    val isDarkMode by themeViewModel.isDarkMode.collectAsState()

    ExamenU2Theme(darkTheme = isDarkMode) {
        AppNavigation()
    }
}