package com.ajmal.chatapp.ui.theme.pages.onboarding

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AppEntry(navController: NavController) {

    val auth = FirebaseAuth.getInstance()

    LaunchedEffect(Unit) {


        if (auth.currentUser != null ) {
            navController.navigate("dashboard") {
                popUpTo("login") { inclusive = true }
            }
        } else {
            auth.signOut()
            navController.navigate("onBoardingScreen") {
                popUpTo("dashboard") { inclusive = true }
            }
        }
    }
}
