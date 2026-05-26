package com.example.task6module6.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.task6module6.presentation.screens.PrizeDetailScreen
import com.example.task6module6.presentation.screens.PrizeListScreen

sealed class Screen(val route: String) {
    object List : Screen("list")
    object Detail : Screen("detail/{prizeId}") {
        fun createRoute(id: Int) = "detail/$id"
    }
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.List.route) {
        composable(Screen.List.route) {
            PrizeListScreen(onPrizeClick = { navController.navigate(Screen.Detail.createRoute(it)) })
        }
        composable(
            Screen.Detail.route,
            arguments = listOf(navArgument("prizeId") { type = NavType.IntType })
        ) {
            PrizeDetailScreen(onBack = { navController.popBackStack() })
        }
    }
}
