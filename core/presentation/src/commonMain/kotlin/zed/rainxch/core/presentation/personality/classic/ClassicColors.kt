package zed.rainxch.core.presentation.personality.classic

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.luminance
import zed.rainxch.core.domain.model.appearance.AccentId
import zed.rainxch.core.presentation.personality.model.PersonalityColors

// HyperOS / Miuix palette: neutral, untinted surfaces (white pages, light-grey
// containers, #D9D9D9 outlines in light; black page, #242424 cards in dark) with a
// single flat accent. This replaces the Material You tonal palette, which tinted
// every surface with the seed colour and made the app read as Material.
fun classicColorScheme(
    accent: AccentId,
    dark: Boolean,
    amoled: Boolean = false,
    wallpaper: ColorScheme? = null,
): ColorScheme {
    val resolvedAccent =
        if (accent == AccentId.WALLPAPER && wallpaper != null) {
            wallpaper.primary
        } else {
            accent.miuixAccent(dark)
        }
    val onAccent =
        if (accent == AccentId.SUN || resolvedAccent.luminance() > 0.6f) {
            Color.Black
        } else {
            Color.White
        }
    return miuixScheme(accent = resolvedAccent, onAccent = onAccent, dark = dark, amoled = amoled)
}

// The same palette, from any seed: an app's icon colour on its own page.
fun classicSeedScheme(
    seed: Color,
    dark: Boolean,
    amoled: Boolean = false,
): ColorScheme {
    val onAccent = if (seed.luminance() > 0.6f) Color.Black else Color.White
    return miuixScheme(accent = seed, onAccent = onAccent, dark = dark, amoled = amoled)
}

fun classicAccentSwatch(
    accent: AccentId,
    dark: Boolean,
): Pair<Color, Color> {
    val color = accent.miuixAccent(dark)
    val onColor = if (accent == AccentId.SUN || color.luminance() > 0.6f) Color.Black else Color.White
    return color to onColor
}

// WALLPAPER falls back to Cobalt where the platform has no wallpaper colours.
private fun AccentId.miuixAccent(dark: Boolean): Color =
    when (this) {
        AccentId.COBALT, AccentId.WALLPAPER -> if (dark) Color(0xFF277AF7) else Color(0xFF3482FF)
        AccentId.CRIMSON -> if (dark) Color(0xFFF12522) else Color(0xFFE94634)
        AccentId.SUN -> if (dark) Color(0xFFFFB340) else Color(0xFFF0A030)
        AccentId.FROST -> if (dark) Color(0xFF26A69A) else Color(0xFF00897B)
        AccentId.MONO -> if (dark) Color(0xFFA8A8A8) else Color(0xFF5E5E5E)
    }

private fun miuixScheme(
    accent: Color,
    onAccent: Color,
    dark: Boolean,
    amoled: Boolean,
): ColorScheme {
    if (!dark) {
        val container = accent.copy(alpha = 0.12f).compositeOver(Color.White)
        return lightColorScheme(
            primary = accent,
            onPrimary = onAccent,
            primaryContainer = container,
            onPrimaryContainer = accent,
            secondary = Color(0xFFE6E6E6),
            onSecondary = Color.White,
            secondaryContainer = Color(0xFFF0F0F0),
            onSecondaryContainer = Color(0xFF303030),
            tertiaryContainer = container,
            onTertiaryContainer = accent,
            background = Color.White,
            onBackground = Color.Black,
            surface = Color.White,
            onSurface = Color.Black,
            surfaceVariant = Color(0xFFF7F7F7),
            onSurfaceVariant = Color(0x99000000),
            surfaceContainerLowest = Color.White,
            surfaceContainerLow = Color.White,
            surfaceContainer = Color.White,
            surfaceContainerHigh = Color(0xFFE8E8E8),
            surfaceContainerHighest = Color(0xFFE8E8E8),
            outline = Color(0xFFD9D9D9),
            outlineVariant = Color(0xFFE0E0E0),
            error = Color(0xFFE94634),
            onError = Color.White,
            errorContainer = Color(0xFFFDF6F4),
            onErrorContainer = Color(0xFF410002),
            scrim = Color.Black,
        )
    }
    val card = if (amoled) Color(0xFF121212) else Color(0xFF242424)
    val page = Color.Black
    val container = accent.copy(alpha = 0.20f).compositeOver(card)
    return darkColorScheme(
        primary = accent,
        onPrimary = onAccent,
        primaryContainer = container,
        onPrimaryContainer = accent,
        secondary = Color(0xFF434343),
        onSecondary = Color(0xFFD9D9D9),
        secondaryContainer = Color(0xFF434343),
        onSecondaryContainer = Color(0xFFD9D9D9),
        tertiaryContainer = container,
        onTertiaryContainer = accent,
        background = page,
        onBackground = Color(0xE6FFFFFF),
        surface = card,
        onSurface = Color(0xFFF2F2F2),
        surfaceVariant = card,
        onSurfaceVariant = Color(0x80FFFFFF),
        surfaceContainerLowest = card,
        surfaceContainerLow = card,
        surfaceContainer = card,
        surfaceContainerHigh = Color(0xFF2D2D2D),
        surfaceContainerHighest = Color(0xFF2D2D2D),
        outline = Color(0xFF404040),
        outlineVariant = Color(0xFF393939),
        error = Color(0xFFF12522),
        onError = Color.White,
        errorContainer = Color(0xFF2E0603),
        onErrorContainer = Color(0xFFFFDAD6),
        scrim = Color.Black,
    )
}

// Komi's surface is the card fill, which Material calls surfaceContainerLow.
internal fun ColorScheme.toClassicColors(): PersonalityColors =
    PersonalityColors(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        background = background,
        onBackground = onBackground,
        surface = surfaceContainerLow,
        onSurface = onSurface,
        surfaceVariant = surfaceVariant,
        onSurfaceVariant = onSurfaceVariant,
        surfaceContainer = surfaceContainer,
        surfaceContainerHigh = surfaceContainerHigh,
        outline = outline,
        outlineVariant = outlineVariant,
        divider = outlineVariant,
        error = error,
        onError = onError,
        shadow = Color.Black,
        scrim = scrim,
        screentoneOpacity = 0f,
        gridOpacity = 0f,
    )
