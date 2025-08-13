package edu.atamkartam.lansiacare.ui.kunjungan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import edu.atamkartam.lansiacare.domain.usecase.GetJadwalKunjunganUseCase

class KunjunganViewModelFactory(
    private val getJadwalKunjunganUseCase: GetJadwalKunjunganUseCase
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(KunjunganViewModel::class.java)) {
            return KunjunganViewModel(getJadwalKunjunganUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}