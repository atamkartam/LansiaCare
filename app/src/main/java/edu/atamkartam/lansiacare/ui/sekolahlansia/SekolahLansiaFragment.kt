package edu.atamkartam.lansiacare.ui.sekolahlansia

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase
import edu.atamkartam.lansiacare.R
import edu.atamkartam.lansiacare.data.repository.SekolahLansiaRepository
import edu.atamkartam.lansiacare.domain.model.SekolahLansia
import edu.atamkartam.lansiacare.domain.usecase.GetSekolahLansiaListUseCase

class SekolahLansiaFragment : Fragment() {

    private val repository by lazy {
        SekolahLansiaRepository(FirebaseDatabase.getInstance())
    }

    private val getSekolahLansiaListUseCase by lazy {
        GetSekolahLansiaListUseCase(repository)
    }

    private val viewModelFactory by lazy {
        SekolahLansiaListViewModelFactory(getSekolahLansiaListUseCase)
    }

    private val viewModel: SekolahLansiaListViewModel by viewModels { viewModelFactory }
    private lateinit var adapter: SekolahLansiaAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_sekolah_lansia, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rvSekolahLansia = view.findViewById<RecyclerView>(R.id.rvSekolahLansia)
        adapter = SekolahLansiaAdapter(mutableListOf()) { sekolah ->
            val bundle = Bundle().apply {
                putString("sekolahLansiaId", sekolah.id)
            }
            findNavController().navigate(R.id.action_sekolahLansiaFragment_to_sekolahLansiaDetailFragment, bundle)
        }

        rvSekolahLansia.layoutManager = LinearLayoutManager(requireContext())
        rvSekolahLansia.adapter = adapter

        viewModel.sekolahLansiaList.observe(viewLifecycleOwner) { sekolahList ->
            adapter.updateData(sekolahList)
        }
    }
}