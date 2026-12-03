package com.example.studyplanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyplanner.data.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import android.util.Patterns
import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isLoggedIn: Boolean = false,
    val userEmail: String? = null
)

class AuthViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AuthUiState(
            isLoggedIn = repository.isLoggedIn(),
            userEmail = repository.currentUserEmail()
        )
    )
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun onEmailChange(value: String) =
        _uiState.update { it.copy(email = value, errorMessage = null) }

    fun onPasswordChange(value: String) =
        _uiState.update { it.copy(password = value, errorMessage = null) }

    fun signIn() = authenticate(createAccount = false)

    fun signUp() = authenticate(createAccount = true)

    fun signOut() {
        repository.signOut()
        _uiState.value = AuthUiState()
    }

    private fun authenticate(createAccount: Boolean) {
        val email = _uiState.value.email.trim()
        val password = _uiState.value.password
        val inputError = when {
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Enter a valid email"
            password.length < 6 -> "Password must be at least 6 characters"
            else -> null
        }
        if (inputError != null) {
            _uiState.update { it.copy(errorMessage = inputError) }
            return
        }
        if (_uiState.value.isLoading) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                if (createAccount) {
                    repository.signUp(email, password)
                } else {
                    repository.signIn(email, password)
                }
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isLoggedIn = true,
                        userEmail = repository.currentUserEmail()
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(isLoading = false, errorMessage = e.toMessage())
                }
            }
        }
    }
    private fun Exception.toMessage(): String = when (this) {
        is FirebaseAuthWeakPasswordException -> "Password is too weak"
        is FirebaseAuthUserCollisionException -> "An account with this email already exists"
        is FirebaseAuthInvalidUserException -> "No account found with this email"
        is FirebaseAuthInvalidCredentialsException -> "Wrong email or password"
        is FirebaseNetworkException -> "No internet connection. Try again."
        else -> "Something went wrong. Please try again."
    }
}