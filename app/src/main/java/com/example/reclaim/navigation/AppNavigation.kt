
package com.example.reclaim.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.reclaim.data.local.DatabaseProvider
import com.example.reclaim.data.repository.HabitRepository
import com.example.reclaim.data.repository.RelapseRepository
import com.example.reclaim.feature.PlaceHolderScreen
import com.example.reclaim.feature.dashboard.DashboardScreen
import com.example.reclaim.feature.habits.HabitScreen
import com.example.reclaim.feature.habits.HabitViewModel
import com.example.reclaim.feature.habits.HabitViewModelFactory
import com.example.reclaim.navigation.Screen
import com.example.reclaim.ui.relapse.RelapseViewModel
import com.example.reclaim.ui.relapse.RelapseViewModelFactory

@Composable
fun ReclaimApp() {
    val navController = rememberNavController()

    // Mengambil Context aplikasi
    val context = LocalContext.current

    // Membuat atau mengambil instance database
    val database = remember {
        DatabaseProvider.getDatabase(context)
    }

    // Membuat repository untuk mengakses data habit
    val habitRepository = remember {
        HabitRepository(database.habitDao())
    }

    // Menyediakan HabitViewModel
    val habitViewModel: HabitViewModel = viewModel(
        factory = HabitViewModelFactory(habitRepository)
    )
    val relapseRepository = remember{
        RelapseRepository(
            database,
            database.abstinenceTrackerDao(),
            database.relapseDao()
            )
    }
    val relapseViewModel: RelapseViewModel = viewModel(
        factory = RelapseViewModelFactory(relapseRepository)
    )

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                Screen.bottomNavigationItems.forEach { screen ->
                    val selected = currentDestination
                        ?.hierarchy
                        ?.any { it.route == screen.route } == true

                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(
                                    navController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            androidx.compose.material3.Icon(
                                imageVector = screen.icon,
                                contentDescription = screen.label
                            )
                        },
                        label = {
                            Text(text = screen.label)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                DashboardScreen()
            }

            composable(Screen.Habits.route) {
                HabitScreen(viewModel = habitViewModel)
            }

            composable(Screen.Analytics.route) {
                PlaceHolderScreen(
                    title = "Analytics",
                    description = "Your progress statistics will appear here."
                )
            }

            composable(Screen.Profile.route) {
                PlaceHolderScreen(
                    title = "Profile",
                    description = "Your character and settings will appear here."
                )
            }
        }
    }
}
