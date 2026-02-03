

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ajmal.chatapp.features.authentication.LoginEmailPasswordScreen
import com.ajmal.chatapp.ui.theme.pages.dashboard.Dashboard

import com.ajmal.chatapp.ui.theme.pages.onboarding.OnboardingScreen
import com.ajmal.chatapp.features.authentication.RegisterationScreen
import com.ajmal.chatapp.features.chat.ChatScreen
import com.ajmal.chatapp.ui.theme.pages.onboarding.AppEntry


@Composable
fun OnboardingNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "appEntry"
    ) {
        composable("onBoardingScreen") {
            OnboardingScreen(navController)
        }
        composable("loginEmailPasswordScreen") {
            LoginEmailPasswordScreen(navController)
        }
        composable("appEntry") {
            AppEntry(navController)
        }
        composable("registrationScreen") {
            RegisterationScreen(navController)
        }
        composable("dashboard") {
            Dashboard(navController) // contains bottom nav
        }
        composable("chatScreen") {
            ChatScreen(navController) // contains bottom nav
        }
    }
    }


