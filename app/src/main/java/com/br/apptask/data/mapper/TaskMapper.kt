package com.br.apptask.data.mapper

import com.br.apptask.data.local.entity.TaskEntity
import com.br.apptask.domain.model.Task

fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        title = title,
        isDone = isDone
    )
}

fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        isDone = isDone
    )
}