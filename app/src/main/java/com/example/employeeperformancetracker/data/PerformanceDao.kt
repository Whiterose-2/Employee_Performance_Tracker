package com.example.employeeperformancetracker.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PerformanceDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPerformance(performance: Performance)

    // Grabs all performance evaluations for a specific employee
    @Query("SELECT * FROM performance_evaluations WHERE employeeId = :empId ORDER BY date DESC")
    fun getEvaluationsForEmployee(empId: Int): Flow<List<Performance>>

    // NEW: Grabs EVERY evaluation in the database for the Analytics Dashboard
    @Query("SELECT * FROM performance_evaluations")
    fun getAllEvaluations(): Flow<List<Performance>>
}