package zed.rainxch.core.presentation.components.dividers

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.basic.HorizontalDivider
import top.yukonga.miuix.kmp.basic.VerticalDivider
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun KomiHorizontalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = Dp.Unspecified,
    color: Color = Color.Unspecified,
) {
    HorizontalDivider(
        modifier = modifier,
        thickness = if (thickness == Dp.Unspecified) Dp.Hairline else thickness,
        color = if (color == Color.Unspecified) MiuixTheme.colorScheme.dividerLine else color,
    )
}

@Composable
fun KomiVerticalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = Dp.Unspecified,
    color: Color = Color.Unspecified,
) {
    VerticalDivider(
        modifier = modifier,
        thickness = if (thickness == Dp.Unspecified) Dp.Hairline else thickness,
        color = if (color == Color.Unspecified) MiuixTheme.colorScheme.dividerLine else color,
    )
}
