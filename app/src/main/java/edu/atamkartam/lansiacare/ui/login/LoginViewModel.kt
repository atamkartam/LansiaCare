// ui/login/LoginViewModel.kt
package edu.atamkartam.lansiacare.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.atamkartam.lansiacare.data.repository.AuthRepository
import edu.atamkartam.lansiacare.domain.usecase.LoginUseCase
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val authRepository = AuthRepository()
    private val loginUseCase = LoginUseCase(authRepository)

    private val _loginResult = MutableLiveData<Result<Boolean>>()
    val loginResult: LiveData<Result<Boolean>> = _loginResult

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val result = loginUseCase.execute(email, password)
            if (result.isSuccess) {
                _loginResult.postValue(Result.success(true))
            } else {
                _loginResult.postValue(Result.failure(result.exceptionOrNull() ?: Exception("Login gagal")))
            }
        }
    }
}