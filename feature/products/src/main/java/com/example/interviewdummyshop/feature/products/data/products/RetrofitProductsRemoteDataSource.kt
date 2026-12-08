package com.example.interviewdummyshop.feature.products.data.products

import com.example.interviewdummyshop.feature.products.data.api.DummyJsonApi
import com.example.interviewdummyshop.feature.products.data.api.dto.ProductDto
import com.example.interviewdummyshop.feature.products.data.api.dto.ProductsResponseDto
import javax.inject.Inject

internal class RetrofitProductsRemoteDataSource @Inject constructor(
    private val api: DummyJsonApi,
) : ProductsRemoteDataSource {
    override suspend fun getProducts(limit: Int, skip: Int): ProductsResponseDto =
        api.getProducts(limit = limit, skip = skip)

    override suspend fun getProduct(id: Int): ProductDto = api.getProduct(id)
}

