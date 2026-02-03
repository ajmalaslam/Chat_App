package com.ajmal.chatapp.features.authentication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ajmal.chatapp.data.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuthException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
class AuthenticationViewModel(
    private val authRepository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthenticationUiState())
    val uiState: StateFlow<AuthenticationUiState> = _uiState.asStateFlow()

    private val _effect = Channel<AuthenticationEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: AuthenticationIntent) {
        when (intent) {
            is AuthenticationIntent.EmailChanged -> {
                _uiState.update { it.copy(email = intent.email) }
            }

            is AuthenticationIntent.PasswordChanged -> {
                _uiState.update { it.copy(password = intent.password) }
            }

            is AuthenticationIntent.FirstNameChanged -> {
                _uiState.update { it.copy(firstName = intent.firstName) }
            }

            is AuthenticationIntent.LastNameChanged -> {
                _uiState.update { it.copy(lastName = intent.lastName) }
            }

            AuthenticationIntent.LoginClicked -> {
                login()
            }

            AuthenticationIntent.RegistrationClicked -> {
                createUserWithProfile()
            }
            AuthenticationIntent.LogOutClicked -> {
                logout()
            }
        }
    }

    private fun login() {
        val state = _uiState.value
        val emailError = validateEmail(state.email)
        val passwordError = validatePassword(state.password)

        if (emailError != null || passwordError != null) {
            _uiState.update {
                it.copy(
                    emailError = emailError,
                    passwordError = passwordError
                )
            }
            return
        }



        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {
                // ⏳ Await repository
                authRepository.login(email = state.email, password = state.password)

                _uiState.update { it.copy(isLoading = false) }

                _effect.send(AuthenticationEffect.ShowSnackbar(message = "Success", isSuccess = true))
                _effect.send(AuthenticationEffect.NavigateToDashBoardScreen)

            }
            catch (e: FirebaseAuthException) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Authentication failed"
                    )
                }
                _effect.send(AuthenticationEffect.ShowSnackbar(message = "Invalid Credentials", isSuccess = false))

            }

        }
    }

    private fun createUserWithProfile() {
        val state = _uiState.value

        if (state.email.isBlank() || state.password.isBlank()||state.firstName.isBlank()) {
            _uiState.update {
                it.copy(error = "Email and password and firstName cannot be empty")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {
                // ⏳ Await repository
                authRepository.createUserWithProfile(
                    email = state.email,
                    password = state.password,
                    firstName=state.firstName,
                    lastName=state.lastName,
                )

                _uiState.update { it.copy(isLoading = false) }
                _effect.send(AuthenticationEffect.NavigateToDashBoardScreen)

            }
            catch (e: FirebaseAuthException) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Authentication failed"
                    )
                }

            }

        }
    }

    private fun logout() {

        viewModelScope.launch {
            try{
                _uiState.update { it.copy(isLoading = true) }

                authRepository.logout()

                _uiState.update { it.copy(isLoading = false) }
                _effect.send(AuthenticationEffect.NavigateToAppEntry)
            }catch(e:FirebaseAuthException){}

        }
    }


    private fun validateEmail(email: String): String? {
        return when {
            email.isBlank() -> "Email cannot be empty"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Invalid email format"
            else -> null
        }
    }
    private fun validatePassword(password: String): String? {
        return when {
            password.isBlank() -> "Password cannot be empty"
            password.length < 6 -> "Password must be at least 6 characters"
            else -> null
        }
    }
}