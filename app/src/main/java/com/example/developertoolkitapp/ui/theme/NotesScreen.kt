package com.example.developertoolkitapp.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.developertoolkitapp.viewmodel.ToolkitViewModel

@Composable
fun NotesScreen(
    viewModel: ToolkitViewModel,
    onNavigateToLinks:() -> Unit,
    onNavigateBack: () -> Unit = {}
) {
    var noteText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔹 Title
        Text(
            text = "Notes",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔹 Input Field
        OutlinedTextField(
            value = noteText,
            onValueChange = { noteText = it },
            label = { Text("New Note") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 🔹 Add Button
        Button(
            onClick = {
                if (noteText.isNotBlank()) {
                    viewModel.addNote(noteText)
                    noteText = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Note")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 🔹 Notes List
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(viewModel.notes) { note ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = note.text,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.weight(1f)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        TextButton(onClick = { viewModel.deleteNote(note) }) {
                            Text("Delete")
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onNavigateToLinks,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Go to Links")
        }
        Spacer(modifier = Modifier.height(5.dp))

        // 🔹 Back Button
        OutlinedButton(
            onClick = onNavigateBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
