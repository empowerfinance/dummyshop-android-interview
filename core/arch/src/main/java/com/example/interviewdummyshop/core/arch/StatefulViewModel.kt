package com.example.interviewdummyshop.core.arch

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update

/**
 * Base class for screen ViewModels.
 *
 * - [Action]: what the UI asks for (button taps, screen shown). The UI calls [onAction].
 * - [Event]: one-off effects for the UI to handle once, such as navigation or a snackbar.
 * - [Data]: what the screen shows once loaded. The UI collects [viewState].
 *
 * Subclasses change state only through [update], [updateLoadedState] and [setErrorViewState].
 */
abstract class StatefulViewModel<Action, Event, Data>(
    initialState: ViewState<Data> = ViewState.InitialLoading,
) : ViewModel() {

    private val mutableViewState = MutableStateFlow(initialState)
    val viewState: StateFlow<ViewState<Data>> = mutableViewState.asStateFlow()

    private val eventChannel = Channel<Event>(Channel.BUFFERED)
    val events: Flow<Event> = eventChannel.receiveAsFlow()

    abstract fun onAction(action: Action)

    /** Replaces the state with the result of [transform], applied atomically to the current state. */
    protected fun update(transform: (ViewState<Data>) -> ViewState<Data>) {
        mutableViewState.update(transform)
    }

    /**
     * Changes the data of a [ViewState.Loaded] state and keeps its kind (Idle, Refreshing or
     * Processing). Does nothing when the screen has no data yet.
     */
    protected fun updateLoadedState(transform: (Data) -> Data) {
        mutableViewState.update { state ->
            when (state) {
                is ViewState.Loaded.Idle -> ViewState.Loaded.Idle(transform(state.data))
                is ViewState.Loaded.Refreshing -> ViewState.Loaded.Refreshing(transform(state.data))
                is ViewState.Loaded.Processing -> ViewState.Loaded.Processing(transform(state.data))
                ViewState.InitialLoading, is ViewState.Error -> state
            }
        }
    }

    protected fun setErrorViewState(message: String) {
        mutableViewState.value = ViewState.Error(message)
    }

    protected fun sendEvent(event: Event) {
        eventChannel.trySend(event)
    }
}
