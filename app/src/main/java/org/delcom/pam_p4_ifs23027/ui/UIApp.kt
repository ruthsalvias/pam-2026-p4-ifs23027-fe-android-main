package org.delcom.pam_p4_ifs23027.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_p4_ifs23027.helper.ConstHelper
import org.delcom.pam_p4_ifs23027.ui.components.CustomSnackbar
import org.delcom.pam_p4_ifs23027.ui.screens.HomeScreen
import org.delcom.pam_p4_ifs23027.ui.screens.PlantsAddScreen
import org.delcom.pam_p4_ifs23027.ui.screens.PlantsDetailScreen
import org.delcom.pam_p4_ifs23027.ui.screens.PlantsEditScreen
import org.delcom.pam_p4_ifs23027.ui.screens.PlantsScreen
import org.delcom.pam_p4_ifs23027.ui.screens.ProfileScreen
import org.delcom.pam_p4_ifs23027.ui.screens.ZamanPurbaScreen
import org.delcom.pam_p4_ifs23027.ui.screens.DinosaurusListScreen
import org.delcom.pam_p4_ifs23027.ui.screens.DinosaurusDetailScreen
import org.delcom.pam_p4_ifs23027.ui.screens.EditDinosaurusScreen
import org.delcom.pam_p4_ifs23027.ui.screens.TumbuhanPurbaListScreen
import org.delcom.pam_p4_ifs23027.ui.screens.TumbuhanPurbaDetailScreen
import org.delcom.pam_p4_ifs23027.ui.screens.EditTumbuhanPurbaScreen
import org.delcom.pam_p4_ifs23027.ui.screens.BuahPurbaListScreen
import org.delcom.pam_p4_ifs23027.ui.screens.BuahPurbaDetailScreen
import org.delcom.pam_p4_ifs23027.ui.screens.EditBuahPurbaScreen
import org.delcom.pam_p4_ifs23027.ui.screens.AddNewDataScreen
import org.delcom.pam_p4_ifs23027.ui.viewmodels.PlantViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
    plantViewModel: PlantViewModel
) {
    // Inisialisasi SnackbarHostState
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState){ snackbarData ->
            CustomSnackbar(snackbarData, onDismiss = { snackbarHostState.currentSnackbarData?.dismiss() })
        } },
    ) { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))

        ) {
            // Home
            composable(
                route = ConstHelper.RouteNames.Home.path,
            ) { _ ->
                HomeScreen(
                    navController = navController,
                )
            }

            // Profile
            composable(
                route = ConstHelper.RouteNames.Profile.path,
            ) { _ ->
                ProfileScreen(
                    navController = navController,
                    plantViewModel = plantViewModel
                )
            }

            // Plants
            composable(
                route = ConstHelper.RouteNames.Plants.path,
            ) { _ ->
                PlantsScreen(
                    navController = navController,
                    plantViewModel = plantViewModel
                )
            }

            // Plants Add
            composable(
                route = ConstHelper.RouteNames.PlantsAdd.path,
            ) { _ ->
                PlantsAddScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    plantViewModel = plantViewModel
                )
            }

            // Plants Detail
            composable(
                route = ConstHelper.RouteNames.PlantsDetail.path,
                arguments = listOf(
                    navArgument("plantId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val plantId = backStackEntry.arguments?.getString("plantId") ?: ""

                PlantsDetailScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    plantViewModel = plantViewModel,
                    plantId = plantId
                )
            }

            // Plants Edit
            composable(
                route = ConstHelper.RouteNames.PlantsEdit.path,
                arguments = listOf(
                    navArgument("plantId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val plantId = backStackEntry.arguments?.getString("plantId") ?: ""

                PlantsEditScreen(
                    navController = navController,
                    snackbarHost = snackbarHostState,
                    plantViewModel = plantViewModel,
                    plantId = plantId
                )
            }

            // Zaman Purba
            composable(
                route = ConstHelper.RouteNames.ZamanPurba.path,
            ) { _ ->
                ZamanPurbaScreen(
                    navController = navController,
                )
            }

            // Add New Data
            composable(
                route = ConstHelper.RouteNames.ZamanPurbaAddData.path,
            ) { _ ->
                AddNewDataScreen(
                    navController = navController,
                )
            }

            // Dinosaurus List
            composable(
                route = "${ConstHelper.RouteNames.ZamanPurba.path}/dinosaurus_list",
            ) { _ ->
                DinosaurusListScreen(
                    navController = navController,
                )
            }

            // Dinosaurus Detail
            composable(
                route = "zaman_purba/dinosaurus_detail/{dinosaurusId}",
                arguments = listOf(
                    navArgument("dinosaurusId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val dinosaurusId = backStackEntry.arguments?.getString("dinosaurusId")
                DinosaurusDetailScreen(
                    navController = navController,
                    dinosaurusId = dinosaurusId
                )
            }

            // Dinosaurus Edit
            composable(
                route = "zaman_purba/dinosaurus_edit/{dinosaurusId}",
                arguments = listOf(
                    navArgument("dinosaurusId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val dinosaurusId = backStackEntry.arguments?.getString("dinosaurusId")
                EditDinosaurusScreen(
                    navController = navController,
                    dinosaurusId = dinosaurusId
                )
            }

            // Tumbuhan Purba List
            composable(
                route = "${ConstHelper.RouteNames.ZamanPurba.path}/tumbuhan_list",
            ) { _ ->
                TumbuhanPurbaListScreen(
                    navController = navController,
                )
            }

            // Tumbuhan Purba Detail
            composable(
                route = "zaman_purba/tumbuhan_detail/{tumbuhanId}",
                arguments = listOf(
                    navArgument("tumbuhanId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val tumbuhanId = backStackEntry.arguments?.getString("tumbuhanId")
                TumbuhanPurbaDetailScreen(
                    navController = navController,
                    tumbuhanId = tumbuhanId
                )
            }

            // Tumbuhan Purba Edit
            composable(
                route = "zaman_purba/tumbuhan_edit/{tumbuhanId}",
                arguments = listOf(
                    navArgument("tumbuhanId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val tumbuhanId = backStackEntry.arguments?.getString("tumbuhanId")
                EditTumbuhanPurbaScreen(
                    navController = navController,
                    tumbuhangId = tumbuhanId
                )
            }

            // Buah Purba List
            composable(
                route = "${ConstHelper.RouteNames.ZamanPurba.path}/buah_list",
            ) { _ ->
                BuahPurbaListScreen(
                    navController = navController,
                )
            }

            // Buah Purba Detail
            composable(
                route = "zaman_purba/buah_detail/{buahId}",
                arguments = listOf(
                    navArgument("buahId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val buahId = backStackEntry.arguments?.getString("buahId")
                BuahPurbaDetailScreen(
                    navController = navController,
                    buahId = buahId
                )
            }

            // Buah Purba Edit
            composable(
                route = "zaman_purba/buah_edit/{buahId}",
                arguments = listOf(
                    navArgument("buahId") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val buahId = backStackEntry.arguments?.getString("buahId")
                EditBuahPurbaScreen(
                    navController = navController,
                    buahId = buahId
                )
            }
        }
    }

}
