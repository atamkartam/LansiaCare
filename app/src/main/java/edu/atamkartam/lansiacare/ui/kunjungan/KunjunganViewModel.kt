package edu.atamkartam.lansiacare.ui.kunjungan

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.atamkartam.lansiacare.domain.model.JadwalKunjungan
import edu.atamkartam.lansiacare.domain.usecase.GetJadwalKunjunganUseCase
import kotlinx.coroutines.launch

class KunjunganViewModel(
    private val getJadwalKunjunganUseCase: GetJadwalKunjunganUseCase
) : ViewModel() {

    private val _jadwalKunjungan = MutableLiveData<List<JadwalKunjungan>>()
    val jadwalKunjungan: LiveData<List<JadwalKunjungan>> = _jadwalKunjungan

    init {
        getJadwalKunjungan()
    }

    private fun getJadwalKunjungan() {
        viewModelScope.launch {
            getJadwalKunjunganUseCase().collect {
                _jadwalKunjungan.postValue(it)
            }
        }
    }
}