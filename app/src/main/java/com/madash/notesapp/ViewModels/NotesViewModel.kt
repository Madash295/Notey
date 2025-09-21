package com.madash.notesapp.ViewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madash.notesapp.NotesRepository.NotesRepository
import com.madash.notesapp.RoomDB.Notes
import kotlinx.coroutines.launch

class NotesViewModel(private val repository: NotesRepository): ViewModel() {

     val  allNotes: LiveData<List<Notes>> =
         repository.allnotes

    fun insert(Notes: Notes) =
        viewModelScope.launch {
            repository.insert(Notes)
        }


}