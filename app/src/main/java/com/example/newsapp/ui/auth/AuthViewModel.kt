package com.example.newsapp.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _signupState = MutableStateFlow(AuthUiState())
    val signupState: StateFlow<AuthUiState> = _signupState.asStateFlow()

    private val _loginState = MutableStateFlow(AuthUiState())
    val loginState: StateFlow<AuthUiState> = _loginState.asStateFlow()

    fun signup(username: String, password: String) {
        viewModelScope.launch {
            _signupState.value = AuthUiState(isLoading = true)

            val result = repository.signup(username, password)

            _signupState.value = if (result.isSuccess) {
                AuthUiState(isLoading = false, isSuccess = true)
            } else {
                AuthUiState(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message
                )
            }
        }
    }

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = AuthUiState(isLoading = true)

            val result = repository.login(username, password)

            _loginState.value = if (result.isSuccess) {
                AuthUiState(isLoading = false, isSuccess = true)
            } else {
                AuthUiState(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message
                )
            }
        }
    }

    fun resetSignupState() {
        _signupState.value = AuthUiState()
    }

    fun resetLoginState() {
        _loginState.value = AuthUiState()
    }

    fun isLoggedIn(): Boolean {
        return repository.isLoggedIn()
    }

    fun logout() {
        repository.logout()
    }
}