package zed.rainxch.core.presentation.components.buttons

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import kotlinx.collections.immutable.ImmutableList
import top.yukonga.miuix.kmp.basic.TabRow

@Composable
fun <T> KomiSegmented(
    selected: T,
    items: ImmutableList<KomiSegmentedItem<T>>,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
    size: KomiIconButtonSize = KomiIconButtonSize.Md,
) {
    val tabs = items.map { it.title.orEmpty() }
    val selectedIndex = items.indexOfFirst { it.value == selected }.coerceAtLeast(0)
    TabRow(
        tabs = tabs,
        selectedTabIndex = selectedIndex,
        onTabSelected = { index -> items.getOrNull(index)?.let { onSelect(it.value) } },
        modifier = modifier.fillMaxWidth(),
    )
}
