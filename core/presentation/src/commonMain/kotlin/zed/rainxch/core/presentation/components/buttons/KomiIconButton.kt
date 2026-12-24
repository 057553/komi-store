package zed.rainxch.core.presentation.components.buttons

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.theme.MiuixTheme
import zed.rainxch.core.presentation.components.overlays.KomiTooltip

@Composable
fun KomiIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: KomiButtonVariant = KomiButtonVariant.Tonal,
    size: KomiIconButtonSize = KomiIconButtonSize.Md,
    enabled: Boolean = true,
) {
    val metrics = size.metrics
    val background =
        when (variant) {
            KomiButtonVariant.Primary -> MiuixTheme.colorScheme.primary
            KomiButtonVariant.Tonal -> MiuixTheme.colorScheme.secondaryContainer
            KomiButtonVariant.Outline -> MiuixTheme.colorScheme.secondaryVariant
            KomiButtonVariant.Destructive -> MiuixTheme.colorScheme.error
            KomiButtonVariant.Text -> Color.Transparent
        }
    KomiTooltip(text = contentDescription, modifier = modifier) {
        IconButton(
            onClick = onClick,
            enabled = enabled,
            backgroundColor = background,
            minWidth = maxOf(metrics.box, 44.dp),
            minHeight = maxOf(metrics.box, 44.dp),
            cornerRadius = 12.dp,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                modifier = Modifier.size(metrics.icon),
            )
        }
    }
}
