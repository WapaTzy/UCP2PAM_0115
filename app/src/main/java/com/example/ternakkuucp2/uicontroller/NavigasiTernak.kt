package com.example.ternakkuucp2.uicontroller

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakkuucp2.view.*
import com.example.ternakkuucp2.viewmodel.PenyediaViewModel
import com.example.ternakkuucp2.viewmodel.TernakViewModel

object DestinasiLogin {
    const val route = "login"
}

object DestinasiRegister {
    const val route = "register"
}

object DestinasiHome {
    const val route = "home"
}

object DestinasiEntry {
    const val route = "entry"
}

object DestinasiDetail {
    const val route = "detail"
    const val itemIdArg = "idHewan"
    const val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEdit {
    const val route = "edit"
    const val itemIdArg = "idHewan"
    const val routeWithArgs = "$route/{$itemIdArg}"
}

@Composable
fun NavigasiTernak(

    ternakViewModel: TernakViewModel =
        viewModel(factory = PenyediaViewModel.Factory)

) {

    val navController = rememberNavController()

    val startDestination = remember {

        if (ternakViewModel.isLoggedIn)
            DestinasiHome.route
        else
            DestinasiLogin.route
    }

    LaunchedEffect(ternakViewModel.isLoggedIn) {

        if (!ternakViewModel.isLoggedIn) {

            val currentRoute =
                navController.currentDestination?.route

            if (
                currentRoute != null &&
                currentRoute != DestinasiLogin.route &&
                currentRoute != DestinasiRegister.route
            ) {

                navController.navigate(DestinasiLogin.route) {

                    popUpTo(navController.graph.id) {
                        inclusive = true
                    }

                    launchSingleTop = true
                }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable(DestinasiLogin.route) {

            LoginScreen(
                viewModel = ternakViewModel,

                onLoginSuccess = {

                    navController.navigate(DestinasiHome.route) {

                        popUpTo(DestinasiLogin.route) {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                },

                navigateToRegister = {

                    navController.navigate(
                        DestinasiRegister.route
                    )
                }
            )
        }

        composable(DestinasiRegister.route) {

            RegisterScreen(
                viewModel = ternakViewModel,

                navigateBack = {

                    ternakViewModel.clearError()
                    navController.popBackStack()
                }
            )
        }

        composable(DestinasiHome.route) {

            HomeScreen(
                viewModel = ternakViewModel,

                navigateToEntry = {

                    ternakViewModel.clearError()

                    navController.navigate(
                        DestinasiEntry.route
                    )
                },

                navigateToDetail = { id ->

                    navController.navigate(
                        "${DestinasiDetail.route}/$id"
                    )
                },

                onLogout = {

                    navController.navigate(
                        DestinasiLogin.route
                    ) {

                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        composable(DestinasiEntry.route) {

            EntryScreen(
                viewModel = ternakViewModel,

                navigateBack = {
                    ternakViewModel.clearError()
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = DestinasiDetail.routeWithArgs,

            arguments = listOf(

                navArgument(
                    DestinasiDetail.itemIdArg
                ) {
                    type = NavType.IntType
                }
            )

        ) { backStackEntry ->

            val id = backStackEntry.arguments
                ?.getInt(DestinasiDetail.itemIdArg)
                ?: 0

            DetailScreen(
                id = id,
                viewModel = ternakViewModel,

                navigateBack = {
                    ternakViewModel.clearError()
                    navController.popBackStack()
                },

                navigateToEdit = { itemId ->

                    ternakViewModel.clearError()

                    navController.navigate(
                        "${DestinasiEdit.route}/$itemId"
                    )
                }
            )
        }

        composable(
            route = DestinasiEdit.routeWithArgs,

            arguments = listOf(

                navArgument(
                    DestinasiEdit.itemIdArg
                ) {
                    type = NavType.IntType
                }
            )

        ) { backStackEntry ->

            val id = backStackEntry.arguments
                ?.getInt(DestinasiEdit.itemIdArg)
                ?: 0

            EditScreen(
                id = id,
                viewModel = ternakViewModel,

                navigateBack = {
                    ternakViewModel.clearError()
                    navController.popBackStack()
                }
            )
        }
    }
}