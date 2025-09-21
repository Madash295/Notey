package com.madash.notesapp.ViewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.madash.notesapp.NotesRepository.NotesRepository

@Suppress("UNCHECKED_CAST")
class NotesViewModelFactory(private val repository: NotesRepository)
    : ViewModelProvider.Factory {


    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(NotesViewModel::class.java)){

            return NotesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel Class")
    }

    }