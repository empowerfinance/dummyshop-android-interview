package com.example.interviewdummyshop.designsystem

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

/**
 * A screen with a top bar.
 *
 * @param onBack shows a back button when not null.
 * @param actions top bar actions, usually [ShopIconButton]s.
 * @param bottomBar content pinned to the bottom, usually a [ShopBottomBar].
 * @param snackbarHostState pass one from [rememberShopSnackbarHostState] to show snackbars.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScaffold(
    title: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    snackbarHostState: ShopSnackbarHostState? = null,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets.safeDrawing,
        containerColor = ShopTheme.colors.surface,
        topBar = {
            TopAppBar(
                title = { Text(text = title, style = ShopTextStyle.Title.textStyle) },
                navigationIcon = {
                    if (onBack != null) {
                        ShopIconButton(icon = ShopIcon.Back, contentDescription = "Back", onClick = onBack)
                    }
                },
                actions = actions,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = ShopTheme.colors.surface,
                    titleContentColor = ShopTheme.colors.onSurface,
                    navigationIconContentColor = ShopTheme.colors.onSurface,
                    actionIconContentColor = ShopTheme.colors.onSurface,
                ),
            )
        },
        bottomBar = bottomBar,
        snackbarHost = {
            if (snackbarHostState != null) {
                SnackbarHost(hostState = snackbarHostState.state) { data ->
                    Snackbar(
                        snackbarData = data,
                        shape = RoundedCornerShape(ShopTheme.radius.s),
                        containerColor = ShopTheme.colors.onSurface,
                        contentColor = ShopTheme.colors.surface,
                        actionColor = ShopTheme.colors.primaryContainer,
                    )
                }
            }
        },
        content = content,
    )
}

@Composable
fun ShopIconButton(
    icon: ShopIcon,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(imageVector = icon.imageVector, contentDescription = contentDescription)
    }
}

/** Shows snackbars in a [ShopScaffold]. Create it with [rememberShopSnackbarHostState]. */
@Stable
class ShopSnackbarHostState internal constructor(internal val state: SnackbarHostState) {
    /**
     * Shows [message] with an optional action and suspends until it is dismissed.
     * Returns true when the user tapped the action.
     */
    suspend fun show(message: String, actionLabel: String? = null): Boolean =
        state.showSnackbar(message = message, actionLabel = actionLabel) == SnackbarResult.ActionPerformed
}

@Composable
fun rememberShopSnackbarHostState(): ShopSnackbarHostState =
    remember { ShopSnackbarHostState(SnackbarHostState()) }
