package com.example.detailpendaftaran

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(userData: UserData, onDaftarBaru: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Detail Pengguna") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("NIM: ${userData.nim}")
            Text("Nama: ${userData.nama}")
            Text("Email: ${userData.email}")

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onDaftarBaru,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("DAFTAR")
            }
        }
    }
}
