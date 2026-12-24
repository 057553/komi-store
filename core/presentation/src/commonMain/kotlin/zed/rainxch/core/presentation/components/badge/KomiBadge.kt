package zed.rainxch.core.presentation.components.badge

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import top.yukonga.miuix.kmp.basic.Badge
import top.yukonga.miuix.kmp.basic.BadgedBox
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun KomiBadge(
    modifier: Modifier = Modifier,
    count: Int? = null,
    dot: Boolean = false,
    tone: KomiBadgeTone = KomiBadgeTone.Alert,
    size: KomiBadgeSize = KomiBadgeSize.Sm,
    max: Int = 99,
    tilt: Boolean = false,
    animate: Boolean = false,
    contentDescription: String? = null,
) {
    if (!dot && (count == null || count <= 0)) return

    val containerColor =
        if (tone == KomiBadgeTone.Neutral) {
            MiuixTheme.colorScheme.primary
        } else {
            MiuixTheme.colorScheme.error
        }
    val contentColor =
        if (tone == KomiBadgeTone.Neutral) {
            MiuixTheme.colorScheme.onPrimary
        } else {
            MiuixTheme.colorScheme.onError
        }
    val text =
        when {
            dot -> null
            count!! > max -> "$max+"
            else -> count.toString()
        }
    val badgeContent: (@Composable RowScope.() -> Unit)? =
        text?.let { label ->
            {
                Text(
                    text = label,
                    color = contentColor,
                    fontSize = if (size == KomiBadgeSize.Sm) 10.sp else 12.sp,
                )
            }
        }
    Badge(
        modifier = modifier,
        containerColor = containerColor,
        contentColor = contentColor,
        content = badgeContent,
    )
}

@Composable
fun KomiBadgedBox(
    badge: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    offset: Dp = 5.dp,
    content: @Composable () -> Unit,
) {
    BadgedBox(
        badge = { badge() },
        modifier = modifier,
    ) {
        content()
    }
}
