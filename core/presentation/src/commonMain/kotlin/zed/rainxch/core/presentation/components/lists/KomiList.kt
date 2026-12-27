package zed.rainxch.core.presentation.components.lists

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.ImmutableList
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme
import zed.rainxch.core.presentation.components.badge.KomiBadge
import zed.rainxch.core.presentation.components.badge.KomiBadgeSize
import zed.rainxch.core.presentation.components.badge.KomiBadgeTone
import zed.rainxch.core.presentation.components.inputs.KomiSwitch

@Composable
fun KomiList(
    items: ImmutableList<KomiListItem>,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        items.forEach { item ->
            KomiListRow(
                title = item.title,
                subtitle = item.subtitle,
                icon = item.icon,
                onClick = item.onClick,
                onLongClick = item.onLongClick,
                destructive = item.destructive,
                selected = item.selected,
                enabled = item.enabled,
                trailing = { ListTrailing(item.trailing) },
            )
        }
    }
}

@Composable
fun KomiListContainer(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(modifier = modifier.fillMaxWidth(), content = content)
}

/**
 * A Miuix styled list row. Deliberately not built on Miuix BasicComponent:
 * BasicComponent measures its end actions with intrinsic measurements, which
 * crashes when the trailing slot holds a SubcomposeLayout based component
 * (Miuix TabRow in KomiSegmented, lazy rows, ...).
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun KomiListRow(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    icon: ImageVector? = null,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    strong: Boolean = false,
    destructive: Boolean = false,
    selected: Boolean = false,
    enabled: Boolean = true,
    showDivider: Boolean = false,
    trailing: @Composable (() -> Unit)? = null,
) {
    val clickModifier =
        when {
            onLongClick != null -> {
                Modifier.combinedClickable(
                    enabled = enabled,
                    onClick = { onClick?.invoke() },
                    onLongClick = onLongClick,
                )
            }

            onClick != null -> {
                Modifier.clickable(enabled = enabled, onClick = onClick)
            }

            else -> Modifier
        }
    val titleColor =
        when {
            destructive -> MiuixTheme.colorScheme.error
            selected -> MiuixTheme.colorScheme.primary
            else -> MiuixTheme.colorScheme.onSurface
        }
    Row(
        modifier =
            modifier
                .fillMaxWidth()
                .then(clickModifier)
                .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        icon?.let {
            Icon(
                imageVector = it,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = if (destructive) MiuixTheme.colorScheme.error else MiuixTheme.colorScheme.onSurface,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = titleColor,
                fontWeight = if (strong) FontWeight.SemiBold else null,
                maxLines = 1,
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                )
            }
        }
        trailing?.invoke()
    }
}

@Composable
private fun ListTrailing(trailing: KomiListTrailing) {
    when (trailing) {
        KomiListTrailing.Chevron -> {
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = MiuixTheme.colorScheme.onSurfaceVariantSummary,
            )
        }

        KomiListTrailing.None -> Unit

        KomiListTrailing.UnreadDot -> {
            KomiBadge(dot = true, tone = KomiBadgeTone.Neutral)
        }

        is KomiListTrailing.Value -> {
            Text(text = trailing.text, color = MiuixTheme.colorScheme.onSurfaceVariantSummary)
        }

        is KomiListTrailing.Badge -> {
            KomiBadge(count = trailing.count, size = KomiBadgeSize.Sm)
        }

        is KomiListTrailing.Toggle -> {
            KomiSwitch(checked = trailing.checked, onCheckedChange = trailing.onCheckedChange)
        }
    }
}
