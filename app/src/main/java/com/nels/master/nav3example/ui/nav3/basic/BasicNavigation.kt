package com.nels.master.nav3example.ui.nav3.basic

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay

@Composable
fun BasicNavigation() {

    val backStackEntry = remember { mutableStateListOf<Any>(Home) }


    NavDisplay(
        backStack = backStackEntry,
        onBack = {
            backStackEntry.removeLastOrNull()
        },
        entryProvider = { key ->
            when (key) {
                
                is Home -> NavEntry(key){
                   HomeScreen()
                }
                is Detail -> NavEntry(key){
                    DetailScreen(key.id)
                }
                else -> NavEntry(key = Unit) {
                    Text("Error")
                }
            }
        }
    )
}

data object Home
data class Detail(val id: Int)