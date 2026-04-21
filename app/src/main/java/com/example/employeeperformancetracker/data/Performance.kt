package com.example.employeeperformancetracker.data

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Performance(
    val id: String = "",
    val employeeId: String = "",
    val month: String = "",
    val rating: Double = 0.0,
    val feedback: String = ""
)