package com.example.laboratorio4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.style.TextAlign

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    Column(    
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Mascotas Adoptables",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp),
            textAlign = TextAlign.Center
        )
        ListaMascotas(mascotas)
    }
}

@Composable
fun ListaMascotas(mascotas: List<Mascota>) {
    LazyColumn {
        items(mascotas) { mascota ->
            var adoptada by remember { mutableStateOf(mascota.adoptada) }
            TarjetaMascota(mascota.copy(adoptada = adoptada)) {
                adoptada = true
            }
        }
    }
}

@Composable
fun TarjetaMascota(mascota: Mascota, onAdoptar: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = mascota.imagenResId),
                contentDescription = mascota.nombre,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = mascota.nombre, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(text = mascota.raza, color = Color.Gray, fontSize = 14.sp)
                Button(onClick = onAdoptar) {
                    Text(text = if (mascota.adoptada) "¡Adoptado! ❤" else "Adoptar")
                }
            }
        }
    }
}

val mascotas = listOf(
    Mascota("Luna", "Labrador", R.drawable.luna),
    Mascota("Max", "Bulldog", R.drawable.max),
    Mascota("Bella", "Poodle", R.drawable.bella)
)

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MainScreen()
}