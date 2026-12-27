package zed.rainxch.core.presentation.components.overlays

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import top.yukonga.miuix.kmp.basic.RichTooltipBox
import top.yukonga.miuix.kmp.basic.TooltipAnchorPosition
import top.yukonga.miuix.kmp.basic.TooltipBox
import top.yukonga.miuix.kmp.basic.rememberTooltipState

// Names what the anchor does, on mouse hover or long-press. Never the only place a fact appears.
@Composable
fun KomiTooltip(
    text: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    TooltipBox(
        text = text,
        modifier = modifier,
        positioning = TooltipAnchorPosition.Above,
    ) {
        content()
    }
}

// Explains a badge or label that has no action of its own: a tap, hover or long-press opens it.
@Composable
fun KomiRichTooltip(
    title: String,
    text: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    RichTooltipBox(
        text = text,
        title = title,
        modifier = modifier,
        positioning = TooltipAnchorPosition.Above,
    ) {
        content()
    }
}

// A one-time tip that points at its anchor and stays until the user acknowledges it.
@Composable
fun KomiCoachmark(
    visible: Boolean,
    title: String,
    text: String,
    dismissLabel: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val state = rememberTooltipState(isPersistent = true)
    LaunchedEffect(visible) {
        if (visible) state.show() else state.dismiss()
    }
    RichTooltipBox(
        text = text,
        title = title,
        actionText = dismissLabel,
        onActionClick = onDismiss,
        state = state,
        modifier = modifier,
        positioning = TooltipAnchorPosition.Above,
    ) {
        content()
    }
}
