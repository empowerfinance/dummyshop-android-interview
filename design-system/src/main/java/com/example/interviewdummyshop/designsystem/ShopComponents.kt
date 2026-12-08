package com.example.interviewdummyshop.designsystem

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Full-screen loading state, for a screen with nothing to show yet. */
@Composable
fun ShopLoading(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = ShopTheme.colors.primary)
    }
}

/** Thin bar shown above content that is being reloaded. */
@Composable
fun ShopRefreshIndicator(modifier: Modifier = Modifier) {
    LinearProgressIndicator(modifier = modifier.fillMaxWidth(), color = ShopTheme.colors.primary)
}

/** Full-screen message, such as an error or an empty state, with an optional retry button. */
@Composable
fun ShopErrorMessage(
    message: String,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
) {
    Box(
        modifier = modifier.fillMaxSize().padding(ShopTheme.spacing.l),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            ShopText(text = message, style = ShopTextStyle.Body, color = ShopTheme.colors.onSurfaceVariant)
            if (onRetry != null) {
                ShopButton(
                    text = "Try again",
                    onClick = onRetry,
                    style = ShopButtonStyle.Secondary,
                    modifier = Modifier.padding(top = ShopTheme.spacing.m),
                )
            }
        }
    }
}

/** A tappable or static container on `surfaceVariant` with `radius.m` corners. */
@Composable
fun ShopCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = RoundedCornerShape(ShopTheme.radius.m)
    val colors = CardDefaults.cardColors(
        containerColor = ShopTheme.colors.surfaceVariant,
        contentColor = ShopTheme.colors.onSurface,
    )
    if (onClick != null) {
        Card(onClick = onClick, modifier = modifier.fillMaxWidth(), shape = shape, colors = colors, content = content)
    } else {
        Card(modifier = modifier.fillMaxWidth(), shape = shape, colors = colors, content = content)
    }
}

enum class ShopButtonStyle {
    /** Filled `primary` background, `onPrimary` label. The main action on a screen. */
    Primary,

    /** `primaryContainer` background, `onPrimaryContainer` label. A softer main action. */
    Tonal,

    /** Transparent with an `outline` border and `primary` label. Secondary actions. */
    Secondary,
}

/** A 48dp-tall button with `radius.m` corners and a `ShopTextStyle.Label` label. */
@Composable
fun ShopButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: ShopButtonStyle = ShopButtonStyle.Primary,
    leadingIcon: ShopIcon? = null,
    enabled: Boolean = true,
) {
    val shape = RoundedCornerShape(ShopTheme.radius.m)
    val sizedModifier = modifier.heightIn(min = 48.dp)
    val content: @Composable RowScope.() -> Unit = {
        if (leadingIcon != null) {
            Icon(imageVector = leadingIcon.imageVector, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.size(ShopTheme.spacing.s))
        }
        Text(text = text, style = ShopTextStyle.Label.textStyle)
    }
    when (style) {
        ShopButtonStyle.Primary -> Button(
            onClick = onClick,
            modifier = sizedModifier,
            enabled = enabled,
            shape = shape,
            colors = ButtonDefaults.buttonColors(
                containerColor = ShopTheme.colors.primary,
                contentColor = ShopTheme.colors.onPrimary,
            ),
            content = content,
        )
        ShopButtonStyle.Tonal -> Button(
            onClick = onClick,
            modifier = sizedModifier,
            enabled = enabled,
            shape = shape,
            colors = ButtonDefaults.buttonColors(
                containerColor = ShopTheme.colors.primaryContainer,
                contentColor = ShopTheme.colors.onPrimaryContainer,
            ),
            content = content,
        )
        ShopButtonStyle.Secondary -> OutlinedButton(
            onClick = onClick,
            modifier = sizedModifier,
            enabled = enabled,
            shape = shape,
            border = BorderStroke(1.dp, ShopTheme.colors.outline),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = ShopTheme.colors.primary),
            content = content,
        )
    }
}

/**
 * A bar pinned to the bottom of the screen, above the navigation bar. `surface` background, a
 * top divider in `outline`, and `spacing.l` / `spacing.m` padding. Pass it to `ShopScaffold`'s
 * `bottomBar`.
 */
@Composable
fun ShopBottomBar(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    Surface(color = ShopTheme.colors.surface, modifier = modifier.fillMaxWidth()) {
        Column {
            HorizontalDivider(color = ShopTheme.colors.outline)
            Row(
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(horizontal = ShopTheme.spacing.l, vertical = ShopTheme.spacing.m),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(ShopTheme.spacing.m),
                content = content,
            )
        }
    }
}

/** Shows [count] in a `badge` / `onBadge` circle on top of [content]. Hidden when [count] is 0. */
@Composable
fun ShopBadge(
    count: Int,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    BadgedBox(
        modifier = modifier,
        badge = {
            if (count > 0) {
                Badge(containerColor = ShopTheme.colors.badge, contentColor = ShopTheme.colors.onBadge) {
                    Text(text = if (count > 99) "99+" else count.toString(), style = ShopTextStyle.Caption.textStyle)
                }
            }
        },
    ) {
        content()
    }
}

/** Text styles. Each maps to a size, line height and weight. */
enum class ShopTextStyle(internal val textStyle: TextStyle) {
    /** 22sp / 28sp, semibold. Screen and product titles. */
    Headline(TextStyle(fontSize = 22.sp, lineHeight = 28.sp, fontWeight = FontWeight.SemiBold)),

    /** 16sp / 24sp, semibold. Row and card titles. */
    Title(TextStyle(fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold)),

    /** 14sp / 20sp, regular. Body copy. */
    Body(TextStyle(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Normal)),

    /** 12sp / 16sp, regular. Secondary details and badges. */
    Caption(TextStyle(fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Normal)),

    /** 14sp / 20sp, medium. Button labels. */
    Label(TextStyle(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium)),

    /** 20sp / 28sp, bold. Prices. */
    Price(TextStyle(fontSize = 20.sp, lineHeight = 28.sp, fontWeight = FontWeight.Bold)),
}

/**
 * Text in one of the [ShopTextStyle]s. [color] defaults to `onSurface`; pass a `ShopTheme.colors`
 * token to change it.
 */
@Composable
fun ShopText(
    text: String,
    modifier: Modifier = Modifier,
    style: ShopTextStyle = ShopTextStyle.Body,
    color: Color = ShopTheme.colors.onSurface,
    maxLines: Int = Int.MAX_VALUE,
) {
    Text(
        text = text,
        modifier = modifier,
        style = style.textStyle,
        color = color,
        maxLines = maxLines,
        overflow = TextOverflow.Ellipsis,
    )
}
