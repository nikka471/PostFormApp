package com.example.postformapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.postformapp.viewmodel.FormViewModel

@Composable
fun FormScreen() {
    val viewModel: FormViewModel = viewModel()

    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }

    val response = viewModel.response.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Send Post Form", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = body,
            onValueChange = { body = it },
            label = { Text("Body") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                viewModel.submitForm(title, body, userId = 1)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }

        response.value?.let {
            Text("✅ Posted! ID: ${it.id}")
        }
    }
}


