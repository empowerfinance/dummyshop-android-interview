package com.example.interviewdummyshop.feature.products.data.api

import com.example.interviewdummyshop.feature.products.data.api.dto.ProductDto
import com.example.interviewdummyshop.feature.products.data.api.dto.ProductsResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

internal interface DummyJsonApi {
    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int,
        @Query("skip") skip: Int,
    ): ProductsResponseDto

    @GET("products/search")
    suspend fun searchProducts(
        @Query("q") query: String,
        @Query("limit") limit: Int,
        @Query("skip") skip: Int,
    ): ProductsResponseDto

    @GET("products/{id}")
    suspend fun getProduct(
        @Path("id") id: Int,
    ): ProductDto
}

