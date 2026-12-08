package com.example.interviewdummyshop.feature.cart.presentation

import com.example.interviewdummyshop.core.analytics.experiments.ExperimentConfig
import com.example.interviewdummyshop.core.analytics.testing.FakeRemoteValueProvider
import com.example.interviewdummyshop.core.analytics.testing.FakeEventLogger
import com.example.interviewdummyshop.core.arch.ViewState
import com.example.interviewdummyshop.feature.cart.data.InMemoryCartRepository
import com.example.interviewdummyshop.feature.cart.domain.CartItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CartViewModelTest {

    private val repository = InMemoryCartRepository()
    private val remoteValueProvider = FakeRemoteValueProvider(
        values = mapOf(ExperimentConfig.KEY_FG_CART_SHOW_TOTAL to "true"),
    )
    private val logger = FakeEventLogger()

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel() = CartViewModel(repository, remoteValueProvider, logger)

    @Test
    fun `starts in InitialLoading`() {
        assertEquals(ViewState.InitialLoading, createViewModel().viewState.value)
    }

    @Test
    fun `shows an empty cart once the screen appears`() {
        val viewModel = createViewModel()

        viewModel.onAction(CartAction.ScreenAppeared)

        assertEquals(
            ViewState.Loaded.Idle(CartData(items = emptyList(), showTotal = true)),
            viewModel.viewState.value,
        )
    }

    @Test
    fun `shows items added to the cart with their total`() {
        val viewModel = createViewModel()
        viewModel.onAction(CartAction.ScreenAppeared)

        repository.add(productId = 1, title = "Mascara", unitPrice = 9.99)
        repository.add(productId = 1, title = "Mascara", unitPrice = 9.99)
        repository.add(productId = 2, title = "Palette", unitPrice = 20.0)

        val data = (viewModel.viewState.value as ViewState.Loaded).data
        assertEquals(
            listOf(
                CartItem(productId = 1, title = "Mascara", unitPrice = 9.99, quantity = 2),
                CartItem(productId = 2, title = "Palette", unitPrice = 20.0, quantity = 1),
            ),
            data.items,
        )
        assertEquals(39.98, data.total, 0.001)
    }

    @Test
    fun `hides the total when the gate is off`() {
        remoteValueProvider.values = mapOf(ExperimentConfig.KEY_FG_CART_SHOW_TOTAL to "false")
        val viewModel = createViewModel()

        viewModel.onAction(CartAction.ScreenAppeared)

        assertEquals(false, (viewModel.viewState.value as ViewState.Loaded).data.showTotal)
    }

    @Test
    fun `reads the total gate with exposure only when the screen appears`() {
        val viewModel = createViewModel()
        assertEquals(emptyList<String>(), remoteValueProvider.exposedKeys)

        viewModel.onAction(CartAction.ScreenAppeared)

        assertEquals(listOf(ExperimentConfig.KEY_FG_CART_SHOW_TOTAL), remoteValueProvider.exposedKeys)
    }

    @Test
    fun `remove takes the item out of the cart and logs the tap`() {
        val viewModel = createViewModel()
        viewModel.onAction(CartAction.ScreenAppeared)
        repository.add(productId = 1, title = "Mascara", unitPrice = 9.99)

        viewModel.onAction(CartAction.RemoveItem(productId = 1))

        assertEquals(
            ViewState.Loaded.Idle(CartData(items = emptyList(), showTotal = true)),
            viewModel.viewState.value,
        )
        assertEquals(listOf("cart", "Remove"), logger.loggedEvents.map { it.name })
    }
}
