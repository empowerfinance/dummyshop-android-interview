package com.example.interviewdummyshop.feature.products.presentation.productlist

import androidx.lifecycle.viewModelScope
import com.example.interviewdummyshop.core.analytics.EventLogger
import com.example.interviewdummyshop.core.analytics.LogEvent
import com.example.interviewdummyshop.core.arch.StatefulViewModel
import com.example.interviewdummyshop.core.arch.ViewState
import com.example.interviewdummyshop.core.networking.Outcome
import com.example.interviewdummyshop.feature.products.data.products.ProductsRepository
import com.example.interviewdummyshop.feature.products.domain.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

internal sealed interface ProductListAction {
    data object ScreenAppeared : ProductListAction
    data class Load(val forceRefresh: Boolean = false) : ProductListAction
}

@HiltViewModel
internal class ProductListViewModel @Inject constructor(
    private val repository: ProductsRepository,
    private val eventLogger: EventLogger,
) : StatefulViewModel<ProductListAction, Nothing, List<Product>>() {

    override fun onAction(action: ProductListAction) {
        when (action) {
            ProductListAction.ScreenAppeared -> eventLogger.log(LogEvent.screen(SCREEN_NAME))
            is ProductListAction.Load -> load(action.forceRefresh)
        }
    }

    private fun load(forceRefresh: Boolean) {
        viewModelScope.launch {
            when (val result = repository.getFirstPage(forceRefresh = forceRefresh)) {
                is Outcome.Ok -> update { ViewState.Loaded.Idle(result.value) }
                is Outcome.Err -> setErrorViewState(result.message)
            }
        }
    }

    private companion object {
        const val SCREEN_NAME = "productList"
    }
}
