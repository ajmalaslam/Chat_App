package com.ajmal.chatapp.features.authentication

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.ajmal.chatapp.ui.theme.PrimaryBlue
import com.ajmal.chatapp.ui.theme.TextFieldFillColor

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun LoginEmailPasswordScreen(navController: NavController,viewModel: AuthenticationViewModel = viewModel()){
    val snackbarHostState = remember { SnackbarHostState() }
    Scaffold(
        snackbarHost = {
            androidx.compose.material3.SnackbarHost(
                hostState = snackbarHostState
            )
        }
    ){
        Column(Modifier.padding(horizontal = 30.dp).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Top,
        )
        {
            Spacer(modifier = Modifier.height(100.dp))
            Text("Enter Your Email & Password",  fontSize =24.sp)
            Spacer(modifier = Modifier.height(5.dp))
            Text("Kindly enter your registered email\n and password" ,fontSize =14.sp,textAlign = TextAlign.Center,)
            EmailAndPasswordForm(viewModel=viewModel,navController=navController, snackbarHostState = snackbarHostState)
            Spacer(modifier = Modifier.height(25.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ){
                Row(
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(text = "Don’t have an account? ")
                    Text(text = "SignUp",
                        color = PrimaryBlue,
                        modifier = Modifier.clickable {
                            // navigate to SignUp
                            navController.navigate("registrationScreen")
                        }
                    )
                }

                Text(text = "Forget Password ",
                    color = PrimaryBlue,
                    modifier = Modifier.clickable {
                        // navigate to SignUp
                    }
                )
            }

        }
    }

}


@Composable
fun EmailAndPasswordForm(viewModel: AuthenticationViewModel, navController: NavController, snackbarHostState: SnackbarHostState) {

    val state by viewModel.uiState.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is AuthenticationEffect.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(effect.message, duration =  SnackbarDuration.Short)
                }

                AuthenticationEffect.NavigateToDashBoardScreen -> {
                    navController.navigate("dashboard")
                }


                else -> {}
            }
        }
    }
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.Center,

    ) {

        OutlinedTextField(
            value = state.email,
            label = {Text("Email")},
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor =  TextFieldFillColor,
                unfocusedContainerColor =TextFieldFillColor,
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor =Color.Gray,
                errorBorderColor =Color.Gray,
                disabledBorderColor = Color.Gray,
            ),
            onValueChange = {

                viewModel.onIntent(AuthenticationIntent.EmailChanged(it))
            },
            shape = RoundedCornerShape(10.dp),

            modifier = Modifier.fillMaxWidth()

        )
        if (state.emailError != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = state.emailError!!,
                color = Color.Red,
                fontSize = 13.sp
            )
        }
        Spacer(modifier = Modifier.height(25.dp))
        OutlinedTextField(
            value = state.password,
            label = {Text("Password")},
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor =  TextFieldFillColor,
                unfocusedContainerColor =TextFieldFillColor,
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor =Color.Gray,
                errorBorderColor =Color.Gray,
                disabledBorderColor = Color.Gray,
            ),
            onValueChange = {
                viewModel.onIntent(AuthenticationIntent.PasswordChanged(it))
            },
            visualTransformation = if (passwordVisible)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),
            shape = RoundedCornerShape(10.dp),

            modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible)
                            Icons.Default.Visibility
                        else
                            Icons.Default.VisibilityOff,
                        contentDescription = "Toggle password visibility"
                    )
                }
            }

        )
        if (state.passwordError != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = state.passwordError!!,
                color = Color.Red,
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(25.dp))
        Button(
            onClick = {
                viewModel.onIntent(AuthenticationIntent.LoginClicked)

            },
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryBlue,
                contentColor = Color.White
            ),

            modifier = Modifier.fillMaxWidth()
        )
        {

            if (state.isLoading) {
                androidx.compose.material3.CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.dp,
                    modifier = Modifier.height(20.dp)
                )
            } else {
                Text("Continue", Modifier.padding(vertical = 10.dp))
            }
        }
    }
}


