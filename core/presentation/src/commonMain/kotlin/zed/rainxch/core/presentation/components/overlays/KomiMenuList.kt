package zed.rainxch.core.presentation.components.overlays

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.ImmutableList
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun KomiMenuList(
    entries: ImmutableList<KomiMenuEntry>,
    onSelect: (KomiMenuItem) -> Unit,
    modifier: Modifier = Modifier,
    value: String? = null,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        entries.forEach { entry ->
            when (entry) {
                is KomiMenuItem -> {
                    val selected = value != null && entry.id == value
                    BasicComponent(
                        title = entry.label,
                        summary = entry.subtitle,
                        enabled = entry.enabled,
                        onClick = if (entry.enabled) { { onSelect(entry) } } else null,
                        startAction =
                            entry.icon?.let {
                                {
                                    Icon(
                                        imageVector = it,
                                        contentDescription = null,
                                        modifier = Modifier.size(22.dp),
                                        tint =
                                            if (entry.tone == KomiMenuTone.Danger) {
                                                MiuixTheme.colorScheme.error
                                            } else {
                                                MiuixTheme.colorScheme.onSurface
                                            },
                                    )
                                }
                            },
                        endActions =
                            if (selected) {
                                {
                                    top.yukonga.miuix.kmp.basic.Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                        tint = MiuixTheme.colorScheme.primary,
                                    )
                                }
                            } else {
                                null
                            },
                    )
                }

                KomiMenuDivider -> {
                    top.yukonga.miuix.kmp.basic.HorizontalDivider()
                }
            }
        }
    }
}
