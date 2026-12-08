package com.example.interviewdummyshop.feature.products.data.products

import com.example.interviewdummyshop.core.networking.Outcome
import com.example.interviewdummyshop.feature.products.domain.model.Product

internal interface ProductsRepository {
    suspend fun getFirstPage(
        forceRefresh: Boolean,
    ): Outcome<List<Product>>

    suspend fun getProduct(
        id: Int,
    ): Outcome<Product>
}

