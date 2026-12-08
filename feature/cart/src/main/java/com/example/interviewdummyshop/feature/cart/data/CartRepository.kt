package com.example.interviewdummyshop.feature.cart.data

import com.example.interviewdummyshop.feature.cart.domain.CartItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

internal interface CartRepository {
    val items: StateFlow<List<CartItem>>

    fun add(productId: Int, title: String, unitPrice: Double)

    fun remove(productId: Int)
}

/** Keeps the cart in memory for the life of the process. */
@Singleton
internal class InMemoryCartRepository @Inject constructor() : CartRepository {

    private val mutableItems = MutableStateFlow<List<CartItem>>(emptyList())
    override val items: StateFlow<List<CartItem>> = mutableItems.asStateFlow()

    override fun add(productId: Int, title: String, unitPrice: Double) {
        mutableItems.update { items ->
            val existing = items.find { it.productId == productId }
            if (existing == null) {
                items + CartItem(productId = productId, title = title, unitPrice = unitPrice, quantity = 1)
            } else {
                items.map { if (it.productId == productId) it.copy(quantity = it.quantity + 1) else it }
            }
        }
    }

    override fun remove(productId: Int) {
        mutableItems.update { items -> items.filterNot { it.productId == productId } }
    }
}
