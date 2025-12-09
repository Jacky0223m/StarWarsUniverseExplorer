package com.example.starwarsuniverseexplorer.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import com.example.starwarsuniverseexplorer.viewmodel.PeopleViewModel
import com.example.starwarsuniverseexplorer.ui.components.*   // ⭐ Importar Styles.kt

@Composable
fun PeopleScreen(viewModel: PeopleViewModel, navController: NavHostController) {

    val state = viewModel.state.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { viewModel.loadPeople() }

    BlueBackground {   // ⭐ Fondo azul unificado

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            when (val s = state.value) {

                /* -------------------- 🔵 LOADING -------------------- */
                is NetworkResult.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = BlueNeon)
                    }
                }

                /* -------------------- 🔴 ERROR -------------------- */
                is NetworkResult.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Error al cargar personajes",
                            color = ErrorRed,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        NeonButton(text = "Reintentar") { viewModel.loadPeople() }
                    }
                }

                /* -------------------- 🟢 SUCCESS -------------------- */
                is NetworkResult.Success -> {

                    val people = s.data
                    val filteredPeople = remember(searchQuery, people) {
                        if (searchQuery.isBlank()) people
                        else people.filter { it.name.contains(searchQuery, ignoreCase = true) }
                    }

                    Column(modifier = Modifier.fillMaxSize()) {

                        /* ---------- BARRA DE BÚSQUEDA UNIVERSAL ---------- */
                        SearchBar(
                            value = searchQuery,
                            placeholder = "Buscar personaje...",
                            onValueChange = { searchQuery = it },
                            onClear = { searchQuery = "" }
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        /* ---------- LISTA DE PERSONAJES ---------- */
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxSize()
                                .animateContentSize()
                        ) {
                            items(filteredPeople) { p ->
                                NeonListCard(
                                    title = p.name,
                                    onClick = {
                                        val id = extractIdFromUrl(p.url)
                                        navController.navigate("personDetail/$id")
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

fun extractIdFromUrl(url: String): Int =
    url.trimEnd('/').split("/").last().toInt()
