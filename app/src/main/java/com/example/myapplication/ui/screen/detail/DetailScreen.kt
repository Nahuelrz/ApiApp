package com.example.myapplication.ui.screen.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.myapplication.domain.model.AOTCharacter
import com.example.myapplication.ui.screen.favorite.FavoriteViewModel
import com.example.myapplication.ui.theme.AOTDarkGreen
import com.example.myapplication.ui.theme.AOTGreen
import com.example.myapplication.ui.theme.AOTLightGold
import com.example.myapplication.ui.theme.AOTGold

@Composable
fun DetailScreen(
    id: Int,
    navigateBack: () -> Unit,
    favoriteViewModel: FavoriteViewModel
) {
    val detailViewModel = viewModel<DetailViewModel>()
    val character by detailViewModel.character
    val isLoading by detailViewModel.isLoading
    val error by detailViewModel.error
    val favoriteIds by favoriteViewModel.favoriteIds

    LaunchedEffect(id) {
        detailViewModel.getCharacterById(id)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        when {
            isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = AOTDarkGreen
                )
            }

            error != null -> {
                Text(
                    text = "Error: $error",
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(16.dp),
                    color = MaterialTheme.colorScheme.error
                )
            }
            character != null -> {
                CharacterDetailContent(
                    character = character!!,
                    navigateBack = navigateBack,
                    isFavorite = favoriteIds.contains(character!!.id),
                    onFavoriteClick = { favoriteViewModel.toggleFavorite(character!!) }
                )
            }
        }
    }
}

@Composable
fun CharacterDetailContent(
    character: AOTCharacter,
    navigateBack: () -> Unit,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        ) {
            // Fondo con degradado verde
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(AOTGreen, AOTDarkGreen)
                        )
                    )
            )

            IconButton(
                onClick = navigateBack,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                    contentDescription = if (isFavorite) "Quitar de favoritos" else "Agregar a favoritos",
                    tint = if (isFavorite) AOTGold else Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }

            // Imagen del personaje
            Card(
                modifier = Modifier
                    .size(250.dp)
                    .align(Alignment.Center)
            ) {
                AsyncImage(
                    model = character.img,
                    contentDescription = character.name,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        Text(
            text = character.name,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Toda la información en una sola card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(2.dp),
                border = BorderStroke(1.dp, AOTDarkGreen)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Género
                    DetailItem(
                        title = "Género",
                        content = character.gender
                    )

                    // Edad
                    DetailItem(
                        title = "Edad",
                        content = character.age
                    )

                    // Altura
                    if (character.height.isNotEmpty()) {
                        DetailItem(
                            title = "Altura",
                            content = character.height
                        )
                    }

                    // Estado
                    if (character.status.isNotEmpty()) {
                        DetailItem(
                            title = "Estado",
                            content = character.status
                        )
                    }

                    // Alias
                    if (character.alias.isNotEmpty()) {
                        DetailItem(
                            title = "Alias",
                            content = character.alias.joinToString(", ")
                        )
                    }

                    // Especie
                    if (character.species.isNotEmpty()) {
                        DetailItem(
                            title = "Especie",
                            content = character.species.joinToString(", ")
                        )
                    }

                    // Lugar de nacimiento
                    if (character.birthplace.isNotEmpty()) {
                        DetailItem(
                            title = "Lugar de nacimiento",
                            content = character.birthplace
                        )
                    }

                    // Residencia
                    if (character.residence.isNotEmpty()) {
                        DetailItem(
                            title = "Residencia",
                            content = character.residence
                        )
                    }

                    // Ocupación
                    if (character.occupation.isNotEmpty()) {
                        DetailItem(
                            title = "Ocupación",
                            content = character.occupation
                        )
                    }

                    // Grupos
                    if (character.groups.isNotEmpty()) {
                        DetailItem(
                            title = "Grupos",
                            content = character.groups.joinToString(", ") { it.name }
                        )
                    }

                    // Roles
                    if (character.roles.isNotEmpty()) {
                        DetailItem(
                            title = "Roles",
                            content = character.roles.joinToString(", ")
                        )
                    }

                    // Episodios
                    if (character.episodes.isNotEmpty()) {
                        DetailItem(
                            title = "Apariciones en episodios",
                            content = "${character.episodes.size} episodios",
                            isLast = true
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun DetailItem(title: String, content: String, isLast: Boolean = false) {
    if (content.isNotEmpty() && content != "Unknown") {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(     
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = AOTGreen,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = content,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Normal
            )
            if (!isLast) {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}