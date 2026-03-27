package com.gerard.testnavegacio.ui.pantalles

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.gerard.testnavegacio.R
import com.gerard.testnavegacio.data.Routes

@Composable
fun HomeScreen(navController: NavController) {

    var name by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // imatge (posa qualsevol drawable)
        Image(
            painter = painterResource(id = R.drawable.ovella),
            contentDescription = null,
            modifier = Modifier.size(240.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Escriu el teu nom") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            navController.navigate(Routes.DETAIL + "/$name") {
                launchSingleTop = true
            }
        }) {
            Text("Saluda’m")
        }
    }
}
