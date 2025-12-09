package com.example.starwarsuniverseexplorer.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import com.example.starwarsuniverseexplorer.viewmodel.FilmsViewModel
import com.example.starwarsuniverseexplorer.ui.components.*
import com.example.starwarsuniverseexplorer.ui.screens.extractIdFromUrl

@Composable
fun FilmsScreen(viewModel: FilmsViewModel, nav: NavHostController) {

    val state = viewModel.state.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadFilms() }

    BlueBackground {

        when (val s = state.value) {

            // ------------------- LOADING -------------------
            is NetworkResult.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = BlueNeon)
                }
            }

            // ------------------- ERROR -------------------
            is NetworkResult.Error -> {
                Text(
                    text = "Error: ${s.message}",
                    color = YellowNeon,
                    modifier = Modifier.padding(16.dp)
                )
            }

            // ------------------- SUCCESS -------------------
            is NetworkResult.Success -> {

                val films = s.data

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {

                    items(films) { film ->

                        // ----------- CARD -----------
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 14.dp)
                                .clickable {
                                    val id = extractIdFromUrl(film.url)
                                    nav.navigate("filmDetail/$id")
                                },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = BlueDark),
                            border = BorderStroke(
                                1.dp,
                                Brush.horizontalGradient(BlueCardBorder)
                            ),
                            elevation = CardDefaults.cardElevation(8.dp)
                        ) {
                            Column(modifier = Modifier.padding(18.dp)) {

                                Text(
                                    text = film.title,
                                    color = BlueNeon,
                                    style = MaterialTheme.typography.headlineSmall
                                )

                                Spacer(Modifier.height(6.dp))

                                Text(
                                    text = "Episodio: ${film.episode_id}",
                                    color = BlueNeon,
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                Text(
                                    text = "Estreno: ${film.release_date}",
                                    color = BlueNeon,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
