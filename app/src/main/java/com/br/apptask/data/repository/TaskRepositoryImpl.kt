package com.br.apptask.data.repository

import com.br.apptask.data.local.dao.TaskDao
import com.br.apptask.data.mapper.toDomain
import com.br.apptask.data.mapper.toEntity
import com.br.apptask.domain.model.Task
import com.br.apptask.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getTasks(): Flow<List<Task>> {
        return taskDao.getTasks().map { taskEntities ->
            taskEntities.map { it.toDomain() }
        }
    }

    override suspend fun addTask(task: Task) {
        taskDao.addTask(taskEntity = task.toEntity())
    }

    override suspend fun updateTask(task: Task) {
        taskDao.updateTask(taskEntity = task.toEntity())
    }

    override suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(taskEntity = task.toEntity())
    }
}