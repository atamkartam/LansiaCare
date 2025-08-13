// domain/usecase/RegisterUseCase.kt
package edu.atamkartam.lansiacare.domain.usecase

import edu.atamkartam.lansiacare.data.repository.AuthRepository
import edu.atamkartam.lansiacare.domain.model.User

class RegisterUseCase(private val authRepository: AuthRepository) {
    suspend fun execute(namaLengkap: String, email: String, password: String): Result<User> {
        // Panggil fungsi "register" yang ada di AuthRepository
        return authRepository.register(namaLengkap, email, password)
    }
}