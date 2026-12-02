package com.example.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/**
 * Modèle de données pour la palette de couleurs ServiPlus.
 * S'adapte dynamiquement entre le mode clair et le mode sombre (style WhatsApp / flat minimaliste).
 */
data class ServiAppColors(
  val isDark: Boolean,
  val background: Color,
  val cardBackground: Color,
  val textPrimary: Color,
  val textSecondary: Color,
  val highlightBubble: Color,
  val searchBarBg: Color,
  val subtleDivider: Color,
  val primaryGreen: Color = Color(0xFF1BAC61),
  val secondaryTeal: Color = Color(0xFF1BAC61),
  val badgeRed: Color = Color(0xFFFF3B30),
  val pureWhite: Color = Color(0xFFFFFFFF)
)

val LightServiColors = ServiAppColors(
  isDark = false,
  background = Color(0xFFFFFFFF),       // Fond général blanc pur
  cardBackground = Color(0xFFFFFFFF),   // Fond des cartes blanc pur avec ombre légère
  textPrimary = Color(0xFF111B21),       // Texte principal noir (#111B21)
  textSecondary = Color(0xFF667781),     // Texte secondaire gris (#667781)
  highlightBubble = Color(0xFFE8F7EF),   // Bulles / zones vertes très douces
  searchBarBg = Color(0xFFF0F2F5),       // Fond barre de recherche gris clair (#F0F2F5)
  subtleDivider = Color(0xFFE9EDEF),     // Séparateur léger neutre
  primaryGreen = Color(0xFF1BAC61),      // Vert officiel ServiPlus (#1BAC61)
  secondaryTeal = Color(0xFF1BAC61),
  badgeRed = Color(0xFFFF3B30)
)

val DarkServiColors = ServiAppColors(
  isDark = true,
  background = Color(0xFF0E1519),       // Fond général anthracite nuit profond (#0E1519)
  cardBackground = Color(0xFF172229),   // Surfaces, en-tête et cartes gris-ardoise sombre (#172229)
  textPrimary = Color(0xFFFFFFFF),       // Texte principal blanc pur (#FFFFFF)
  textSecondary = Color(0xFF94A3AE),     // Texte secondaire gris perle doux (#94A3AE)
  highlightBubble = Color(0xFF152922),   // Bulle vert émeraude nocturne subtil (#152922)
  searchBarBg = Color(0xFF212F38),       // Fond de recherche ardoise doux (#212F38)
  subtleDivider = Color(0xFF24333D),     // Séparateur discret harmonisé (#24333D)
  primaryGreen = Color(0xFF1BAC61),      // Vert officiel ServiPlus (#1BAC61)
  secondaryTeal = Color(0xFF1BAC61),
  badgeRed = Color(0xFFFF3B30)
)

val LocalServiColors = staticCompositionLocalOf { LightServiColors }

// Couleurs constantes fixes (identiques en mode clair et sombre)
val AppPrimaryGreen: Color = Color(0xFF1BAC61)
val AppSecondaryTeal: Color = Color(0xFF1BAC61)
val AppBadgeRed: Color = Color(0xFFFF3B30)

// Accesseurs dynamiques qui s'adaptent instantanément au mode sombre
val AppScreenBackground: Color
  @Composable
  @ReadOnlyComposable
  get() = LocalServiColors.current.background

val AppWhite: Color
  @Composable
  @ReadOnlyComposable
  get() = LocalServiColors.current.cardBackground

val AppTextPrimary: Color
  @Composable
  @ReadOnlyComposable
  get() = LocalServiColors.current.textPrimary

val AppTextSecondary: Color
  @Composable
  @ReadOnlyComposable
  get() = LocalServiColors.current.textSecondary

val AppHighlightBubble: Color
  @Composable
  @ReadOnlyComposable
  get() = LocalServiColors.current.highlightBubble

val AppSearchBarBg: Color
  @Composable
  @ReadOnlyComposable
  get() = LocalServiColors.current.searchBarBg

val AppSubtleDivider: Color
  @Composable
  @ReadOnlyComposable
  get() = LocalServiColors.current.subtleDivider

// Alias dynamiques pour compatibilité totale avec tous les écrans
val WeChatGreen: Color = AppPrimaryGreen
val WeChatGreenLight: Color = AppPrimaryGreen
val WeChatGreenDark: Color = AppSecondaryTeal
val WeChatGreenSoftBg: Color @Composable @ReadOnlyComposable get() = AppHighlightBubble
val WeChatGreenBorder: Color @Composable @ReadOnlyComposable get() = AppSubtleDivider

val ServiGreenLight: Color = AppPrimaryGreen
val ServiGreenMid: Color = AppPrimaryGreen
val ServiGreenPrimary: Color = AppPrimaryGreen
val ServiGreenDark: Color = AppSecondaryTeal
val ServiGreenDeep: Color @Composable @ReadOnlyComposable get() = AppTextPrimary

val ServiRoyalIndigo: Color = AppPrimaryGreen
val ServiDeepIndigo: Color @Composable @ReadOnlyComposable get() = AppTextPrimary
val ServiElectricCyan: Color = AppSecondaryTeal
val ServiOceanBlue: Color = AppSecondaryTeal
val ServiWarmCoral: Color = AppPrimaryGreen
val ServiSunsetAmber: Color = AppPrimaryGreen
val ServiBerryPink: Color = AppPrimaryGreen
val ServiVioletAccent: Color = AppPrimaryGreen

val ServiGreenSurface: Color @Composable @ReadOnlyComposable get() = AppWhite
val ServiGreenContainer: Color @Composable @ReadOnlyComposable get() = AppHighlightBubble
val ServiIndigoContainer: Color @Composable @ReadOnlyComposable get() = AppSearchBarBg
val ServiCoralContainer: Color @Composable @ReadOnlyComposable get() = AppSearchBarBg
val ServiAmberContainer: Color @Composable @ReadOnlyComposable get() = AppSearchBarBg
val ServiCyanContainer: Color @Composable @ReadOnlyComposable get() = AppSearchBarBg
val ServiOnGreenContainer: Color @Composable @ReadOnlyComposable get() = AppTextPrimary

val ServiAccentOrange: Color = AppSecondaryTeal
val ServiBadgeRed: Color = AppBadgeRed

val ServiBackgroundLight: Color @Composable @ReadOnlyComposable get() = AppWhite
val ServiSurfaceLight: Color @Composable @ReadOnlyComposable get() = AppWhite
val ServiSkeletonBase: Color @Composable @ReadOnlyComposable get() = AppSearchBarBg
val ServiSkeletonHighlight: Color @Composable @ReadOnlyComposable get() = AppWhite

val ServiBackgroundDark: Color @Composable @ReadOnlyComposable get() = AppWhite
val ServiSurfaceDark: Color @Composable @ReadOnlyComposable get() = AppWhite

val ServiIconGradientBrush: Brush
  @Composable
  get() = Brush.linearGradient(colors = listOf(AppPrimaryGreen, AppPrimaryGreen))

val ServiHeroBannerGradientBrush: Brush
  @Composable
  get() = Brush.linearGradient(colors = listOf(AppHighlightBubble, AppHighlightBubble))

val ServiWarmSunsetGradientBrush: Brush
  @Composable
  get() = Brush.linearGradient(colors = listOf(AppPrimaryGreen, AppPrimaryGreen))

val ServiQuickMessageGradientBrush: Brush
  @Composable
  get() = Brush.linearGradient(colors = listOf(AppPrimaryGreen, AppPrimaryGreen))

val ServiHeaderSoftGradientBrush: Brush
  @Composable
  get() = Brush.verticalGradient(colors = listOf(AppWhite, AppWhite))
