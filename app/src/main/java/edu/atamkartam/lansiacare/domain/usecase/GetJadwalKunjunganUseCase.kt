package edu.atamkartam.lansiacare.domain.usecase

import edu.atamkartam.lansiacare.data.repository.LansiaCareRepository
import kotlinx.coroutines.flow.Flow
import edu.atamkartam.lansiacare.domain.model.JadwalKunjungan

class GetJadwalKunjunganUseCase(
    private val repository: LansiaCareRepository
) {
    operator fun invoke(): Flow<List<JadwalKunjungan>> {
        return repository.getJadwalKunjungan()
    }
}