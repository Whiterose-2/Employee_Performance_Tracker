package com.example.employeeperformancetracker.data

import kotlinx.coroutines.flow.Flow

class EmployeeRepository(
    private val employeeDao: EmployeeDao,
    private val taskDao: TaskDao,
    private val performanceDao: PerformanceDao
) {
    // --- Employee Operations ---
    fun getAllEmployees(): Flow<List<Employee>> = employeeDao.getAllEmployees()

    fun getEmployeeById(id: Int): Flow<Employee> = employeeDao.getEmployeeById(id)

    suspend fun insertEmployee(employee: Employee) = employeeDao.insertEmployee(employee)

    suspend fun updateEmployee(employee: Employee) = employeeDao.updateEmployee(employee)

    suspend fun deleteEmployee(employee: Employee) = employeeDao.deleteEmployee(employee)

    // --- Task Operations ---
    fun getTasksForEmployee(empId: Int): Flow<List<Task>> = taskDao.getTasksForEmployee(empId)

    suspend fun insertTask(task: Task) = taskDao.insertTask(task)

    suspend fun updateTask(task: Task) = taskDao.updateTask(task)

    suspend fun deleteTask(task: Task) = taskDao.deleteTask(task)

    // --- Performance Operations ---
    fun getEvaluationsForEmployee(empId: Int): Flow<List<Performance>> = performanceDao.getEvaluationsForEmployee(empId)

    // NEW: Expose all evaluations for Analytics
    fun getAllEvaluations(): Flow<List<Performance>> = performanceDao.getAllEvaluations()

    suspend fun insertPerformance(performance: Performance) = performanceDao.insertPerformance(performance)
}