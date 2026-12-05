package com.example.hola.ui.theme

import android.R
import android.health.connect.datatypes.units.Volume
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun App(){
    MaterialTheme {
        HolaCompose()
    }
}

@Composable
fun HolaCompose() {
    var nomEscrit by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(32.dp)) {
        Text("Hola Compose", style = MaterialTheme.typography.headlineLarge)
        Text("Escriu el teu nom i prem Saludar.")

        OutlinedTextField(
            value = nomEscrit,
            onValueChange = {nomEscrit = it},
            label = {Text("El teu nom")}
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            var nomSaludat by remember {mutableStateOf("")}
            Button(onClick = {nomSaludat = nomEscrit}) {Text("Saludar")}
            if(nomSaludat.isNotEmpty()) Text("Hola, $nomSaludat")
            OutlinedButton(onClick = {}) {Text("Netejar") }
        }
    }
}