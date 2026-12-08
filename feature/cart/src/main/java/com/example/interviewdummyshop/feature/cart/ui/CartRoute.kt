package com.example.interviewdummyshop.feature.cart.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.interviewdummyshop.core.arch.ViewState
import com.example.interviewdummyshop.designsystem.ShopCard
import com.example.interviewdummyshop.designsystem.ShopErrorMessage
import com.example.interviewdummyshop.designsystem.ShopIcon
import com.example.interviewdummyshop.designsystem.ShopIconButton
import com.example.interviewdummyshop.designsystem.ShopLoading
import com.example.interviewdummyshop.designsystem.ShopScaffold
import com.example.interviewdummyshop.designsystem.ShopText
import com.example.interviewdummyshop.designsystem.ShopTheme
import com.example.interviewdummyshop.designsystem.ShopTextStyle
import com.example.interviewdummyshop.feature.cart.presentation.CartAction
import com.example.interviewdummyshop.feature.cart.presentation.CartData
import com.example.interviewdummyshop.feature.cart.presentation.CartViewModel

@Composable
internal fun CartRoute(
    onBack: () -> Unit,
    viewModel: CartViewModel = hiltViewModel(),
) {
    LaunchedEffect(Unit) {
        viewModel.onAction(CartAction.ScreenAppeared)
    }

    ShopScaffold(title = "Cart", onBack = onBack) { padding ->
        when (val state = viewModel.viewState.collectAsState().value) {
            ViewState.InitialLoading -> ShopLoading(modifier = Modifier.padding(padding))
            is ViewState.Error -> ShopErrorMessage(message = state.message, modifier = Modifier.padding(padding))
            is ViewState.Loaded -> CartContent(
                data = state.data,
                padding = padding,
                onRemove = { viewModel.onAction(CartAction.RemoveItem(it)) },
            )
        }
    }
}

@Composable
private fun CartContent(
    data: CartData,
    padding: PaddingValues,
    onRemove: (productId: Int) -> Unit,
) {
    if (data.items.isEmpty()) {
        ShopErrorMessage(message = "Your cart is empty", modifier = Modifier.padding(padding))
        return
    }
    Column(modifier = Modifier.fillMaxSize().padding(padding).padding(ShopTheme.spacing.l)) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(ShopTheme.spacing.m),
        ) {
            items(data.items, key = { it.productId }) { item ->
                ShopCard {
                    Row(
                        modifier = Modifier.padding(ShopTheme.spacing.m),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            ShopText(text = item.title, style = ShopTextStyle.Title, maxLines = 1)
                            ShopText(text = "${item.quantity} × $${"%.2f".format(item.unitPrice)}")
                        }
                        ShopIconButton(
                            icon = ShopIcon.Delete,
                            contentDescription = "Remove ${item.title}",
                            onClick = { onRemove(item.productId) },
                        )
                    }
                }
            }
        }
        if (data.showTotal) {
            ShopText(
                text = "Total: $${"%.2f".format(data.total)}",
                style = ShopTextStyle.Title,
                modifier = Modifier.padding(top = ShopTheme.spacing.l),
            )
        }
    }
}
