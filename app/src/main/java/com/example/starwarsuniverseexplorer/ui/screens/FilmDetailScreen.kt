package com.example.starwarsuniverseexplorer.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import com.example.starwarsuniverseexplorer.viewmodel.FilmDetailViewModel
import com.example.starwarsuniverseexplorer.ui.components.*

@Composable
fun FilmDetailScreen(viewModel: FilmDetailViewModel, nav: NavHostController) {

    val state = viewModel.state.collectAsState()

    BlueBackground {

        when (val s = state.value) {

            is NetworkResult.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = BlueNeon)
                }
            }

            is NetworkResult.Error -> {
                Text(
                    text = "Error: ${s.message}",
                    color = YellowNeon,
                    modifier = Modifier.padding(16.dp)
                )
            }

            is NetworkResult.Success -> {

                val film = s.data

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(18.dp)
                ) {

                    // ---------- TÍTULO PRINCIPAL ----------
                    Text(
                        text = film.title,
                        color = BlueNeon,
                        style = MaterialTheme.typography.headlineLarge
                    )

                    Spacer(Modifier.height(16.dp))


                    // ---------- PANEL INFO PRINCIPAL ----------
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        border = BorderStroke(
                            1.dp,
                            Brush.horizontalGradient(BlueCardBorder)
                        ),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(Modifier.padding(18.dp)) {

                            Text(
                                "Director: ${film.director}",
                                color = BlueNeon,
                                style = MaterialTheme.typography.bodyLarge
                            )

                            Text(
                                "Productor: ${film.producer}",
                                color = BlueNeon,
                                style = MaterialTheme.typography.bodyLarge
                            )

                            Text(
                                "Lanzamiento: ${film.release_date}",
                                color = BlueNeon,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }

                    Spacer(Modifier.height(20.dp))


                    // ---------- OPENING CRAWL ----------
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = BlueDark),
                        border = BorderStroke(
                            1.dp,
                            Brush.horizontalGradient(BlueCardBorder)
                        ),
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text(
                                film.opening_crawl,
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
