package com.example.interviewdummyshop.feature.products.domain.model

internal data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val thumbnailUrl: String,
)

