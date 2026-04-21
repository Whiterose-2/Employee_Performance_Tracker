package com.example.employeeperformancetracker.data

import com.google.firebase.database.*
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class EmployeeRepository {
    private val db = FirebaseDatabase.getInstance()
    private val employeeRef = db.getReference("employees")
    private val taskRef = db.getReference("tasks")
    private val evalRef = db.getReference("evaluations")

    // --- EMPLOYEE METHODS ---
    fun getAllEmployees(): Flow<List<Employee>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(s: DataSnapshot) {
                trySend(s.children.mapNotNull { it.getValue(Employee::class.java) })
            }
            override fun onCancelled(e: DatabaseError) { close(e.toException()) }
        }
        employeeRef.addValueEventListener(listener)
        awaitClose { employeeRef.removeEventListener(listener) }
    }

    fun getEmployeeById(id: String): Flow<Employee?> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(s: DataSnapshot) { trySend(s.getValue(Employee::class.java)) }
            override fun onCancelled(e: DatabaseError) { close(e.toException()) }
        }
        employeeRef.child(id).addValueEventListener(listener)
        awaitClose { employeeRef.child(id).removeEventListener(listener) }
    }

    fun insertEmployee(emp: Employee) {
        val key = employeeRef.push().key ?: return
        employeeRef.child(key).setValue(emp.copy(id = key))
    }

    fun updateEmployee(emp: Employee) { employeeRef.child(emp.id).setValue(emp) }

    fun deleteEmployee(emp: Employee) { employeeRef.child(emp.id).removeValue() }

    // --- TASK METHODS ---
    fun getTasksForEmployee(empId: String): Flow<List<Task>> = callbackFlow {
        val query = taskRef.orderByChild("employeeId").equalTo(empId)
        val listener = object : ValueEventListener {
            override fun onDataChange(s: DataSnapshot) {
                trySend(s.children.mapNotNull { it.getValue(Task::class.java) })
            }
            override fun onCancelled(e: DatabaseError) { close(e.toException()) }
        }
        query.addValueEventListener(listener)
        awaitClose { query.removeEventListener(listener) }
    }

    fun insertTask(task: Task) {
        val key = taskRef.push().key ?: return
        taskRef.child(key).setValue(task.copy(id = key))
    }

    fun deleteTask(task: Task) { taskRef.child(task.id).removeValue() }

    // --- EVALUATION METHODS ---
    fun getAllEvaluations(): Flow<List<Performance>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(s: DataSnapshot) {
                trySend(s.children.mapNotNull { it.getValue(Performance::class.java) })
            }
            override fun onCancelled(e: DatabaseError) { close(e.toException()) }
        }
        evalRef.addValueEventListener(listener)
        awaitClose { evalRef.removeEventListener(listener) }
    }

    fun getEvaluationsForEmployee(empId: String): Flow<List<Performance>> = callbackFlow {
        val query = evalRef.orderByChild("employeeId").equalTo(empId)
        val listener = object : ValueEventListener {
            override fun onDataChange(s: DataSnapshot) {
                trySend(s.children.mapNotNull { it.getValue(Performance::class.java) })
            }
            override fun onCancelled(e: DatabaseError) { close(e.toException()) }
        }
        query.addValueEventListener(listener)
        awaitClose { query.removeEventListener(listener) }
    }

    fun insertEvaluation(eval: Performance) {
        val key = evalRef.push().key ?: return
        evalRef.child(key).setValue(eval.copy(id = key))
    }
}