package zed.rainxch.core.presentation.components.bars

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kotlinx.collections.immutable.ImmutableList
import top.yukonga.miuix.kmp.basic.NavigationBar
import top.yukonga.miuix.kmp.basic.NavigationBarItem
import zed.rainxch.core.presentation.components.badge.KomiBadge
import zed.rainxch.core.presentation.components.badge.KomiBadgeSize

@Composable
fun KomiBottomBar(
    items: ImmutableList<KomiNavItem>,
    selectedId: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationBar(modifier = modifier) {
        items.forEach { item ->
            val selected = item.id == selectedId
            NavigationBarItem(
                selected = selected,
                onClick = { onSelect(item.id) },
                icon = if (selected) item.selectedIcon ?: item.icon else item.icon,
                label = item.label,
                badge =
                    if (item.badgeCount > 0) {
                        {
                            KomiBadge(count = item.badgeCount, size = KomiBadgeSize.Sm)
                        }
                    } else {
                        null
                    },
            )
        }
    }
}

/**
 * Compact navigation row used by the Classic tab card. Kept as an internal
 * entry point so that [KomiTabCard] keeps compiling; it now renders Miuix
 * navigation items instead of Material3's ShortNavigationBar.
 */
@Composable
internal fun ClassicNavRow(
    items: ImmutableList<KomiNavItem>,
    selectedId: String,
    onSelect: (String) -> Unit,
    containerColor: Color,
    windowInsets: WindowInsets,
    modifier: Modifier = Modifier,
) {
    NavigationBar(
        modifier = modifier,
        color = containerColor,
        showDivider = false,
        defaultWindowInsetsPadding = false,
    ) {
        items.forEach { item ->
            val selected = item.id == selectedId
            NavigationBarItem(
                selected = selected,
                onClick = { onSelect(item.id) },
                icon = if (selected) item.selectedIcon ?: item.icon else item.icon,
                label = item.label,
                badge =
                    if (item.badgeCount > 0) {
                        {
                            KomiBadge(count = item.badgeCount, size = KomiBadgeSize.Sm)
                        }
                    } else {
                        null
                    },
            )
        }
    }
}
