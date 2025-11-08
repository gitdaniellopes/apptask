package com.br.apptask.presentation.task_feature

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.sharp.Add
import androidx.compose.material.icons.sharp.AddCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.br.apptask.presentation.task_feature.components.TaskItem
import com.br.apptask.presentation.task_feature.state.TaskUiState

@Composable
fun TaskScreen(
    uiState: TaskUiState,
    onEvent: (TaskEvent) -> Unit
) {
    Scaffold(
        containerColor = Color.White,
        content = { paddingValues ->
            Column(
                modifier = Modifier.padding(paddingValues)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    OutlinedTextField(
                        value = uiState.title,
                        onValueChange = {
                            onEvent(TaskEvent.OnTitleChanged(it))
                        },
                        label = {
                            Text(text = "Nova tarefa")
                        },
                        isError = uiState.titleError != null,
                        supportingText = {
                            uiState.titleError?.let {
                                Text(text = it)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .weight(1f)
                    )
                    IconButton(
                        onClick = {
                            onEvent(TaskEvent.OnSaveTask)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Sharp.AddCircle,
                            contentDescription = "Salvar",
                            tint = Color.Blue,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }
                LazyColumn(
                    contentPadding = PaddingValues(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = uiState.tasks,
                        key = { taskKey ->
                            taskKey.id
                        }
                    ) { task ->
                        TaskItem(
                            task = task,
                            onCheckedChange = { task ->
                                onEvent(TaskEvent.OnUpdateTask(task))
                            },
                            onDelete = { task ->
                                onEvent(TaskEvent.OnDeleteTask(task))
                            }
                        )
                    }
                }
            }
        }
    )
}