package com.example.myapplication.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.myapplication.ui.navigation.Destinations
import com.example.myapplication.ui.theme.AOTGold
import com.example.myapplication.ui.theme.AOTGreen

@Composable
fun BottomNavigationBar(
    selectedItem: Int,
    onItemSelected: (Int, Destinations) -> Unit,
    navController: NavController
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Ocultar el BottomBar en la pantalla de detalles
    if (currentRoute?.contains("Detail") == true) {
        return
    }

    val items = listOf(
        Triple("Home", Icons.Default.Home, Destinations.Home),
        Triple("Favoritos", Icons.Default.Favorite, Destinations.Favorite),
        Triple("Ajustes", Icons.Default.Settings, Destinations.Settings)
    )

    NavigationBar(
        containerColor = AOTGreen,
        contentColor = Color.White
    ) {
        items.forEachIndexed { index, (label, icon, destination) ->
            NavigationBarItem(
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label) },
                selected = selectedItem == index,
                onClick = {
                    onItemSelected(index, destination)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AOTGold,
                    selectedTextColor = AOTGold,
                    unselectedIconColor = Color.White.copy(alpha = 0.6f),
                    unselectedTextColor = Color.White.copy(alpha = 0.6f),
                    indicatorColor = Color.White.copy(alpha = 0.2f)
                )
            )
        }
    }
}
