package com.samsung.uni6_3.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.samsung.uni6_3.MyApplication
import com.samsung.uni6_3.presentation.ViewModelFactory
import com.samsung.uni6_3.presentation.login.LoginScreen
import com.samsung.uni6_3.presentation.login.LoginViewModel
import com.samsung.uni6_3.presentation.user_detail.UserDetailScreen
import com.samsung.uni6_3.presentation.user_detail.UserDetailViewModel
import com.samsung.uni6_3.presentation.users.UsersListScreen
import com.samsung.uni6_3.presentation.users.UsersListViewModel

@Composable
fun AppNavGraph(application: MyApplication) {
    val navController = rememberNavController()
    val factory = ViewModelFactory(
        application.container.authRepository,
        application.container.userRepository
    )

    // We can observe the token to skip login if already logged in, but let's just
    // show login as start destination and check token inside it or in NavGraph.
    val startDestination = "login"

    NavHost(navController = navController, startDestination = startDestination) {
        composable("login") {
            val viewModel: LoginViewModel = viewModel(factory = factory)

            // Checking if user is already logged in
            val authToken by application.container.authRepository.getAuthToken().collectAsState(initial = "")
            LaunchedEffect(authToken) {
                if (authToken != null && authToken!!.isNotEmpty()) {
                    if (navController.currentDestination?.route == "login") {
                        navController.navigate("users") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }
            }

            LoginScreen(
                viewModel = viewModel,
                onNavigateToUsers = {
                    if (navController.currentDestination?.route == "login") {
                        navController.navigate("users") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }
            )
        }
        composable("users") {
            val viewModel: UsersListViewModel = viewModel(factory = factory)
            UsersListScreen(
                viewModel = viewModel,
                onUserClick = { userId ->
                    navController.navigate("user_detail/$userId")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(
            route = "user_detail/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.IntType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("userId") ?: return@composable
            val viewModel: UserDetailViewModel = viewModel(factory = factory)
            UserDetailScreen(
                userId = userId,
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
