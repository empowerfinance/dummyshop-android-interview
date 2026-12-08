package com.example.interviewdummyshop.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Colour tokens. Read them through `ShopTheme.colors`. */
@Immutable
data class ShopColors(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val onSurface: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val badge: Color,
    val onBadge: Color,
    val success: Color,
)

/** Spacing tokens, for padding and gaps. Read them through `ShopTheme.spacing`. */
@Immutable
data class ShopSpacing(
    val xxs: Dp = 2.dp,
    val xs: Dp = 4.dp,
    val s: Dp = 8.dp,
    val m: Dp = 12.dp,
    val l: Dp = 16.dp,
    val xl: Dp = 24.dp,
    val xxl: Dp = 32.dp,
)

/** Corner radius tokens. Read them through `ShopTheme.radius`. */
@Immutable
data class ShopRadius(
    val s: Dp = 8.dp,
    val m: Dp = 12.dp,
    val l: Dp = 16.dp,
    val full: Dp = 999.dp,
)

internal val LightShopColors = ShopColors(
    primary = Color(0xFF155EEF),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD1E0FF),
    onPrimaryContainer = Color(0xFF00359E),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFF2F4F7),
    onSurface = Color(0xFF101828),
    onSurfaceVariant = Color(0xFF475467),
    outline = Color(0xFFD0D5DD),
    badge = Color(0xFFD92D20),
    onBadge = Color(0xFFFFFFFF),
    success = Color(0xFF079455),
)

internal val DarkShopColors = ShopColors(
    primary = Color(0xFF84CAFF),
    onPrimary = Color(0xFF002266),
    primaryContainer = Color(0xFF00359E),
    onPrimaryContainer = Color(0xFFD1E0FF),
    surface = Color(0xFF0C111D),
    surfaceVariant = Color(0xFF1F242F),
    onSurface = Color(0xFFF5F5F6),
    onSurfaceVariant = Color(0xFF94969C),
    outline = Color(0xFF333741),
    badge = Color(0xFFF97066),
    onBadge = Color(0xFF0C111D),
    success = Color(0xFF47CD89),
)

private val LocalShopColors = staticCompositionLocalOf { LightShopColors }
private val LocalShopSpacing = staticCompositionLocalOf { ShopSpacing() }
private val LocalShopRadius = staticCompositionLocalOf { ShopRadius() }

/** The design tokens: `ShopTheme.colors`, `ShopTheme.spacing` and `ShopTheme.radius`. */
object ShopTheme {
    val colors: ShopColors
        @Composable @ReadOnlyComposable get() = LocalShopColors.current

    val spacing: ShopSpacing
        @Composable @ReadOnlyComposable get() = LocalShopSpacing.current

    val radius: ShopRadius
        @Composable @ReadOnlyComposable get() = LocalShopRadius.current
}

@Composable
fun ShopTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) DarkShopColors else LightShopColors
    val base = if (darkTheme) darkColorScheme() else lightColorScheme()
    val materialColors = base.copy(
        primary = colors.primary,
        onPrimary = colors.onPrimary,
        primaryContainer = colors.primaryContainer,
        onPrimaryContainer = colors.onPrimaryContainer,
        surface = colors.surface,
        background = colors.surface,
        surfaceVariant = colors.surfaceVariant,
        onSurface = colors.onSurface,
        onBackground = colors.onSurface,
        onSurfaceVariant = colors.onSurfaceVariant,
        outline = colors.outline,
        error = colors.badge,
        onError = colors.onBadge,
    )

    CompositionLocalProvider(
        LocalShopColors provides colors,
        LocalShopSpacing provides ShopSpacing(),
        LocalShopRadius provides ShopRadius(),
    ) {
        MaterialTheme(
            colorScheme = materialColors,
            content = content,
        )
    }
}
