package zed.rainxch.core.presentation.components.overlays

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.collections.immutable.ImmutableList
import top.yukonga.miuix.kmp.overlay.OverlayListPopup

@Composable
fun KomiDropdown(
    entries: ImmutableList<KomiMenuEntry>,
    onSelect: (KomiMenuItem) -> Unit,
    modifier: Modifier = Modifier,
    value: String? = null,
    trigger: @Composable (onClick: () -> Unit) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val onPick: (KomiMenuItem) -> Unit = { item ->
        expanded = false
        onSelect(item)
    }
    Box(modifier = modifier) {
        CompositionLocalProvider(LocalMenuOpen provides expanded) {
            trigger { expanded = !expanded }
        }
        OverlayListPopup(
            show = expanded,
            onDismissRequest = { expanded = false },
            enableWindowDim = false,
            renderInRootScaffold = false,
        ) {
            KomiMenuList(entries = entries, onSelect = onPick, value = value)
        }
    }
}

internal val LocalMenuOpen = staticCompositionLocalOf { false }
