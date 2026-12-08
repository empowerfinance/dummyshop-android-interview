package com.example.interviewdummyshop.feature.products.presentation.productlist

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
class ProductListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val logger = FakeEventLogger()

    private val products = listOf(
        Product(id = 1, title = "Product 1", description = "Description 1", price = 99.99, thumbnailUrl = "url1"),
        Product(id = 2, title = "Product 2", description = "Description 2", price = 199.99, thumbnailUrl = "url2"),
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `screen appeared logs the productList screen event`() {
        val viewModel = ProductListViewModel(FakeProductsRepository(Outcome.Ok(emptyList())), logger)

        viewModel.onAction(ProductListAction.ScreenAppeared)

        assertEquals(listOf(LogEventType.SCREEN), logger.loggedEvents.map { it.type })
        assertEquals(listOf("productList"), logger.loggedEvents.map { it.name })
    }

    @Test
    fun `starts in InitialLoading`() {
        val viewModel = ProductListViewModel(FakeProductsRepository(Outcome.Ok(products)), logger)

        assertEquals(ViewState.InitialLoading, viewModel.viewState.value)
    }

    @Test
    fun `load shows the products on success`() = runTest {
        val viewModel = ProductListViewModel(FakeProductsRepository(Outcome.Ok(products)), logger)

        viewModel.onAction(ProductListAction.Load())
        advanceUntilIdle()

        assertEquals(ViewState.Loaded.Idle(products), viewModel.viewState.value)
    }

    @Test
    fun `load shows an error on failure`() = runTest {
        val viewModel = ProductListViewModel(FakeProductsRepository(Outcome.Err("Network error")), logger)

        viewModel.onAction(ProductListAction.Load())
        advanceUntilIdle()

        assertEquals(ViewState.Error("Network error"), viewModel.viewState.value)
    }

    @Test
    fun `load passes forceRefresh to the repository`() = runTest {
        val repository = FakeProductsRepository(Outcome.Ok(products))
        val viewModel = ProductListViewModel(repository, logger)

        viewModel.onAction(ProductListAction.Load(forceRefresh = true))
        advanceUntilIdle()
        assertEquals(true, repository.lastForceRefreshValue)

        viewModel.onAction(ProductListAction.Load(forceRefresh = false))
        advanceUntilIdle()
        assertEquals(false, repository.lastForceRefreshValue)
    }
}

private class FakeProductsRepository(
    var getFirstPageResult: Outcome<List<Product>>,
) : ProductsRepository {
    var lastForceRefreshValue: Boolean? = null
        private set

    override suspend fun getFirstPage(forceRefresh: Boolean): Outcome<List<Product>> {
        lastForceRefreshValue = forceRefresh
        return getFirstPageResult
    }

    override suspend fun getProduct(id: Int): Outcome<Product> {
        throw NotImplementedError("Not used in ProductListViewModel tests")
    }
}
