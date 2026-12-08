package com.example.interviewdummyshop.feature.products.data.api.dto

internal data class ProductsResponseDto(
    val products: List<ProductDto>,
    val total: Int,
    val skip: Int,
    val limit: Int,
)

