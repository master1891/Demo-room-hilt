package com.nels.master.nav3example.ui.home

import android.widget.Space
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nels.master.nav3example.data.local.database.User
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    vm: HomeViewModel = koinViewModel()
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            var userName by remember { mutableStateOf("") }
            var pass by remember { mutableStateOf("") }

            TextField(
                value = userName,
                onValueChange = { userName = it },
                placeholder = {
                    Text("Ingresa tu usuario")
                }
            )

            TextField(
                value = pass,
                onValueChange = { pass = it },
                placeholder = {
                    Text("Ingresa tu pass")
                }
            )

            Button(onClick = {

                if (userName.isNotEmpty() && pass.isNotEmpty()){
                    vm.insertUser(User( userName = userName, password = pass))
                }else{ }


            }) {
                Text("Guardar")
            }

        }
    }
}