package com.example.starwarsuniverseexplorer.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.starwarsuniverseexplorer.data.model.Person
import com.example.starwarsuniverseexplorer.utils.NetworkResult
import com.example.starwarsuniverseexplorer.viewmodel.PersonDetailViewModel

@Composable
fun PersonDetailScreen(
    personId: Int,
    navController: NavHostController,
    viewModel: PersonDetailViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()

    // Cargar la persona al entrar
    LaunchedEffect(personId) {
        viewModel.loadPerson(personId)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF07080D),
                        Color(0xFF10131A),
                        Color(0xFF07080D)
                    )
                )
            )
            .padding(16.dp)
    ) {

        when (state) {

            /* ---------------- LOADING ---------------- */
            is NetworkResult.Loading -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color.Cyan)
            }

            /* ---------------- ERROR ---------------- */
            is NetworkResult.Error -> Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Error al cargar detalles",
                    color = Color.Red,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = { viewModel.loadPerson(personId) },
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text("Reintentar")
                }
            }

            /* ---------------- SUCCESS ---------------- */
            is NetworkResult.Success -> {
                val person = (state as NetworkResult.Success<Person>).data
                PersonDetailContent(person, navController)
            }
        }
    }
}
@Composable
fun PersonDetailContent(person: Person, navController: NavHostController) {

    Column(modifier = Modifier.fillMaxSize()) {

        /* ---------- ATRÁS ---------- */
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = Color(0xFF00E5FF)
            )
        }

        Spacer(Modifier.height(10.dp))

        /* ---------- CARD PRINCIPAL ---------- */
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF161822)),
            border = BorderStroke(
                1.dp,
                Brush.horizontalGradient(listOf(Color(0xFF00E5FF), Color(0xFF006A85)))
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                Text(
                    text = person.name,
                    fontSize = 30.sp,
                    color = Color(0xFF00E5FF),
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                HorizontalDivider(color = Color(0xFF005E71), thickness = 1.dp)

                Spacer(Modifier.height(12.dp))

                DetailItem("Altura", "${person.height} cm")
                DetailItem("Peso", "${person.mass} kg")
                DetailItem("Género", person.gender)
                DetailItem("Color de cabello", person.hairColor)
                DetailItem("Color de piel", person.skinColor)
                DetailItem("Color de ojos", person.eyeColor)
                DetailItem("Año de nacimiento", person.birthYear)
            }
        }

        Spacer(Modifier.height(20.dp))

        /* ---------- LISTA DE PELÍCULAS ---------- */
        Text(
            text = "Películas",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF00E5FF)
        )

        Spacer(Modifier.height(10.dp))

        if (person.films.isEmpty()) {
            Text("Sin registros.", color = Color.LightGray)
        } else {
            person.films.forEach { FilmItem(it) }
        }
    }
}
@Composable
fun DetailItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(
            text = label,
            color = Color(0xFF93A0A8),
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun FilmItem(filmUrl: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1C27)),
        border = BorderStroke(
            1.dp,
            Brush.horizontalGradient(listOf(Color(0xFF00E5FF), Color(0xFF007A9E)))
        )
    ) {
        // Si luego quieres resolver el título real de la película, habrá que hacer otra llamada a la API.
        Text(
            text = filmUrl,
            modifier = Modifier.padding(12.dp),
            color = Color(0xFF8EEBFF),
            fontSize = 16.sp
        )
    }
}
