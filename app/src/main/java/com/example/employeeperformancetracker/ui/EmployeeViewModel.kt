package com.example.employeeperformancetracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.employeeperformancetracker.data.Employee
import com.example.employeeperformancetracker.data.EmployeeRepository
import com.example.employeeperformancetracker.data.Performance
import com.example.employeeperformancetracker.data.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EmployeeViewModel(private val repository: EmployeeRepository) : ViewModel() {

    // Exposes the list of all employees
    val employeeList: StateFlow<List<Employee>> = repository.getAllEmployees()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // NEW: Exposes ALL performance evaluations for the Analytics screen
    val allEvaluations: StateFlow<List<Performance>> = repository.getAllEvaluations()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addEmployee(employee: Employee) {
        viewModelScope.launch {
            repository.insertEmployee(employee)
        }
    }
    // --- NEW CRUD OPERATIONS ---
    fun updateEmployee(employee: Employee) {
        viewModelScope.launch { repository.updateEmployee(employee) }
    }


    fun deleteEmployee(employee: Employee) {
        viewModelScope.launch {
            repository.deleteEmployee(employee)
        }
    }

    fun getEmployeeById(id: Int): Flow<Employee> {
        return repository.getEmployeeById(id)
    }

    fun getTasksForEmployee(empId: Int): Flow<List<Task>> {
        return repository.getTasksForEmployee(empId)
    }

    fun getEvaluationsForEmployee(empId: Int): Flow<List<Performance>> {
        return repository.getEvaluationsForEmployee(empId)
    }

    fun assignTask(task: Task) {
        viewModelScope.launch {
            repository.insertTask(task)
        }
    }
    fun deleteTask(task: Task) {
        viewModelScope.launch { repository.deleteTask(task) }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch { repository.updateTask(task) }
    }

    fun addEvaluation(performance: Performance) {
        viewModelScope.launch {
            repository.insertPerformance(performance)
        }
    }
}

class EmployeeViewModelFactory(private val repository: EmployeeRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EmployeeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return EmployeeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}