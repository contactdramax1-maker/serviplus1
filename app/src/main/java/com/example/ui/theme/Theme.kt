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

  CompositionLocalProvider(
    LocalServiColors provides colors
  ) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = Typography,
      content = content
    )
  }
}
