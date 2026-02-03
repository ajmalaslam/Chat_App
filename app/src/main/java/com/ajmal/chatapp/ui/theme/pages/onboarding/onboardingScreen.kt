package com.ajmal.chatapp.ui.theme.pages.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ajmal.chatapp.R
import com.ajmal.chatapp.ui.theme.PrimaryBlue
import com.ajmal.chatapp.ui.theme.TextColor

@Composable
fun OnboardingScreen(navController: NavController){

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp), horizontalAlignment = Alignment.CenterHorizontally

    )
    {
        Column(Modifier.weight(3f), horizontalAlignment = Alignment.CenterHorizontally,verticalArrangement = Arrangement.Center
        ) {

            Image(
                painter =  painterResource(id = R.drawable.splash_screen_logo),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .aspectRatio(.5f) // keep image square (optional)
            )

            Text("Connect easily with your \n family and friends \nover countries",
                textAlign = TextAlign.Center,
                color = TextColor,
                fontSize =24.sp,


                )
        }


        Column( Modifier.weight(1f),horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text("Terms & Privacy Policy",
                color = TextColor,
                fontSize =14.sp

            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = {
                    navController.navigate("loginEmailPasswordScreen")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue,
                    contentColor = Color.White
                ),

                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Start Messaging", Modifier.padding(vertical = 10.dp))
            }
        }




    }
}
