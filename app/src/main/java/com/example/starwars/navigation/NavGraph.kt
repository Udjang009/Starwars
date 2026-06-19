package com.example.starwars.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.starwars.ui.screens.*
import com.example.starwars.viewmodel.PersonViewModel

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val vm: PersonViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                navController = navController,
                viewModel = vm
            )
        }

        composable(
            "detail/{index}",
            enterTransition = { fadeIn() },
            exitTransition = { fadeOut() }
        ) { backStack ->
            val index = backStack.arguments?.getString("index")?.toIntOrNull()

            val person = index?.let {
                vm.people.getOrNull(it)
            }

            if (person != null) {
                DetailScreen(
                    person = person,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}