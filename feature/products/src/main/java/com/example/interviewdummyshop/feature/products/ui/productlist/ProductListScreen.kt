package com.example.interviewdummyshop.feature.products.ui.productlist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.interviewdummyshop.designsystem.ShopCard
import com.example.interviewdummyshop.designsystem.ShopText
import com.example.interviewdummyshop.designsystem.ShopTheme
import com.example.interviewdummyshop.designsystem.ShopTextStyle
import com.example.interviewdummyshop.feature.products.domain.model.Product

@Composable
internal fun ProductListScreen(
    products: List<Product>,
    contentPadding: PaddingValues,
    onProductClicked: (Int) -> Unit,
) {
    LazyColumn(
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(ShopTheme.spacing.m),
    ) {
        items(products, key = { it.id }) { product ->
            ShopCard(onClick = { onProductClicked(product.id) }) {
                Row(
                    modifier = Modifier.padding(ShopTheme.spacing.m),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AsyncImage(
                        model = product.thumbnailUrl,
                        contentDescription = null,
                        modifier = Modifier.size(56.dp),
                    )
                    Spacer(modifier = Modifier.size(ShopTheme.spacing.m))
                    Column(modifier = Modifier.weight(1f)) {
                        ShopText(text = product.title, style = ShopTextStyle.Title, maxLines = 1)
                        Spacer(modifier = Modifier.height(ShopTheme.spacing.xs))
                        ShopText(
                            text = product.description,
                            color = ShopTheme.colors.onSurfaceVariant,
                            maxLines = 2,
                        )
                    }
                }
            }
        }
    }
}
