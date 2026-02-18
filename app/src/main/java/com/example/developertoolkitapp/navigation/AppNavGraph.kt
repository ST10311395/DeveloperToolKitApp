package com.example.developertoolkitapp.navigation

import DeviceInfoScreen
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.developertoolkitapp.ui.theme.LinksScreen
import com.example.developertoolkitapp.ui.theme.NotesScreen
import com.example.developertoolkitapp.viewmodel.ToolkitViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val toolkitViewModel: ToolkitViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.DEVICE
    ) {

        composable(Routes.DEVICE) {
            DeviceInfoScreen(


                onNavigateToNotes = {
                    navController.navigate(Routes.NOTES)
                }
            )
        }

        composable(Routes.NOTES) {
            NotesScreen(
                viewModel = toolkitViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToLinks = {
                    navController.navigate(Routes.LINKS)

                }
            )
        }


        composable(Routes.LINKS) {
            LinksScreen(
                viewModel = toolkitViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
            )
        }
    }
}
