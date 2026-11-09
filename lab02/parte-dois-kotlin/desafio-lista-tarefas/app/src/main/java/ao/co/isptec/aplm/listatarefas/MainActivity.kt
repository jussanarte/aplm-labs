package ao.co.isptec.aplm.listatarefas

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ao.co.isptec.aplm.listatarefas.ui.theme.ButtonBrown
import ao.co.isptec.aplm.listatarefas.ui.theme.InputGrey
import ao.co.isptec.aplm.listatarefas.ui.theme.ListaTarefasTheme

// 4.2: modelo de dados
data class Task(val title: String, val isDone: Boolean = false)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListaTarefasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TaskScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Preview
@Composable
fun TaskScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val taskList = remember { mutableStateListOf<Task>() }
    var text by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(16.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("New task") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = InputGrey,
                unfocusedContainerColor = InputGrey,
                focusedBorderColor = ButtonBrown,
                unfocusedBorderColor = Color.Transparent,
                focusedLabelColor = ButtonBrown
            )
        )
        Spacer(modifier = Modifier.height(8.dp))

        // 4.3: gerir o evento do botão
        Button(onClick = {
            val titulo = text.trim()
            when {
                titulo.isBlank() ->
                    Toast.makeText(context, "Escreva uma tarefa", Toast.LENGTH_SHORT).show()
                taskList.any { it.title.equals(titulo, ignoreCase = true) } ->
                    Toast.makeText(context, "Essa tarefa já existe", Toast.LENGTH_SHORT).show()
                else -> {
                    taskList.add(Task(titulo))
                    text = ""
                }
            }
        }) {
            Text("Add Task")
        }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(taskList, key = { it.title }) { task ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // 4.4: marcar como concluída
                    Checkbox(
                        checked = task.isDone,
                        onCheckedChange = { marcada ->
                            val i = taskList.indexOf(task)
                            if (i >= 0) taskList[i] = task.copy(isDone = marcada)
                        }
                    )
                    Text(
                        text = task.title,
                        modifier = Modifier.weight(1f).padding(8.dp),
                        textDecoration = if (task.isDone) TextDecoration.LineThrough else null
                    )
                    // 4.4: apagar tarefa
                    TextButton(onClick = { taskList.remove(task) }) {
                        Text("✕")
                    }
                }
            }
        }
    }
}