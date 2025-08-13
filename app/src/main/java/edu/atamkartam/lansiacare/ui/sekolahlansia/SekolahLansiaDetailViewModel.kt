package edu.atamkartam.lansiacare.ui.sekolahlansia

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import edu.atamkartam.lansiacare.domain.model.SekolahLansia
import edu.atamkartam.lansiacare.domain.usecase.GetSekolahLansiaDetailUseCase
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class SekolahLansiaDetailViewModel(
    private val getSekolahLansiaDetailUseCase: GetSekolahLansiaDetailUseCase,
    private val sekolahLansiaId: String
) : ViewModel() {

    private val _sekolahLansia = MutableLiveData<SekolahLansia>()
    val sekolahLansia: LiveData<SekolahLansia> = _sekolahLansia

    init {
        getSekolahLansiaDetail()
    }

    private fun getSekolahLansiaDetail() {
        viewModelScope.launch {
            getSekolahLansiaDetailUseCase(sekolahLansiaId).collect {
                _sekolahLansia.postValue(it)
            }
        }
    }
}

class SekolahLansiaDetailViewModelFactory(
    private val getSekolahLansiaDetailUseCase: GetSekolahLansiaDetailUseCase,
    private val sekolahLansiaId: String
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SekolahLansiaDetailViewModel::class.java)) {
            return SekolahLansiaDetailViewModel(getSekolahLansiaDetailUseCase, sekolahLansiaId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}