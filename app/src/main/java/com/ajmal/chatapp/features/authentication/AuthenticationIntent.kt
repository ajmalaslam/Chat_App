package com.ajmal.chatapp.features.authentication

sealed interface AuthenticationIntent {

    data class FirstNameChanged(val firstName: String) : AuthenticationIntent

    data class LastNameChanged(val lastName: String) : AuthenticationIntent
    data class EmailChanged(val email: String) : AuthenticationIntent

    data class PasswordChanged(val password: String) : AuthenticationIntent


    object LoginClicked : AuthenticationIntent
    object RegistrationClicked : AuthenticationIntent

    object LogOutClicked : AuthenticationIntent
}
