package com.example.employeeperformancetracker.data

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Employee(
    val id: String = "", // Firebase uses String IDs (push keys)
    val name: String = "",
    val role: String = "",
    val department: String = "",
    val joiningDate: String = "",
    val email: String = "",
    val contact: String = ""
)