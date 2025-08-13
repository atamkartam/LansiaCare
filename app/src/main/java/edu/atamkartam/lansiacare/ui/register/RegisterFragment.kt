// ui/register/RegisterFragment.kt
package edu.atamkartam.lansiacare.ui.register

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.databinding.FragmentRegisterBinding

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: RegisterViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[RegisterViewModel::class.java]

        binding.btnRegister.setOnClickListener {
            val namaLengkap = binding.etName.text.toString()
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (namaLengkap.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                viewModel.register(namaLengkap, email, password)
            } else {
                Toast.makeText(requireContext(), "Semua kolom harus diisi", Toast.LENGTH_SHORT).show()
            }
        }

        // Listener untuk tombol kembali ke login
        binding.tvLoginRedirect.setOnClickListener {
            findNavController().popBackStack() // Kembali ke fragment sebelumnya (LoginFragment)
        }

        viewModel.registerResult.observe(viewLifecycleOwner) { result ->
            if (result.isSuccess) {
                Toast.makeText(requireContext(), "Registrasi Berhasil!", Toast.LENGTH_SHORT).show()
                // Pindah ke dashboard setelah registrasi berhasil
                findNavController().navigate(R.id.action_registerFragment_to_dashboardFragment)
            } else {
                Toast.makeText(requireContext(), "Registrasi gagal: ${result.exceptionOrNull()?.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}