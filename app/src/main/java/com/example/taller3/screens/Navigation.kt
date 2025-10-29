package com.example.taller3.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Ingreso"
    ) {
        composable(route = "Ingreso") {
            LoginScreen(navController)
        }
        composable(route = "Registro") {
            SignupScreen(navController)
        }
    }
}