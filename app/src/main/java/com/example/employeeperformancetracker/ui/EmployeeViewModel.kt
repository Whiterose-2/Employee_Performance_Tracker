package com.example.employeeperformancetracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employeeperformancetracker.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class EmployeeViewModel(private val repository: EmployeeRepository) : ViewModel() {

    // 1. Employee List State (Renamed to match your Screens)
    val allEmployees: StateFlow<List<Employee>> = repository.getAllEmployees()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // 2. Global Evaluations State (Needed for the Analytics Screen)
    val allEvaluations: StateFlow<List<Performance>> = repository.getAllEvaluations()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // --- DATA RETRIEVAL FUNCTIONS ---

    fun getEmployeeById(id: String): Flow<Employee?> = repository.getEmployeeById(id)

    fun getTasksForEmployee(empId: String): Flow<List<Task>> = repository.getTasksForEmployee(empId)

    fun getEvaluationsForEmployee(empId: String): Flow<List<Performance>> = repository.getEvaluationsForEmployee(empId)

    // --- WRITE OPERATIONS ---

    fun addEmployee(emp: Employee) {
        viewModelScope.launch { repository.insertEmployee(emp) }
    }

    fun updateEmployee(emp: Employee) {
        viewModelScope.launch { repository.updateEmployee(emp) }
    }

    fun deleteEmployee(emp: Employee) {
        viewModelScope.launch { repository.deleteEmployee(emp) }
    }

    fun assignTask(task: Task) {
        viewModelScope.launch { repository.insertTask(task) }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch { repository.deleteTask(task) }
    }

    fun addEvaluation(eval: Performance) {
        viewModelScope.launch { repository.insertEvaluation(eval) }
    }
}