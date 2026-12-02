package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val ServiFlatLightColorScheme = lightColorScheme(
  primary = Color(0xFF1BAC61),
  onPrimary = Color.White,
  primaryContainer = Color(0xFFE8F7EF),
  onPrimaryContainer = Color(0xFF111B21),
  secondary = Color(0xFF1BAC61),
  onSecondary = Color.White,
  secondaryContainer = Color(0xFFF0F2F5),
  onSecondaryContainer = Color(0xFF111B21),
  tertiary = Color(0xFF1BAC61),
  onTertiary = Color.White,
  background = Color(0xFFFFFFFF),
  onBackground = Color(0xFF111B21),
  surface = Color(0xFFFFFFFF),
  onSurface = Color(0xFF111B21),
  surfaceVariant = Color(0xFFF0F2F5),
  onSurfaceVariant = Color(0xFF667781)
)

private val ServiFlatDarkColorScheme = darkColorScheme(
  primary = Color(0xFF1BAC61),
  onPrimary = Color.White,
  primaryContainer = Color(0xFF152922),
  onPrimaryContainer = Color.White,
  secondary = Color(0xFF1BAC61),
  onSecondary = Color.White,
  secondaryContainer = Color(0xFF212F38),
  onSecondaryContainer = Color.White,
  tertiary = Color(0xFF1BAC61),
  onTertiary = Color.White,
  background = Color(0xFF0E1519),
  onBackground = Color.White,
  surface = Color(0xFF172229),
  onSurface = Color.White,
  surfaceVariant = Color(0xFF212F38),
  onSurfaceVariant = Color(0xFF94A3AE)
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colors = if (darkTheme) DarkServiColors else LightServiColors
  val colorScheme = if (darkTheme) ServiFlatDarkColorScheme else ServiFlatLightColorScheme

  val baseDensity = androidx.compose.ui.platform.LocalDensity.current
  val configuration = androidx.compose.ui.platform.LocalConfiguration.current
  val screenWidthDp = configuration.screenWidthDp.coerceAtLeast(320)

  // Facteur d'échelle typographique adaptatif selon la largeur réelle de l'écran du téléphone
  // (petits écrans ~320-350dp, écrans standards ~360-411dp, grands écrans 412dp+)
  // tout en limitant les zooms système extrêmes qui cassent les mises en page multi-colonnes.
  val widthTypographyFactor = when {
    screenWidthDp < 340 -> 0.88f
    screenWidthDp < 365 -> 0.94f
    screenWidthDp <= 420 -> 1.0f
    screenWidthDp <= 480 -> 1.04f
    else -> 1.08f
  }
  val clampedUserFontScale = baseDensity.fontScale.coerceIn(0.90f, 1.12f)
  val adaptiveDensity = androidx.compose.ui.unit.Density(
    density = baseDensity.density,
    fontScale = (clampedUserFontScale * widthTypographyFactor).coerceIn(0.85f, 1.15f)
  )

  CompositionLocalProvider(
    LocalServiColors provides colors,
    androidx.compose.ui.platform.LocalDensity provides adaptiveDensity
  ) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = Typography,
      content = content
    )
  }
}
