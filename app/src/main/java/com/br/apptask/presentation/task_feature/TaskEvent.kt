package com.br.apptask.presentation.task_feature

import com.br.apptask.domain.model.Task

sealed class TaskEvent {
    data class OnTitleChanged(val title: String) : TaskEvent()
    data class OnDeleteTask(val task: Task) : TaskEvent()
    data class OnUpdateTask(val task: Task) : TaskEvent()
    data object OnSaveTask : TaskEvent()
}