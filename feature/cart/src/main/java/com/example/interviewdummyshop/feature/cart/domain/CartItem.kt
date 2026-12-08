package com.example.interviewdummyshop.feature.cart.domain

internal data class CartItem(
    val productId: Int,
    val title: String,
    val unitPrice: Double,
    val quantity: Int,
)
