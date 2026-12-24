package zed.rainxch.core.presentation.components.bars

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.foundation.layout.RowScope
import androidx.compose.ui.Modifier

internal val LocalInBar = staticCompositionLocalOf { false }

/**
 * Legacy Classic-chrome local. Kept so files that reference LocalTabCardSlot
 * stay source-compatible; Miuix UI does not use the Classic chrome.
 */
@Deprecated("Miuix UI renders a single top bar and Miuix NavigationBar")
internal val LocalScaffoldChrome = staticCompositionLocalOf<ScaffoldChrome?> { null }

internal class ScaffoldChrome(
    val barAttached: MutableState<Boolean>,
    val onBack: MutableState<(() -> Unit)?>,
    val actions: MutableState<(@Composable RowScope.() -> Unit)?>,
) {
    val hasActionBar: Boolean get() = onBack.value != null || actions.value != null
}

@Composable
internal fun rememberScaffoldChrome(enabled: Boolean): ScaffoldChrome? = null

internal fun Modifier.scrollsChrome(chrome: ScaffoldChrome?): Modifier = this
