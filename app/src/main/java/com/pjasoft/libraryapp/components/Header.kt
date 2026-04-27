package com.pjasoft.libraryapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.pjasoft.libraryapp.models.books

@Composable
fun Header(innerPadding: PaddingValues){
    // Header
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    val favoriteBook = books[1] // Usamos "Cien años de soledad" como ejemplo

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(350.dp)
            .clip(RoundedCornerShape(bottomStart = 75.dp))
            .background(colors.primary)
            .padding(innerPadding)
            .padding(15.dp)
    )
    {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Hola Emiliano",
                    color = colors.onPrimary,
                    style = typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Comencemos a leer",
                    color = colors.onPrimary,
                    style = typography.bodyMedium
                )
            }
            IconButton(
                onClick = {  },
                modifier = Modifier
                    .clip(CircleShape)
                    .background(colors.tertiary)
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "search",
                    tint = colors.onPrimary
                )
            }
            IconButton(
                onClick = {  },
                modifier = Modifier
                    .padding(start = 10.dp)
                    .clip(CircleShape)
                    .background(colors.tertiary)
            ) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "settings",
                    tint = colors.onPrimary
                )
            }
        }

        Text(
            text = "Continuar leyendo...",
            style = typography.titleLarge,
            color = colors.onPrimary,
            modifier = Modifier.padding(top = 10.dp)
        )

        Row(
            modifier = Modifier
                .padding(top = 10.dp)
                .fillMaxSize()
                .clip(RoundedCornerShape(20.dp))
                .background(colors.surface)
        ) {
            AsyncImage(
                model = favoriteBook.image,
                contentDescription = favoriteBook.title,
                modifier = Modifier
                    .fillMaxHeight()
                    .weight(1f)
                    .padding(15.dp)
                    .clip(RoundedCornerShape(15.dp)),
                contentScale = ContentScale.Crop
            )
            Column(
                modifier = Modifier
                    .weight(2f)
                    .fillMaxHeight()
                    .padding(15.dp),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                Text(
                    text = favoriteBook.title,
                    style = typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colors.onSurface
                )
                Text(
                    text = favoriteBook.author,
                    style = typography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
                Row(
                    modifier = Modifier
                        .padding(top = 10.dp)
                        .border(
                            1.dp,
                            colors.secondary,
                            RoundedCornerShape(5.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "leer",
                        style = typography.labelLarge,
                        color = colors.secondary
                    )
                }
            }
        }

    }
}
