package com.example.interviewdummyshop.feature.cart

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.interviewdummyshop.feature.cart.ui.CartRoute

/** The only public entry point of the cart feature. */
object CartNavigation {
    const val ROUTE = "cart"

    fun register(
        builder: NavGraphBuilder,
        navController: NavController,
    ) {
        builder.composable(ROUTE) {
            CartRoute(onBack = { navController.popBackStack() })
        }
    }
}
