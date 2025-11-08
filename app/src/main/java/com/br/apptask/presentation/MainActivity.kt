package com.br.apptask.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.br.apptask.presentation.task_feature.TaskDestination
import com.br.apptask.presentation.task_feature.taskScreen
import com.br.apptask.presentation.ui.theme.AppTaskTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTaskTheme {

                val rememberNavHostController = rememberNavController()

                NavHost(
                    navController = rememberNavHostController,
                    startDestination = TaskDestination
                ) {
                    taskScreen()
                }
            }
        }
    }
}