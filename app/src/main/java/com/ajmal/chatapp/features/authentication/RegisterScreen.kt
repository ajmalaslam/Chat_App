package com.ajmal.chatapp.features.authentication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.ajmal.chatapp.ui.theme.PrimaryBlue
import com.ajmal.chatapp.ui.theme.TextFieldFillColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterationScreen(navController: NavController,viewModel: AuthenticationViewModel = viewModel()){
    val state by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {

                is AuthenticationEffect.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        message = effect.message,
                        duration = SnackbarDuration.Short
                    )
                }
                AuthenticationEffect.NavigateToDashBoardScreen -> {
                    navController.navigate("dashboard")
                }


                else -> {}
            }
        }
    }


    Column() {

        BackAppBar(
            onBackClick = {
                navController.popBackStack()
            }
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 8.dp)


        ) {

            AddProfileAvatar()

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value =state. firstName,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor =  TextFieldFillColor,
                    unfocusedContainerColor =TextFieldFillColor,
                    focusedBorderColor = TextFieldFillColor,
                    unfocusedBorderColor =TextFieldFillColor,
                    errorBorderColor = TextFieldFillColor,
                    disabledBorderColor = TextFieldFillColor
                ),
                label = {Text("First Name (Required)")},
                onValueChange = {
                    viewModel.onIntent(AuthenticationIntent.FirstNameChanged(it))

                },
                shape = RoundedCornerShape(10.dp),

                modifier = Modifier.fillMaxWidth()

            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = state.lastName,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor =  TextFieldFillColor,
                    unfocusedContainerColor =TextFieldFillColor,
                    focusedBorderColor = TextFieldFillColor,
                    unfocusedBorderColor =TextFieldFillColor,
                    errorBorderColor = TextFieldFillColor,
                    disabledBorderColor = TextFieldFillColor
                ),
                label = {Text("Last Name (Required)")},
                onValueChange = {
                    viewModel.onIntent(AuthenticationIntent.LastNameChanged(it))

                },
                shape = RoundedCornerShape(10.dp),

                modifier = Modifier.fillMaxWidth()

            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = state.email,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor =  TextFieldFillColor,
                    unfocusedContainerColor =TextFieldFillColor,
                    focusedBorderColor = TextFieldFillColor,
                    unfocusedBorderColor =TextFieldFillColor,
                    errorBorderColor = TextFieldFillColor,
                    disabledBorderColor = TextFieldFillColor
                ),
                label = {Text("Email (Required)")},
                onValueChange = {
                    viewModel.onIntent(AuthenticationIntent.EmailChanged(it))

                },
                shape = RoundedCornerShape(10.dp),

                modifier = Modifier.fillMaxWidth()

            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = state.password,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor =  TextFieldFillColor,
                    unfocusedContainerColor =TextFieldFillColor,
                    focusedBorderColor = TextFieldFillColor,
                    unfocusedBorderColor =TextFieldFillColor,
                    errorBorderColor = TextFieldFillColor,
                    disabledBorderColor = TextFieldFillColor
                ),
                label = {Text("Password (Required)")},
                onValueChange = {
                    viewModel.onIntent(AuthenticationIntent.PasswordChanged(it))

                },
                shape = RoundedCornerShape(10.dp),

                modifier = Modifier.fillMaxWidth()

            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    viewModel.onIntent(AuthenticationIntent.RegistrationClicked)
//                    navController.navigate("dashboard")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue,
                    contentColor = Color.White
                ),

                modifier = Modifier.fillMaxWidth()
            )
            {


                Text("Continue", Modifier.padding(vertical = 10.dp))
            }
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackAppBar(onBackClick: () -> Unit) {
    TopAppBar(
        title = { Text("Your Profile") },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )
            }
        }
    )


}


@Composable
fun AddProfileAvatar(
    modifier: Modifier = Modifier,
    avatarSize: Dp = 100.dp,
    badgeSize: Dp = 20.dp
) {
    Box(
        modifier = modifier.size(avatarSize),
        contentAlignment = Alignment.Center
    ) {

        // Main avatar circle
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(Color(0xFFF2F2F2)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Person,
                contentDescription = "Profile",
                tint = Color.DarkGray,
                modifier = Modifier.size(36.dp)
            )
        }

        // Plus badge
        Box(
            modifier = Modifier
                .size(badgeSize)
                .align(Alignment.BottomEnd)
                .clip(CircleShape)
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add",
                tint = Color.White,
                modifier = Modifier.size(12.dp)
            )
        }
    }
}
