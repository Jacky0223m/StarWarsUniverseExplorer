package com.example.starwarsuniverseexplorer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import com.example.starwarsuniverseexplorer.viewmodel.StarshipsViewModel

@Composable
fun StarshipsScreen(viewModel: StarshipsViewModel, nav: NavHostController) {

    val state = viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadStarships()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0A0F))  // fondo galáctico
            .padding(16.dp)
    ) {
        when (val s = state.value) {

            is NetworkResult.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            is NetworkResult.Error -> {
                Text(
                    "Error: ${s.message}",
                    color = MaterialTheme.colorScheme.error
                )
            }

            is NetworkResult.Success -> {
                val ships = s.data

                LazyColumn {

                    items(ships) { ship ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable { /* nav.navigate(...) */ },
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFF151520)
                            ),
                            elevation = CardDefaults.elevatedCardElevation(6.dp),
                            border = CardDefaults.outlinedCardBorder(true)
                        ) {

                            Column(Modifier.padding(16.dp)) {

                                Text(
                                    ship.name,
                                    color = Color(0xFFFFD700),
                                    fontSize = 20.sp
                                )

                                Spacer(Modifier.height(6.dp))
                                Text("Modelo: ${ship.model}", color = Color(0xFFB0C4DE))
                                Text("Fabricante: ${ship.manufacturer}", color = Color(0xFFB0C4DE))
                            }
                        }
                    }
                }
            }
        }
    }
}
