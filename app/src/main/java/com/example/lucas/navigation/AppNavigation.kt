package com.example.lucas.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lucas.presentation.home.ShowHome
import com.example.lucas.presentation.login.ShowLogin
import com.example.lucas.presentation.profile.ShowProfile
import com.example.lucas.presentation.register.ShowRegister
import com.example.lucas.presentation.transfer.ShowTransfer
import com.example.lucas.presentation.transfers.ShowTransfers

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
                },
                onRegisterClick = { navController.navigate("register") }
            )
        }

        composable("register") {
            ShowRegister(
                onRegisterSuccess = { userId ->
                    navController.navigate("home/$userId") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onBackToLogin = { navController.popBackStack() }
            )
        }

        composable("home/{userId}") {
            ShowHome(
                navController = navController,
            )
        }

        composable("transfers/{accountId}") {
            ShowTransfers(
                navController = navController
            )
        }

        composable("profile/{userId}") {
            ShowProfile(
                navController = navController
            )
        }

        composable("transfer/{userId}") {
            ShowTransfer(
                navController = navController
            )
        }


    }
}
