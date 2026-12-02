package com.rangerintelligence.ui.theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
private val RangerColors = darkColorScheme(
    primary = SignalGold, secondary = TechBlue, background = Carbon, surface = Panel,
    error = Danger, onPrimary = Carbon, onSecondary = Carbon, onBackground = TextPrimary, onSurface = TextPrimary
)
@Composable
fun RangerIntelligenceTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = RangerColors, content = content)
}
