package com.ajmal.chatapp.features.chat

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ajmal.chatapp.R

import com.ajmal.chatapp.ui.theme.TextFieldFillColor


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ChatListScreen(navController: NavController){
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    // TODO: handle click
                }
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    ) {

        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)){
            val items = listOf("Apple", "Banana", "Orange", "Mango")
            OutlinedTextField(
                value ="",
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor =  TextFieldFillColor,
                    unfocusedContainerColor =TextFieldFillColor,
                    focusedBorderColor = TextFieldFillColor,
                    unfocusedBorderColor =TextFieldFillColor,
                    errorBorderColor = TextFieldFillColor,
                    disabledBorderColor = TextFieldFillColor
                ),
                label = {Text("Search")},
                leadingIcon = {
                    Image(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                },
                onValueChange = {


                },
                shape = RoundedCornerShape(10.dp),

                modifier = Modifier.fillMaxWidth()

            )


            LazyColumn {
                items(items) { item ->
                    ListItem(
                        modifier = Modifier.clickable{
                            navController.navigate("chatScreen")
                },
                        leadingContent = {
                            Image(
                                painter =  painterResource(id = R.drawable.ic_profile_demo),
                                contentDescription = null,
                                modifier = Modifier.size(60.dp)
                                // keep image square (optional)
                            )
                        },
                        headlineContent = { Text("Profile") },
                        supportingContent = { Text("View your profile") },

                    )
                }
            }

        }
    }
}