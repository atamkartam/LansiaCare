package edu.atamkartam.lansiacare.ui.dashboard

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.databinding.FragmentDashboardBinding

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Mengatur click listener untuk navigasi ke setiap fitur
        binding.cardSekolahLansia.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_sekolahLansiaFragment)
        }

        binding.cardKunjungan.setOnClickListener {
            findNavController().navigate(R.id.kunjunganFragment)
        }

        binding.cardObat.setOnClickListener {
            findNavController().navigate(R.id.obatReminderFragment)
        }

        binding.cardProfil.setOnClickListener {
            findNavController().navigate(R.id.profilFragment)
        }

        // BARIS BARU: Menambahkan click listener untuk Hotline 119
        binding.cardHotline.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:119")
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}