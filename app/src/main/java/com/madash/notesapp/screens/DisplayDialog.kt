package com.madash.notesapp.screens

import android.R.attr.text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.madash.notesapp.RoomDB.Notes
import com.madash.notesapp.ViewModels.NotesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplayDialog(viewModel: NotesViewModel  ,showDialog: Boolean, onDismiss: () -> Unit) {

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedcolor by remember { mutableStateOf(Color(0xFFFFC1CC)) }


    if (showDialog) {
    AlertDialog(
        onDismissRequest = { /*TODO*/ },
        title = { Text(text = "Add Note") },
        text = {
            Column {
                TextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(text = "Note Title") }
                )
                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(text = "Note Description") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                mycolorpicker(selectedColor = selectedcolor, oncolorSelected = { selectedcolor = it } )
            }
        },



        confirmButton = {
            Button(onClick = {
                var note = Notes(id = 0, title = title, description = description, color = selectedcolor.toArgb())
                viewModel.insert(note)
            }) {
                Text(text = "Add Note")
            }
        },
        dismissButton = {
           Button(onClick = { onDismiss }) {
               Text(text = "Cancel")
           }
        }
    )
    }
}