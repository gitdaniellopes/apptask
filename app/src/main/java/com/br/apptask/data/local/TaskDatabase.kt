package com.br.apptask.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.br.apptask.data.local.dao.TaskDao
import com.br.apptask.data.local.entity.TaskEntity

@Database(entities = [TaskEntity::class], version = 1)
abstract class TaskDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
}