package com.example.interviewdummyshop.feature.products

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.interviewdummyshop.feature.products.ui.productdetail.ProductDetailRoute
import com.example.interviewdummyshop.feature.products.ui.productlist.ProductListRoute

/** The only public entry point of the products feature. */
object ProductsNavigation {
    const val START_ROUTE = "products"
    private const val DETAIL_ROUTE = "product/{productId}"

    fun register(
        builder: NavGraphBuilder,
        navController: NavController,
        onCartClicked: () -> Unit,
    ) {
        builder.composable(START_ROUTE) {
            ProductListRoute(
                onProductClicked = { productId -> navController.navigate("product/$productId") },
                onCartClicked = onCartClicked,
            )
        }
        builder.composable(
            route = DETAIL_ROUTE,
            arguments = listOf(navArgument("productId") { type = NavType.IntType }),
        ) {
            ProductDetailRoute(
                onBack = { navController.popBackStack() },
            )
        }
    }
}
