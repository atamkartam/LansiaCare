package edu.atamkartam.lansiacare.ui.sekolahlansia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.firebase.database.FirebaseDatabase
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.data.repository.SekolahLansiaRepository
import edu.atamkartam.lansiacare.domain.usecase.GetSekolahLansiaDetailUseCase

class SekolahLansiaDetailFragment : Fragment() {

    private lateinit var sekolahLansiaId: String

    private val repository by lazy {
        SekolahLansiaRepository(FirebaseDatabase.getInstance())
    }

    private val getSekolahLansiaDetailUseCase by lazy {
        GetSekolahLansiaDetailUseCase(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sekolahLansiaId = arguments?.getString("sekolahLansiaId") ?: ""
    }

    private val viewModelFactory by lazy {
        SekolahLansiaDetailViewModelFactory(getSekolahLansiaDetailUseCase, sekolahLansiaId)
    }

    private val viewModel: SekolahLansiaDetailViewModel by viewModels { viewModelFactory }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_sekolah_lansia_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvDetailJudul: TextView = view.findViewById(R.id.tvDetailJudul)
        val tvDetailTanggal: TextView = view.findViewById(R.id.tvDetailTanggal)
        val tvDetailIsi: TextView = view.findViewById(R.id.tvDetailIsi)

        viewModel.sekolahLansia.observe(viewLifecycleOwner) { sekolahLansia ->
            sekolahLansia?.let {
                tvDetailJudul.text = it.judul
                tvDetailTanggal.text = it.tanggalPublikasi
                tvDetailIsi.text = it.isiArtikel
            }
        }
    }
}