package com.example.ui.components

import android.provider.Settings
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.NorthWest
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.traversalIndex
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ServiPlusSampleData
import com.example.model.ServiPlusTab
import com.example.model.TrendingServiceSuggestion
import com.example.model.normalizeSearchText
import com.example.model.resolveCategoryVisualStyle
import com.example.model.resolveProductVisualStyle
import com.example.ui.theme.AppBadgeRed
import com.example.ui.theme.AppHighlightBubble
import com.example.ui.theme.AppPrimaryGreen
import com.example.ui.theme.AppSearchBarBg
import com.example.ui.theme.AppSecondaryTeal
import com.example.ui.theme.AppSubtleDivider
import com.example.ui.theme.AppTextPrimary
import com.example.ui.theme.AppTextSecondary
import com.example.ui.theme.AppWhite
import com.example.ui.theme.LocalServiColors
import kotlinx.coroutines.delay

/**
 * Vrai Logo officiel ServiPlus (R.drawable.img_serviplus_logo) fourni par l'utilisateur :
 * affiché sur l'écran de démarrage et dans l'interface.
 */
@Composable
fun ServiPlusBrandLogo(
  size: Dp = 38.dp,
  modifier: Modifier = Modifier
) {
  androidx.compose.foundation.Image(
    painter = androidx.compose.ui.res.painterResource(id = com.example.R.drawable.img_serviplus_logo),
    contentDescription = "Logo officiel ServiPlus",
    contentScale = androidx.compose.ui.layout.ContentScale.Fit,
    modifier = modifier
      .size(size)
      .testTag("serviplus_brand_logo")
  )
}

/**
 * Barre supérieure plate et minimaliste sur fond Blanc #FFFFFF :
 * - Menu hamburger à gauche
 * - Logo ServiPlus + Nom ServiPlus (#111B21 / #25D366)
 * - Localisation "Goma" sans bordure
 * - Favoris et Messagerie avec badges (#FF3B30 / #25D366)
 */
@Composable
fun ServiPlusTopBar(
  selectedLocation: String,
  notificationBadgeText: String,
  messageBadgeText: String,
  onHamburgerClick: () -> Unit,
  onLocationClick: () -> Unit,
  onNotificationsClick: () -> Unit,
  onMessagesClick: () -> Unit,
  isDarkTheme: Boolean = false,
  onToggleDarkMode: (() -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  Surface(
    color = AppWhite,
    modifier = modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .windowInsetsPadding(WindowInsets.statusBars)
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        // Partie Gauche : Menu Hamburger + Logo ServiPlus + Nom ServiPlus
        Row(
          verticalAlignment = Alignment.CenterVertically
        ) {
          IconButton(
            onClick = onHamburgerClick,
            modifier = Modifier
              .size(44.dp)
              .testTag("hamburger_menu_button")
          ) {
            Icon(
              imageVector = Icons.Filled.Menu,
              contentDescription = "Menu principal",
              tint = AppTextPrimary,
              modifier = Modifier.size(26.dp)
            )
          }

          Spacer(modifier = Modifier.width(2.dp))

          ServiPlusBrandLogo(size = 30.dp)

          Spacer(modifier = Modifier.width(7.dp))

          Text(
            text = "ServiPlus",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 24.sp,
            letterSpacing = (-0.5).sp,
            color = if (isDarkTheme) Color.White else AppPrimaryGreen
          )
        }

        // Partie Droite : Localisation "Goma" (sans bordure) + Notifications (+9) + Messagerie (+9) + Mode Sombre
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.End
        ) {
          val cityOnly = selectedLocation.substringBefore(",").trim().ifEmpty { "Goma" }
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .minimumInteractiveComponentSize()
              .clickable(onClick = onLocationClick)
              .padding(horizontal = 4.dp, vertical = 4.dp)
              .testTag("location_selector_button")
          ) {
            Icon(
              imageVector = Icons.Filled.LocationOn,
              contentDescription = "Localisation",
              tint = AppBadgeRed,
              modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(2.dp))
            Text(
              text = cityOnly,
              fontFamily = FontFamily.SansSerif,
              fontSize = 13.sp,
              fontWeight = FontWeight.Medium,
              color = AppTextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Icon(
              imageVector = Icons.Filled.KeyboardArrowDown,
              contentDescription = "Changer de ville ou quartier",
              tint = AppTextSecondary,
              modifier = Modifier.size(15.dp)
            )
          }

          Spacer(modifier = Modifier.width(2.dp))

          // Bouton Favoris (remplace l'icône de notification)
          IconButton(
            onClick = onNotificationsClick,
            modifier = Modifier
              .size(40.dp)
              .testTag("notifications_button")
          ) {
            BadgedBox(
              badge = {
                Badge(
                  containerColor = AppBadgeRed,
                  contentColor = Color.White,
                  modifier = Modifier.offset(x = (-2).dp, y = 2.dp)
                ) {
                  Text(
                    text = notificationBadgeText,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                  )
                }
              }
            ) {
              Icon(
                imageVector = Icons.Filled.FavoriteBorder,
                contentDescription = "Mes Favoris",
                tint = AppTextPrimary,
                modifier = Modifier.size(23.dp)
              )
            }
          }

          // Bouton Messagerie avec badge +9 en rouge (#FF3B30)
          IconButton(
            onClick = onMessagesClick,
            modifier = Modifier
              .size(40.dp)
              .testTag("messaging_button")
          ) {
            BadgedBox(
              badge = {
                Badge(
                  containerColor = AppBadgeRed,
                  contentColor = Color.White,
                  modifier = Modifier.offset(x = (-2).dp, y = 2.dp)
                ) {
                  Text(
                    text = messageBadgeText,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                  )
                }
              }
            ) {
              MessengerWaveBubbleIcon(
                tint = AppTextPrimary,
                modifier = Modifier.size(22.dp)
              )
            }
          }

          // Bouton bascule Mode Sombre / Mode Clair (Lune / Soleil)
          if (onToggleDarkMode != null) {
            IconButton(
              onClick = onToggleDarkMode,
              modifier = Modifier
                .size(38.dp)
                .testTag("theme_mode_toggle_button")
            ) {
              Icon(
                imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                contentDescription = if (isDarkTheme) "Passer en mode clair" else "Passer en mode sombre",
                tint = if (isDarkTheme) Color.White else AppTextPrimary,
                modifier = Modifier.size(21.dp)
              )
            }
          }
        }
      }
    }
  }
}

/**
 * Icône bulle de messagerie avec le zig-zag / éclair dessiné sur le croquis papier.
 */
@Composable
fun MessengerWaveBubbleIcon(
  tint: Color,
  modifier: Modifier = Modifier
) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val stroke = Stroke(width = w * 0.09f, cap = StrokeCap.Round, join = StrokeJoin.Round)

    drawOval(
      color = tint,
      topLeft = Offset(w * 0.08f, h * 0.10f),
      size = Size(w * 0.84f, h * 0.72f),
      style = stroke
    )

    val tail = Path().apply {
      moveTo(w * 0.26f, h * 0.74f)
      lineTo(w * 0.18f, h * 0.94f)
      lineTo(w * 0.42f, h * 0.80f)
    }
    drawPath(tail, color = tint, style = stroke)

    val wave = Path().apply {
      moveTo(w * 0.30f, h * 0.55f)
      lineTo(w * 0.43f, h * 0.35f)
      lineTo(w * 0.56f, h * 0.54f)
      lineTo(w * 0.70f, h * 0.35f)
    }
    drawPath(wave, color = tint, style = stroke)
  }
}

/**
 * Barre de recherche avec suggestions dynamiques des services tendances à Goma :
 * - AUCUNE bordure verte épaisse autour de la barre de recherche ni des boutons
 * - Fond gris clair #F0F2F5
 * - Affiche dynamiquement les services tendances à Goma au fur et à mesure que l'utilisateur tape
 * - Mise en évidence en temps réel des caractères recherchés, badges de popularité et quartiers de Goma
 */
@Composable
fun ServiPlusSearchAndQrRow(
  searchQuery: String,
  onSearchQueryChange: (String) -> Unit,
  onImageSearchClick: () -> Unit,
  onMicSearchClick: () -> Unit,
  onSearchSubmit: () -> Unit,
  onQrScannerClick: () -> Unit,
  selectedLocation: String = "Goma, Nord-Kivu",
  onSelectSuggestion: ((TrendingServiceSuggestion) -> Unit)? = null,
  onSelectTrendingKeyword: ((String) -> Unit)? = null,
  onOrderSuggestedItem: ((TrendingServiceSuggestion) -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val focusManager = LocalFocusManager.current
  val isDark = LocalServiColors.current.isDark
  val cityOnly = selectedLocation.substringBefore(",").trim().ifEmpty { "Goma" }

  var isSearchFocused by remember { mutableStateOf(false) }
  var isSuggestionsExpanded by remember { mutableStateOf(false) }
  var lastDismissedQuery by remember { mutableStateOf<String?>(null) }

  // Respect du réglage système « réduire les animations »
  val reduceMotionEnabled = remember(context) {
    runCatching {
      Settings.Global.getFloat(
        context.contentResolver,
        Settings.Global.ANIMATOR_DURATION_SCALE,
        1f
      ) == 0f
    }.getOrDefault(false)
  }

  // Liste de 10 suggestions courtes (produits & services) qui défilent une par une toutes les 2,5 secondes
  val placeholderEntries = ServiPlusSampleData.animatedSearchPlaceholders
  var currentPlaceholderIndex by remember { mutableIntStateOf(0) }
  val currentPlaceholderEntry = placeholderEntries[currentPlaceholderIndex % placeholderEntries.size]

  // L'animation tourne uniquement quand le champ est vide, non focalisé et que « réduire les animations » est désactivé
  val isPlaceholderAnimating = !isSearchFocused && searchQuery.isEmpty() && !reduceMotionEnabled
  LaunchedEffect(isPlaceholderAnimating, placeholderEntries.size) {
    if (isPlaceholderAnimating && placeholderEntries.size > 1) {
      while (true) {
        delay(2500L)
        currentPlaceholderIndex = (currentPlaceholderIndex + 1) % placeholderEntries.size
      }
    }
  }

  // Dès que l'utilisateur saisit ou modifie le texte, ouvrir automatiquement le panneau de suggestions dynamiques
  LaunchedEffect(searchQuery) {
    if (searchQuery.isNotBlank() && searchQuery != lastDismissedQuery) {
      isSuggestionsExpanded = true
    } else if (searchQuery.isBlank()) {
      lastDismissedQuery = null
    }
  }

  val showSuggestions = isSuggestionsExpanded || (isSearchFocused && lastDismissedQuery != searchQuery)

  val dynamicSuggestions = remember(searchQuery, selectedLocation) {
    ServiPlusSampleData.getDynamicSuggestions(
      query = searchQuery,
      selectedLocation = selectedLocation,
      limit = 5
    )
  }

  val fallbackTrending = remember(selectedLocation) {
    ServiPlusSampleData.getDynamicSuggestions(
      query = "",
      selectedLocation = selectedLocation,
      limit = 3
    )
  }

  Surface(
    color = AppWhite,
    modifier = modifier.fillMaxWidth()
  ) {
    Column {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Capsule de recherche : Fond gris clair #F0F2F5, sans aucune bordure
        Surface(
          shape = RoundedCornerShape(24.dp),
          color = AppSearchBarBg,
          modifier = Modifier
            .weight(1f)
            .height(46.dp)
        ) {
          Row(
            modifier = Modifier
              .fillMaxSize()
              .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            // Bouton [Caméra Image] plat sans bordure
            Surface(
              onClick = onImageSearchClick,
              shape = RoundedCornerShape(18.dp),
              color = AppWhite,
              modifier = Modifier
                .height(34.dp)
                .testTag("search_image_button")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 10.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.CameraAlt,
                  contentDescription = "Recherche par image",
                  tint = AppTextSecondary,
                  modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "Image",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Medium,
                  color = AppTextSecondary
                )
              }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Champ de recherche avec placeholder animé défilant (masqué au focus ou dès que l'utilisateur tape)
            Box(
              modifier = Modifier.weight(1f),
              contentAlignment = Alignment.CenterStart
            ) {
              // Le placeholder disparaît dès que le champ prend le focus ou contient du texte
              if (searchQuery.isEmpty() && !isSearchFocused) {
                if (reduceMotionEnabled) {
                  // Mode « réduire les animations » : texte statique
                  Text(
                    text = "Rechercher un produit ou service",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 13.sp,
                    color = AppTextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                      .clearAndSetSemantics {}
                      .testTag("search_static_placeholder")
                  )
                } else {
                  // Placeholder animé : le précédent sort vers le haut en fondu pendant que le suivant entre par le bas en fondu
                  AnimatedContent(
                    targetState = currentPlaceholderEntry.placeholderText,
                    transitionSpec = {
                      (slideInVertically(
                        animationSpec = tween(durationMillis = 380),
                        initialOffsetY = { fullHeight -> fullHeight }
                      ) + fadeIn(animationSpec = tween(durationMillis = 380)))
                        .togetherWith(
                          slideOutVertically(
                            animationSpec = tween(durationMillis = 380),
                            targetOffsetY = { fullHeight -> -fullHeight }
                          ) + fadeOut(animationSpec = tween(durationMillis = 320))
                        )
                        .using(SizeTransform(clip = true))
                    },
                    label = "animated_search_placeholder",
                    modifier = Modifier
                      .fillMaxWidth()
                      .clearAndSetSemantics {}
                      .testTag("search_animated_placeholder")
                  ) { animatedHintText ->
                    Text(
                      text = animatedHintText,
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 13.sp,
                      color = AppTextSecondary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis
                    )
                  }
                }
              }

              BasicTextField(
                value = searchQuery,
                onValueChange = { newText ->
                  lastDismissedQuery = null
                  isSuggestionsExpanded = true
                  onSearchQueryChange(newText)
                },
                singleLine = true,
                textStyle = TextStyle(
                  fontFamily = FontFamily.SansSerif,
                  color = AppTextPrimary,
                  fontSize = 13.5.sp,
                  fontWeight = FontWeight.Normal
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                  onSearch = {
                    lastDismissedQuery = searchQuery
                    isSuggestionsExpanded = false
                    focusManager.clearFocus()
                    onSearchSubmit()
                  }
                ),
                modifier = Modifier
                  .fillMaxWidth()
                  .semantics {
                    // Libellé fixe « Rechercher » pour les lecteurs d'écran (ne lit jamais le placeholder animé en boucle)
                    contentDescription = "Rechercher"
                  }
                  .onFocusChanged { focusState ->
                    isSearchFocused = focusState.isFocused
                    if (focusState.isFocused) {
                      isSuggestionsExpanded = true
                    }
                  }
                  .testTag("search_input")
              )
            }

            // Bouton Effacer (X) quand du texte est saisi, sinon bouton Tendances Goma
            if (searchQuery.isNotEmpty()) {
              IconButton(
                onClick = {
                  lastDismissedQuery = null
                  onSearchQueryChange("")
                  isSuggestionsExpanded = true
                },
                modifier = Modifier
                  .size(32.dp)
                  .testTag("search_clear_button")
              ) {
                Icon(
                  imageVector = Icons.Filled.Close,
                  contentDescription = "Effacer la recherche",
                  tint = AppTextSecondary,
                  modifier = Modifier.size(17.dp)
                )
              }
            } else {
              IconButton(
                onClick = {
                  isSuggestionsExpanded = !showSuggestions
                  if (!isSuggestionsExpanded) {
                    lastDismissedQuery = searchQuery
                    focusManager.clearFocus()
                  }
                },
                modifier = Modifier
                  .size(32.dp)
                  .testTag("search_trending_toggle_button")
              ) {
                Icon(
                  imageVector = Icons.Filled.TrendingUp,
                  contentDescription = "Afficher les services tendances à Goma",
                  tint = if (showSuggestions) AppPrimaryGreen else AppTextSecondary,
                  modifier = Modifier.size(18.dp)
                )
              }
            }

            // Bouton Microphone en gris #667781
            IconButton(
              onClick = onMicSearchClick,
              modifier = Modifier
                .size(34.dp)
                .testTag("search_mic_button")
            ) {
              Icon(
                imageVector = Icons.Filled.Mic,
                contentDescription = "Recherche vocale",
                tint = AppTextSecondary,
                modifier = Modifier.size(19.dp)
              )
            }

            // Icône loupe : si le champ est vide, pré-remplit avec la suggestion animée affichée et lance la recherche
            IconButton(
              onClick = {
                if (searchQuery.isBlank()) {
                  val keywordToFill = currentPlaceholderEntry.searchKeyword
                  lastDismissedQuery = keywordToFill
                  isSuggestionsExpanded = false
                  focusManager.clearFocus()
                  onSearchQueryChange(keywordToFill)
                  onSelectTrendingKeyword?.invoke(keywordToFill)
                } else {
                  lastDismissedQuery = searchQuery
                  isSuggestionsExpanded = false
                  focusManager.clearFocus()
                  onSearchSubmit()
                }
              },
              modifier = Modifier
                .size(36.dp)
                .testTag("search_submit_button")
            ) {
              Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = "Lancer la recherche",
                tint = AppTextSecondary,
                modifier = Modifier.size(21.dp)
              )
            }
          }
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Bouton QR Code plat en #F0F2F5 avec icône en gris (#667781)
        Surface(
          onClick = onQrScannerClick,
          shape = RoundedCornerShape(14.dp),
          color = AppSearchBarBg,
          modifier = Modifier
            .size(46.dp)
            .testTag("qr_code_button")
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = Icons.Filled.QrCodeScanner,
              contentDescription = "Scanner un code QR",
              tint = AppTextSecondary,
              modifier = Modifier.size(23.dp)
            )
          }
        }
      }

      // =========================================================================
      // PANNEAU DYNAMIQUE DE SUGGESTIONS DES SERVICES TENDANCES À GOMA
      // =========================================================================
      AnimatedVisibility(
        visible = showSuggestions,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut()
      ) {
        Surface(
          color = AppWhite,
          shadowElevation = 4.dp,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("search_suggestions_panel")
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(bottom = 10.dp)
          ) {
            HorizontalDivider(color = AppSubtleDivider, thickness = 0.7.dp)

            // 1. En-tête du panneau de suggestions : Titre dynamique + compteur + bouton Fermer
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
              ) {
                Box(
                  contentAlignment = Alignment.Center,
                  modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(AppHighlightBubble)
                ) {
                  Icon(
                    imageVector = if (searchQuery.isBlank()) {
                      Icons.Filled.LocalFireDepartment
                    } else {
                      Icons.Filled.TrendingUp
                    },
                    contentDescription = null,
                    tint = AppPrimaryGreen,
                    modifier = Modifier.size(14.dp)
                  )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = if (searchQuery.isBlank()) {
                    "Services tendances à $cityOnly"
                  } else {
                    "Suggestions tendances à $cityOnly"
                  },
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.5.sp,
                  color = AppTextPrimary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                  modifier = Modifier.testTag("search_suggestions_header_title")
                )
                Spacer(modifier = Modifier.width(6.dp))
                Surface(
                  shape = RoundedCornerShape(50),
                  color = AppHighlightBubble
                ) {
                  Text(
                    text = if (searchQuery.isBlank()) {
                      "En direct"
                    } else {
                      "${dynamicSuggestions.size} service${if (dynamicSuggestions.size > 1) "s" else ""}"
                    },
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppSecondaryTeal,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                  )
                }
              }

              Surface(
                onClick = {
                  lastDismissedQuery = searchQuery
                  isSuggestionsExpanded = false
                  focusManager.clearFocus()
                },
                shape = RoundedCornerShape(12.dp),
                color = AppSearchBarBg,
                modifier = Modifier.testTag("close_search_suggestions_button")
              ) {
                Text(
                  text = "Fermer",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Medium,
                  color = AppTextSecondary,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
              }
            }

            // Pré-remplissage rapide en 1 clic avec la suggestion animée qui était affichée dans la barre
            if (searchQuery.isEmpty()) {
              Surface(
                onClick = {
                  val keyword = currentPlaceholderEntry.searchKeyword
                  lastDismissedQuery = keyword
                  isSuggestionsExpanded = false
                  focusManager.clearFocus()
                  onSearchQueryChange(keyword)
                  onSelectTrendingKeyword?.invoke(keyword)
                },
                shape = RoundedCornerShape(12.dp),
                color = AppHighlightBubble,
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 14.dp, vertical = 4.dp)
                  .testTag("prefill_animated_suggestion_chip")
              ) {
                Row(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 7.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Search,
                      contentDescription = null,
                      tint = AppPrimaryGreen,
                      modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                      text = currentPlaceholderEntry.placeholderText,
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                      color = AppTextPrimary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis
                    )
                  }
                  Spacer(modifier = Modifier.width(8.dp))
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                      text = "Compléter",
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold,
                      color = AppSecondaryTeal
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Icon(
                      imageVector = Icons.Filled.NorthWest,
                      contentDescription = null,
                      tint = AppSecondaryTeal,
                      modifier = Modifier.size(13.dp)
                    )
                  }
                }
              }
              Spacer(modifier = Modifier.height(4.dp))
            }

            // 2. Puces horizontales de recherches tendances rapides à Goma
            LazyRow(
              contentPadding = PaddingValues(horizontal = 14.dp),
              horizontalArrangement = Arrangement.spacedBy(7.dp),
              modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .testTag("trending_quick_keywords_row")
            ) {
              items(ServiPlusSampleData.trendingQuickKeywords) { keyword ->
                val isChipSelected = normalizeSearchText(searchQuery) == normalizeSearchText(keyword)
                Surface(
                  onClick = {
                    val cleanKeyword = keyword.substringBefore(" 500W").substringBefore(" 15 min").substringBefore(" 12kg")
                    lastDismissedQuery = cleanKeyword
                    isSuggestionsExpanded = false
                    focusManager.clearFocus()
                    onSearchQueryChange(cleanKeyword)
                    onSelectTrendingKeyword?.invoke(cleanKeyword)
                  },
                  shape = RoundedCornerShape(16.dp),
                  color = if (isChipSelected) AppPrimaryGreen else AppSearchBarBg,
                  modifier = Modifier.testTag("trending_chip_${normalizeSearchText(keyword).replace(" ", "_")}")
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                  ) {
                    Icon(
                      imageVector = Icons.Filled.TrendingUp,
                      contentDescription = null,
                      tint = if (isChipSelected) Color.White else AppPrimaryGreen,
                      modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      text = keyword,
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.5.sp,
                      fontWeight = if (isChipSelected) FontWeight.Bold else FontWeight.Medium,
                      color = if (isChipSelected) Color.White else AppTextPrimary
                    )
                  }
                }
              }
            }

            // 3. Liste dynamique des services tendances correspondant à la saisie
            if (dynamicSuggestions.isNotEmpty()) {
              Column(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 10.dp)
              ) {
                dynamicSuggestions.forEach { suggestion ->
                  DynamicTrendingSuggestionItemRow(
                    suggestion = suggestion,
                    searchQuery = searchQuery,
                    isDark = isDark,
                    onClickSuggestion = {
                      lastDismissedQuery = suggestion.searchKeyword
                      isSuggestionsExpanded = false
                      focusManager.clearFocus()
                      onSearchQueryChange(suggestion.searchKeyword)
                      if (onSelectSuggestion != null) {
                        onSelectSuggestion(suggestion)
                      } else {
                        onSearchSubmit()
                      }
                    },
                    onFillQueryOnly = {
                      onSearchQueryChange(suggestion.searchKeyword)
                    },
                    onOrderClick = if (onOrderSuggestedItem != null) {
                      {
                        onOrderSuggestedItem(suggestion)
                      }
                    } else {
                      null
                    }
                  )
                }
              }
            } else {
              // État sans correspondance exacte : Recherche directe + Top 3 services tendances à Goma
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 12.dp)
              ) {
                Surface(
                  onClick = {
                    lastDismissedQuery = searchQuery
                    isSuggestionsExpanded = false
                    focusManager.clearFocus()
                    onSearchSubmit()
                  },
                  shape = RoundedCornerShape(12.dp),
                  color = AppHighlightBubble,
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_custom_query_row")
                ) {
                  Row(
                    modifier = Modifier
                      .fillMaxWidth()
                      .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Search,
                      contentDescription = null,
                      tint = AppPrimaryGreen,
                      modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                      Text(
                        text = "Rechercher « $searchQuery » dans tout Goma",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.5.sp,
                        color = AppTextPrimary
                      )
                      Text(
                        text = "Voir tous les prestataires disponibles au Nord-Kivu",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 11.sp,
                        color = AppTextSecondary
                      )
                    }
                  }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                  text = "Populaire en ce moment à Goma :",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.5.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = AppTextSecondary,
                  modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
                )

                fallbackTrending.forEach { suggestion ->
                  DynamicTrendingSuggestionItemRow(
                    suggestion = suggestion,
                    searchQuery = "",
                    isDark = isDark,
                    onClickSuggestion = {
                      lastDismissedQuery = suggestion.searchKeyword
                      isSuggestionsExpanded = false
                      focusManager.clearFocus()
                      onSearchQueryChange(suggestion.searchKeyword)
                      if (onSelectSuggestion != null) {
                        onSelectSuggestion(suggestion)
                      } else {
                        onSearchSubmit()
                      }
                    },
                    onFillQueryOnly = {
                      onSearchQueryChange(suggestion.searchKeyword)
                    },
                    onOrderClick = if (onOrderSuggestedItem != null) {
                      { onOrderSuggestedItem(suggestion) }
                    } else {
                      null
                    }
                  )
                }
              }
            }
          }
        }
      }

      HorizontalDivider(color = AppSubtleDivider, thickness = 0.7.dp)
    }
  }
}

/**
 * Ligne individuelle d'un service tendance à Goma dans le panneau de suggestions dynamiques.
 */
@Composable
private fun DynamicTrendingSuggestionItemRow(
  suggestion: TrendingServiceSuggestion,
  searchQuery: String,
  isDark: Boolean,
  onClickSuggestion: () -> Unit,
  onFillQueryOnly: () -> Unit,
  onOrderClick: (() -> Unit)? = null
) {
  val linkedMarketplaceItem = remember(suggestion.marketplaceItemId) {
    ServiPlusSampleData.allMarketplaceItems.find { it.id == suggestion.marketplaceItemId }
  }
  val visualStyle = remember(suggestion.id, isDark) {
    if (linkedMarketplaceItem != null) {
      resolveProductVisualStyle(linkedMarketplaceItem, isDark)
    } else {
      resolveCategoryVisualStyle(suggestion.category, isDark)
    }
  }

  Surface(
    onClick = onClickSuggestion,
    shape = RoundedCornerShape(12.dp),
    color = AppSearchBarBg.copy(alpha = 0.55f),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("suggestion_item_${suggestion.id}")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 10.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Vignette icône métier avec sa vraie couleur
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(40.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(visualStyle.containerBg)
      ) {
        Icon(
          imageVector = visualStyle.icon,
          contentDescription = suggestion.title,
          tint = visualStyle.iconTint,
          modifier = Modifier.size(21.dp)
        )
      }

      Spacer(modifier = Modifier.width(10.dp))

      // Titre avec surbrillance dynamique + Quartier Goma + Badge tendance
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = buildHighlightedSuggestionTitle(
            fullTitle = suggestion.title,
            query = searchQuery,
            normalColor = AppTextPrimary,
            highlightColor = AppPrimaryGreen
          ),
          fontFamily = FontFamily.SansSerif,
          fontSize = 13.sp,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(2.dp))

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          // Badge de tendance en direct à Goma
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = AppHighlightBubble
          ) {
            Text(
              text = suggestion.trendBadge,
              fontFamily = FontFamily.SansSerif,
              fontSize = 10.sp,
              fontWeight = FontWeight.Bold,
              color = AppSecondaryTeal,
              modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
            )
          }

          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.LocationOn,
              contentDescription = null,
              tint = AppTextSecondary,
              modifier = Modifier.size(11.dp)
            )
            Spacer(modifier = Modifier.width(2.dp))
            Text(
              text = suggestion.neighborhood,
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.sp,
              color = AppTextSecondary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }

          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.Star,
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(11.dp)
            )
            Spacer(modifier = Modifier.width(1.dp))
            Text(
              text = suggestion.rating.toString(),
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = AppTextPrimary
            )
          }
        }
      }

      Spacer(modifier = Modifier.width(6.dp))

      // Prix + Action rapide (Commander ou compléter la recherche)
      Row(verticalAlignment = Alignment.CenterVertically) {
        Column(horizontalAlignment = Alignment.End) {
          Text(
            text = "$${String.format("%.2f", suggestion.priceUsd)}",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 12.5.sp,
            color = AppTextPrimary
          )
          Text(
            text = suggestion.demandCountLabel.substringBefore(" "),
            fontFamily = FontFamily.SansSerif,
            fontSize = 9.5.sp,
            color = AppTextSecondary
          )
        }

        if (onOrderClick != null) {
          Spacer(modifier = Modifier.width(6.dp))
          Surface(
            onClick = onOrderClick,
            shape = RoundedCornerShape(8.dp),
            color = AppPrimaryGreen,
            modifier = Modifier
              .size(30.dp)
              .testTag("suggestion_order_${suggestion.id}")
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Filled.AddShoppingCart,
                contentDescription = "Commander ${suggestion.title}",
                tint = Color.White,
                modifier = Modifier.size(15.dp)
              )
            }
          }
        } else {
          IconButton(
            onClick = onFillQueryOnly,
            modifier = Modifier.size(28.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.NorthWest,
              contentDescription = "Compléter avec ${suggestion.searchKeyword}",
              tint = AppTextSecondary,
              modifier = Modifier.size(15.dp)
            )
          }
        }
      }
    }
  }
}

/**
 * Met en évidence en vert (#1BAC61) et en gras la portion du titre qui correspond à la saisie de l'utilisateur.
 */
private fun buildHighlightedSuggestionTitle(
  fullTitle: String,
  query: String,
  normalColor: Color,
  highlightColor: Color
): AnnotatedString {
  val cleanQuery = query.trim()
  if (cleanQuery.isEmpty()) {
    return buildAnnotatedString {
      withStyle(SpanStyle(color = normalColor, fontWeight = FontWeight.SemiBold)) {
        append(fullTitle)
      }
    }
  }

  val normTitle = normalizeSearchText(fullTitle)
  val normQuery = normalizeSearchText(cleanQuery)
  val matchStart = fullTitle.lowercase().indexOf(cleanQuery.lowercase()).takeIf { it >= 0 }
    ?: normTitle.indexOf(normQuery).takeIf { it >= 0 && it + cleanQuery.length <= fullTitle.length }

  return buildAnnotatedString {
    if (matchStart != null && matchStart >= 0 && matchStart + cleanQuery.length <= fullTitle.length) {
      val matchEnd = matchStart + cleanQuery.length
      withStyle(SpanStyle(color = normalColor, fontWeight = FontWeight.Medium)) {
        append(fullTitle.substring(0, matchStart))
      }
      withStyle(SpanStyle(color = highlightColor, fontWeight = FontWeight.ExtraBold)) {
        append(fullTitle.substring(matchStart, matchEnd))
      }
      withStyle(SpanStyle(color = normalColor, fontWeight = FontWeight.Medium)) {
        append(fullTitle.substring(matchEnd))
      }
    } else {
      withStyle(SpanStyle(color = normalColor, fontWeight = FontWeight.SemiBold)) {
        append(fullTitle)
      }
    }
  }
}

/**
 * Barre de navigation en bas avec encoche incurvée centrale (cradle notch) :
 * - Conteneur de 88.dp incluant les 24.dp supérieurs du bouton Panier surélevé (ne se coupe jamais en deux lors de l'animation)
 * - Corps de barre de 64.dp en bas avec encoche incurvée fluide au centre
 * - 5 colonnes équilibrées avec libellés alignés en bas
 */
@Composable
fun ServiPlusBottomNavigation(
  currentTab: ServiPlusTab,
  cartCount: Int,
  onTabSelected: (ServiPlusTab) -> Unit,
  unseenOffersCount: Int = 0,
  unseenProfileSignalsCount: Int = 0,
  modifier: Modifier = Modifier
) {
  val barBgColor = AppWhite
  val borderColor = AppSubtleDivider
  val isCartSelected = currentTab == ServiPlusTab.PANIER

  Box(
    modifier = modifier
      .fillMaxWidth()
      .windowInsetsPadding(WindowInsets.navigationBars)
      .height(88.dp)
  ) {
    // Corps de la barre (64.dp aligné en bas) avec encoche incurvée centrale dessinée en Canvas
    Box(
      modifier = Modifier
        .align(Alignment.BottomCenter)
        .fillMaxWidth()
        .height(64.dp)
    ) {
      Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val centerX = w / 2f

        // Dimensions de l'encoche incurvée pour accueillir le bouton central de 56.dp
        val notchHalfWidth = 42.dp.toPx()
        val notchDepth = 32.dp.toPx()
        val controlOffset1 = 18.dp.toPx()
        val controlOffset2 = 16.dp.toPx()

        val barPath = Path().apply {
          moveTo(0f, 0f)
          lineTo(centerX - notchHalfWidth, 0f)
          // Courbe descendante vers le creux de l'encoche
          cubicTo(
            centerX - notchHalfWidth + controlOffset1, 0f,
            centerX - controlOffset2, notchDepth,
            centerX, notchDepth
          )
          // Courbe remontante vers le bord droit de l'encoche
          cubicTo(
            centerX + controlOffset2, notchDepth,
            centerX + notchHalfWidth - controlOffset1, 0f,
            centerX + notchHalfWidth, 0f
          )
          lineTo(w, 0f)
          lineTo(w, h)
          lineTo(0f, h)
          close()
        }

        // Remplissage du fond de la barre avec son encoche
        drawPath(
          path = barPath,
          color = barBgColor
        )

        // Ligne de bordure supérieure qui épouse l'encoche incurvée
        val topBorderPath = Path().apply {
          moveTo(0f, 0f)
          lineTo(centerX - notchHalfWidth, 0f)
          cubicTo(
            centerX - notchHalfWidth + controlOffset1, 0f,
            centerX - controlOffset2, notchDepth,
            centerX, notchDepth
          )
          cubicTo(
            centerX + controlOffset2, notchDepth,
            centerX + notchHalfWidth - controlOffset1, 0f,
            centerX + notchHalfWidth, 0f
          )
          lineTo(w, 0f)
        }
        drawPath(
          path = topBorderPath,
          color = borderColor,
          style = Stroke(width = 1.dp.toPx())
        )
      }

      // Les 5 colonnes de navigation alignées dans la barre
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
      ) {
        // 1. Accueil
        BottomNavStandardItem(
          tab = ServiPlusTab.ACCUEIL,
          selected = currentTab == ServiPlusTab.ACCUEIL,
          onClick = { onTabSelected(ServiPlusTab.ACCUEIL) },
          modifier = Modifier.weight(1f)
        )

        // 2. Catégorie
        BottomNavStandardItem(
          tab = ServiPlusTab.CATEGORIE,
          selected = currentTab == ServiPlusTab.CATEGORIE,
          onClick = { onTabSelected(ServiPlusTab.CATEGORIE) },
          modifier = Modifier.weight(1f)
        )

        // 3. Espace central sous l'encoche avec le libellé "Panier" aligné avec les autres
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Bottom,
          modifier = Modifier
            .weight(1f)
            .fillMaxSize()
            .clickable { onTabSelected(ServiPlusTab.PANIER) }
            .padding(bottom = 6.dp)
        ) {
          Text(
            text = "Panier",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            fontWeight = if (isCartSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isCartSelected) AppPrimaryGreen else AppTextSecondary,
            maxLines = 1
          )
        }

        // 4. Offres (avec badge d'offres non consultées qui disparaît après consultation)
        BottomNavStandardItem(
          tab = ServiPlusTab.OFFRES,
          selected = currentTab == ServiPlusTab.OFFRES,
          badgeCount = unseenOffersCount,
          onClick = { onTabSelected(ServiPlusTab.OFFRES) },
          modifier = Modifier.weight(1f)
        )

        // 5. Profil (avec badge cumulé des signaux d'action non consultés)
        BottomNavStandardItem(
          tab = ServiPlusTab.PROFIL,
          selected = currentTab == ServiPlusTab.PROFIL,
          badgeCount = unseenProfileSignalsCount,
          onClick = { onTabSelected(ServiPlusTab.PROFIL) },
          modifier = Modifier.weight(1f)
        )
      }
    }

    // Grand bouton Panier central surélevé au-dessus de la barre, entièrement contenu dans les 88.dp (jamais coupé)
    Box(
      contentAlignment = Alignment.Center,
      modifier = Modifier
        .align(Alignment.TopCenter)
        .padding(top = 2.dp)
        .clickable { onTabSelected(ServiPlusTab.PANIER) }
        .testTag(ServiPlusTab.PANIER.testTag)
    ) {
      BadgedBox(
        badge = {
          if (cartCount > 0) {
            Badge(
              containerColor = AppBadgeRed,
              contentColor = Color.White,
              modifier = Modifier.offset(x = (-3).dp, y = 3.dp)
            ) {
              Text(
                text = cartCount.toString(),
                fontFamily = FontFamily.SansSerif,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            }
          }
        }
      ) {
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(56.dp)
            .shadow(elevation = 6.dp, shape = CircleShape)
            .clip(CircleShape)
            .background(AppPrimaryGreen)
        ) {
          Icon(
            imageVector = Icons.Filled.ShoppingCart,
            contentDescription = "Grand logo Panier au milieu",
            tint = Color.White,
            modifier = Modifier.size(27.dp)
          )
        }
      }
    }
  }
}

@Composable
private fun BottomNavStandardItem(
  tab: ServiPlusTab,
  selected: Boolean,
  badgeCount: Int = 0,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Bottom,
    modifier = modifier
      .fillMaxSize()
      .clickable(onClick = onClick)
      .padding(bottom = 6.dp)
      .semantics {
        if (badgeCount > 0) {
          contentDescription = if (tab == ServiPlusTab.PROFIL) {
            "${tab.label}, $badgeCount notifications ou actions à consulter"
          } else {
            "${tab.label}, $badgeCount nouvelles offres"
          }
        }
      }
      .testTag(tab.testTag)
  ) {
    BadgedBox(
      badge = {
        if (badgeCount > 0) {
          Badge(
            containerColor = AppBadgeRed,
            contentColor = Color.White,
            modifier = Modifier
              .offset(x = 2.dp, y = (-2).dp)
              .testTag("${tab.testTag}_badge")
          ) {
            Text(
              text = badgeCount.toString(),
              fontFamily = FontFamily.SansSerif,
              fontSize = 9.sp,
              fontWeight = FontWeight.ExtraBold,
              color = Color.White
            )
          }
        }
      }
    ) {
      Icon(
        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
        contentDescription = tab.label,
        tint = if (selected) AppPrimaryGreen else AppTextSecondary,
        modifier = Modifier.size(23.dp)
      )
    }
    Spacer(modifier = Modifier.height(3.dp))
    Text(
      text = tab.label,
      fontFamily = FontFamily.SansSerif,
      fontSize = 11.sp,
      fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
      color = if (selected) AppPrimaryGreen else AppTextSecondary,
      maxLines = 1
    )
  }
}

/**
 * Deux boutons flottants empilés verticalement dans le coin inférieur droit :
 * 1. Icône Portefeuille (en haut, sur la page d'accueil) : icône seule sans texte ni solde, même taille (54.dp)
 *    et même forme circulaire que le bouton Message, avec pastille discrète (« Recharge en attente ») et
 *    libellé lecteur d'écran « Portefeuille DRC ».
 * 2. Bouton Message (en bas, inchangé) : Fond #25D366, icône blanche #FFFFFF, ombre douce.
 * Comportement au scroll : se réduisent et s'effacent légèrement lors d'un défilement rapide vers le bas,
 * et réapparaissent à taille normale au retour vers le haut.
 */
@Composable
fun ServiPlusQuickMessageFab(
  expanded: Boolean,
  onToggleExpand: () -> Unit,
  onQuickMessageVendor: () -> Unit,
  onQuickExpressService: () -> Unit,
  onQuickSupportGoma: () -> Unit,
  showWalletFab: Boolean = false,
  showWalletSignalDot: Boolean = false,
  onWalletFabClick: () -> Unit = {},
  isCompactOnScroll: Boolean = false,
  modifier: Modifier = Modifier
) {
  val fabScale by animateFloatAsState(
    targetValue = if (isCompactOnScroll && !expanded) 0.82f else 1f,
    animationSpec = tween(durationMillis = 220),
    label = "stacked_fabs_scroll_scale"
  )
  val fabAlpha by animateFloatAsState(
    targetValue = if (isCompactOnScroll && !expanded) 0.72f else 1f,
    animationSpec = tween(durationMillis = 220),
    label = "stacked_fabs_scroll_alpha"
  )

  Column(
    horizontalAlignment = Alignment.End,
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = modifier
      .semantics { isTraversalGroup = true }
      .testTag("home_stacked_floating_buttons_column")
  ) {
    AnimatedVisibility(
      visible = expanded,
      enter = fadeIn() + scaleIn(),
      exit = fadeOut() + scaleOut()
    ) {
      Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        QuickSpeedDialChip(
          label = "Message direct vendeur",
          icon = Icons.AutoMirrored.Filled.Send,
          testTag = "quick_action_vendor_msg",
          onClick = onQuickMessageVendor
        )
        QuickSpeedDialChip(
          label = "Urgence dépannage Goma",
          icon = Icons.Filled.Bolt,
          testTag = "quick_action_express_service",
          onClick = onQuickExpressService
        )
        QuickSpeedDialChip(
          label = "Support ServiPlus 24/7",
          icon = Icons.Filled.SupportAgent,
          testTag = "quick_action_support",
          onClick = onQuickSupportGoma
        )
      }
    }

    // 1. Icône Portefeuille (en haut) : icône seule, même taille (54.dp) et même forme (CircleShape) que Message
    if (showWalletFab) {
      Box(
        contentAlignment = Alignment.TopEnd,
        modifier = Modifier
          .graphicsLayer {
            scaleX = fabScale
            scaleY = fabScale
            alpha = fabAlpha
          }
          .semantics {
            traversalIndex = 0f
          }
      ) {
        Surface(
          onClick = onWalletFabClick,
          shape = CircleShape,
          shadowElevation = 5.dp,
          color = AppPrimaryGreen,
          modifier = Modifier
            .size(54.dp)
            .minimumInteractiveComponentSize()
            .semantics {
              contentDescription = "Portefeuille DRC"
            }
            .testTag("home_floating_drc_wallet_button")
        ) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
          ) {
            Icon(
              imageVector = Icons.Filled.AccountBalanceWallet,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(25.dp)
            )
          }
        }

        // Signal discret : petite pastille sans chiffre ni texte (« Recharge en attente »)
        if (showWalletSignalDot) {
          Box(
            modifier = Modifier
              .offset(x = (-2).dp, y = 2.dp)
              .size(12.dp)
              .clip(CircleShape)
              .background(AppBadgeRed)
              .border(2.dp, AppWhite, CircleShape)
              .semantics {
                contentDescription = "Recharge en attente"
              }
              .testTag("home_floating_drc_wallet_dot")
          )
        }
      }
    }

    // 2. Bouton Message (en bas, inchangé) : même taille (54.dp) et même forme (CircleShape)
    Surface(
      onClick = onToggleExpand,
      shape = CircleShape,
      shadowElevation = 5.dp,
      color = AppPrimaryGreen,
      modifier = Modifier
        .graphicsLayer {
          scaleX = fabScale
          scaleY = fabScale
          alpha = fabAlpha
        }
        .size(54.dp)
        .minimumInteractiveComponentSize()
        .semantics {
          contentDescription = "Message"
          traversalIndex = 1f
        }
        .testTag("fab_quick_message")
    ) {
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
      ) {
        MessengerWaveBubbleIcon(
          tint = Color.White,
          modifier = Modifier.size(25.dp)
        )
      }
    }
  }
}

@Composable
private fun QuickSpeedDialChip(
  label: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  testTag: String,
  onClick: () -> Unit
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(20.dp),
    color = AppWhite,
    shadowElevation = 3.dp,
    modifier = Modifier.testTag(testTag)
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
      Text(
        text = label,
        fontFamily = FontFamily.SansSerif,
        fontSize = 12.5.sp,
        fontWeight = FontWeight.Medium,
        color = AppTextPrimary
      )
      Spacer(modifier = Modifier.width(8.dp))
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(28.dp)
          .clip(CircleShape)
          .background(AppHighlightBubble)
      ) {
        Icon(
          imageVector = icon,
          contentDescription = label,
          tint = AppSecondaryTeal,
          modifier = Modifier.size(16.dp)
        )
      }
    }
  }
}
