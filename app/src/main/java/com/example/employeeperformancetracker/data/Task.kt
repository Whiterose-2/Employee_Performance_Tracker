package com.example.employeeperformancetracker.data

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Task(
    val id: String = "",
    val employeeId: String = "",
    val taskDescription: String = "",
    val dueDate: String = "",
    val status: String = "Pending"
)