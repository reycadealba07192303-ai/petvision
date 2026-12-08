package com.petvision.app.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.petvision.app.ui.screens.more.MoreScreen

/** Destinations extracted without changing their route or callback behavior. */
internal fun NavGraphBuilder.settingsDestinations(navController: NavHostController, largeTextEnabled: Boolean, onLargeTextChanged: (Boolean) -> Unit, darkModeEnabled: Boolean, onDarkModeChanged: (Boolean) -> Unit) {
        composable(
            PetVisionRoute
                .More
                .route
        ) {

            MoreScreen(
                largeTextEnabled =
                    largeTextEnabled,
                onLargeTextChanged =
                    onLargeTextChanged,
                darkModeEnabled =
                    darkModeEnabled,
                onDarkModeChanged =
                    onDarkModeChanged
            )
        }
}
