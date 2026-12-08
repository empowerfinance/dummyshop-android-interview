package com.example.interviewdummyshop.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.interviewdummyshop.feature.cart.CartNavigation
import com.example.interviewdummyshop.feature.products.ProductsNavigation

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = ProductsNavigation.START_ROUTE,
    ) {
        ProductsNavigation.register(
            builder = this,
            navController = navController,
            onCartClicked = { navController.navigate(CartNavigation.ROUTE) },
        )
        CartNavigation.register(
            builder = this,
            navController = navController,
        )
    }
}
