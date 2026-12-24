package zed.rainxch.core.presentation.components.chips

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.Surface
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun KomiChip(
    label: String,
    modifier: Modifier = Modifier,
    kind: KomiChipKind = KomiChipKind.Info,
    size: KomiChipSize = KomiChipSize.Md,
    selected: Boolean = false,
    index: Int = 0,
    tilt: Boolean = true,
    leadingIcon: ImageVector? = null,
    leadingContent: (@Composable () -> Unit)? = null,
    count: Int? = null,
    onClick: (() -> Unit)? = null,
    onRemove: (() -> Unit)? = null,
) {
    val bg =
        when {
            selected -> MiuixTheme.colorScheme.primary
            kind == KomiChipKind.Tonal -> MiuixTheme.colorScheme.primaryContainer
            else -> MiuixTheme.colorScheme.secondaryVariant
        }
    val fg =
        when {
            selected -> MiuixTheme.colorScheme.onPrimary
            kind == KomiChipKind.Tonal -> MiuixTheme.colorScheme.onPrimaryContainer
            else -> MiuixTheme.colorScheme.onSecondaryVariant
        }
    val pad = if (size == KomiChipSize.Sm) 10.dp else 14.dp
    val h = if (size == KomiChipSize.Sm) 28.dp else 36.dp
    val fullLabel = if (count != null) "$label $count" else label
    val clickMod = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = bg,
        contentColor = fg,
    ) {
        Row(
            modifier = Modifier.heightIn(min = h).then(clickMod).padding(horizontal = pad, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            if (leadingContent != null) {
                leadingContent()
            } else if (leadingIcon != null) {
                Icon(imageVector = leadingIcon, contentDescription = null, modifier = Modifier.size(14.dp), tint = fg)
            }
            Text(text = fullLabel, color = fg, maxLines = 1)
            if (onRemove != null) {
                Text(
                    text = "×",
                    color = fg,
                    modifier = Modifier.clickable(onClick = onRemove).padding(start = 2.dp),
                )
            }
        }
    }
}
