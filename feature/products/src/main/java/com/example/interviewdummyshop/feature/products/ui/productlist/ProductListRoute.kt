package com.example.interviewdummyshop.feature.products.ui.productlist

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.interviewdummyshop.core.arch.ViewState
import com.example.interviewdummyshop.designsystem.ShopErrorMessage
import com.example.interviewdummyshop.designsystem.ShopIcon
import com.example.interviewdummyshop.designsystem.ShopIconButton
import com.example.interviewdummyshop.designsystem.ShopLoading
import com.example.interviewdummyshop.designsystem.ShopScaffold
import com.example.interviewdummyshop.designsystem.ShopTheme
import com.example.interviewdummyshop.feature.products.presentation.productlist.ProductListAction
import com.example.interviewdummyshop.feature.products.presentation.productlist.ProductListViewModel

@Composable
internal fun ProductListRoute(
    onProductClicked: (Int) -> Unit,
    onCartClicked: () -> Unit,
    viewModel: ProductListViewModel = hiltViewModel(),
) {
    LaunchedEffect(Unit) {
        viewModel.onAction(ProductListAction.ScreenAppeared)
    }

    LaunchedEffect(Unit) {
        viewModel.onAction(ProductListAction.Load())
    }

    LaunchedEffect(Unit) {
        viewModel.onAction(ProductListAction.Load())
    }

    ShopScaffold(
        title = "DummyShop",
        actions = {
            ShopIconButton(icon = ShopIcon.Cart, contentDescription = "Cart", onClick = onCartClicked)
        },
    ) { padding ->
        when (val state = viewModel.viewState.collectAsState().value) {
            ViewState.InitialLoading -> {
                ShopLoading(modifier = Modifier.padding(padding))
            }
            is ViewState.Error -> {
                ShopErrorMessage(
                    message = state.message,
                    modifier = Modifier.padding(padding),
                )
            }
            is ViewState.Loaded -> {
                ProductListScreen(
                    products = state.data,
                    contentPadding = PaddingValues(
                        start = ShopTheme.spacing.l,
                        end = ShopTheme.spacing.l,
                        top = padding.calculateTopPadding() + ShopTheme.spacing.m,
                        bottom = padding.calculateBottomPadding() + ShopTheme.spacing.m,
                    ),
                    onProductClicked = onProductClicked,
                )
            }
        }
    }
}
