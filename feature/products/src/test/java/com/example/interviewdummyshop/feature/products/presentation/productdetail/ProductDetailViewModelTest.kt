package com.example.interviewdummyshop.feature.products.presentation.productdetail

import androidx.lifecycle.SavedStateHandle
import com.example.interviewdummyshop.core.analytics.LogEventType
import com.example.interviewdummyshop.core.analytics.testing.FakeEventLogger
import com.example.interviewdummyshop.core.arch.ViewState
import com.example.interviewdummyshop.core.networking.Outcome
import com.example.interviewdummyshop.feature.products.data.products.ProductsRepository
import com.example.interviewdummyshop.feature.products.domain.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProductDetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `starts in InitialLoading`() {
        val viewModel = ProductDetailViewModel(
            savedStateHandle = SavedStateHandle(mapOf("productId" to 1)),
            repository = FakeProductsRepository(getProductResult = Outcome.Err("unused")),
            eventLogger = FakeEventLogger(),
        )

        assertEquals(ViewState.InitialLoading, viewModel.viewState.value)
    }

    @Test
    fun `load should show the product on success`() = runTest {
        val product = Product(
            id = 1,
            title = "Test Product",
            description = "Test Description",
            price = 99.99,
            thumbnailUrl = "https://example.com/thumb.jpg"
        )
        val repository = FakeProductsRepository(
            getProductResult = Outcome.Ok(product)
        )
        val viewModel = ProductDetailViewModel(
            savedStateHandle = SavedStateHandle(mapOf("productId" to 1)),
            repository = repository,
            eventLogger = FakeEventLogger(),
        )

        viewModel.onAction(ProductDetailAction.Load)
        advanceUntilIdle()

        assertEquals(ViewState.Loaded.Idle(product), viewModel.viewState.value)
    }

    @Test
    fun `load should show an error on failure`() = runTest {
        val errorMessage = "Network error"
        val repository = FakeProductsRepository(
            getProductResult = Outcome.Err(errorMessage)
        )
        val viewModel = ProductDetailViewModel(
            savedStateHandle = SavedStateHandle(mapOf("productId" to 1)),
            repository = repository,
            eventLogger = FakeEventLogger(),
        )

        viewModel.onAction(ProductDetailAction.Load)
        advanceUntilIdle()

        assertEquals(ViewState.Error(errorMessage), viewModel.viewState.value)
    }

    @Test
    fun `load logs the screen and refresh logs a button tap`() = runTest {
        val logger = FakeEventLogger()
        val viewModel = ProductDetailViewModel(
            savedStateHandle = SavedStateHandle(mapOf("productId" to 1)),
            repository = FakeProductsRepository(getProductResult = Outcome.Err("unused")),
            eventLogger = logger,
        )

        viewModel.onAction(ProductDetailAction.Load)
        viewModel.onAction(ProductDetailAction.Refresh)

        assertEquals(listOf(LogEventType.SCREEN, LogEventType.ACTION), logger.loggedEvents.map { it.type })
        assertEquals(listOf("productDetail", "Refresh"), logger.loggedEvents.map { it.name })
    }

    @Test
    fun `refresh should keep the product on screen while reloading`() = runTest {
        val product1 = Product(
            id = 1,
            title = "Product 1",
            description = "Description 1",
            price = 99.99,
            thumbnailUrl = "https://example.com/thumb1.jpg"
        )
        val product2 = Product(
            id = 1,
            title = "Product 2",
            description = "Description 2",
            price = 199.99,
            thumbnailUrl = "https://example.com/thumb2.jpg"
        )
        val repository = FakeProductsRepository(
            getProductResult = Outcome.Ok(product1)
        )
        val viewModel = ProductDetailViewModel(
            savedStateHandle = SavedStateHandle(mapOf("productId" to 1)),
            repository = repository,
            eventLogger = FakeEventLogger(),
        )

        // First load - should show the product
        viewModel.onAction(ProductDetailAction.Load)
        advanceUntilIdle()
        assertEquals(ViewState.Loaded.Idle(product1), viewModel.viewState.value)

        // Update repository to return different product
        repository.getProductResult = Outcome.Ok(product2)

        // Refresh - should show Refreshing with the current product
        viewModel.onAction(ProductDetailAction.Refresh)
        assertEquals(ViewState.Loaded.Refreshing(product1), viewModel.viewState.value)

        advanceUntilIdle()

        // After completion, it should show the new product
        assertEquals(ViewState.Loaded.Idle(product2), viewModel.viewState.value)
    }
}

private class FakeProductsRepository(
    var getProductResult: Outcome<Product>,
) : ProductsRepository {
    override suspend fun getFirstPage(forceRefresh: Boolean): Outcome<List<Product>> {
        throw NotImplementedError("Not used in ProductDetailViewModel tests")
    }

    override suspend fun getProduct(id: Int): Outcome<Product> {
        return getProductResult
    }
}
