package com.example.shalatku

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

// NavHost kecil yang hidup di dalam tab Tracker.
// Bottom bar tetap memakai `selected` di ShalatkuApp (dirombak di Meeting 18).
@Composable
fun TrackerTabWithDetail(
    viewModel: SalatKuViewModel,
    uiState: SalatKuUiState,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    // `modifier` (padding dari Scaffold) dipasang ke NavHost, jadi layar di dalamnya
    // memakai Modifier default.
    NavHost(navController = navController, startDestination = Home, modifier = modifier) {
        composable<Home> {
            TrackerScreen(
                prayers = uiState.prayers,
                donePrayers = uiState.donePrayers,
                doneCount = uiState.doneCount,
                onToggle = viewModel::togglePrayer,
                onClear = viewModel::clearPrayers,
                onPrayerClick = { name -> navController.navigate(PrayerDetail(name)) }
            )
        }
        composable<PrayerDetail> { backStackEntry ->
            val route = backStackEntry.toRoute<PrayerDetail>()
            PrayerDetailScreen(
                prayer = getPrayerByName(uiState, route.name),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
