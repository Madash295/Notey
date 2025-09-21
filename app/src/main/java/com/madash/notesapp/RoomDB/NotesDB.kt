package com.madash.notesapp.RoomDB

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlin.reflect.KClass

@Database(entities = [Notes::class], version = 1)

abstract class NotesDB: RoomDatabase()
{

    abstract val notesDao: NotesDao
    companion object{

        @Volatile
        private var INSTANCE:NotesDB?=null

        fun getinstance(context: Context):NotesDB{
            synchronized(this){
                var instance= INSTANCE
                if (instance==null){
                     instance= Room.databaseBuilder(
                        context = context.applicationContext,
                        NotesDB::class.java,
                        "notes.db"
                    ).build()
                }
               INSTANCE=instance
                return instance

            }

        }
    }


}