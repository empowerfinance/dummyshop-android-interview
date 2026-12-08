package com.example.interviewdummyshop.feature.products.data.products

import com.example.interviewdummyshop.core.networking.Outcome
import com.example.interviewdummyshop.core.networking.Outcome.Err
import com.example.interviewdummyshop.core.networking.Outcome.Ok
import com.example.interviewdummyshop.feature.products.data.cache.Cache
import com.example.interviewdummyshop.feature.products.domain.model.Product
import kotlinx.coroutines.delay
import retrofit2.HttpException
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class DefaultProductsRepository @Inject constructor(
    private val remote: ProductsRemoteDataSource,
    private val clock: Clock,
) : ProductsRepository {

    private val cache = Cache<List<Product>>()

    override suspend fun getFirstPage(forceRefresh: Boolean): Outcome<List<Product>> {
        val now = clock.nowEpochMs()
        if (!forceRefresh) {
            val cached = cache.getIfFresh(now)
            if (cached != null) return Ok(cached)
        }

        // Simulated network latency.
        delay(250)

        return try {
            val response = remote.getProducts(limit = 20, skip = 0)
            val products = response.products.map { dto ->
                Product(
                    id = dto.id,
                    title = dto.name,
                    description = dto.description,
                    price = dto.price,
                    thumbnailUrl = dto.thumbnail,
                )
            }
            cache.put(value = products, expiresAtEpochMs = now + 60_000)
            Ok(products)
        } catch (t: Throwable) {
            Timber.e(t, "Failed to load products")
            Err(
                message = "Failed to load products (${t.toUserDebugString()})",
                cause = t
            )
        }
    }

    override suspend fun getProduct(id: Int): Outcome<Product> {
        return try {
            delay(1500)
            val dto = remote.getProduct(id)
            Ok(
                Product(
                    id = dto.id,
                    title = dto.name,
                    description = dto.description,
                    price = dto.price,
                    thumbnailUrl = dto.thumbnail,
                )
            )
        } catch (t: Throwable) {
            Timber.e(t, "Failed to load product")
            Err(
                message = "Failed to load product (${t.toUserDebugString()})",
                cause = t
            )
        }
    }
}

internal interface Clock {
    fun nowEpochMs(): Long
}

private fun Throwable.toUserDebugString(): String {
    return when (this) {
        is HttpException -> "HTTP ${code()} ${message()}"
        is IOException -> localizedMessage ?: "Network error"
        else -> "Unknown error"
    }
}
