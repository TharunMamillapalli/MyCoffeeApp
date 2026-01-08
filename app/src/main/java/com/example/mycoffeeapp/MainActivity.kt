package com.example.mycoffeeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.mycoffeeapp.presentation.navigation.NavGraph
import com.example.mycoffeeapp.presentation.screens.cartscreen.CartScreen
import com.example.mycoffeeapp.presentation.screens.favoritesscreen.FavoritesScreen
import com.example.mycoffeeapp.presentation.screens.welcomescreen.WelcomeScreen
import com.example.mycoffeeapp.presentation.theme.MyCoffeeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCoffeeAppTheme {
                NavGraph()
            }
        }
    }
}

