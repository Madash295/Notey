package com.madash.notesapp.NotesRepository

import androidx.lifecycle.LiveData
import com.madash.notesapp.RoomDB.Notes
import com.madash.notesapp.RoomDB.NotesDao

class NotesRepository (private val dao: NotesDao){

    val allnotes: LiveData<List<Notes>> = dao.getAllNotes()


    suspend fun insert(notes: Notes){
       return dao.insertNote(notes)
    }
}