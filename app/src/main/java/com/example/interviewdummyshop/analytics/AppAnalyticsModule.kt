package com.example.interviewdummyshop.analytics

import com.example.interviewdummyshop.core.analytics.EventSink
import com.example.interviewdummyshop.core.analytics.LogDestination
import com.example.interviewdummyshop.core.analytics.experiments.ExperimentConfig
import com.example.interviewdummyshop.core.analytics.experiments.RemoteValues
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.ElementsIntoSet

/** Decides where events end up and which gate and experiment values this build uses. */
@Module
@InstallIn(SingletonComponent::class)
object AppAnalyticsModule {

    @Provides
    @ElementsIntoSet
    fun provideEventSinks(): Set<EventSink> =
        LogDestination.entries.map { LogcatEventSink(it) }.toSet()

    /**
     * Local stand-in for remotely configured values. Gate keys map to "true"/"false";
     * experiment keys map to a variant name such as "control" or "variant_a".
     */
    @Provides
    fun provideRemoteValues(): RemoteValues = RemoteValues(
        mapOf(
            ExperimentConfig.KEY_FG_CART_SHOW_TOTAL to "true",
        )
    )
}
