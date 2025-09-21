package com.madash.notesapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModelProvider
import com.madash.notesapp.NotesRepository.NotesRepository
import com.madash.notesapp.RoomDB.Notes
import com.madash.notesapp.RoomDB.NotesDB
import com.madash.notesapp.ViewModels.NotesViewModel
import com.madash.notesapp.ViewModels.NotesViewModelFactory
import com.madash.notesapp.screens.DisplayDialog
import com.madash.notesapp.screens.Displaylist
import com.madash.notesapp.ui.theme.NotesAppTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()



        val database= NotesDB.getinstance(applicationContext)

        val repository= NotesRepository(database.notesDao)

        val viewModelFactory = NotesViewModelFactory(repository)

        val viewModel = ViewModelProvider(this, viewModelFactory
        )[NotesViewModel::class.java]

        setContent {
            NotesAppTheme {
              Scaffold(

                  floatingActionButton = { FAB(viewModel = viewModel) }
              ) {innerpadding ->
                  Column(modifier = Modifier.fillMaxSize().padding(innerpadding)) {
                  val notes by viewModel.allNotes.observeAsState(emptyList())
                       Displaylist(notes = notes)

              }

        }
    }}}

@Composable
fun FAB(viewModel: NotesViewModel){

    var showDialog by remember {
        mutableStateOf(false)
    }
    DisplayDialog(viewModel = viewModel, showDialog = showDialog, onDismiss = {showDialog = false})

    FloatingActionButton(
        onClick = {
             showDialog = true
        },

        containerColor = Color(0xFFFFC1CC),
        contentColor = Color.White,
    ){
        Icon(imageVector = Icons.Default.Add, contentDescription = "Add Notes")
    }


}
}

