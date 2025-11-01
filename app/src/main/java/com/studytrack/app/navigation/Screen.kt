package com.studytrack.app.navigation

/**
 * Rotas de navegação do app
 */
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object NewSession : Screen("new_session")
    object Statistics : Screen("statistics")
}
