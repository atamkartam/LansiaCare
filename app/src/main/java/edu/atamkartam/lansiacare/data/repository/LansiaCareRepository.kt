package edu.atamkartam.lansiacare.data.repository

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import edu.atamkartam.lansiacare.data.remote.RelawanDto
import edu.atamkartam.lansiacare.data.remote.UserDto
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import edu.atamkartam.lansiacare.domain.model.JadwalKunjungan
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class LansiaCareRepository(
    private val database: FirebaseDatabase = FirebaseDatabase.getInstance()
) {
    fun getJadwalKunjungan(): Flow<List<JadwalKunjungan>> = callbackFlow {
        val jadwalRef = database.getReference("jadwal_kunjungan")
        val lansiaRef = database.getReference("users")
        val relawanRef = database.getReference("relawan")

        val jadwalListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // Fetch lansia and relawan data first
                lansiaRef.get().addOnSuccessListener { lansiaSnapshot ->
                    val lansiaNames = lansiaSnapshot.children.associate { it.key to it.getValue(UserDto::class.java)?.namaLengkap }
                    relawanRef.get().addOnSuccessListener { relawanSnapshot ->
                        val relawanNames = relawanSnapshot.children.associate { it.key to it.getValue(RelawanDto::class.java)?.nama }

                        val jadwalList = snapshot.children.mapNotNull { dataSnapshot ->
                            // Use getValue with a specific class for correct deserialization
                            val jadwal = dataSnapshot.getValue(JadwalKunjungan::class.java)
                            if (jadwal != null) {
                                jadwal.id = dataSnapshot.key ?: ""
                                jadwal.lansiaName = lansiaNames[jadwal.idLansia] ?: "Nama Lansia Tidak Ditemukan"
                                jadwal.relawanName = relawanNames[jadwal.idRelawan] ?: "Nama Relawan Tidak Ditemukan"
                            }
                            jadwal
                        }
                        // Send the combined data to the flow
                        trySend(jadwalList)
                    }
                }.addOnFailureListener {
                    close(it)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        jadwalRef.addValueEventListener(jadwalListener)

        awaitClose {
            jadwalRef.removeEventListener(jadwalListener)
        }
    }
}