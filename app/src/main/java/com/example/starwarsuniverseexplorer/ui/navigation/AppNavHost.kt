package com.example.starwarsuniverseexplorer.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.starwarsuniverseexplorer.ui.screens.HomeScreen
import com.example.starwarsuniverseexplorer.ui.screens.PeopleScreen
import com.example.starwarsuniverseexplorer.viewmodel.PeopleViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.starwarsuniverseexplorer.viewmodel.PersonDetailViewModel
import com.example.starwarsuniverseexplorer.ui.screens.PersonDetailScreen
import com.example.starwarsuniverseexplorer.viewmodel.FilmsViewModel
import com.example.starwarsuniverseexplorer.ui.screens.FilmsScreen
import com.example.starwarsuniverseexplorer.viewmodel.FilmDetailViewModel
import com.example.starwarsuniverseexplorer.ui.screens.FilmDetailScreen
import com.example.starwarsuniverseexplorer.viewmodel.PlanetsViewModel
import com.example.starwarsuniverseexplorer.viewmodel.StarshipsViewModel
import com.example.starwarsuniverseexplorer.viewmodel.VehiclesViewModel
import com.example.starwarsuniverseexplorer.ui.screens.PlanetsScreen
import com.example.starwarsuniverseexplorer.ui.screens.StarshipsScreen
import com.example.starwarsuniverseexplorer.ui.screens.VehiclesScreen
@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(navController)
        }

        composable("people") {
            val peopleViewModel: PeopleViewModel = viewModel()
            PeopleScreen(viewModel = peopleViewModel, navController = navController)
        }

        composable("personDetail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 1
            val detailViewModel: PersonDetailViewModel = viewModel()

            PersonDetailScreen(
                personId = id,
                navController = navController,
                viewModel = detailViewModel
            )
        }


        composable("films") {
            val vm: FilmsViewModel = viewModel()
            FilmsScreen(vm, navController)
        }

        composable("filmDetail/{id}") {
            val id = it.arguments?.getString("id")?.toInt() ?: 1
            val vm: FilmDetailViewModel = viewModel()
            vm.loadFilm(id)
            FilmDetailScreen(vm, navController)
        }

        composable("planets") {
            val vm: PlanetsViewModel = viewModel()
            PlanetsScreen(vm, navController)
        }

        composable("starships") {
            val vm: StarshipsViewModel = viewModel()
            StarshipsScreen(vm, navController)
        }

        composable("vehicles") {
            val vm: VehiclesViewModel = viewModel()
            VehiclesScreen(vm, navController)
        }
    }
}