package com.example.interviewdummyshop.feature.products.presentation.productdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.interviewdummyshop.core.analytics.LogEvent
import com.example.interviewdummyshop.core.analytics.EventLogger
import com.example.interviewdummyshop.core.arch.StatefulViewModel
import com.example.interviewdummyshop.core.arch.ViewState
import com.example.interviewdummyshop.core.networking.Outcome
import com.example.interviewdummyshop.feature.products.data.products.ProductsRepository
import com.example.interviewdummyshop.feature.products.domain.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
internal class ProductDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: ProductsRepository,
    private val eventLogger: EventLogger,
) : StatefulViewModel<ProductDetailAction, Nothing, Product>() {

    private val productId: Int = checkNotNull(savedStateHandle["productId"])

    override fun onAction(action: ProductDetailAction) {
        when (action) {
            ProductDetailAction.Load -> {
                eventLogger.log(LogEvent.screen(SCREEN_NAME))
                load()
            }
            ProductDetailAction.Refresh -> {
                eventLogger.log(LogEvent.buttonTap("Refresh"))
                load()
            }
        }
    }

    private fun load() {
        viewModelScope.launch {
            delay(500)
            when (val result = repository.getProduct(productId)) {
                is Outcome.Ok -> update { ViewState.Loaded.Idle(result.value) }
                is Outcome.Err -> setErrorViewState(result.message)
            }
        }
    }

    private companion object {
        const val SCREEN_NAME = "productDetail"
    }
}
