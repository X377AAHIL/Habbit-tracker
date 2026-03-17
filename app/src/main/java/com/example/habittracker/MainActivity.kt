package com.example.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import com.example.habittracker.ui.screens.add_edit_habit.AddEditHabitScreen
import com.example.habittracker.ui.screens.dashboard.DashboardScreen
import com.example.habittracker.ui.screens.statistics.StatisticsScreen
import com.example.habittracker.ui.theme.HabitTrackerTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HabitTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "dashboard") {
                        composable("dashboard") {
                            DashboardScreen(
                                onNavigateToAddHabit = { navController.navigate("add_habit") },
                                onNavigateToStats = { navController.navigate("statistics") }
                            )
                        }
                        composable("add_habit") {
                            AddEditHabitScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                        composable("statistics") {
                            StatisticsScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
