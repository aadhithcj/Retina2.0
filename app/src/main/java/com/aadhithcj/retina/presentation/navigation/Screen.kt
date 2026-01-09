package com.aadhithcj.retina.presentation.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object ObjectDetection : Screen("object_detection")
    data object TextReader : Screen("text_reader")
    data object CurrencyReader : Screen("currency_reader")
    data object SceneDescription : Screen("scene_description")
    data object ObstacleAlert : Screen("obstacle_alert")
    data object Emergency : Screen("emergency")
    data object LightDetector : Screen("light_detector")
}
