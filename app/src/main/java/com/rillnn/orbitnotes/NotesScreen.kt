package com.rillnn.orbitnotes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.Text

@Composable
fun NotesScreen(modifier: Modifier = Modifier) {
    var board by remember { mutableStateOf(NoteBoard()) }
    var draft by remember { mutableStateOf("") }

    Column(modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Orbit Notes", fontSize = 28.sp, color = Color.White)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BasicTextField(
                value = draft,
                onValueChange = { draft = it.take(NoteBoard.MAX_LENGTH) },
                textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                modifier = Modifier
                    .weight(1f)
                    .background(Color.White.copy(alpha = 0.12f), RoundedCornerShape(12.dp))
                    .padding(12.dp),
            )
            Button(onClick = { board = board.add(draft); draft = "" }) { Text("Add") }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(board.ordered, key = { it.id }) { note ->
                NoteCard(
                    note = note,
                    onTap = { board = board.cycleColor(note.id) },
                    onPin = { board = board.togglePin(note.id) },
                    onDelete = { board = board.remove(note.id) },
                )
            }
        }
    }
}

@Composable
private fun NoteCard(note: Note, onTap: () -> Unit, onPin: () -> Unit, onDelete: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(Color(note.color.argb), RoundedCornerShape(16.dp))
            .clickable(onClick = onTap)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(note.text, fontSize = 18.sp, color = Color(0xFF222222))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onPin) { Text(if (note.pinned) "Unpin" else "Pin") }
            Button(onClick = onDelete) { Text("Done") }
        }
    }
}
