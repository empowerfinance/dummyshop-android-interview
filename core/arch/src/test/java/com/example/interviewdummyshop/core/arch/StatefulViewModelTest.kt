package com.example.interviewdummyshop.core.arch

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class StatefulViewModelTest {

    @Test
    fun `starts in InitialLoading`() {
        val viewModel = CounterViewModel()

        assertEquals(ViewState.InitialLoading, viewModel.viewState.value)
    }

    @Test
    fun `updateLoadedState keeps the loaded state kind`() {
        val viewModel = CounterViewModel()
        viewModel.onAction(CounterAction.Load(count = 1))
        viewModel.onAction(CounterAction.StartRefresh)

        viewModel.onAction(CounterAction.Increment)

        assertEquals(ViewState.Loaded.Refreshing(2), viewModel.viewState.value)
    }

    @Test
    fun `updateLoadedState does nothing before data is loaded`() {
        val viewModel = CounterViewModel()

        viewModel.onAction(CounterAction.Increment)

        assertEquals(ViewState.InitialLoading, viewModel.viewState.value)
    }

    @Test
    fun `events are delivered to the collector`() = runTest {
        val viewModel = CounterViewModel()

        viewModel.onAction(CounterAction.Close)

        assertEquals(CounterEvent.Closed, viewModel.events.first())
    }
}

private sealed interface CounterAction {
    data class Load(val count: Int) : CounterAction
    data object StartRefresh : CounterAction
    data object Increment : CounterAction
    data object Close : CounterAction
}

private sealed interface CounterEvent {
    data object Closed : CounterEvent
}

private class CounterViewModel : StatefulViewModel<CounterAction, CounterEvent, Int>() {
    override fun onAction(action: CounterAction) {
        when (action) {
            is CounterAction.Load -> update { ViewState.Loaded.Idle(action.count) }
            CounterAction.StartRefresh -> update { state ->
                if (state is ViewState.Loaded) ViewState.Loaded.Refreshing(state.data) else state
            }
            CounterAction.Increment -> updateLoadedState { it + 1 }
            CounterAction.Close -> sendEvent(CounterEvent.Closed)
        }
    }
}
