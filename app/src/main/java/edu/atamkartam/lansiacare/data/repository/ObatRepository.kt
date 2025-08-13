package edu.atamkartam.lansiacare.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import edu.atamkartam.lansiacare.domain.model.Obat
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ObatRepository {

    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()
    private val userId = auth.currentUser?.uid

    fun getObatReminders(): Flow<Result<List<Obat>>> = callbackFlow {
        if (userId == null) {
            trySend(Result.failure(Exception("User not logged in")))
            close()
            return@callbackFlow
        }

        val ref = database.getReference("medications").child(userId)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val obatList = snapshot.children.mapNotNull { it.getValue(Obat::class.java) }
                trySend(Result.success(obatList))
            }

            override fun onCancelled(error: DatabaseError) {
                trySend(Result.failure(error.toException()))
            }
        }

        ref.addValueEventListener(listener)

        awaitClose {
            ref.removeEventListener(listener)
        }
    }

    suspend fun addObatReminder(obat: Obat): Result<Unit> {
        return try {
            if (userId == null) {
                return Result.failure(Exception("User not logged in"))
            }
            val newRef = database.getReference("medications").child(userId).push()
            val newObat = obat.copy(id = newRef.key!!)
            newRef.setValue(newObat).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun editObatReminder(obat: Obat): Result<Unit> {
        return try {
            if (userId == null) {
                return Result.failure(Exception("User not logged in"))
            }
            database.getReference("medications").child(userId).child(obat.id).setValue(obat).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteObatReminder(obatId: String): Result<Unit> {
        return try {
            if (userId == null) {
                return Result.failure(Exception("User not logged in"))
            }
            database.getReference("medications").child(userId).child(obatId).removeValue().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}