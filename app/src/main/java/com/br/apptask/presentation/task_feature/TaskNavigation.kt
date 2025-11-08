package com.br.apptask.presentation.task_feature

import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object TaskDestination

fun NavGraphBuilder.taskScreen() {

    composable<TaskDestination> {

        val viewModel = hiltViewModel<TaskViewModel>()
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        TaskScreen(
            uiState = uiState,
            onEvent = viewModel::onEvent
        )
    }
}
