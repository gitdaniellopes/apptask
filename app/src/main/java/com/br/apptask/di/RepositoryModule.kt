package com.br.apptask.di

import com.br.apptask.data.repository.TaskRepositoryImpl
import com.br.apptask.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    fun bindTaskRepository(
        impl: TaskRepositoryImpl
    ): TaskRepository
}