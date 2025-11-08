package com.br.apptask.presentation.task_feature.state

import com.br.apptask.domain.model.Task

data class TaskUiState(
    val title: String = "",
    val titleError: String? = null,
    val tasks: List<Task> = emptyList()
)
