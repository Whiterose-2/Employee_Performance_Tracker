package com.example.employeeperformancetracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employees")
data class Employee(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val role: String,
    val department: String,
    val joiningDate: String,
    val email: String,
    val contact: String
)
