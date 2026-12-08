package com.example.interviewdummyshop.feature.products.presentation.productdetail

internal sealed interface ProductDetailAction {
    /** The screen was shown. */
    data object Load : ProductDetailAction

    /** The user tapped refresh. */
    data object Refresh : ProductDetailAction
}
