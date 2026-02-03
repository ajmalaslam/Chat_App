package com.ajmal.chatapp.ui.theme.pages.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ajmal.chatapp.R
import com.ajmal.chatapp.features.authentication.AuthenticationViewModel
import com.ajmal.chatapp.features.chat.ChatListScreen
import com.ajmal.chatapp.features.profile.ProfileScreen


@Composable
fun Dashboard(navController: NavHostController){

        val bottomNavController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomBar(bottomNavController)
        }
    ) { padding ->
        NavHost(
            navController = bottomNavController,
            startDestination = "chats",
            modifier = Modifier.padding(padding)
        ) {
            composable("chats") { ChatListScreen(navController=navController) }
            composable("calls") { CallsScreen() }
            composable("profile") { ProfileScreen(navController=navController) }
        }
    }

}
@Composable
fun BottomBar(navController: NavHostController) {

    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == "chats",
            onClick = {
                navController.navigate("chats") {
                    launchSingleTop = true
                    popUpTo(navController.graph.startDestinationId)
                }
            },
            icon = {   Image(
                painter = painterResource(R.drawable.ic_chats),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            ) },
            label = { Text("Chats") }
        )

        NavigationBarItem(
            selected = currentRoute == "calls",
            onClick = {
                navController.navigate("calls") {
                    launchSingleTop = true
                    popUpTo(navController.graph.startDestinationId)
                }
            },
            icon = { Icon(Icons.Default.Call, null) },
            label = { Text("Calls") }
        )

        NavigationBarItem(
            selected = currentRoute == "profile",
            onClick = {
                navController.navigate("profile") {
                    launchSingleTop = true
                    popUpTo(navController.graph.startDestinationId)
                }
            },
            icon = {
                Image(
                painter = painterResource(R.drawable.ic_user),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )},
            label = { Text("Profile") }
        )
    }
}


