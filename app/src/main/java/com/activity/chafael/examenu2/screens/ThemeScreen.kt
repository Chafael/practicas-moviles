package com.activity.chafael.examenu2.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.activity.chafael.examenu2.viewmodel.ThemeViewModel

@Composable
fun ThemeScreen(
    onBack: () -> Unit,
    viewModel: ThemeViewModel = viewModel()
) {
    val isDarkMode by viewModel.isDarkMode.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(onClick = onBack) {
                Text("← Volver")
            }

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = if (isDarkMode) "🌙" else "☀️",
                fontSize = 80.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = if (isDarkMode) "Modo Oscuro" else "Modo Claro",
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { viewModel.toggleTheme(!isDarkMode) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cambiar Tema")
            }
        }
    }
}