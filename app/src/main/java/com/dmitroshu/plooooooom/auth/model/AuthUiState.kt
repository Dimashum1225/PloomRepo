package com.dmitroshu.plooooooom.auth.model

data class AuthUiState(
    val isLoading: Boolean = false,
    val email: String = "",
    val password: String = ""
)
