package com.activity.chafael.practica4.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.activity.chafael.practica4.data.local.MovieDatabase
import com.activity.chafael.practica4.data.remote.ApiService
import com.activity.chafael.practica4.data.repository.MovieRepository
import com.activity.chafael.practica4.ui.screens.details.DetailsScreen
import com.activity.chafael.practica4.ui.screens.details.DetailsViewModel
import com.activity.chafael.practica4.ui.screens.favorites.FavoritesScreen
import com.activity.chafael.practica4.ui.screens.favorites.FavoritesViewModel
import com.activity.chafael.practica4.ui.screens.loading.LoadingScreen
import com.activity.chafael.practica4.ui.screens.search.SearchScreen
import com.activity.chafael.practica4.ui.screens.search.SearchViewModel
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

sealed class Screen(val route: String) {
    object Loading : Screen("loading")
    object Search : Screen("search")
    object Details : Screen("details/{movieId}") {
        fun createRoute(movieId: String) = "details/$movieId"
    }
    object Favorites : Screen("favorites")
}

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    object Search : BottomNavItem(Screen.Search.route, "Buscar", Icons.Default.Search)
    object Favorites : BottomNavItem(Screen.Favorites.route, "Favoritos", Icons.Default.Favorite)
}

@Composable
fun MovieAppNavigation(
    database: MovieDatabase,
    apiKey: String
) {
    val navController = rememberNavController()
    var showBottomBar by remember { mutableStateOf(false) }

    // Crear instancia de Retrofit
    val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    val retrofit = Retrofit.Builder()
        .baseUrl("https://www.omdbapi.com/")
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService = retrofit.create(ApiService::class.java)
    val repository = MovieRepository(apiService, database.movieDao(), apiKey)

    // ViewModels
    val searchViewModel = remember { SearchViewModel(repository) }
    val detailsViewModel = remember { DetailsViewModel(repository) }
    val favoritesViewModel = remember { FavoritesViewModel(repository) }

    // Observar cambios en la navegación para mostrar/ocultar bottom bar
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    LaunchedEffect(currentDestination) {
        showBottomBar = currentDestination?.route in listOf(
            Screen.Search.route,
            Screen.Favorites.route
        )
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    val items = listOf(
                        BottomNavItem.Search,
                        BottomNavItem.Favorites
                    )

                    items.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.title) },
                            label = { Text(item.title) },
                            selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Loading.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Loading Screen
            composable(Screen.Loading.route) {
                LoadingScreen(
                    onLoadingComplete = {
                        navController.navigate(Screen.Search.route) {
                            popUpTo(Screen.Loading.route) { inclusive = true }
                        }
                    }
                )
            }

            // Search Screen
            composable(Screen.Search.route) {
                SearchScreen(
                    viewModel = searchViewModel,
                    onMovieClick = { movieId ->
                        navController.navigate(Screen.Details.createRoute(movieId))
                    }
                )
            }

            // Details Screen
            composable(
                route = Screen.Details.route,
                arguments = listOf(
                    navArgument("movieId") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val movieId = backStackEntry.arguments?.getString("movieId") ?: return@composable
                DetailsScreen(
                    movieId = movieId,
                    viewModel = detailsViewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            // Favorites Screen
            composable(Screen.Favorites.route) {
                FavoritesScreen(
                    viewModel = favoritesViewModel,
                    onMovieClick = { movieId ->
                        navController.navigate(Screen.Details.createRoute(movieId))
                    }
                )
            }
        }
    }
}