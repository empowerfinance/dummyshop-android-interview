package com.example.interviewdummyshop.core.arch

/**
 * The state of a screen built on [StatefulViewModel].
 *
 * A screen starts in [InitialLoading]. Once it has data it stays in [Loaded]; [Loaded.Refreshing]
 * and [Loaded.Processing] keep the current data on screen while work runs.
 */
sealed interface ViewState<out Data> {

    /** No data yet. Shown as a full-screen loading indicator. */
    data object InitialLoading : ViewState<Nothing>

    /** Loading failed and there is no data to show. */
    data class Error(val message: String) : ViewState<Nothing>

    sealed interface Loaded<out Data> : ViewState<Data> {
        val data: Data

        /** Data is on screen and nothing is running. */
        data class Idle<out Data>(override val data: Data) : Loaded<Data>

        /** Data is on screen and a reload is running, for example after pull to refresh. */
        data class Refreshing<out Data>(override val data: Data) : Loaded<Data>

        /** Data is on screen and a user action is running, for example a form submission. */
        data class Processing<out Data>(override val data: Data) : Loaded<Data>
    }
}

/** The data on screen, or null before the first successful load. */
val <Data> ViewState<Data>.dataOrNull: Data?
    get() = (this as? ViewState.Loaded<Data>)?.data
