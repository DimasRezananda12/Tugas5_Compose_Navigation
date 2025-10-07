package com.example.detailpendaftaran

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

data class UserData(
    val nim: String = "",
    val nama: String = "",
    val email: String = "",
    val username: String = "",
    val password: String = ""
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PendaftaranApp()
        }
    }
}

@Composable
fun PendaftaranApp() {
    val navController = rememberNavController()
    var userData by remember { mutableStateOf(UserData()) }

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLogin = { navController.navigate("detail") },
                onDaftar = { navController.navigate("daftar") }
            )
        }
        composable("daftar") {
            DaftarScreen(
                onSimpan = { nim, nama, email ->
                    userData = UserData(nim = nim, nama = nama, email = email)
                    navController.navigate("detail")
                }
            )
        }
        composable("detail") {
            DetailScreen(
                userData = userData,
                onDaftarBaru = { navController.navigate("daftar") }
            )
        }
    }
}
