package com.example.interviewdummyshop.feature.cart.presentation

import androidx.lifecycle.viewModelScope
import com.example.interviewdummyshop.core.analytics.LogEvent
import com.example.interviewdummyshop.core.analytics.EventLogger
import com.example.interviewdummyshop.core.analytics.experiments.RemoteValueProvider
import com.example.interviewdummyshop.core.analytics.experiments.ExperimentConfig
import com.example.interviewdummyshop.core.arch.StatefulViewModel
import com.example.interviewdummyshop.core.arch.ViewState
import com.example.interviewdummyshop.feature.cart.data.CartRepository
import com.example.interviewdummyshop.feature.cart.domain.CartItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

internal data class CartData(
    val items: List<CartItem>,
    val showTotal: Boolean,
) {
    val total: Double = items.sumOf { it.unitPrice * it.quantity }
}

internal sealed interface CartAction {
    data object ScreenAppeared : CartAction
    data class RemoveItem(val productId: Int) : CartAction
}

@HiltViewModel
internal class CartViewModel @Inject constructor(
    private val repository: CartRepository,
    private val remoteValueProvider: RemoteValueProvider,
    private val eventLogger: EventLogger,
) : StatefulViewModel<CartAction, Nothing, CartData>() {

    override fun onAction(action: CartAction) {
        when (action) {
            CartAction.ScreenAppeared -> {
                eventLogger.log(LogEvent.screen(SCREEN_NAME))
                load()
            }
            is CartAction.RemoveItem -> {
                eventLogger.log(LogEvent.buttonTap("Remove"))
                repository.remove(action.productId)
            }
        }
    }

    private fun load() {
        viewModelScope.launch {
            // The total shows as soon as the cart does, so reading the gate here records the
            // exposure when the user sees it.
            val showTotal = remoteValueProvider.getBoolean(ExperimentConfig.KEY_FG_CART_SHOW_TOTAL)
            repository.items.collect { items ->
                update { ViewState.Loaded.Idle(CartData(items = items, showTotal = showTotal)) }
            }
        }
    }

    private companion object {
        const val SCREEN_NAME = "cart"
    }
}
