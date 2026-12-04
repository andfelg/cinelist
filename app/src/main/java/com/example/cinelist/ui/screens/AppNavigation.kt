package com.example.cinelist.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cinelist.ui.theme.Black
import com.example.cinelist.ui.theme.LightGrayCard
import com.example.cinelist.ui.theme.White

private const val HOME_ROUTE = "home"
private const val LIBRARY_ROUTE = "library"

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val navigateTo: (String) -> Unit = { route ->
        if (currentRoute != route) {
            navController.navigate(route) {
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier.padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 12.dp,
                    bottom = 4.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                RoutePill(
                    label = "Inicio",
                    selected = currentRoute == HOME_ROUTE,
                    onClick = { navigateTo(HOME_ROUTE) }
                )
                RoutePill(
                    label = "Biblioteca",
                    selected = currentRoute == LIBRARY_ROUTE,
                    onClick = { navigateTo(LIBRARY_ROUTE) }
                )
            }

            NavHost(
                navController = navController,
                startDestination = HOME_ROUTE,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                composable(HOME_ROUTE) {
                    MovieScreen()
                }
                composable(LIBRARY_ROUTE) {
                    LibraryScreen()
                }
            }
        }
    }
}

@Composable
private fun RoutePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label) },
        shape = RoundedCornerShape(50),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = LightGrayCard,
            labelColor = Black,
            selectedContainerColor = Black,
            selectedLabelColor = White
        )
    )
}
