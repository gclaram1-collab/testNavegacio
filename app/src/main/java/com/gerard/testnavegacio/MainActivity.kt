package com.gerard.testnavegacio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.gerard.testnavegacio.ui.theme.TestNavegacioTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gerard.testnavegacio.data.Routes
import com.gerard.testnavegacio.ui.pantalles.DetailScreen
import com.gerard.testnavegacio.ui.pantalles.HomeScreen
import com.gerard.testnavegacio.ui.pantalles.InfoScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestNavegacioTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        composable(Routes.HOME) {
            HomeScreen(navController)
        }

        composable("${Routes.DETAIL}/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name")
            DetailScreen(navController, name)
        }

        composable(Routes.INFO) {
            InfoScreen(navController)
        }
    }
}
