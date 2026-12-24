package zed.rainxch.core.presentation.components.surfaces

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Card

@Composable
fun KomiSurface(
    modifier: Modifier = Modifier,
    elevation: KomiSurfaceElevation = KomiSurfaceElevation.Card,
    paper: KomiSurfacePaper = KomiSurfacePaper.Surface,
    screentone: KomiScreentone = KomiScreentone.None,
    screentoneBoost: Float = 1f,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,
    hoverEnabled: Boolean? = null,
    tilt: Float = 0f,
    topEdgeOnly: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    content: @Composable () -> Unit,
) {
    val cornerRadius =
        when (elevation) {
            KomiSurfaceElevation.Flat -> 0.dp
            KomiSurfaceElevation.Card -> 16.dp
            KomiSurfaceElevation.Raised -> 20.dp
            KomiSurfaceElevation.Modal -> 28.dp
        }
    if (onClick != null) {
        Card(
            modifier = modifier,
            cornerRadius = cornerRadius,
            insideMargin = contentPadding,
            onClick = onClick,
            onLongPress = onLongClick,
        ) {
            content()
        }
    } else {
        Card(
            modifier = modifier,
            cornerRadius = cornerRadius,
            insideMargin = contentPadding,
        ) {
            content()
        }
    }
}
