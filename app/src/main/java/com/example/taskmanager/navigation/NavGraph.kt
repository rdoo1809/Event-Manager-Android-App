package com.example.taskmanager.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.taskmanager.features.AddTaskScreen
import com.example.taskmanager.features.EventDetailScreen
import com.example.taskmanager.features.HomeScreen
import com.example.taskmanager.features.ProfileScreen
import com.example.taskmanager.features.SettingsScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NavGraph(navController: NavHostController, innerPadding: PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = "home",
    ) {
        composable(route = "home") { HomeScreen(navController = navController) }
        composable(route = "profile") { ProfileScreen() }
        composable(route = "settings") { SettingsScreen() }
        composable(route = "add_task") { AddTaskScreen() }

        composable(
            route = "event_details/{eventTitle}",
            arguments = listOf(
                navArgument("eventTitle") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getInt("eventId") ?: -1
            EventDetailScreen(eventId = eventId)
        }
    }
}
