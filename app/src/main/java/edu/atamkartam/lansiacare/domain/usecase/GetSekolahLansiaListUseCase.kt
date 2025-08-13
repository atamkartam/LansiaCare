package edu.atamkartam.lansiacare.domain.usecase

import edu.atamkartam.lansiacare.data.repository.SekolahLansiaRepository
import edu.atamkartam.lansiacare.domain.model.SekolahLansia
import kotlinx.coroutines.flow.Flow

class GetSekolahLansiaListUseCase(private val repository: SekolahLansiaRepository) {
    operator fun invoke(): Flow<List<SekolahLansia>> {
        return repository.getSekolahLansiaList()
    }
}