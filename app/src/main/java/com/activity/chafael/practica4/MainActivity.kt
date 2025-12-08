package com.activity.chafael.practica4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.activity.chafael.practica4.data.local.MovieDatabase
import com.activity.chafael.practica4.ui.navigation.MovieAppNavigation
import com.activity.chafael.practica4.ui.theme.MovieAppTheme

class MainActivity : ComponentActivity() {
    private val API_KEY = "88992c24"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = MovieDatabase.getDatabase(applicationContext)

        setContent {
            MovieAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MovieAppNavigation(
                        database = database,
                        apiKey = API_KEY
                    )
                }
            }
        }
    }
}