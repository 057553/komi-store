package zed.rainxch.core.presentation.components.buttons

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.FloatingActionButton
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.theme.MiuixTheme
import zed.rainxch.core.presentation.components.overlays.KomiTooltip

/**
 * The bar's floating action button, now a Miuix FloatingActionButton.
 * Parameters are kept for call-site compatibility; the press morph and
 * rotation of the old Material cookie are dropped in favour of Miuix motion.
 */
@Composable
internal fun KomiCookieButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
) {
    KomiTooltip(text = contentDescription, modifier = modifier) {
        FloatingActionButton(
            onClick = onClick,
            containerColor = if (containerColor != Color.Unspecified) containerColor else MiuixTheme.colorScheme.primary,
            minWidth = 48.dp,
            minHeight = 48.dp,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                modifier = Modifier.size(22.dp),
                tint = if (contentColor != Color.Unspecified) contentColor else MiuixTheme.colorScheme.onPrimary,
            )
        }
    }
}
