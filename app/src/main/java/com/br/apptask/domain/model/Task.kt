package com.br.apptask.domain.model

data class Task(
    val id: Long = 0,
    val title: String,
    val isDone: Boolean = false
)
