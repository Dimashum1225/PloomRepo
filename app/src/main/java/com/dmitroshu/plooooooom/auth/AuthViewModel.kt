package com.dmitroshu.plooooooom.auth

import androidx.lifecycle.ViewModel
import com.dmitroshu.plooooooom.auth.model.AuthUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel: ViewModel() {

    private val _uiState: MutableStateFlow<AuthUiState> = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    fun onEmailChanged() = Unit
    fun onPasswordChanged() = Unit
    fun onEyeIconClick() = Unit
    fun onResetPasswordClick() = Unit
    fun onLoginClick() = Unit
    fun onSignUpClick() = Unit
}