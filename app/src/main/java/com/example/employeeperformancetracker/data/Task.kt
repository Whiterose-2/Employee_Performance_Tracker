package com.example.employeeperformancetracker.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "tasks",
    foreignKeys = [ForeignKey(
        entity = Employee::class,
        parentColumns = arrayOf("id"),
        childColumns = arrayOf("employeeId"),
        onDelete = ForeignKey.CASCADE // If an employee is deleted, their tasks are too
    )]
)
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val employeeId: Int,
    val description: String,
    val status: String, // e.g., Pending, Completed
    val deadline: String
)