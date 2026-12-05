package com.app.anchor

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun Navigation(
    viewModel: AnchorViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
){
    NavHost(navController = navController, startDestination = Screen.HomeScreen.route){

        composable(Screen.HomeScreen.route){
            HomeScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            Screen.AddEditScreen.route + "?id={id}",
            arguments = listOf(
                navArgument("id"){
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ){
            val id = it.arguments?.getString("id") ?: ""
            AddEditScreen(id = id, viewModel = viewModel, navController = navController)
        }
    }
}
