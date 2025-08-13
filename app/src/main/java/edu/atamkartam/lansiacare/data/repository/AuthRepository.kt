// data/repository/AuthRepository.kt
package edu.atamkartam.lansiacare.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import edu.atamkartam.lansiacare.domain.model.User
import kotlinx.coroutines.tasks.await

class AuthRepository {
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()

    suspend fun login(email: String, password: String): Result<User> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user

            if (firebaseUser != null) {
                // Ambil data nama lengkap dari Realtime Database
                val snapshot = database.getReference("users").child(firebaseUser.uid).get().await()
                val namaLengkap = snapshot.child("namaLengkap").getValue(String::class.java)

                if (namaLengkap != null) {
                    Result.success(User(firebaseUser.uid, email, namaLengkap))
                } else {
                    Result.failure(Exception("Login berhasil, tapi data nama lengkap tidak ditemukan di database."))
                }
            } else {
                Result.failure(Exception("Login gagal. Pengguna tidak ditemukan."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(namaLengkap: String, email: String, password: String): Result<User> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = authResult.user

            if (firebaseUser != null) {
                val userRef = database.getReference("users").child(firebaseUser.uid)
                val userProfile = mapOf(
                    "namaLengkap" to namaLengkap,
                    "email" to email,
                    "role" to "lansia"
                )
                userRef.setValue(userProfile).await()
                Result.success(User(firebaseUser.uid, email, namaLengkap))
            } else {
                Result.failure(Exception("Registrasi gagal. Pengguna tidak ditemukan."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}