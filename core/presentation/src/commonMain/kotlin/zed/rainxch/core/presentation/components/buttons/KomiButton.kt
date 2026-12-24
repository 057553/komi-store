package zed.rainxch.core.presentation.components.buttons

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.CircularProgressIndicator
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * Miuix (HyperOS) styled button. Keeps Komi's original parameter list so that
 * every call site keeps working, but renders with Miuix's Button / TextButton.
 */
@Composable
fun KomiButton(
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    variant: KomiButtonVariant = KomiButtonVariant.Primary,
    size: KomiButtonSize = KomiButtonSize.Md,
    enabled: Boolean = true,
    loading: Boolean = false,
    emphasized: Boolean = false,
    fullWidth: Boolean = false,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    containerColor: Color = Color.Unspecified,
    contentColor: Color = Color.Unspecified,
) {
    val minHeight =
        when (size) {
            KomiButtonSize.Sm -> 40.dp
            KomiButtonSize.Md -> 48.dp
            KomiButtonSize.Lg -> 56.dp
        }
    val effectiveEnabled = enabled && !loading
    val resolvedModifier = if (fullWidth) modifier.fillMaxWidth() else modifier

    if (variant == KomiButtonVariant.Text) {
        TextButton(
            text = label,
            onClick = onClick,
            modifier = resolvedModifier,
            enabled = effectiveEnabled,
            minHeight = minHeight,
            colors =
                ButtonDefaults.textButtonColors(
                    color = Color.Transparent,
                    disabledColor = Color.Transparent,
                    textColor =
                        if (contentColor != Color.Unspecified) {
                            contentColor
                        } else {
                            MiuixTheme.colorScheme.primary
                        },
                ),
        )
        return
    }

    val colors =
        when (variant) {
            KomiButtonVariant.Primary -> {
                ButtonDefaults.buttonColorsPrimary(
                    color = if (containerColor != Color.Unspecified) containerColor else MiuixTheme.colorScheme.primary,
                    contentColor =
                        if (contentColor != Color.Unspecified) {
                            contentColor
                        } else {
                            MiuixTheme.colorScheme.onPrimary
                        },
                )
            }

            KomiButtonVariant.Tonal -> {
                ButtonDefaults.buttonColors(
                    color =
                        if (containerColor != Color.Unspecified) {
                            containerColor
                        } else {
                            MiuixTheme.colorScheme.secondaryContainer
                        },
                    contentColor =
                        if (contentColor != Color.Unspecified) {
                            contentColor
                        } else {
                            MiuixTheme.colorScheme.onSurface
                        },
                )
            }

            KomiButtonVariant.Outline -> {
                ButtonDefaults.buttonColors(
                    color =
                        if (containerColor != Color.Unspecified) {
                            containerColor
                        } else {
                            MiuixTheme.colorScheme.secondaryVariant
                        },
                    contentColor =
                        if (contentColor != Color.Unspecified) {
                            contentColor
                        } else {
                            MiuixTheme.colorScheme.onSurface
                        },
                )
            }

            KomiButtonVariant.Destructive -> {
                ButtonDefaults.buttonColors(
                    color =
                        if (containerColor != Color.Unspecified) {
                            containerColor
                        } else {
                            MiuixTheme.colorScheme.error
                        },
                    contentColor =
                        if (contentColor != Color.Unspecified) {
                            contentColor
                        } else {
                            MiuixTheme.colorScheme.onError
                        },
                )
            }

            KomiButtonVariant.Text -> ButtonDefaults.buttonColors()
        }

    Button(
        onClick = onClick,
        modifier = resolvedModifier,
        enabled = effectiveEnabled,
        minHeight = minHeight,
        colors = colors,
        insideMargin = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                progress = null,
                strokeWidth = 2.dp,
                size = 18.dp,
            )
        } else {
            leadingIcon?.let {
                Icon(imageVector = it, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = label,
                maxLines = 1,
                color = Color.Unspecified,
            )
            trailingIcon?.let {
                Spacer(Modifier.width(8.dp))
                Icon(imageVector = it, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
    }
}
