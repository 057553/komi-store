package zed.rainxch.core.presentation.components.progress

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import top.yukonga.miuix.kmp.basic.CircularProgressIndicator
import top.yukonga.miuix.kmp.basic.LinearProgressIndicator
import top.yukonga.miuix.kmp.basic.ProgressIndicatorDefaults
import zed.rainxch.core.presentation.locals.LocalPersonality

@Composable
fun KomiCircularProgress(
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
) {
    val resolved = if (color != Color.Unspecified) color else LocalPersonality.current.colors.primary
    CircularProgressIndicator(
        modifier = modifier,
        progress = null,
        colors = ProgressIndicatorDefaults.progressIndicatorColors(foregroundColor = resolved),
    )
}

@Composable
fun KomiCircularProgress(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
) {
    val resolved = if (color != Color.Unspecified) color else LocalPersonality.current.colors.primary
    CircularProgressIndicator(
        modifier = modifier,
        progress = progress(),
        colors = ProgressIndicatorDefaults.progressIndicatorColors(foregroundColor = resolved),
    )
}

@Composable
fun KomiLinearProgress(
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
) {
    val resolved = if (color != Color.Unspecified) color else LocalPersonality.current.colors.primary
    LinearProgressIndicator(
        modifier = modifier,
        progress = null,
        colors =
            ProgressIndicatorDefaults.progressIndicatorColors(
                foregroundColor = resolved,
                backgroundColor = LocalPersonality.current.colors.surfaceVariant,
            ),
    )
}

@Composable
fun KomiLinearProgress(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
) {
    val resolved = if (color != Color.Unspecified) color else LocalPersonality.current.colors.primary
    LinearProgressIndicator(
        modifier = modifier,
        progress = progress(),
        colors =
            ProgressIndicatorDefaults.progressIndicatorColors(
                foregroundColor = resolved,
                backgroundColor = LocalPersonality.current.colors.surfaceVariant,
            ),
    )
}

@Composable
fun KomiLoadingIndicator(modifier: Modifier = Modifier) {
    KomiCircularProgress(modifier = modifier)
}
