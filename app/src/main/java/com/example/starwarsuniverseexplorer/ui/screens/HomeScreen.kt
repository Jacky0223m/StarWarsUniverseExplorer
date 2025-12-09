package com.example.starwarsuniverseexplorer.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.starwarsuniverseexplorer.ui.components.*

@Composable
fun HomeScreen(navController: NavHostController) {

    BlueBackground {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "STAR WARS\nUNIVERSE EXPLORER",
                    fontSize = 32.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = BlueNeon
                )

                Spacer(modifier = Modifier.height(40.dp))

                NeonMenuButton("Personajes") { navController.navigate("people") }
                Spacer(modifier = Modifier.height(14.dp))

                NeonMenuButton("Películas") { navController.navigate("films") }
                Spacer(modifier = Modifier.height(14.dp))

                NeonMenuButton("Planetas") { navController.navigate("planets") }
                Spacer(modifier = Modifier.height(14.dp))

                NeonMenuButton("Naves / Vehículos") { navController.navigate("starships") }
            }
        }
    }
}
