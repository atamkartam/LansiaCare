package edu.atamkartam.lansiacare.domain.usecase

import edu.atamkartam.lansiacare.data.repository.SekolahLansiaRepository
import edu.atamkartam.lansiacare.domain.model.SekolahLansia
import kotlinx.coroutines.flow.Flow

class GetSekolahLansiaDetailUseCase(private val repository: SekolahLansiaRepository) {
    operator fun invoke(id: String): Flow<SekolahLansia?> {
        return repository.getSekolahLansiaDetail(id)
    }
}