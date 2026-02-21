package org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.helper.ConstHelper
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.screens.HomeScreen
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.screens.PahlawanDetailScreen // Sudah diubah
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.screens.PahlawanScreen // Sesuaikan jika sudah di-rename
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.screens.ProfileScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
) {
    Scaffold { _ ->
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
            ) {
                HomeScreen(navController = navController)
            }

            // Profile
            composable(
                route = ConstHelper.RouteNames.Profile.path,
            ) {
                ProfileScreen(navController = navController)
            }

            // Daftar Pahlawan (Sebelumnya Plants)
            composable(
                route = ConstHelper.RouteNames.Plants.path, // Tetap panggil ConstHelper yang ada, tapi fungsinya diubah
            ) {
                PahlawanScreen(navController = navController)
            }

            // Detail Pahlawan (Sebelumnya Plants Detail)
            composable(
                route = ConstHelper.RouteNames.PlantsDetail.path,
                arguments = listOf(
                    navArgument("name") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val pahlawanName = backStackEntry.arguments?.getString("name") ?: ""

                PahlawanDetailScreen(
                    navController = navController,
                    pahlawanName = pahlawanName
                )
            }
        }
    }
}