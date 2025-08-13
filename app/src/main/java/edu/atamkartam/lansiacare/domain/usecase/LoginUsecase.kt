package edu.atamkartam.lansiacare.domain.usecase

import edu.atamkartam.lansiacare.data.repository.AuthRepository
import edu.atamkartam.lansiacare.domain.model.User

class LoginUseCase(private val authRepository: AuthRepository) {
    suspend fun execute(email: String, password: String): Result<User> {
        // Logika bisnis bisa ditambahkan di sini, misalnya validasi email/password
        return authRepository.login(email, password)
    }
}