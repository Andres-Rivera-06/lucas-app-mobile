package com.example.lucas

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lucas.domain.model.Transfer
import com.example.lucas.presentation.home.ShowHome
import com.example.lucas.presentation.login.ShowLogin

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            ShowLogin(
                onLoginSuccess = { userId ->
                    navController.navigate("home/$userId") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("home/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""

            val transfers = listOf(
                Transfer("t1", userId, "cuenta-2", "50.000", "Hoy"),
                Transfer("t2", "cuenta-2", userId, "120.000", "Ayer")
            )

            ShowHome(
                navController = navController,
            )
        }
    }
}
