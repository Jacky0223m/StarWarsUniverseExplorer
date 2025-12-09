package com.example.starwarsuniverseexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import com.example.starwarsuniverseexplorer.viewmodel.PlanetsViewModel
import com.example.starwarsuniverseexplorer.ui.components.*   // ⭐ IMPORTA TODOS LOS ESTILOS

@Composable
fun PlanetsScreen(viewModel: PlanetsViewModel, nav: NavHostController) {

    val state = viewModel.state.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadPlanets() }

    BlueBackground {   // ⭐ Fondo temático azul

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            when (val s = state.value) {

                /* ---------- LOADING ---------- */
                is NetworkResult.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = BlueNeon)
                    }
                }

                /* ---------- ERROR ---------- */
                is NetworkResult.Error -> {
                    Text(
                        text = "Error: ${s.message}",
                        color = ErrorRed,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                /* ---------- SUCCESS ---------- */
                is NetworkResult.Success -> {

                    val planets = s.data

                    LazyColumn(modifier = Modifier.fillMaxSize()) {

                        items(planets) { planet ->

                            // ⭐ TARJETA CON ESTILO UNIFICADO
                            NeonListCard(
                                title = planet.name,
                                onClick = {
                                    // val id = extractIdFromUrl(planet.url)
                                    // nav.navigate("planetDetail/$id")
                                }
                            )

                            Spacer(modifier = Modifier.height(6.dp))
                        }
                    }
                }
            }
        }
    }
}
