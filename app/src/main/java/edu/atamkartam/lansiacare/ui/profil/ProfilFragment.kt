package edu.atamkartam.lansiacare.ui.profil

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.databinding.FragmentProfilBinding

class ProfilFragment : Fragment() {

    private var _binding: FragmentProfilBinding? = null
    private val binding get() = _binding!!

    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadUserProfile()

        // Menambahkan listener untuk tombol edit kontak, alamat, dan riwayat kesehatan
        binding.btnEditContact.setOnClickListener { showEditDialog("contact", "Kontak Darurat", binding.tvEmergencyContact.text.toString()) }
        binding.btnEditAddress.setOnClickListener { showEditDialog("alamat", "Alamat", binding.tvAddress.text.toString()) }
        binding.btnEditMedicalHistory.setOnClickListener { showEditDialog("medicalHistory", "Riwayat Kesehatan", binding.tvMedicalHistory.text.toString()) }

        // Menambahkan listener untuk tombol logout
        binding.btnLogout.setOnClickListener {
            logoutUser()
        }
    }

    private fun loadUserProfile() {
        val userId = auth.currentUser?.uid
        if (userId != null) {
            val userRef = database.getReference("users").child(userId)

            userRef.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val namaLengkap = snapshot.child("namaLengkap").getValue(String::class.java)
                        val email = snapshot.child("email").getValue(String::class.java)
                        val alamat = snapshot.child("alamat").getValue(String::class.java)
                        val kontak = snapshot.child("contact").getValue(String::class.java)
                        val riwayatKesehatan = snapshot.child("medicalHistory").getValue(String::class.java)

                        binding.tvFullName.text = namaLengkap ?: "Nama tidak ditemukan"
                        binding.tvEmail.text = email ?: "Email tidak ditemukan"
                        binding.tvAddress.text = alamat ?: "Alamat tidak tersedia"
                        binding.tvEmergencyContact.text = kontak ?: "Nomor Tidak Ada"
                        binding.tvMedicalHistory.text = riwayatKesehatan ?: "Riwayat kesehatan tidak tersedia"
                    } else {
                        Toast.makeText(requireContext(), "Data profil tidak ditemukan.", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(requireContext(), "Gagal memuat profil: ${error.message}", Toast.LENGTH_SHORT).show()
                }
            })
        } else {
            Toast.makeText(requireContext(), "Silakan login untuk melihat profil.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showEditDialog(dataKey: String, title: String, currentValue: String) {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Edit $title")
        val input = EditText(requireContext())
        input.setText(currentValue)
        builder.setView(input)

        builder.setPositiveButton("Simpan") { dialog, _ ->
            val newValue = input.text.toString()
            if (newValue.isNotBlank()) {
                saveUserData(dataKey, newValue)
            } else {
                Toast.makeText(requireContext(), "$title tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }
        builder.setNegativeButton("Batal") { dialog, _ ->
            dialog.cancel()
        }
        builder.show()
    }

    private fun saveUserData(dataKey: String, value: String) {
        val userId = auth.currentUser?.uid
        if (userId != null) {
            val userRef = database.getReference("users").child(userId)
            val updates = mapOf(dataKey to value)

            userRef.updateChildren(updates)
                .addOnSuccessListener {
                    Toast.makeText(requireContext(), "Berhasil memperbarui data.", Toast.LENGTH_SHORT).show()
                    loadUserProfile() // Memuat ulang data setelah berhasil update
                }
                .addOnFailureListener {
                    Toast.makeText(requireContext(), "Gagal memperbarui data.", Toast.LENGTH_SHORT).show()
                }
        }
    }

    private fun logoutUser() {
        // Hapus status login lokal jika ada
        val sharedPref = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putBoolean("is_logged_in", false)
            apply()
        }

        // Logout dari Firebase
        auth.signOut()

        // Navigasi kembali ke LoginFragment, menghapus semua history navigasi
        findNavController().navigate(R.id.action_profilFragment_to_loginFragment)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}