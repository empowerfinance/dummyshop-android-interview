package com.example.interviewdummyshop.feature.cart.di

import com.example.interviewdummyshop.feature.cart.data.CartRepository
import com.example.interviewdummyshop.feature.cart.data.InMemoryCartRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class CartModule {
    @Binds
    abstract fun bindCartRepository(impl: InMemoryCartRepository): CartRepository
}
