// ui/register/RegisterViewModel.kt
package edu.atamkartam.lansiacare.ui.register

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.atamkartam.lansiacare.data.repository.AuthRepository
import edu.atamkartam.lansiacare.domain.model.User
import edu.atamkartam.lansiacare.domain.usecase.RegisterUseCase
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {

    private val authRepository = AuthRepository()
    private val registerUseCase = RegisterUseCase(authRepository)

    private val _registerResult = MutableLiveData<Result<User>>()
    val registerResult: LiveData<Result<User>> = _registerResult

    fun register(namaLengkap: String, email: String, password: String) {
        viewModelScope.launch {
            val result = registerUseCase.execute(namaLengkap, email, password)
            _registerResult.postValue(result)
        }
    }
}