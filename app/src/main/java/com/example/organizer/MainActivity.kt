package com.example.organizer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.organizer.ui.pantallas.CalendarScreen
import com.example.organizer.ui.pantallas.CreateTaskScreen
import com.example.organizer.ui.pantallas.HomeScreen
import com.example.organizer.viewmodel.OrganizerViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel =
            ViewModelProvider(this)[OrganizerViewModel::class.java]

        setContent {
            MaterialTheme {
                Surface {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "inicio"
                    ) {

                        composable("inicio") {
                            HomeScreen(
                                viewModel = viewModel,
                                onCreateTask = {
                                    navController.navigate("crear")
                                },
                                onOpenCalendar = {
                                    navController.navigate("calendario")
                                }
                            )
                        }

                        composable("crear") {
                            CreateTaskScreen(
                                viewModel = viewModel,
                                onSave = {
                                    if (viewModel.addTask()) {
                                        navController.popBackStack()
                                    }
                                },
                                onCancel = {
                                    navController.popBackStack()
                                }
                            )
                        }

                        composable("calendario") {
                            CalendarScreen()
                        }
                    }
                }
            }
        }
    }
}
