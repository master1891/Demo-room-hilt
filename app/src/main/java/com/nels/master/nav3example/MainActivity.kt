package com.nels.master.nav3example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.nels.master.nav3example.ui.home.HomeGridMovies
import com.nels.master.nav3example.ui.home.HomeScreen
import com.nels.master.nav3example.ui.theme.Nav3ExampleTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Nav3ExampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //HomeScreen(Modifier.padding(innerPadding))
                    HomeGridMovies(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

