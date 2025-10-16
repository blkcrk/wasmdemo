package org.example.project.UI

import UseCase.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable

fun GreetingScreen(viewModel: GreetingViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Column (
        modifier = Modifier.padding(16.dp)
    ) {
        Text(text = "Enter your name:", style = MaterialTheme.typography.h6)

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = uiState.name,
            onValueChange = {   newName ->
                viewModel.onNameChanged(newName)
            },
            label = {   Text("Your name:")  },
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = uiState.message)
    }
}