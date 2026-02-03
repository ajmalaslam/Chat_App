package com.ajmal.chatapp.features.authentication

sealed class AuthenticationEffect {
    data class ShowSnackbar(
        val message: String,
        val isSuccess: Boolean
    ) : AuthenticationEffect()
    object NavigateToDashBoardScreen : AuthenticationEffect()

    object NavigateToAppEntry : AuthenticationEffect()


}