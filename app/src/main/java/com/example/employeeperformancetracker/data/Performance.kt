package com.example.employeeperformancetracker.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "performance_evaluations",
    foreignKeys = [ForeignKey(
        entity = Employee::class,
        parentColumns = arrayOf("id"),
        childColumns = arrayOf("employeeId"),
        onDelete = ForeignKey.CASCADE
    )]
)
data class Performance(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val employeeId: Int,
    val date: String,
    val qualityScore: Int,
    val timelinessScore: Int,
    val attendanceScore: Int,
    val communicationScore: Int,
    val innovationScore: Int,
    val overallRating: Float,
    val remarks: String
)