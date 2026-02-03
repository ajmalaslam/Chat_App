package com.ajmal.chatapp.features.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.magnifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.ajmal.chatapp.features.authentication.AddProfileAvatar
import com.ajmal.chatapp.features.authentication.AuthenticationEffect
import com.ajmal.chatapp.features.authentication.AuthenticationIntent
import com.ajmal.chatapp.features.authentication.AuthenticationViewModel
import com.ajmal.chatapp.ui.theme.PrimaryBlue



@Composable
fun ProfileScreen(navController: NavController,viewModel: AuthenticationViewModel = viewModel()){
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {


                AuthenticationEffect.NavigateToAppEntry -> {
                    navController.navigate("appEntry")
                }


                else -> {}
            }
        }
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(horizontal = 28.dp)


    )

    {
        Spacer(modifier = Modifier.height(30.dp))

        AddProfileAvatar()

        Spacer(modifier = Modifier.height(20.dp))

            Text("Ajmal Aslam", fontSize = 36.sp)


        Spacer(modifier = Modifier.height(18.dp))
        Text("ajmal@gmail.com",fontSize = 20.sp)
        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick = {
                viewModel.onIntent(AuthenticationIntent.LogOutClicked)

            },
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryBlue,
                contentColor = Color.White
            ),

            modifier = Modifier.fillMaxWidth()
        )
        {


            Text("LogOut", Modifier.padding(vertical = 10.dp))
        }
    }

}