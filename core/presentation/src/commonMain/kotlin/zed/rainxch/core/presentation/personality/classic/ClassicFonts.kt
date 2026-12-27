package zed.rainxch.core.presentation.personality.classic

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import zed.rainxch.core.presentation.personality.fonts.KomiFontFamily
import zed.rainxch.core.presentation.personality.fonts.KomiScript
import zed.rainxch.core.presentation.personality.model.PersonalityType

// Miuix build: text uses the system font (MiSans on HyperOS) instead of the
// bundled Nunito display face, so typography matches HyperOS rather than a
// Material app with a rounded webfont.
@Composable
fun PersonalityType.withClassicFonts(script: KomiScript): PersonalityType =
    withFamilies(
        display = FontFamily.Default,
        body = FontFamily.Default,
        mono = KomiFontFamily.geistMono(),
    )
