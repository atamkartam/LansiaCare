package edu.atamkartam.lansiacare.ui.obat

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.atamkartam.lansiacare.data.repository.ObatRepository
import edu.atamkartam.lansiacare.domain.model.Obat
import edu.atamkartam.lansiacare.domain.usecase.ObatUseCase
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class ObatReminderViewModel : ViewModel() {

    private val obatUseCase = ObatUseCase(ObatRepository())

    private val _obatReminders = MutableLiveData<List<Obat>>()
    val obatReminders: LiveData<List<Obat>> = _obatReminders

    private val _addResult = MutableLiveData<Result<Unit>>()
    val addResult: LiveData<Result<Unit>> = _addResult

    private val _editResult = MutableLiveData<Result<Unit>>()
    val editResult: LiveData<Result<Unit>> = _editResult

    private val _deleteResult = MutableLiveData<Result<Unit>>()
    val deleteResult: LiveData<Result<Unit>> = _deleteResult

    init {
        loadObatReminders()
    }

    private fun loadObatReminders() {
        viewModelScope.launch {
            obatUseCase.getObatReminders().collect { result ->
                result.onSuccess { obatList ->
                    _obatReminders.postValue(obatList)
                }.onFailure {
                    // Tangani error, misal log atau tampilkan pesan
                }
            }
        }
    }

    fun addReminder(obat: Obat) {
        viewModelScope.launch {
            val result = obatUseCase.addObatReminder(obat)
            _addResult.postValue(result)
        }
    }

    fun editReminder(obat: Obat) {
        viewModelScope.launch {
            val result = obatUseCase.editObatReminder(obat)
            _editResult.postValue(result)
        }
    }

    fun deleteReminder(obatId: String) {
        viewModelScope.launch {
            val result = obatUseCase.deleteObatReminder(obatId)
            _deleteResult.postValue(result)
        }
    }
}