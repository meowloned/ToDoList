package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todolist.presentation.ui.screen.ListScreen
import com.example.todolist.presentation.ui.screen.DetailScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun NavGraph(viewModel: TodoViewModel,
             navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "listScreen"
    ) {
        composable("listScreen") {
            ListScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable("detailScreen") {
            DetailScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
    }
}