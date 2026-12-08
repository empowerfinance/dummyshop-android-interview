package com.example.interviewdummyshop.feature.products.ui.productdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.interviewdummyshop.core.arch.ViewState
import com.example.interviewdummyshop.designsystem.ShopErrorMessage
import com.example.interviewdummyshop.designsystem.ShopIcon
import com.example.interviewdummyshop.designsystem.ShopIconButton
import com.example.interviewdummyshop.designsystem.ShopLoading
import com.example.interviewdummyshop.designsystem.ShopRefreshIndicator
import com.example.interviewdummyshop.designsystem.ShopScaffold
import com.example.interviewdummyshop.designsystem.ShopText
import com.example.interviewdummyshop.designsystem.ShopTheme
import com.example.interviewdummyshop.designsystem.ShopTextStyle
import com.example.interviewdummyshop.feature.products.domain.model.Product
import com.example.interviewdummyshop.feature.products.presentation.productdetail.ProductDetailAction
import com.example.interviewdummyshop.feature.products.presentation.productdetail.ProductDetailViewModel

@Composable
internal fun ProductDetailRoute(
    onBack: () -> Unit,
    viewModel: ProductDetailViewModel = hiltViewModel(),
) {
    LaunchedEffect(Unit) {
        viewModel.onAction(ProductDetailAction.Load)
    }

    ShopScaffold(
        title = "Product",
        onBack = onBack,
        actions = {
            ShopIconButton(
                icon = ShopIcon.Refresh,
                contentDescription = "Refresh",
                onClick = { viewModel.onAction(ProductDetailAction.Refresh) },
            )
        },
    ) { padding ->
        when (val state = viewModel.viewState.collectAsState().value) {
            ViewState.InitialLoading -> ShopLoading(modifier = Modifier.padding(padding))
            is ViewState.Error -> ShopErrorMessage(
                message = state.message,
                modifier = Modifier.padding(padding),
                onRetry = { viewModel.onAction(ProductDetailAction.Refresh) },
            )
            is ViewState.Loaded -> ProductDetailContent(
                product = state.data,
                isRefreshing = state is ViewState.Loaded.Refreshing,
                padding = padding,
            )
        }
    }
}

@Composable
private fun ProductDetailContent(
    product: Product,
    isRefreshing: Boolean,
    padding: PaddingValues,
) {
    Column(modifier = Modifier.fillMaxSize().padding(padding)) {
        if (isRefreshing) {
            ShopRefreshIndicator()
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(ShopTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(ShopTheme.spacing.m),
        ) {
            AsyncImage(
                model = product.thumbnailUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
            )
            ShopText(text = product.title, style = ShopTextStyle.Headline)
            ShopText(text = product.description, color = ShopTheme.colors.onSurfaceVariant)
            ShopText(text = "$${"%.2f".format(product.price)}", style = ShopTextStyle.Price)
        }
    }
}
