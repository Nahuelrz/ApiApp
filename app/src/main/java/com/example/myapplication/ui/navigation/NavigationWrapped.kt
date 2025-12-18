package com.example.myapplication.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.myapplication.ui.screen.detail.DetailScreen
import com.example.myapplication.ui.screen.favorite.FavoriteScreen
import com.example.myapplication.ui.screen.favorite.FavoriteViewModel
import com.example.myapplication.ui.screen.home.HomeScreen
import com.example.myapplication.ui.screen.settings.SettingsScreen
import com.example.myapplication.ui.screen.settings.SettingsViewModel

@Composable
fun NavigationWrapped(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    isDarkMode: Boolean,
    onToggleTheme: () -> Unit,
    favoriteViewModel: FavoriteViewModel
) {
    val settingsViewModel: SettingsViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Destinations.Home,
        modifier = modifier
    ) {
        composable<Destinations.Home> {
            HomeScreen(
                navigateToDetail = { id -> navController.navigate(Destinations.Detail(id)) },
                settingsViewModel = settingsViewModel
            )
        }

        composable<Destinations.Detail> { backStackEntry ->
            val detail = backStackEntry.toRoute<Destinations.Detail>()
            DetailScreen(
                id = detail.id,
                navigateBack = { navController.popBackStack() },
                favoriteViewModel = favoriteViewModel
            )
        }

        composable<Destinations.Favorite> {
            FavoriteScreen(
                navigateToDetail = { id -> navController.navigate(Destinations.Detail(id)) },
                favoriteViewModel = favoriteViewModel,
                settingsViewModel = settingsViewModel
            )
        }

        composable<Destinations.Settings> {
            SettingsScreen(
                isDarkMode = isDarkMode,
                onToggleTheme = onToggleTheme,
                settingsViewModel = settingsViewModel,
                favoriteViewModel = favoriteViewModel
            )
        }
    }
}
