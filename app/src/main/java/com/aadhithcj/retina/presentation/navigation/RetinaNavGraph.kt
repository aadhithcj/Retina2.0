package com.aadhithcj.retina.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun RetinaNavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Home.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Home.route) {
            com.aadhithcj.retina.presentation.home.HomeScreen(navController = navController)
        }
        composable(Screen.ObjectDetection.route) {
            com.aadhithcj.retina.presentation.objectdetection.ObjectDetectionScreen()
        }
        composable(Screen.TextReader.route) {
            com.aadhithcj.retina.presentation.textreader.TextReaderScreen()
        }
        composable(Screen.CurrencyReader.route) {
            com.aadhithcj.retina.presentation.currency.CurrencyReaderScreen()
        }
        composable(Screen.SceneDescription.route) {
            com.aadhithcj.retina.presentation.scene.SceneDescriptionScreen()
        }
        composable(Screen.ObstacleAlert.route) {
            com.aadhithcj.retina.presentation.obstacle.ObstacleAlertScreen()
        }
        composable(Screen.Emergency.route) {
            com.aadhithcj.retina.presentation.emergency.EmergencyScreen()
        }
        composable(Screen.LightDetector.route) {
            com.aadhithcj.retina.presentation.light.LightDetectorScreen()
        }
    }
}
