package com.example.starwars

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.starwars.ui.theme.StarwarsTheme
import com.example.starwars.navigation.NavGraph

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge() // Membuat UI memenuhi layar (opsional, bawaan Android Studio)

        setContent {
            // Membungkus Navigasi dengan StarwarsTheme agar seluruh aplikasi
            // mengikuti desain warna dan font yang sudah kamu buat
            StarwarsTheme {
                NavGraph()
            }
        }
    }
}
//update identitas