// ui/walkthrough/WalkthroughPageFragment.kt
package edu.atamkartam.lansiacare.ui.walkthrough

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.databinding.FragmentWalkthroughPageBinding

class WalkthroughPageFragment : Fragment() {

    private var _binding: FragmentWalkthroughPageBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWalkthroughPageBinding.inflate(inflater, container, false)
        val position = arguments?.getInt(ARG_POSITION) ?: 0

        when(position) {
            0 -> {
                binding.lottieAnimationView.setAnimation(R.raw.lottie_schedule)
                binding.tvTitle.text = "Jadwal Kunjungan Relawan"
                binding.tvDescription.text = "Anda bisa melihat jadwal kunjungan dari relawan yang peduli."
            }
            1 -> {
                binding.lottieAnimationView.setAnimation(R.raw.lottie_reminder)
                binding.tvTitle.text = "Pengingat Minum Obat"
                binding.tvDescription.text = "Jangan lewatkan jadwal minum obat dengan pengingat otomatis."
            }
            2 -> {
                binding.lottieAnimationView.setAnimation(R.raw.lottie_hotline)
                binding.tvTitle.text = "Hotline Bantuan Cepat"
                binding.tvDescription.text = "Akses cepat ke nomor darurat 119 dalam satu sentuhan."
            }
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_POSITION = "position"
        fun newInstance(position: Int) = WalkthroughPageFragment().apply {
            arguments = Bundle().apply {
                putInt(ARG_POSITION, position)
            }
        }
    }
}