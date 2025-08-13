// domain/usecase/ObatUseCase.kt
package edu.atamkartam.lansiacare.domain.usecase

import edu.atamkartam.lansiacare.data.repository.ObatRepository
import edu.atamkartam.lansiacare.domain.model.Obat
import kotlinx.coroutines.flow.Flow

class ObatUseCase(private val repository: ObatRepository) {

    fun getObatReminders(): Flow<Result<List<Obat>>> {
        return repository.getObatReminders()
    }

    suspend fun addObatReminder(obat: Obat): Result<Unit> {
        return repository.addObatReminder(obat)
    }

    suspend fun editObatReminder(obat: Obat): Result<Unit> {
        return repository.editObatReminder(obat)
    }

    suspend fun deleteObatReminder(obatId: String): Result<Unit> {
        return repository.deleteObatReminder(obatId)
    }
}