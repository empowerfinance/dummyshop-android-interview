package com.example.interviewdummyshop.feature.products.data.api.dto

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test

class ProductDtoTest {

    private lateinit var moshi: Moshi

    @Before
    fun setup() {
        moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    @Test
    fun `parse single product from JSON`() {
        val json = """
            {
                "id": 1,
                "title": "Essence Mascara Lash Princess",
                "description": "The Essence Mascara Lash Princess is a popular mascara known for its volumizing and lengthening effects.",
                "price": 9.99,
                "thumbnail": "https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/thumbnail.webp"
            }
        """.trimIndent()

        val adapter = moshi.adapter(ProductDto::class.java)
        val product = adapter.fromJson(json)

        assertNotNull(product)
        assertEquals(1, product?.id)
        assertEquals("Essence Mascara Lash Princess", product?.name)
        assertEquals("The Essence Mascara Lash Princess is a popular mascara known for its volumizing and lengthening effects.", product?.description)
        assertEquals(9.99, product?.price!!, 0.001)
        assertEquals("https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/thumbnail.webp", product?.thumbnail)
    }

    @Test
    fun `parse product with different title`() {
        val json = """
            {
                "id": 2,
                "title": "Eyeshadow Palette with Mirror",
                "description": "The Eyeshadow Palette with Mirror offers a versatile range of eyeshadow shades.",
                "price": 19.99,
                "thumbnail": "https://cdn.dummyjson.com/product-images/beauty/eyeshadow-palette-with-mirror/thumbnail.webp"
            }
        """.trimIndent()

        val adapter = moshi.adapter(ProductDto::class.java)
        val product = adapter.fromJson(json)

        assertNotNull(product)
        assertEquals(2, product?.id)
        assertEquals("Eyeshadow Palette with Mirror", product?.name)
        assertEquals("The Eyeshadow Palette with Mirror offers a versatile range of eyeshadow shades.", product?.description)
        assertEquals(19.99, product?.price!!, 0.001)
        assertEquals("https://cdn.dummyjson.com/product-images/beauty/eyeshadow-palette-with-mirror/thumbnail.webp", product?.thumbnail)
    }

    @Test
    fun `parse product with all fields`() {
        val json = """
            {
                "id": 3,
                "title": "Powder Canister",
                "description": "The Powder Canister is a finely milled setting powder designed to set makeup and control shine.",
                "price": 14.99,
                "thumbnail": "https://cdn.dummyjson.com/product-images/beauty/powder-canister/thumbnail.webp"
            }
        """.trimIndent()

        val adapter = moshi.adapter(ProductDto::class.java)
        val product = adapter.fromJson(json)

        assertNotNull(product)
        assertEquals(3, product?.id)
        assertEquals("Powder Canister", product?.name)
        assertEquals("The Powder Canister is a finely milled setting powder designed to set makeup and control shine.", product?.description)
        assertEquals(14.99, product?.price!!, 0.001)
        assertEquals("https://cdn.dummyjson.com/product-images/beauty/powder-canister/thumbnail.webp", product?.thumbnail)
    }

    @Test
    fun `parse multiple products from products array`() {
        val json = """
            {
                "products": [
                    {
                        "id": 1,
                        "title": "Essence Mascara Lash Princess",
                        "description": "The Essence Mascara Lash Princess is a popular mascara.",
                        "price": 9.99,
                        "thumbnail": "https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/thumbnail.webp"
                    },
                    {
                        "id": 2,
                        "title": "Eyeshadow Palette with Mirror",
                        "description": "The Eyeshadow Palette with Mirror offers a versatile range.",
                        "price": 19.99,
                        "thumbnail": "https://cdn.dummyjson.com/product-images/beauty/eyeshadow-palette-with-mirror/thumbnail.webp"
                    }
                ],
                "total": 194,
                "skip": 0,
                "limit": 2
            }
        """.trimIndent()

        val responseAdapter = moshi.adapter(ProductsResponseDto::class.java)
        val response = responseAdapter.fromJson(json)

        assertNotNull(response)
        assertEquals(2, response?.products?.size)
        
        val firstProduct = response?.products?.get(0)
        assertEquals(1, firstProduct?.id)
        assertEquals("Essence Mascara Lash Princess", firstProduct?.name)

        val secondProduct = response?.products?.get(1)
        assertEquals(2, secondProduct?.id)
        assertEquals("Eyeshadow Palette with Mirror", secondProduct?.name)
    }
}

