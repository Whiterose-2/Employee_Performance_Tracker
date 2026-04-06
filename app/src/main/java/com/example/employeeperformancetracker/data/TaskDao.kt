package com.example.employeeperformancetracker.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTask(task: Task)

    @Update
    suspend fun updateTask(task: Task)

    @Delete
    suspend fun deleteTask(task: Task)

    // Grabs all tasks for a specific employee
    @Query("SELECT * FROM tasks WHERE employeeId = :empId ORDER BY deadline ASC")
    fun getTasksForEmployee(empId: Int): Flow<List<Task>>
}