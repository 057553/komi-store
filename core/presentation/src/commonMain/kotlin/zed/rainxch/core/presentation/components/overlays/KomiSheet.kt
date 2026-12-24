package zed.rainxch.core.presentation.components.overlays

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.window.WindowBottomSheet

@Composable
fun KomiSheet(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    placement: KomiSheetPlacement = KomiSheetPlacement.Auto,
    title: String? = null,
    titleJp: String? = null,
    maxWidth: Dp = 520.dp,
    dismissible: Boolean = true,
    screentone: Boolean = true,
    footer: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    WindowBottomSheet(
        show = true,
        modifier = modifier.widthIn(max = maxWidth),
        title = title,
        onDismissRequest = if (dismissible) onDismiss else null,
        allowDismiss = dismissible,
        enableWindowDim = true,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            content()
            footer?.invoke()
        }
    }
}
