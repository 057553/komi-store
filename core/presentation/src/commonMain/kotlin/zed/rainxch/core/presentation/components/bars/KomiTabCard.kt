package zed.rainxch.core.presentation.components.bars

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.RowScope
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

/**
 * State holder for tab navigation. Retained for API compatibility; in the
 * Miuix theme tabs render through [KomiBottomBar] (Miuix NavigationBar).
 */
@Stable
class KomiTabCardState {
    internal var items = mutableStateOf<ImmutableList<KomiNavItem>>(persistentListOf())
        private set
    internal var onSelect: (String) -> Unit = {}
    internal var onSearch: () -> Unit = {}

    fun slot(tabId: String): KomiTabCardSlot = KomiTabCardSlot(this, tabId)

    fun setTabs(
        items: ImmutableList<KomiNavItem>,
        onSelect: (String) -> Unit,
        onSearch: () -> Unit,
    ) {
        this.items.value = items
        this.onSelect = onSelect
        this.onSearch = onSearch
    }
}

@Immutable
data class KomiTabCardSlot(
    val state: KomiTabCardState,
    val tabId: String,
)

val LocalTabCardSlot = staticCompositionLocalOf<KomiTabCardSlot?> { null }

@Composable
internal fun KomiTabCard(
    slot: KomiTabCardSlot?,
    fab: (@Composable () -> Unit)?,
    modifier: Modifier = Modifier,
) {
    // Bottom tabs are drawn by the shell's NavigationBar slot (KomiBottomBar).
}
