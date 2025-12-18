package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.components.BottomNavigationBar
import com.example.myapplication.ui.navigation.NavigationWrapped
import com.example.myapplication.ui.screen.favorite.FavoriteViewModel
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.ThemePreferences

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    var selectedItem: Int by remember { mutableIntStateOf(0) }
    val navController = rememberNavController()
    val context = LocalContext.current
    val themePrefs = remember { ThemePreferences(context) }
    var isDarkMode by remember { mutableStateOf(themePrefs.isDarkMode) }
    val favoriteViewModel: FavoriteViewModel = viewModel()

    MyApplicationTheme(darkTheme = isDarkMode) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                BottomNavigationBar(
                    selectedItem = selectedItem,
                    onItemSelected = { index, destination ->
                        selectedItem = index
                        navController.navigate(destination) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    navController = navController
                )
            }
        ) { innerPadding ->
            NavigationWrapped(
                navController = navController,
                modifier = Modifier.padding(innerPadding),
                isDarkMode = isDarkMode,
                onToggleTheme = {
                    isDarkMode = !isDarkMode
                    themePrefs.isDarkMode = isDarkMode
                },
                favoriteViewModel = favoriteViewModel
            )
        }
    }
}
