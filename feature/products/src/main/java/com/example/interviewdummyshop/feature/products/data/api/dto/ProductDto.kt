package com.example.interviewdummyshop.feature.products.data.api.dto

internal data class ProductDto(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val thumbnail: String,
)

