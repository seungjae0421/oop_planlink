package com.example.myapplication.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.mypage.MyPage
import com.example.myapplication.ui.onboarding.Onboarding
object Routes
{
    const val ONBOARDING = "onboarding"
    const val MY_PAGE = "my_page/{userId}"
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Navigator(navController: NavHostController)
{
    NavHost(
        navController = navController,
        startDestination = Routes.ONBOARDING)
    {
        composable(Routes.ONBOARDING)
        {
            Onboarding(onStartClick = { userId -> navController.navigate("my_page/$userId")
            {popUpTo(Routes.ONBOARDING) { inclusive = true }} })
        }
        composable(Routes.MY_PAGE)
        {
            backStackEntry -> val userId = backStackEntry.arguments?.getString("userId") ?: ""
            MyPage(userId = userId)
        }
    }
}
