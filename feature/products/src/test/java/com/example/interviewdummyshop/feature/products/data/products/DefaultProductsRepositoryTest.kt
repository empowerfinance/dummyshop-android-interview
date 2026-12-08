package com.example.interviewdummyshop.feature.products.data.products

import com.example.interviewdummyshop.core.networking.Outcome
import com.example.interviewdummyshop.feature.products.data.api.dto.ProductDto
import com.example.interviewdummyshop.feature.products.data.api.dto.ProductsResponseDto
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.concurrent.atomic.AtomicInteger

@OptIn(ExperimentalCoroutinesApi::class)
class DefaultProductsRepositoryTest {

    @Test
    fun `concurrent getFirstPage calls should only hit network once`() = runTest {
        val remoteCalls = AtomicInteger(0)
        val remote = FakeRemoteDataSource(
            onGetProducts = { remoteCalls.incrementAndGet() }
        )
        val repo = DefaultProductsRepository(
            remote = remote,
            clock = FakeClock(now = 1_000),
        )

        val a = async { repo.getFirstPage(forceRefresh = true) }
        val b = async { repo.getFirstPage(forceRefresh = true) }

        advanceUntilIdle()

        assertEquals(Outcome.Ok::class, a.await()::class)
        assertEquals(Outcome.Ok::class, b.await()::class)

        assertEquals(1, remoteCalls.get())
    }

    @Test
    fun `getFirstPage with forceRefresh false should return cached data without network call`() = runTest {
        val remoteCalls = AtomicInteger(0)
        val remote = FakeRemoteDataSource(
            onGetProducts = { remoteCalls.incrementAndGet() }
        )
        val clock = FakeClock(now = 1_000)
        val repo = DefaultProductsRepository(
            remote = remote,
            clock = clock,
        )

        // First call - should hit network
        val firstResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, firstResult::class)
        assertEquals(1, remoteCalls.get())

        // Second call with forceRefresh=false - should use cache
        val secondResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, secondResult::class)
        assertEquals(1, remoteCalls.get()) // Still 1 - no new network call
    }

    @Test
    fun `getFirstPage with forceRefresh true should bypass cache and hit network`() = runTest {
        val remoteCalls = AtomicInteger(0)
        val remote = FakeRemoteDataSource(
            onGetProducts = { remoteCalls.incrementAndGet() }
        )
        val clock = FakeClock(now = 1_000)
        val repo = DefaultProductsRepository(
            remote = remote,
            clock = clock,
        )

        // First call
        val firstResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, firstResult::class)
        assertEquals(1, remoteCalls.get())

        // Second call with forceRefresh=true - should bypass cache
        val secondResult = repo.getFirstPage(forceRefresh = true)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, secondResult::class)
        assertEquals(2, remoteCalls.get()) // New network call made
    }

    @Test
    fun `getFirstPage should hit network when cache is expired`() = runTest {
        val remoteCalls = AtomicInteger(0)
        val remote = FakeRemoteDataSource(
            onGetProducts = { remoteCalls.incrementAndGet() }
        )
        val clock = FakeClock(now = 1_000)
        val repo = DefaultProductsRepository(
            remote = remote,
            clock = clock,
        )

        // First call - should hit network and cache with 60 second TTL
        val firstResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, firstResult::class)
        assertEquals(1, remoteCalls.get())

        // Advance time by 61 seconds (past the 60 second TTL)
        clock.now = 1_000 + 61_000

        // Second call - cache expired, should hit network again
        val secondResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, secondResult::class)
        assertEquals(2, remoteCalls.get()) // New network call made
    }

    @Test
    fun `getFirstPage should return cached data when cache is still fresh`() = runTest {
        val remoteCalls = AtomicInteger(0)
        val remote = FakeRemoteDataSource(
            onGetProducts = { remoteCalls.incrementAndGet() }
        )
        val clock = FakeClock(now = 1_000)
        val repo = DefaultProductsRepository(
            remote = remote,
            clock = clock,
        )

        // First call - should hit network and cache with 60 second TTL
        val firstResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, firstResult::class)
        assertEquals(1, remoteCalls.get())

        // Advance time by 30 seconds (still within 60 second TTL)
        clock.now = 1_000 + 30_000

        // Second call - cache still fresh, should use cache
        val secondResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, secondResult::class)
        assertEquals(1, remoteCalls.get()) // No new network call
    }

    @Test
    fun `getFirstPage should return error when network fails`() = runTest {
        val remote = FakeRemoteDataSource(shouldThrowError = true)
        val clock = FakeClock(now = 1_000)
        val repo = DefaultProductsRepository(
            remote = remote,
            clock = clock,
        )

        val result = repo.getFirstPage(forceRefresh = true)
        advanceUntilIdle()

        assertEquals(Outcome.Err::class, result::class)
    }

    @Test
    fun `getFirstPage should NOT clear cache on error`() = runTest {
        val remoteCalls = AtomicInteger(0)
        var shouldFail = false
        val remote = MutableFakeRemoteDataSource(
            onGetProducts = { remoteCalls.incrementAndGet() },
            shouldThrowError = { shouldFail },
        )
        val clock = FakeClock(now = 1_000)
        val repo = DefaultProductsRepository(
            remote = remote,
            clock = clock,
        )

        // First call - successful, populates cache
        val firstResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()
        assertEquals(Outcome.Ok::class, firstResult::class)
        assertEquals(1, remoteCalls.get())

        // Switch remote to failure mode
        shouldFail = true

        // Second call with forceRefresh=true - fails
        val errorResult = repo.getFirstPage(forceRefresh = true)
        advanceUntilIdle()
        assertEquals(Outcome.Err::class, errorResult::class)
        assertEquals(2, remoteCalls.get())

        // Third call with forceRefresh=false
        val thirdResult = repo.getFirstPage(forceRefresh = false)
        advanceUntilIdle()

        assertEquals(Outcome.Ok::class, thirdResult::class)
        assertEquals(2, remoteCalls.get())
    }
}

private class FakeClock(var now: Long) : Clock {
    override fun nowEpochMs(): Long = now
}

private class FakeRemoteDataSource(
    private val onGetProducts: () -> Unit = {},
    private val shouldThrowError: Boolean = false,
) : ProductsRemoteDataSource {
    override suspend fun getProducts(limit: Int, skip: Int): ProductsResponseDto {
        onGetProducts()
        if (shouldThrowError) {
            throw RuntimeException("Network error")
        }
        return ProductsResponseDto(
            products = listOf(
                ProductDto(
                    id = 1,
                    name = "Test product",
                    description = "Test description",
                    price = 123.0,
                    thumbnail = "https://example.com/thumb.jpg",
                )
            ),
            total = 1,
            skip = skip,
            limit = limit,
        )
    }

    override suspend fun getProduct(id: Int): ProductDto =
        ProductDto(
            id = id,
            name = "Test product $id",
            description = "Test description",
            price = 123.0,
            thumbnail = "https://example.com/thumb.jpg",
        )
}

private class MutableFakeRemoteDataSource(
    private val onGetProducts: () -> Unit = {},
    private val shouldThrowError: () -> Boolean = { false },
) : ProductsRemoteDataSource {
    override suspend fun getProducts(limit: Int, skip: Int): ProductsResponseDto {
        onGetProducts()
        if (shouldThrowError()) {
            throw RuntimeException("Network error")
        }
        return ProductsResponseDto(
            products = listOf(
                ProductDto(
                    id = 1,
                    name = "Test product",
                    description = "Test description",
                    price = 123.0,
                    thumbnail = "https://example.com/thumb.jpg",
                )
            ),
            total = 1,
            skip = skip,
            limit = limit,
        )
    }

    override suspend fun getProduct(id: Int): ProductDto =
        ProductDto(
            id = id,
            name = "Test product $id",
            description = "Test description",
            price = 123.0,
            thumbnail = "https://example.com/thumb.jpg",
        )
}


