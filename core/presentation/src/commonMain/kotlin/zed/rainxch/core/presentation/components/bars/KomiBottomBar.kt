package zed.rainxch.core.presentation.components.bars

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
