package com.example.starwarsuniverseexplorer.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight


// ------------------- COLORES AUXILIARES -------------------
val LightText = Color(0xFF8ABFD8)     // color suave para placeholders y textos secundarios
val ErrorRed  = Color(0xFFFF4C4C)     // rojo para errores / botones de limpiar
val DividerBlue = Color(0xFF003A4D)   // color para divisores en las tarjetas

// ------------------- PINCELES Y BORDES -------------------
// pincel horizontal ya lo tienes como BlueBorderBrush; dejamos un Color para unfocusedBorder
val BlueBorder = Color(0xFF39414E)    // color para borde cuando está desenfocado (usar en OutlinedTextField)


//
// ========= COLORES GLOBALES =========
//

val BlueNeon = Color(0xFF00E5FF)
val BlueDark = Color(0xFF151723)
val BlueCardBorder = listOf(Color(0xFF00E5FF), Color(0xFF007A9E))
val BlueBorderBrush = Brush.horizontalGradient(
    listOf(
        Color(0xFF00E5FF),
        Color(0xFF007A9E)
    )
)

val YellowNeon = Color(0xFFFFD445)
val YellowDark = Color(0xFF1A1A00)
val YellowBorder = listOf(Color(0xFFFFD445), Color(0xFFFFB300))

//
// ========= SEARCH BAR ==========
//

@Composable
fun HoloSearchBar(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    onClear: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = BlueDark),
        border = BorderStroke(1.dp, BlueBorderBrush)
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),

            // ⭐ Asegura que el texto escrito sea AMARILLO
            textStyle = LocalTextStyle.current.copy(color = YellowNeon),

            placeholder = {
                Text(
                    placeholder,
                    color = YellowNeon.copy(alpha = 0.5f)
                )
            },

            leadingIcon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = null,
                    tint = YellowNeon
                )
            },

            trailingIcon = {
                if (value.isNotEmpty()) {
                    IconButton(onClick = onClear) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = null,
                            tint = ErrorRed
                        )
                    }
                }
            },

            singleLine = true,

            // ⭐ ESTA ES LA CLAVE PARA TU VERSIÓN
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = YellowNeon,
                unfocusedBorderColor = BlueBorder,
                cursorColor = YellowNeon,

                focusedLeadingIconColor = YellowNeon,
                unfocusedLeadingIconColor = YellowNeon,

                focusedTrailingIconColor = YellowNeon,
                unfocusedTrailingIconColor = YellowNeon,

                focusedLabelColor = YellowNeon,
                unfocusedLabelColor = YellowNeon,

                // ⭐ EL TEXTO ES AMARILLO AQUÍ TAMBIÉN
                focusedSupportingTextColor = YellowNeon,
                unfocusedSupportingTextColor = YellowNeon,

                // placeholder controlado manualmente arriba
            ),

            shape = RoundedCornerShape(18.dp)
        )
    }
}



//
// ========= BLUE ITEM CARD ==========
//

@Composable
fun BlueListItem(
    title: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = YellowNeon),
        border = BorderStroke(
            1.dp,
            Brush.horizontalGradient(BlueCardBorder)
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 20.sp,
                color = BlueNeon,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

//
// ========= YELLOW PLANET ITEM ==========
//

@Composable
fun YellowListItem(
    title: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = YellowDark),
        border = BorderStroke(
            1.dp,
            Brush.horizontalGradient(YellowBorder)
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 20.sp,
                color = YellowNeon,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

//
// ========= BLUE BACKGROUND GRADIENT ==========
//

@Composable
fun BlueBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF05060A),
                        Color(0xFF0D0F16),
                        Color(0xFF05060A)
                    )
                )
            )
            .padding(12.dp)
    ) {
        content()
    }
}

@Composable
fun NeonMenuButton(text: String, onClick: () -> Unit) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, BlueBorderBrush),
        colors = CardDefaults.cardColors(
            containerColor = BlueDark
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontSize = 18.sp,
                color = BlueNeon
            )
        }
    }
}

@Composable
fun SearchBar(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    onClear: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = BlueDark),
        border = BorderStroke(1.dp, BlueBorderBrush)
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = LightText) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            leadingIcon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = null,
                    tint = BlueNeon
                )
            },
            trailingIcon = {
                if (value.isNotEmpty()) {
                    IconButton(onClick = onClear) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = ErrorRed)
                    }
                }
            },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BlueNeon,
                unfocusedBorderColor = BlueBorder,
                cursorColor = BlueNeon
            ),
            shape = RoundedCornerShape(18.dp)
        )
    }
}
@Composable
fun NeonListCard(
    title: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = BlueDark),
        border = BorderStroke(1.dp, BlueBorderBrush),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = title,
                fontSize = 20.sp,
                color = BlueNeon,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(5.dp))

            Divider(
                color = DividerBlue,
                thickness = 1.dp
            )
        }
    }
}

@Composable
fun NeonButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = BlueNeon,
            contentColor = Color.Black
        ),
        shape = RoundedCornerShape(14.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 2.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
