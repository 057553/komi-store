package zed.rainxch.core.presentation.components.buttons

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.theme.MiuixTheme
import zed.rainxch.core.presentation.components.overlays.KomiTooltip

@Composable
fun KomiSoftIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    accent: Boolean = false,
    enabled: Boolean = true,
    size: Dp = 40.dp,
) {
    val background =
        if (accent) {
            MiuixTheme.colorScheme.primaryContainer
        } else {
            MiuixTheme.colorScheme.secondaryVariant
        }
    val tint =
        if (accent) {
            MiuixTheme.colorScheme.onPrimaryContainer
        } else {
            MiuixTheme.colorScheme.onSurface
        }
    KomiTooltip(text = contentDescription, modifier = modifier) {
        IconButton(
            onClick = onClick,
            enabled = enabled,
            backgroundColor = background,
            minWidth = maxOf(size, 44.dp),
            minHeight = maxOf(size, 44.dp),
            cornerRadius = 12.dp,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                modifier = Modifier.size(size * 0.5f),
                tint = tint,
            )
        }
    }
}
