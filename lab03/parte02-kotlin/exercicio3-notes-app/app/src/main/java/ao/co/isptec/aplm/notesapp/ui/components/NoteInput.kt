package ao.co.isptec.aplm.notesapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.TextField
import ao.co.isptec.aplm.notesapp.ui.theme.labFieldColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NoteInput(
    title: String,
    onTitleChange: (String) -> Unit,
    content: String,
    onContentChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.End
    ) {
        TextField(
            value = title,
            onValueChange = onTitleChange,
            label = { Text("Title") },
            shape = RoundedCornerShape(8.dp),
            colors = labFieldColors(),
            modifier = Modifier.fillMaxWidth()
        )

        TextField(
            value = content,
            onValueChange = onContentChange,
            label = { Text("Note") },
            shape = RoundedCornerShape(8.dp),
            colors = labFieldColors(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            minLines = 3
        )

        Button(
            onClick = onSaveClick,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null
            )
            Text(
                text = "Add Note",
                modifier = Modifier.padding(start = 4.dp)
            )
        }
    }
}
