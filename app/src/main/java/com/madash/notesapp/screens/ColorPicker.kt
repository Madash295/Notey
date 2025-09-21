package com.madash.notesapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun mycolorpicker(
    selectedColor: Color,
    oncolorSelected: (Color) -> Unit

) {
    val colors = listOf(

        Color(0xFFFFC1CC), // Pastel Pink
        Color(0xFFA7E9AF), // Pastel Mint Green
        Color(0xFFB5EAD7), // Pastel Aqua
        Color(0xFFFFF5BA), // Pastel Yellow
        Color(0xFF9BB7D4), // Pastel Blue
        Color(0xFFD7BDE2), // Pastel Lavender
        Color(0xFFFFDAB9), // Pastel Peach
        Color(0xFFE0E0E0), // Soft Gray
        Color(0xFFEF9A9A), // Soft Rose (a bit more vibrant)
        Color(0xFF80DEEA), // Aqua Accent
    )


    LazyRow(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier.fillMaxWidth().padding(8.dp)
    ) {
        items(colors){
            Box(
                modifier = Modifier.
                    size(48.dp)
                    .padding(4.dp)
                    .clip(CircleShape)
                    .background(it)
                    .border(width = if(it == selectedColor) 4.dp else 0.dp,
                            color = if(it == selectedColor) Color.Black else Color.Transparent,
                            shape = CircleShape
                            )
                    .clickable {
                        oncolorSelected(it)

                    }

            )
        }
    }

}