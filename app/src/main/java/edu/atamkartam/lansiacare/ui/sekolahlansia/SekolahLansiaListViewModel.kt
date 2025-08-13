package edu.atamkartam.lansiacare.ui.sekolahlansia

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import edu.atamkartam.lansiacare.domain.model.SekolahLansia
import edu.atamkartam.lansiacare.domain.usecase.GetSekolahLansiaListUseCase
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class SekolahLansiaListViewModel(private val getSekolahLansiaListUseCase: GetSekolahLansiaListUseCase) : ViewModel() {

    private val _sekolahLansiaList = MutableLiveData<List<SekolahLansia>>()
    val sekolahLansiaList: LiveData<List<SekolahLansia>> = _sekolahLansiaList

    init {
        getSekolahLansiaList()
    }

    private fun getSekolahLansiaList() {
        viewModelScope.launch {
            getSekolahLansiaListUseCase().collect { list ->
                _sekolahLansiaList.postValue(list)
            }
        }
    }
}

class SekolahLansiaListViewModelFactory(
    private val getSekolahLansiaListUseCase: GetSekolahLansiaListUseCase
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SekolahLansiaListViewModel::class.java)) {
            return SekolahLansiaListViewModel(getSekolahLansiaListUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}