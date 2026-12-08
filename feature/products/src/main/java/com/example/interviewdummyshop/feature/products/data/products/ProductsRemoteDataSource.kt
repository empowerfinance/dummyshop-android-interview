package com.example.interviewdummyshop.feature.products.data.products

import com.example.interviewdummyshop.feature.products.data.api.dto.ProductDto
import com.example.interviewdummyshop.feature.products.data.api.dto.ProductsResponseDto

internal interface ProductsRemoteDataSource {
    suspend fun getProducts(
        limit: Int,
        skip: Int,
    ): ProductsResponseDto

    suspend fun getProduct(id: Int): ProductDto
}

