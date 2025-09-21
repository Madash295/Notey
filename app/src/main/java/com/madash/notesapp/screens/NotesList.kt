package com.madash.notesapp.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.madash.notesapp.RoomDB.Notes
import java.nio.file.WatchEvent




@Composable
fun NoteListItem(notes: Notes) {
    Card(
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(notes.color)

        ),
        border = BorderStroke(1.dp, Color.Black),
        modifier = Modifier.padding(4  .dp)



    ){
        Column (
            modifier = Modifier.fillMaxWidth().padding(12.dp)

        ){
            Text(notes.title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))
            Text(notes.description,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal
            )


        }
    }

}

@Preview(showBackground = true)
@Composable
fun NoteScreenPreview() {
    val pinkInt: Int = 0xFFE91E63.toInt()
    var notes = Notes(1,"Ashir","Hello my friend how are you doing",pinkInt)
   NoteListItem(notes)
}