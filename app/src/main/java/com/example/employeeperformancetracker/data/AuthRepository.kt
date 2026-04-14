package com.example.employeeperformancetracker.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthRepository {
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    suspend fun registerUser(name: String, email: String, mobile: String, role: String, password: String): Result<Unit> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            val userId = result.user?.uid ?: throw Exception("Auth failed")

            val userMap = hashMapOf(
                "name" to name,
                "email" to email,
                "mobile" to mobile,
                "role" to role,
                "uid" to userId
            )

            // We use .set() without .await() here to prevent the 'circling' hang
            // The user is created in Auth first, which is the most important part
            db.collection("users").document(userId).set(userMap)

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun loginUser(email: String, password: String): Result<String> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val userId = result.user?.uid ?: throw Exception("Login failed")

            val doc = db.collection("users").document(userId).get().await()
            val role = doc.getString("role") ?: "Employee"
            Result.success(role)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}