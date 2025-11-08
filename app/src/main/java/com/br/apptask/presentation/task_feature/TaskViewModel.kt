package com.br.apptask.presentation.task_feature

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.br.apptask.domain.model.Task
import com.br.apptask.domain.usecase.TaskManager
import com.br.apptask.presentation.task_feature.state.TaskUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val taskManager: TaskManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchTasks()
    }

    fun onEvent(event: TaskEvent) {
        when (event) {
            is TaskEvent.OnTitleChanged -> {
                _uiState.update { it.copy(title = event.title) }
            }

            is TaskEvent.OnUpdateTask -> {
                updateTask(event.task)
            }

            is TaskEvent.OnDeleteTask -> {
                deleteTask(event.task)
            }

            is TaskEvent.OnSaveTask -> {
                saveTask()
            }
        }
    }

    private fun validateTitleInput(title: String): Boolean {
        if (title.isBlank()) {
            _uiState.update { it.copy(titleError = "O titulo é obrigatório") }
            return false
        } else {
            _uiState.update { it.copy(titleError = null) }
            return true
        }
    }

    private fun fetchTasks() {
        viewModelScope.launch {
            taskManager.getTasks().collect { tasks ->
                _uiState.update { it.copy(tasks = tasks) }
            }
        }
    }

    private fun saveTask() {
        val title = _uiState.value.title
        val validate = validateTitleInput(title = title)

        if (!validate) {
            return
        }

        viewModelScope.launch {
            val task = Task(
                title = title
            )
            taskManager.addTask(task = task)
            _uiState.update { it.copy(title = "") }
        }
    }

    private fun updateTask(task: Task) {
        viewModelScope.launch {
            taskManager.updateTask(task = task)
        }
    }

    private fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskManager.deleteTask(task = task)
        }
    }
}