package com.example.userauthenticationapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.userauthenticationapp.data.UserDao
import com.example.userauthenticationapp.screens.HomeScreen
import com.example.userauthenticationapp.screens.LoginScreen
import com.example.userauthenticationapp.screens.RegisterScreen

@Composable
fun Navigation(userDao: UserDao) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController, userDao)
        }

        composable("register") {
            RegisterScreen(navController, userDao)
        }

        composable("home/{username}") { backStackEntry ->

            val username =
                backStackEntry.arguments?.getString("username") ?: ""

            HomeScreen(navController, username)
        }
    }
}