package edu.atamkartam.lansiacare.data.repository

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import edu.atamkartam.lansiacare.domain.model.SekolahLansia
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class SekolahLansiaRepository(private val database: FirebaseDatabase) {

    // Fungsi untuk mendapatkan daftar artikel secara real-time
    fun getSekolahLansiaList(): Flow<List<SekolahLansia>> = callbackFlow {
        val sekolahRef = database.getReference("sekolah_lansia")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<SekolahLansia>()
                snapshot.children.forEach { dataSnapshot ->
                    val sekolah = dataSnapshot.getValue(SekolahLansia::class.java)?.apply {
                        // Memastikan ID dari key Firebase dimasukkan ke model
                        id = dataSnapshot.key ?: ""
                    }
                    if (sekolah != null) {
                        list.add(sekolah)
                    }
                }
                trySend(list)
            }

            override fun onCancelled(error: DatabaseError) {
                // Mengirim error jika pembatalan terjadi
                close(error.toException())
            }
        }
        sekolahRef.addValueEventListener(listener)
        awaitClose { sekolahRef.removeEventListener(listener) }
    }

    // Fungsi untuk mendapatkan detail artikel berdasarkan ID
    fun getSekolahLansiaDetail(id: String): Flow<SekolahLansia?> = callbackFlow {
        val sekolahRef = database.getReference("sekolah_lansia").child(id)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val sekolah = snapshot.getValue(SekolahLansia::class.java)?.apply {
                    this.id = snapshot.key ?: ""
                }
                trySend(sekolah)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        sekolahRef.addValueEventListener(listener)
        awaitClose { sekolahRef.removeEventListener(listener) }
    }
}