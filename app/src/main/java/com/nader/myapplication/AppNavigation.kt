package com.nader.myapplication


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        composable("welcome") {
            WelcomeScreen(
                onGoToUse = {
                    navController.navigate("cart")
                },
                onContact = {
                    navController.navigate("contact")
                }
            )
        }

        composable("cart") {
            CartScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("contact") {
            ContactScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
