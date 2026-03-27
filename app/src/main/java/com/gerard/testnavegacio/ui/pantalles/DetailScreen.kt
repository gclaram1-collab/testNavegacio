package com.gerard.testnavegacio.ui.pantalles

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.gerard.testnavegacio.data.Routes


@Composable
fun DetailScreen(navController: NavController, name: String?) {

    var nom = "desconegut";
    if (! name.isNullOrBlank()) {
        nom = name
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Hola $nom")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            navController.navigate(Routes.INFO) {
                launchSingleTop = true
            }
        }) {
            Text("Anar a Info")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("Tornar")
        }
    }
}
