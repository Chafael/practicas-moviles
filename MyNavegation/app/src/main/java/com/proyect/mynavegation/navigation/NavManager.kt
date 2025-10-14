package com.proyect.mynavegation.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavManager(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "Home"
    ){
        composable(route= "Home"){
            HomeView()
        }
    }
}
