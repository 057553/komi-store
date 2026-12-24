package zed.rainxch.core.presentation.components.overlays

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * Miuix-styled toast stack. Keeps the existing [KomiToastState] semantics
 * (durations, dismiss, action label) with Miuix Card + Text surfaces.
 */
@Composable
fun KomiToastHost(
    state: KomiToastState,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            state.toasts.forEach { data ->
                key(data.id) {
                    KomiToastItem(data = data, onDismiss = state::dismiss)
                }
            }
        }
    }
}

@Composable
private fun KomiToastItem(
    data: KomiToastData,
    onDismiss: (Long) -> Unit,
) {
    LaunchedEffect(data.id) {
        val duration = data.durationMillis ?: if (data.persistent) null else DEFAULT_DURATION_MS
        if (duration != null) {
            delay(duration)
            onDismiss(data.id)
        }
    }
    val accent =
        when (data.tone) {
            KomiToastTone.Danger -> MiuixTheme.colorScheme.error
            KomiToastTone.Default -> MiuixTheme.colorScheme.onSurface
            else -> MiuixTheme.colorScheme.primary
        }
    Card(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 16.dp,
        content = {
            Row(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .clickable { onDismiss(data.id) }
                        .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = data.message,
                    modifier = Modifier.weight(1f),
                    color = accent,
                    fontWeight = FontWeight.Medium,
                )
                if (data.actionLabel != null && data.onAction != null) {
                    Text(
                        text = data.actionLabel,
                        color = MiuixTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier =
                            Modifier.clickable {
                                data.onAction.invoke()
                                onDismiss(data.id)
                            },
                    )
                }
            }
        },
    )
}

private const val DEFAULT_DURATION_MS = 3500L
