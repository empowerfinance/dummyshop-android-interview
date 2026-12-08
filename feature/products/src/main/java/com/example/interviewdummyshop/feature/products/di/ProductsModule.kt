package com.example.interviewdummyshop.feature.products.di

import com.example.interviewdummyshop.feature.products.data.api.DummyJsonApi
import com.example.interviewdummyshop.feature.products.data.products.Clock
import com.example.interviewdummyshop.feature.products.data.products.DefaultProductsRepository
import com.example.interviewdummyshop.feature.products.data.products.ProductsRemoteDataSource
import com.example.interviewdummyshop.feature.products.data.products.ProductsRepository
import com.example.interviewdummyshop.feature.products.data.products.RetrofitProductsRemoteDataSource
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class ProductsBindingsModule {
    @Binds
    abstract fun bindProductsRepository(impl: DefaultProductsRepository): ProductsRepository

    @Binds
    abstract fun bindProductsRemoteDataSource(impl: RetrofitProductsRemoteDataSource): ProductsRemoteDataSource
}

@Module
@InstallIn(SingletonComponent::class)
internal object ProductsModule {
    @Provides
    @Singleton
    fun provideClock(): Clock = object : Clock {
        override fun nowEpochMs(): Long = System.currentTimeMillis()
    }

    @Provides
    @Singleton
    fun provideDummyJsonApi(retrofit: Retrofit): DummyJsonApi =
        retrofit.create(DummyJsonApi::class.java)
}
