
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme

data class TaskItem(
    val title: String,
    val isDone: Boolean = false
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyApplicationTheme {
                TaskManagerScreen()
            }
        }
    }
}

@Composable
fun TaskManagerScreen() {

    var newTask by remember {
        mutableStateOf("")
    }

    val tasks = remember {
        mutableStateListOf<TaskItem>()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "TaskManager",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Organiza as tuas tarefas."
            )

            TextField(
                value = newTask,
                onValueChange = { newTask = it },
                label = { Text("Nova tarefa") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    if (newTask.isNotBlank()) {
                        tasks.add(TaskItem(newTask.trim()))
                        newTask = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Adicionar tarefa")
            }

            Text(
                text = "As minhas tarefas",
                style = MaterialTheme.typography.titleLarge
            )

            if (tasks.isEmpty()) {
                Text("Ainda não tens tarefas.")
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                itemsIndexed(tasks) { index, task ->

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Checkbox(
                            checked = task.isDone,
                            onCheckedChange = { checked ->
                                tasks[index] = task.copy(isDone = checked)
                            }
                        )

                        Text(
                            text = task.title,
                            modifier = Modifier.weight(1f)
                        )

                        IconButton(
                            onClick = { tasks.removeAt(index) }
                        ) {
                            Text("X")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskManagerPreview() {
    MyApplicationTheme {
        TaskManagerScreen()
    }
}