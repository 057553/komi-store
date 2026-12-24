package zed.rainxch.core.presentation.components.bars

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.SmallTopAppBar
import top.yukonga.miuix.kmp.basic.TopAppBar

/**
 * Miuix style top bar. Always renders directly in place (Miuix TopAppBar /
 * SmallTopAppBar) instead of handing back/actions to a bottom action bar.
 */
@Composable
fun KomiTopBar(
    title: String,
    modifier: Modifier = Modifier,
    titleAccent: String? = null,
    subtitle: String? = null,
    leading: (@Composable () -> Unit)? = null,
    onBack: (() -> Unit)? = null,
    search: (@Composable () -> Unit)? = null,
    actions: (@Composable RowScope.() -> Unit)? = null,
    size: KomiTopBarSize = KomiTopBarSize.Masthead,
    centerTitle: Boolean = false,
    insets: Boolean = true,
) {
    val backSlot: @Composable () -> Unit =
        leading
            ?: onBack?.let { { BackButton(it) } }
            ?: {}
    val actionRow: @Composable RowScope.() -> Unit = { actions?.invoke(this) }

    if (search != null) {
        Row(
            modifier =
                modifier
                    .fillMaxWidth()
                    .then(if (insets) Modifier.statusBarsPadding() else Modifier)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            backSlot()
            androidx.compose.foundation.layout.Box(modifier = Modifier.weight(1f)) { search() }
            actions?.invoke(this)
        }
        return
    }

    if (size == KomiTopBarSize.Masthead) {
        TopAppBar(
            title = title,
            largeTitle = title,
            modifier = modifier,
            subtitle = subtitle.orEmpty(),
            navigationIcon = backSlot,
            actions = actionRow,
            defaultWindowInsetsPadding = insets,
        )
    } else {
        SmallTopAppBar(
            title = title,
            modifier = modifier,
            subtitle = subtitle.orEmpty(),
            navigationIcon = backSlot,
            actions = actionRow,
            defaultWindowInsetsPadding = insets,
        )
    }
}

@Composable
private fun BackButton(onBack: () -> Unit) {
    top.yukonga.miuix.kmp.basic.IconButton(onClick = onBack) {
        androidx.compose.material3.Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
        )
    }
}
