package edu.atamkartam.lansiacare.ui.kunjungan

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.data.repository.LansiaCareRepository
import edu.atamkartam.lansiacare.domain.usecase.GetJadwalKunjunganUseCase
import edu.atamkartam.lansiacare.ui.kunjungan.KunjunganAdapter

class KunjunganFragment : Fragment() {

    private val repository by lazy {
        LansiaCareRepository(FirebaseDatabase.getInstance())
    }

    private val getJadwalKunjunganUseCase by lazy {
        GetJadwalKunjunganUseCase(repository)
    }

    private val viewModelFactory by lazy {
        KunjunganViewModelFactory(getJadwalKunjunganUseCase)
    }

    private val viewModel: KunjunganViewModel by viewModels { viewModelFactory }
    private lateinit var kunjunganAdapter: KunjunganAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_kunjungan, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvKunjungan = view.findViewById<RecyclerView>(R.id.rvKunjungan)
        kunjunganAdapter = KunjunganAdapter(mutableListOf())
        rvKunjungan.layoutManager = LinearLayoutManager(requireContext())
        rvKunjungan.adapter = kunjunganAdapter

        viewModel.jadwalKunjungan.observe(viewLifecycleOwner) { jadwalList ->
            kunjunganAdapter.updateData(jadwalList)
        }
    }
}