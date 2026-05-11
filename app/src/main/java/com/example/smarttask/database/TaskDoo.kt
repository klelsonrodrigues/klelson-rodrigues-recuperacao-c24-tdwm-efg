package com.example.smarttask.database

import androidx.room.*
import com.seu.pacote.models.Task

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks")
    fun getAllTasks(): List<Task>

    @Query("SELECT * FROM tasks WHERE isCompleted = 1")
    fun getCompletedTasks(): List<Task>

    @Query("SELECT * FROM tasks WHERE isCompleted = 0")
    fun getPendingTasks(): List<Task>

    @Update
    fun update(task: Task)

    @Insert
    fun insert(task: Task)
}