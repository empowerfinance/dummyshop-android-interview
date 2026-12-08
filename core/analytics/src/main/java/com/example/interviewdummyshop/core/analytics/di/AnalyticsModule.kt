package com.example.interviewdummyshop.core.analytics.di

import com.example.interviewdummyshop.core.analytics.EventLogger
import com.example.interviewdummyshop.core.analytics.EventPipeline
import com.example.interviewdummyshop.core.analytics.experiments.LocalRemoteValueProvider
import com.example.interviewdummyshop.core.analytics.experiments.RemoteValueProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class AnalyticsModule {
    @Binds
    abstract fun bindEventLogger(impl: EventPipeline): EventLogger

    @Binds
    abstract fun bindRemoteValueProvider(impl: LocalRemoteValueProvider): RemoteValueProvider
}
