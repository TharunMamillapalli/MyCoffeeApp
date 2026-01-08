package com.example.mycoffeeapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.mycoffeeapp.presentation.screens.cartscreen.CartScreen
import com.example.mycoffeeapp.presentation.screens.detailsscreen.DetailsScreen
import com.example.mycoffeeapp.presentation.screens.favoritesscreen.FavoritesScreen
import com.example.mycoffeeapp.presentation.screens.homescreen.HomeScreen
import com.example.mycoffeeapp.presentation.screens.profilescreen.ProfileScreen
import com.example.mycoffeeapp.presentation.screens.welcomescreen.WelcomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.WelcomeScreen) {
        composable<Routes.WelcomeScreen> {
            WelcomeScreen(navController=navController)
        }
        composable<Routes.HomeScreen>{
            HomeScreen(navController=navController)
        }
        composable <Routes.DetailsScreen>{backStackEntry->
            val args=backStackEntry.toRoute<Routes.DetailsScreen>()
            DetailsScreen(productId = args.productId,navController=navController)
        }
        composable <Routes.CartScreen>{
            CartScreen(navController=navController)
        }
        composable<Routes.FavoritesScreen> {
            FavoritesScreen(navController=navController)
        }
        composable<Routes.ProfileScreen> {
            ProfileScreen(navController=navController)
        }

    }

}