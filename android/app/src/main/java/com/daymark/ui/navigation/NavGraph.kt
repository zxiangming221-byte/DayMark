package com.daymark.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.daymark.data.local.AppDatabase
import com.daymark.data.repository.HabitRepository
import com.daymark.ui.home.HomeScreen
import com.daymark.ui.home.HomeViewModel
import com.daymark.ui.home.HomeViewModelFactory
import com.daymark.ui.manage.ManageScreen
import com.daymark.ui.manage.ManageViewModel
import com.daymark.ui.manage.ManageViewModelFactory
import com.daymark.ui.stats.StatsScreen
import com.daymark.ui.stats.StatsViewModel
import com.daymark.ui.stats.StatsViewModelFactory
import com.daymark.ui.theme.DayMarkTheme
import androidx.compose.ui.unit.dp

@Composable
fun DayMarkNavGraph(
    navController: NavHostController,
    database: AppDatabase,
    topPadding: androidx.compose.ui.unit.Dp = 0.dp
) {
    val repository = HabitRepository(database)

    val homeViewModel: HomeViewModel = viewModel(
        factory = HomeViewModelFactory(repository)
    )
    val statsViewModel: StatsViewModel = viewModel(
        factory = StatsViewModelFactory(repository)
    )
    val manageViewModel: ManageViewModel = viewModel(
        factory = ManageViewModelFactory(repository)
    )

    DayMarkTheme {
        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            composable("home") {
                HomeScreen(
                    viewModel = homeViewModel,
                    onNavigateToManage = { navController.navigate("manage") }
                )
            }
            composable("stats") {
                StatsScreen(viewModel = statsViewModel)
            }
            composable("manage") {
                ManageScreen(viewModel = manageViewModel)
            }
        }
    }
}
