package com.dmitroshu.plooooooom.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmitroshu.plooooooom.R
import com.dmitroshu.plooooooom.ui.theme.PlooooooomTheme

private const val PRIMARY = 0xFFAECBFA
private const val TEXT_COLOR = 0xFF495E86
private const val NEUTRAL = 0xFFF8F9FA
private const val TERTIARY = 0xFFEEF2F9

@Composable
fun AuthScreen(viewModel: AuthViewModel) {
    val state = viewModel.uiState.collectAsStateWithLifecycle()

    AuthScreenContent(
        email = state.value.email,
        onEmailChanged = { viewModel.onEmailChanged() },
        password = state.value.password,
        onPasswordChanged = { viewModel.onPasswordChanged() },
        onEyeIconClick = { viewModel.onEyeIconClick() },
        onResetPasswordClick = { viewModel.onResetPasswordClick() },
        onLoginClick = { viewModel.onLoginClick() },
        onSignUpClick = {viewModel.onSignUpClick()}
    )
}

@Composable
fun AuthScreenContent(
    email: String,
    onEmailChanged: (String) -> Unit,
    password: String,
    onPasswordChanged: (String) -> Unit,
    isPasswordVisible: Boolean = false,
    onEyeIconClick: () -> Unit,
    onResetPasswordClick: () -> Unit,
    onLoginClick: () -> Unit,
    buttonEnabled: Boolean = false,
    onSignUpClick: () -> Unit
) {
    Scaffold(
        containerColor = Color(TERTIARY)
    ) { paddingValues ->
        Column() {
            Text(
                text = "PLUUM",
                textAlign = TextAlign.Center,
                color = Color(TEXT_COLOR),
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Black,
                fontSize = 40.sp,
                letterSpacing = (-1).sp,
                modifier = Modifier
                    .padding(
                        top = 30.dp,
                        bottom = 8.dp
                    )
                    .fillMaxWidth()
            )
            Text(
                text = "Плюмкай",
                textAlign = TextAlign.Center,
                color = Color.Gray,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Black,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .fillMaxWidth()
            )
            Box(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(32.dp)
                    )
                    .padding(24.dp)

            ) {
                Column {
                    Text("Вход")
                    Text(
                        text = "Электронная почта",
                        modifier = Modifier.padding(top = 8.dp)
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = onEmailChanged,
                        modifier = Modifier
                            .fillMaxWidth()
                        ,
                        )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp)
                        ,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Пароль",
                            textAlign = TextAlign.Start
                        )
                        Text(
                            text = "Забыли пароль?",
                            color = Color.Blue,
                            modifier = Modifier.clickable(
                                onClick = onResetPasswordClick
                            ),
                            textAlign = TextAlign.End
                        )
                    }
                    OutlinedTextField(
                        value = password,
                        onValueChange = onPasswordChanged,
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = {
                            IconButton(
                                onClick = onEyeIconClick
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.eye_icon),
                                    contentDescription = "eye_icon",
                                    modifier = Modifier.size((24.dp)),
                                )
                            }
                        },
                        visualTransformation = if (isPasswordVisible) {
                            VisualTransformation.None
                        } else PasswordVisualTransformation()
                    )
                    ElevatedButton( //лоадер на загрузку
                        onClick = onLoginClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp)
                        ,
                        colors = ButtonDefaults.elevatedButtonColors(
                            containerColor = Color(PRIMARY),
                            contentColor = Color.White
                        ),
                        enabled = buttonEnabled
                    ) {
                        Text("Вход ->")
                    }
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                onClick = onSignUpClick
                            )
                            .padding(top = 16.dp)
                    ) {
                        Text(
                            text = "Нет аккаунта?"
                        )
                        Text(
                            text = "Зарегистрироватся",
                        )
                    }

                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun AuthScreenPreview() {
    var isPasswordVisible by remember { mutableStateOf(false) }

    PlooooooomTheme {
        AuthScreenContent(
            email = "email@gmail.com",
            onEmailChanged = {},
            password = "234523453245",
            onPasswordChanged = {},
            isPasswordVisible = isPasswordVisible,
            onEyeIconClick = { isPasswordVisible = !isPasswordVisible },
            onResetPasswordClick = {},
            onLoginClick = {},
            buttonEnabled = true,
            onSignUpClick = {}
        )
    }
}