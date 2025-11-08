package com.br.apptask.domain.usecase

import com.br.apptask.domain.model.Task
import com.br.apptask.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TaskManager @Inject constructor(
    private val taskRepository: TaskRepository
) {
    fun getTasks(): Flow<List<Task>> {
        return taskRepository.getTasks()
    }

    suspend fun addTask(task: Task) {
        taskRepository.addTask(task)
    }

    suspend fun updateTask(task: Task) {
        taskRepository.updateTask(task)
    }

    suspend fun deleteTask(task: Task) {
        taskRepository.deleteTask(task)
    }
}