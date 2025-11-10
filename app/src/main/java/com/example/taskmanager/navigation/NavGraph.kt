package com.example.taskmanager.navigation

import android.net.Uri
import android.os.Build
import androidx.activity.ComponentActivity
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.taskmanager.data.EventViewModel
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

        //event details route
        composable(
            route = "event_details",
        ) {
            //get an instance of eventviewmodel - able to share same viewmodel across screens
            val context = LocalContext.current
            val viewModel: EventViewModel = viewModel(viewModelStoreOwner = context as ComponentActivity)
            EventDetailScreen(viewModel = viewModel, navController = navController)
        }
    }
}
