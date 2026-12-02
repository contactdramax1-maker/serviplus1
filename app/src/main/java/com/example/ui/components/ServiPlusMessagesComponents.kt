package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.foundation.Canvas
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SetMeal
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.example.model.ChatPreviewEntry
import com.example.model.resolveCategoryVisualStyle
import com.example.ui.theme.AppBadgeRed
import com.example.ui.theme.AppHighlightBubble
import com.example.ui.theme.AppPrimaryGreen
import com.example.ui.theme.AppSearchBarBg
import com.example.ui.theme.AppSubtleDivider
import com.example.ui.theme.AppTextPrimary
import com.example.ui.theme.AppTextSecondary
import com.example.ui.theme.AppWhite

/**
 * Ligne de discussion individuelle conformément aux spécifications UI :
 * - Avatar (initiales ou icône métier + indicateur de présence + badge épingle si épinglé)
 * - Nom du contact ou du groupe (+ icône sourdine si mis en sourdine)
 * - Aperçu du dernier message sur une seule ligne tronquée
 * - Horodatage (heure, jour ou date selon l'ancienneté)
 * - Indicateur de non-lu (pastille ou compteur vert #1BAC61)
 * - Statut du dernier message sortant (Envoyé ✓, Remis ✓✓ gris, Lu ✓✓ vert) si applicable
 * - Menu contextuel d'actions : Épingler, Mettre en sourdine, Archiver, Supprimer
 */
@Composable
fun DiscussionRowItem(
  msg: ChatPreviewEntry,
  isDark: Boolean,
  isSelected: Boolean,
  isPinned: Boolean,
  isMuted: Boolean,
  onClick: () -> Unit,
  onTogglePin: () -> Unit,
  onToggleMute: () -> Unit,
  onArchive: () -> Unit,
  onDelete: () -> Unit
) {
  var showContextActions by remember { mutableStateOf(false) }
  val style = resolveCategoryVisualStyle("${msg.senderName} ${msg.role}", isDark)
  val isOutgoingMsg = msg.isOutgoing || msg.senderName.startsWith("Vous") || msg.lastMessage.startsWith("Vous")
  val computedInitials = msg.initials.ifBlank {
    msg.senderName.split(" ")
      .filter { it.isNotBlank() && it.first().isLetter() }
      .take(2)
      .joinToString("") { it.first().uppercase() }
      .ifBlank { "SP" }
  }

  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(14.dp),
    color = if (isSelected) AppHighlightBubble else AppWhite,
    shadowElevation = 1.dp,
    modifier = Modifier
      .fillMaxWidth()
      .testTag("discussion_item_${msg.id}")
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 12.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // 1. Avatar (initiales + badge métier + indicateur en ligne)
        Box(modifier = Modifier.size(52.dp)) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(50.dp)
              .clip(CircleShape)
              .background(style.containerBg)
          ) {
            Text(
              text = computedInitials,
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 15.sp,
              color = style.iconTint
            )
          }

          // Petite pastille métier en haut à gauche ou point en ligne en bas à droite
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .align(Alignment.BottomEnd)
              .size(16.dp)
              .clip(CircleShape)
              .background(AppPrimaryGreen)
              .border(2.dp, AppWhite, CircleShape)
          ) {
            Icon(
              imageVector = style.icon,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(9.dp)
            )
          }

          if (isPinned) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = (-2).dp, y = (-2).dp)
                .size(18.dp)
                .clip(CircleShape)
                .background(AppPrimaryGreen)
                .border(1.5.dp, AppWhite, CircleShape)
            ) {
              Icon(
                imageVector = Icons.Filled.PushPin,
                contentDescription = "Discussion épinglée",
                tint = Color.White,
                modifier = Modifier.size(10.dp)
              )
            }
          }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // 2. Contenu central : Nom + Horodatage (haut) et Statut sortant + Aperçu 1 ligne + Badge non-lu (bas)
        Column(modifier = Modifier.weight(1f)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.weight(1f)
            ) {
              Text(
                text = msg.senderName,
                fontFamily = FontFamily.SansSerif,
                fontWeight = if (msg.unreadCount > 0) FontWeight.ExtraBold else FontWeight.Bold,
                fontSize = 14.5.sp,
                color = AppTextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Spacer(modifier = Modifier.width(4.dp))
              Icon(
                imageVector = Icons.Filled.Verified,
                contentDescription = "Contact vérifié",
                tint = AppPrimaryGreen,
                modifier = Modifier.size(14.dp)
              )
              if (isMuted) {
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  imageVector = Icons.Filled.NotificationsOff,
                  contentDescription = "Notifications en sourdine",
                  tint = AppTextSecondary,
                  modifier = Modifier.size(14.dp)
                )
              }
            }

            Spacer(modifier = Modifier.width(6.dp))

            // Horodatage (heure, jour ou date)
            Text(
              text = msg.timeAgo,
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              fontWeight = if (msg.unreadCount > 0) FontWeight.Bold else FontWeight.Normal,
              color = if (msg.unreadCount > 0) AppPrimaryGreen else AppTextSecondary
            )
          }

          Spacer(modifier = Modifier.height(4.dp))

          // Aperçu du dernier message (1 ligne, tronquée) + Statut sortant + Indicateur de non-lu
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.weight(1f)
            ) {
              // Statut du dernier message sortant (envoyé ✓, remis ✓✓, lu ✓✓ vert)
              if (isOutgoingMsg) {
                val statusIcon = if (msg.outgoingStatus == "sent") {
                  Icons.Filled.Check
                } else {
                  Icons.Filled.DoneAll
                }
                val statusTint = if (msg.outgoingStatus == "read") {
                  AppPrimaryGreen
                } else {
                  AppTextSecondary
                }
                val statusLabel = when (msg.outgoingStatus) {
                  "sent" -> "Envoyé"
                  "delivered" -> "Remis"
                  else -> "Lu"
                }

                Icon(
                  imageVector = statusIcon,
                  contentDescription = statusLabel,
                  tint = statusTint,
                  modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
              }

              Text(
                text = msg.lastMessage,
                fontFamily = FontFamily.SansSerif,
                fontSize = 13.sp,
                fontWeight = if (msg.unreadCount > 0) FontWeight.SemiBold else FontWeight.Normal,
                color = if (msg.unreadCount > 0) AppTextPrimary else AppTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Indicateur de non-lu (compteur ou pastille) ou badge Sans réponse
            Row(verticalAlignment = Alignment.CenterVertically) {
              if (msg.isUnanswered && msg.unreadCount == 0) {
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = Color(0xFFF59E0B).copy(alpha = 0.16f)
                ) {
                  Text(
                    text = "Sans rép.",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 9.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD97706),
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                  )
                }
                Spacer(modifier = Modifier.width(4.dp))
              }

              if (msg.unreadCount > 0) {
                Surface(
                  shape = CircleShape,
                  color = AppPrimaryGreen,
                  modifier = Modifier.defaultMinSize(minWidth = 22.dp, minHeight = 22.dp)
                ) {
                  Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                  ) {
                    Text(
                      text = "${msg.unreadCount}",
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color.White
                    )
                  }
                }
              }

              // Bouton menu contextuel (Épingler, Sourdine, Archiver, Supprimer)
              IconButton(
                onClick = { showContextActions = !showContextActions },
                modifier = Modifier
                  .size(32.dp)
                  .testTag("discussion_context_menu_${msg.id}")
              ) {
                Icon(
                  imageVector = Icons.Filled.MoreVert,
                  contentDescription = "Options de la discussion ${msg.senderName}",
                  tint = AppTextSecondary,
                  modifier = Modifier.size(18.dp)
                )
              }
            }
          }
        }
      }

      // Barre d'actions contextuelles (Swipe / Menu contextuel : Épingler, Sourdine, Archiver, Supprimer)
      AnimatedVisibility(visible = showContextActions) {
        Column(modifier = Modifier.fillMaxWidth()) {
          HorizontalDivider(color = AppSubtleDivider, thickness = 0.6.dp)
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .background(AppSearchBarBg)
              .padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
          ) {
            ContextActionPill(
              icon = Icons.Filled.PushPin,
              label = if (isPinned) "Désépingler" else "Épingler",
              tint = AppPrimaryGreen,
              onClick = {
                onTogglePin()
                showContextActions = false
              }
            )
            ContextActionPill(
              icon = Icons.Filled.NotificationsOff,
              label = if (isMuted) "Réactiver" else "Sourdine",
              tint = AppTextPrimary,
              onClick = {
                onToggleMute()
                showContextActions = false
              }
            )
            ContextActionPill(
              icon = Icons.Filled.Archive,
              label = "Archiver",
              tint = AppTextPrimary,
              onClick = {
                onArchive()
                showContextActions = false
              }
            )
            ContextActionPill(
              icon = Icons.Filled.DeleteOutline,
              label = "Supprimer",
              tint = AppBadgeRed,
              onClick = {
                onDelete()
                showContextActions = false
              }
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ContextActionPill(
  icon: ImageVector,
  label: String,
  tint: Color,
  onClick: () -> Unit
) {
  Row(
    verticalAlignment = Alignment.CenterVertically,
    modifier = Modifier
      .clip(RoundedCornerShape(8.dp))
      .clickable(onClick = onClick)
      .padding(horizontal = 8.dp, vertical = 6.dp)
  ) {
    Icon(
      imageVector = icon,
      contentDescription = label,
      tint = tint,
      modifier = Modifier.size(15.dp)
    )
    Spacer(modifier = Modifier.width(4.dp))
    Text(
      text = label,
      fontFamily = FontFamily.SansSerif,
      fontSize = 11.5.sp,
      fontWeight = FontWeight.SemiBold,
      color = tint
    )
  }
}

/**
 * État de chargement : Squelettes de lignes de discussion (Shimmer).
 */
@Composable
fun DiscussionsShimmerSkeletonList() {
  val transition = rememberInfiniteTransition(label = "discussions_shimmer")
  val translateAnim by transition.animateFloat(
    initialValue = 0f,
    targetValue = 900f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "discussions_shimmer_translate"
  )

  val shimmerBrush = Brush.linearGradient(
    colors = listOf(
      AppSearchBarBg,
      AppSubtleDivider.copy(alpha = 0.55f),
      AppSearchBarBg
    ),
    start = Offset(translateAnim - 250f, 0f),
    end = Offset(translateAnim, 220f)
  )

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .testTag("discussions_loading_skeleton"),
    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp)
  ) {
    items(6) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AppWhite,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Box(
            modifier = Modifier
              .size(50.dp)
              .clip(CircleShape)
              .background(shimmerBrush)
          )
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Box(
                modifier = Modifier
                  .width(140.dp)
                  .height(14.dp)
                  .clip(RoundedCornerShape(6.dp))
                  .background(shimmerBrush)
              )
              Box(
                modifier = Modifier
                  .width(42.dp)
                  .height(12.dp)
                  .clip(RoundedCornerShape(6.dp))
                  .background(shimmerBrush)
              )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Box(
              modifier = Modifier
                .fillMaxWidth(0.82f)
                .height(12.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(shimmerBrush)
            )
          }
        }
      }
    }
  }
}

/**
 * État Vide : Illustration + texte explicatif adapté au filtre actif + bouton « Nouvelle discussion ».
 */
@Composable
fun DiscussionsEmptyState(
  selectedFilter: DiscussionsSortFilter,
  onStartNewDiscussion: () -> Unit
) {
  val emptyTitle = when (selectedFilter) {
    DiscussionsSortFilter.TOUT -> "Aucune discussion pour le moment"
    DiscussionsSortFilter.NON_LUS -> "Aucun message non lu"
    DiscussionsSortFilter.SORTANT -> "Aucun message sortant"
    DiscussionsSortFilter.SANS_REPONSES -> "Aucune discussion sans réponse"
  }

  val emptyDescription = when (selectedFilter) {
    DiscussionsSortFilter.TOUT -> "Démarrez une nouvelle conversation avec un vendeur, technicien ou livreur à Goma."
    DiscussionsSortFilter.NON_LUS -> "Vous êtes à jour ! Tous vos messages ont été lus."
    DiscussionsSortFilter.SORTANT -> "Les messages que vous envoyez aux prestataires apparaîtront ici."
    DiscussionsSortFilter.SANS_REPONSES -> "Toutes vos demandes ont reçu une réponse de la part des vendeurs."
  }

  Box(
    contentAlignment = Alignment.Center,
    modifier = Modifier
      .fillMaxSize()
      .padding(24.dp)
      .testTag("discussions_empty_state")
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = Modifier.fillMaxWidth()
    ) {
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(76.dp)
          .clip(CircleShape)
          .background(AppHighlightBubble)
      ) {
        Icon(
          imageVector = Icons.Outlined.ChatBubbleOutline,
          contentDescription = null,
          tint = AppPrimaryGreen,
          modifier = Modifier.size(36.dp)
        )
      }

      Spacer(modifier = Modifier.height(14.dp))

      Text(
        text = emptyTitle,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 16.5.sp,
        color = AppTextPrimary,
        textAlign = TextAlign.Center
      )

      Spacer(modifier = Modifier.height(6.dp))

      Text(
        text = emptyDescription,
        fontFamily = FontFamily.SansSerif,
        fontSize = 13.sp,
        color = AppTextSecondary,
        textAlign = TextAlign.Center
      )

      Spacer(modifier = Modifier.height(18.dp))

      Button(
        onClick = onStartNewDiscussion,
        colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.testTag("empty_state_new_discussion_button")
      ) {
        Icon(
          imageVector = Icons.Filled.Edit,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Nouvelle discussion",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.5.sp,
          color = Color.White
        )
      }
    }
  }
}

/**
 * État Aucun résultat de recherche.
 */
@Composable
fun DiscussionsNoSearchResultsState(
  searchQuery: String,
  onClearSearch: () -> Unit
) {
  Box(
    contentAlignment = Alignment.Center,
    modifier = Modifier
      .fillMaxSize()
      .padding(24.dp)
      .testTag("discussions_no_search_results")
  ) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(72.dp)
          .clip(CircleShape)
          .background(AppSearchBarBg)
      ) {
        Icon(
          imageVector = Icons.Filled.SearchOff,
          contentDescription = null,
          tint = AppTextSecondary,
          modifier = Modifier.size(34.dp)
        )
      }
      Spacer(modifier = Modifier.height(12.dp))
      Text(
        text = "Aucun résultat pour « $searchQuery »",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 15.5.sp,
        color = AppTextPrimary,
        textAlign = TextAlign.Center
      )
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = "Vérifiez l'orthographe ou essayez un autre nom de contact ou de service.",
        fontFamily = FontFamily.SansSerif,
        fontSize = 12.5.sp,
        color = AppTextSecondary,
        textAlign = TextAlign.Center
      )
      Spacer(modifier = Modifier.height(14.dp))
      TextButton(onClick = onClearSearch) {
        Text(
          text = "Effacer la recherche",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          color = AppPrimaryGreen
        )
      }
    }
  }
}

/**
 * État Erreur / Hors ligne avec bouton « Réessayer ».
 */
@Composable
fun DiscussionsErrorOfflineState(
  onRetry: () -> Unit
) {
  Box(
    contentAlignment = Alignment.Center,
    modifier = Modifier
      .fillMaxSize()
      .padding(24.dp)
      .testTag("discussions_error_offline_state")
  ) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(76.dp)
          .clip(CircleShape)
          .background(AppBadgeRed.copy(alpha = 0.12f))
      ) {
        Icon(
          imageVector = Icons.Filled.CloudOff,
          contentDescription = null,
          tint = AppBadgeRed,
          modifier = Modifier.size(36.dp)
        )
      }

      Spacer(modifier = Modifier.height(14.dp))

      Text(
        text = "Connexion hors ligne",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 16.5.sp,
        color = AppTextPrimary
      )

      Spacer(modifier = Modifier.height(6.dp))

      Text(
        text = "Impossible de synchroniser les dernières discussions à Goma. Vérifiez votre connexion réseau.",
        fontFamily = FontFamily.SansSerif,
        fontSize = 13.sp,
        color = AppTextSecondary,
        textAlign = TextAlign.Center
      )

      Spacer(modifier = Modifier.height(18.dp))

      Button(
        onClick = onRetry,
        colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.testTag("discussions_retry_button")
      ) {
        Icon(
          imageVector = Icons.Filled.Refresh,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Réessayer",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.5.sp,
          color = Color.White
        )
      }
    }
  }
}

private data class ConversationBubbleMessage(
  val id: String,
  val text: String,
  val time: String,
  val isOutgoing: Boolean,
  val status: String = "read"
)

private data class ChatDomainWallpaperTheme(
  val domainLabel: String,
  val wallpaperBg: Color,
  val doodlePrimaryColor: Color,
  val doodleServiColor: Color,
  val domainIcons: List<ImageVector>
)

private fun resolveChatDomainWallpaperTheme(
  rawText: String,
  isDark: Boolean
): ChatDomainWallpaperTheme {
  val key = rawText.lowercase()
  return when {
    key.contains("solaire") || key.contains("énergie") || key.contains("energie") ||
      key.contains("onduleur") || key.contains("panneau") || key.contains("électr") -> {
      ChatDomainWallpaperTheme(
        domainLabel = "Énergie Solaire & Électricité",
        wallpaperBg = if (isDark) Color(0xFF0C151C) else Color(0xFFF2ECE1),
        doodlePrimaryColor = if (isDark) Color(0xFFFBBF24).copy(alpha = 0.12f) else Color(0xFFB47814).copy(alpha = 0.14f),
        doodleServiColor = if (isDark) Color(0xFF25D366).copy(alpha = 0.11f) else Color(0xFF1BAC61).copy(alpha = 0.13f),
        domainIcons = listOf(
          Icons.Filled.WbSunny,
          Icons.Filled.Bolt,
          Icons.Filled.BatteryChargingFull,
          Icons.Filled.Lightbulb
        )
      )
    }

    key.contains("express") || key.contains("livreur") || key.contains("livraison") ||
      key.contains("moto") || key.contains("transport") || key.contains("colis") -> {
      ChatDomainWallpaperTheme(
        domainLabel = "Livraison & Transport Express",
        wallpaperBg = if (isDark) Color(0xFF0B141D) else Color(0xFFECEFF4),
        doodlePrimaryColor = if (isDark) Color(0xFF60A5FA).copy(alpha = 0.12f) else Color(0xFF2563EB).copy(alpha = 0.13f),
        doodleServiColor = if (isDark) Color(0xFF25D366).copy(alpha = 0.11f) else Color(0xFF1BAC61).copy(alpha = 0.13f),
        domainIcons = listOf(
          Icons.Filled.LocalShipping,
          Icons.Filled.DirectionsBike,
          Icons.Filled.LocationOn,
          Icons.Filled.Schedule
        )
      )
    }

    key.contains("bio") || key.contains("vivres") || key.contains("marché") ||
      key.contains("panier") || key.contains("supermarché") || key.contains("café") -> {
      ChatDomainWallpaperTheme(
        domainLabel = "Supermarché, Vivres & Bio",
        wallpaperBg = if (isDark) Color(0xFF0A1612) else Color(0xFFEBF2EB),
        doodlePrimaryColor = if (isDark) Color(0xFF4ADE80).copy(alpha = 0.12f) else Color(0xFF15803D).copy(alpha = 0.14f),
        doodleServiColor = if (isDark) Color(0xFF25D366).copy(alpha = 0.12f) else Color(0xFF1BAC61).copy(alpha = 0.14f),
        domainIcons = listOf(
          Icons.Filled.Eco,
          Icons.Filled.ShoppingBasket,
          Icons.Filled.LocalCafe,
          Icons.Filled.ShoppingCart
        )
      )
    }

    key.contains("plomberie") || key.contains("sanitaire") || key.contains("menuiserie") ||
      key.contains("bricolage") || key.contains("maison") || key.contains("dépannage") -> {
      ChatDomainWallpaperTheme(
        domainLabel = "Dépannage, Plomberie & Maison",
        wallpaperBg = if (isDark) Color(0xFF0B151B) else Color(0xFFEBF1F4),
        doodlePrimaryColor = if (isDark) Color(0xFF38BDF8).copy(alpha = 0.12f) else Color(0xFF0284C7).copy(alpha = 0.14f),
        doodleServiColor = if (isDark) Color(0xFF25D366).copy(alpha = 0.11f) else Color(0xFF1BAC61).copy(alpha = 0.13f),
        domainIcons = listOf(
          Icons.Filled.Build,
          Icons.Filled.WaterDrop,
          Icons.Filled.HomeRepairService,
          Icons.Filled.Construction
        )
      )
    }

    key.contains("tilapia") || key.contains("poisson") || key.contains("lac kivu") ||
      key.contains("restauration") || key.contains("grill") || key.contains("chef") -> {
      ChatDomainWallpaperTheme(
        domainLabel = "Restauration & Saveurs du Kivu",
        wallpaperBg = if (isDark) Color(0xFF13100E) else Color(0xFFF3ECE6),
        doodlePrimaryColor = if (isDark) Color(0xFFFB923C).copy(alpha = 0.12f) else Color(0xFFEA580C).copy(alpha = 0.14f),
        doodleServiColor = if (isDark) Color(0xFF25D366).copy(alpha = 0.11f) else Color(0xFF1BAC61).copy(alpha = 0.13f),
        domainIcons = listOf(
          Icons.Filled.Restaurant,
          Icons.Filled.SetMeal,
          Icons.Filled.LocalFireDepartment,
          Icons.Filled.LocalCafe
        )
      )
    }

    key.contains("spa") || key.contains("beauté") || key.contains("soins") ||
      key.contains("coiffure") || key.contains("bien-être") -> {
      ChatDomainWallpaperTheme(
        domainLabel = "Beauté, Spa & Bien-être",
        wallpaperBg = if (isDark) Color(0xFF140E16) else Color(0xFFF3ECF1),
        doodlePrimaryColor = if (isDark) Color(0xFFF472B6).copy(alpha = 0.12f) else Color(0xFFDB2777).copy(alpha = 0.14f),
        doodleServiColor = if (isDark) Color(0xFF25D366).copy(alpha = 0.11f) else Color(0xFF1BAC61).copy(alpha = 0.13f),
        domainIcons = listOf(
          Icons.Filled.Spa,
          Icons.Filled.AutoAwesome,
          Icons.Filled.FavoriteBorder,
          Icons.Filled.WaterDrop
        )
      )
    }

    else -> {
      ChatDomainWallpaperTheme(
        domainLabel = "Services & Marketplace ServiPlus",
        wallpaperBg = if (isDark) Color(0xFF0B141A) else Color(0xFFEFEAE2),
        doodlePrimaryColor = if (isDark) Color(0xFF25D366).copy(alpha = 0.11f) else Color(0xFF128C7E).copy(alpha = 0.13f),
        doodleServiColor = if (isDark) Color(0xFF34D399).copy(alpha = 0.12f) else Color(0xFF1BAC61).copy(alpha = 0.14f),
        domainIcons = listOf(
          Icons.Filled.Storefront,
          Icons.Filled.ShoppingCart,
          Icons.Filled.Verified,
          Icons.Filled.LocationOn
        )
      )
    }
  }
}

/**
 * Dessine l'icône signature ServiPlus (bulle de discussion + chariot de commande) en style doodle WhatsApp.
 */
private fun DrawScope.drawServiPlusDoodleEmblem(
  center: Offset,
  boxSize: Float,
  color: Color
) {
  val half = boxSize / 2f
  val topLeft = Offset(center.x - half, center.y - half)
  val stroke = Stroke(width = boxSize * 0.075f, cap = StrokeCap.Round, join = StrokeJoin.Round)

  // Contour arrondi de l'emblème ServiPlus
  drawRoundRect(
    color = color,
    topLeft = topLeft,
    size = Size(boxSize, boxSize),
    cornerRadius = CornerRadius(boxSize * 0.26f, boxSize * 0.26f),
    style = stroke
  )

  // Bulle de discussion à gauche
  drawRoundRect(
    color = color,
    topLeft = Offset(topLeft.x + boxSize * 0.16f, topLeft.y + boxSize * 0.36f),
    size = Size(boxSize * 0.50f, boxSize * 0.36f),
    cornerRadius = CornerRadius(boxSize * 0.10f, boxSize * 0.10f),
    style = stroke
  )

  // Chariot ServiPlus en haut à droite
  val cartPath = Path().apply {
    moveTo(topLeft.x + boxSize * 0.42f, topLeft.y + boxSize * 0.22f)
    lineTo(topLeft.x + boxSize * 0.50f, topLeft.y + boxSize * 0.22f)
    lineTo(topLeft.x + boxSize * 0.56f, topLeft.y + boxSize * 0.46f)
    lineTo(topLeft.x + boxSize * 0.80f, topLeft.y + boxSize * 0.46f)
    lineTo(topLeft.x + boxSize * 0.84f, topLeft.y + boxSize * 0.30f)
    lineTo(topLeft.x + boxSize * 0.52f, topLeft.y + boxSize * 0.30f)
  }
  drawPath(path = cartPath, color = color, style = stroke)

  // Roues du chariot
  drawCircle(
    color = color,
    radius = boxSize * 0.045f,
    center = Offset(topLeft.x + boxSize * 0.59f, topLeft.y + boxSize * 0.56f)
  )
  drawCircle(
    color = color,
    radius = boxSize * 0.045f,
    center = Offset(topLeft.x + boxSize * 0.76f, topLeft.y + boxSize * 0.56f)
  )
}

/**
 * Arrière-plan de messages style WhatsApp personnalisé avec :
 * - L'icône ServiPlus ("mon icône") répétée en filigrane doodle
 * - Les icônes spécifiques au domaine de la discussion (Solaire, Livraison, Bio, Plomberie, Restauration, Spa...)
 * - Un médaillon central subtil réunissant le logo ServiPlus et l'icône du domaine
 */
@Composable
private fun WhatsAppDomainChatWallpaper(
  domainTheme: ChatDomainWallpaperTheme,
  primaryDomainIcon: ImageVector,
  modifier: Modifier = Modifier
) {
  val painter0 = rememberVectorPainter(domainTheme.domainIcons[0])
  val painter1 = rememberVectorPainter(domainTheme.domainIcons[1])
  val painter2 = rememberVectorPainter(domainTheme.domainIcons[2])
  val painter3 = rememberVectorPainter(domainTheme.domainIcons[3])
  val domainPainters = listOf(painter0, painter1, painter2, painter3)
  val primaryPainter = rememberVectorPainter(primaryDomainIcon)

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(domainTheme.wallpaperBg)
      .testTag("whatsapp_domain_chat_wallpaper")
  ) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      val cellW = 78.dp.toPx()
      val cellH = 74.dp.toPx()
      val iconPx = 24.dp.toPx()
      val serviPx = 26.dp.toPx()

      val cols = (size.width / cellW).toInt() + 2
      val rows = (size.height / cellH).toInt() + 2

      for (row in 0 until rows) {
        val rowOffsetX = if (row % 2 == 1) cellW * 0.48f else 0f
        for (col in 0 until cols) {
          val cx = col * cellW + rowOffsetX + cellW * 0.35f
          val cy = row * cellH + cellH * 0.40f
          val index = (row * 3 + col) % 6
          val angle = when ((row + col) % 4) {
            0 -> -14f
            1 -> 12f
            2 -> -9f
            else -> 15f
          }

          rotate(degrees = angle, pivot = Offset(cx, cy)) {
            if (index == 0 || index == 3) {
              // Alterne avec votre icône ServiPlus en style doodle WhatsApp
              drawServiPlusDoodleEmblem(
                center = Offset(cx, cy),
                boxSize = serviPx,
                color = domainTheme.doodleServiColor
              )
            } else {
              // Alterne avec les icônes du domaine d'activité
              val painter = domainPainters[(row + col) % domainPainters.size]
              translate(left = cx - iconPx / 2f, top = cy - iconPx / 2f) {
                with(painter) {
                  draw(
                    size = Size(iconPx, iconPx),
                    colorFilter = ColorFilter.tint(domainTheme.doodlePrimaryColor)
                  )
                }
              }
            }
          }

          // Petits motifs décoratifs WhatsApp (étoiles / bulles / cercles) entre les icônes
          val dotX = cx + cellW * 0.42f
          val dotY = cy + cellH * 0.36f
          if ((row + col) % 2 == 0) {
            drawCircle(
              color = domainTheme.doodlePrimaryColor.copy(alpha = 0.08f),
              radius = 3.dp.toPx(),
              center = Offset(dotX, dotY),
              style = Stroke(width = 1.2.dp.toPx())
            )
          } else {
            val cross = 3.5.dp.toPx()
            drawLine(
              color = domainTheme.doodleServiColor.copy(alpha = 0.09f),
              start = Offset(dotX - cross, dotY),
              end = Offset(dotX + cross, dotY),
              strokeWidth = 1.2.dp.toPx(),
              cap = StrokeCap.Round
            )
            drawLine(
              color = domainTheme.doodleServiColor.copy(alpha = 0.09f),
              start = Offset(dotX, dotY - cross),
              end = Offset(dotX, dotY + cross),
              strokeWidth = 1.2.dp.toPx(),
              cap = StrokeCap.Round
            )
          }
        }
      }

      // Médaillon filigrane central combinant votre icône ServiPlus et l'icône du domaine
      val center = Offset(size.width / 2f, size.height / 2f)
      val medalRadius = 64.dp.toPx()
      drawCircle(
        color = domainTheme.doodleServiColor.copy(alpha = 0.07f),
        radius = medalRadius,
        center = center,
        style = Stroke(width = 2.dp.toPx())
      )
      drawServiPlusDoodleEmblem(
        center = Offset(center.x - 22.dp.toPx(), center.y),
        boxSize = 36.dp.toPx(),
        color = domainTheme.doodleServiColor.copy(alpha = 0.16f)
      )
      val bigDomainPx = 34.dp.toPx()
      translate(
        left = center.x + 6.dp.toPx(),
        top = center.y - bigDomainPx / 2f
      ) {
        with(primaryPainter) {
          draw(
            size = Size(bigDomainPx, bigDomainPx),
            colorFilter = ColorFilter.tint(domainTheme.doodlePrimaryColor.copy(alpha = 0.16f))
          )
        }
      }
    }
  }
}

/**
 * Vue détaillée d'une conversation ouverte (affichée au tap/clic sur une ligne de discussion,
 * ou dans la colonne de droite sur grand écran / desktop).
 * - Arrière-plan style WhatsApp avec votre icône ServiPlus et les icônes du domaine d'activité
 * - Ajustement automatique au clavier (IME) pour toujours voir ce qu'on tape
 */
@Composable
fun ActiveConversationDetailPane(
  chat: ChatPreviewEntry,
  isDark: Boolean,
  showBackButton: Boolean,
  onBack: () -> Unit,
  onSendMessageInChat: (String) -> Unit,
  modifier: Modifier = Modifier
) {
  var draftText by remember(chat.id) { mutableStateOf("") }
  var isInputFocused by remember { mutableStateOf(false) }
  val rawDomainText = "${chat.senderName} ${chat.role}"
  val style = resolveCategoryVisualStyle(rawDomainText, isDark)
  val domainWallpaperTheme = remember(rawDomainText, isDark) {
    resolveChatDomainWallpaperTheme(rawDomainText, isDark)
  }
  val listState = rememberLazyListState()
  val density = LocalDensity.current
  val imeBottomPx = WindowInsets.ime.getBottom(density)

  // Couleurs authentiques des bulles WhatsApp (vert WhatsApp sortant / blanc ou ardoise entrant)
  val outgoingBubbleBg = if (isDark) Color(0xFF005C4B) else Color(0xFFD9FDD3)
  val incomingBubbleBg = if (isDark) Color(0xFF1F2C34) else Color(0xFFFFFFFF)

  val threadMessages = remember(chat.id) {
    mutableStateListOf(
      ConversationBubbleMessage(
        id = "${chat.id}_welcome",
        text = "Bonjour ! Bienvenue chez ${chat.senderName} sur ServiPlus Goma.",
        time = "09:00",
        isOutgoing = false
      ),
      ConversationBubbleMessage(
        id = "${chat.id}_last",
        text = chat.lastMessage,
        time = chat.timeAgo,
        isOutgoing = chat.isOutgoing,
        status = chat.outgoingStatus
      )
    )
  }

  // Défilement automatique vers le bas dès que le clavier s'ouvre ou qu'un message est envoyé
  LaunchedEffect(threadMessages.size, imeBottomPx, isInputFocused) {
    if (threadMessages.isNotEmpty()) {
      listState.animateScrollToItem(threadMessages.lastIndex)
    }
  }

  val submitDraftMessage = {
    val clean = draftText.trim()
    if (clean.isNotEmpty()) {
      threadMessages.add(
        ConversationBubbleMessage(
          id = "${chat.id}_${threadMessages.size + 1}",
          text = "Vous : $clean",
          time = "À l'instant",
          isOutgoing = true,
          status = "sent"
        )
      )
      onSendMessageInChat(clean)
      draftText = ""
    }
  }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(domainWallpaperTheme.wallpaperBg)
      .imePadding()
      .navigationBarsPadding()
      .testTag("active_conversation_detail_pane")
  ) {
    // En-tête de la conversation ouverte avec icône ServiPlus + icône du domaine
    Surface(
      color = AppWhite,
      shadowElevation = 2.dp,
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .statusBarsPadding()
          .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        if (showBackButton) {
          IconButton(
            onClick = onBack,
            modifier = Modifier
              .size(38.dp)
              .clip(CircleShape)
              .background(AppSearchBarBg)
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Retour à la liste des discussions",
              tint = AppTextPrimary,
              modifier = Modifier.size(20.dp)
            )
          }
          Spacer(modifier = Modifier.width(10.dp))
        }

        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(style.containerBg)
        ) {
          Icon(
            imageVector = style.icon,
            contentDescription = null,
            tint = style.iconTint,
            modifier = Modifier.size(20.dp)
          )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column(modifier = Modifier.weight(1f)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = chat.senderName,
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 14.5.sp,
              color = AppTextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
              imageVector = Icons.Filled.Verified,
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(14.dp)
            )
          }
          Text(
            text = "${domainWallpaperTheme.domainLabel} • En ligne",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppPrimaryGreen,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }

        // Petit badge de votre logo ServiPlus dans l'en-tête de la discussion
        ServiPlusBrandLogo(size = 30.dp)
      }
    }

    HorizontalDivider(color = AppSubtleDivider, thickness = 0.7.dp)

    // Zone centrale des messages avec arrière-plan style WhatsApp (votre icône ServiPlus + icônes du domaine)
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
    ) {
      WhatsAppDomainChatWallpaper(
        domainTheme = domainWallpaperTheme,
        primaryDomainIcon = style.icon
      )

      LazyColumn(
        state = listState,
        modifier = Modifier
          .fillMaxSize()
          .padding(horizontal = 12.dp),
        contentPadding = PaddingValues(vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        // Bandeau supérieur style WhatsApp indiquant le domaine et l'identité ServiPlus
        item(key = "${chat.id}_domain_banner") {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .fillMaxWidth()
              .padding(bottom = 4.dp)
          ) {
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = AppWhite.copy(alpha = if (isDark) 0.88f else 0.92f),
              shadowElevation = 1.dp,
              border = BorderStroke(0.6.dp, style.iconTint.copy(alpha = 0.25f))
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
              ) {
                ServiPlusBrandLogo(size = 18.dp)
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                  imageVector = style.icon,
                  contentDescription = null,
                  tint = style.iconTint,
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                  text = "ServiPlus • ${domainWallpaperTheme.domainLabel}",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = AppTextPrimary
                )
              }
            }
          }
        }

        items(threadMessages, key = { it.id }) { bubble ->
          val bubbleShape = if (bubble.isOutgoing) {
            RoundedCornerShape(topStart = 14.dp, topEnd = 2.dp, bottomStart = 14.dp, bottomEnd = 14.dp)
          } else {
            RoundedCornerShape(topStart = 2.dp, topEnd = 14.dp, bottomStart = 14.dp, bottomEnd = 14.dp)
          }

          Box(
            contentAlignment = if (bubble.isOutgoing) Alignment.CenterEnd else Alignment.CenterStart,
            modifier = Modifier.fillMaxWidth()
          ) {
            Surface(
              shape = bubbleShape,
              color = if (bubble.isOutgoing) outgoingBubbleBg else incomingBubbleBg,
              shadowElevation = 1.dp,
              modifier = Modifier.fillMaxWidth(0.84f)
            ) {
              Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)) {
                Text(
                  text = bubble.text,
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 13.5.sp,
                  color = AppTextPrimary
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.End,
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Text(
                    text = bubble.time,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 10.sp,
                    color = AppTextSecondary
                  )
                  if (bubble.isOutgoing) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                      imageVector = if (bubble.status == "sent") Icons.Filled.Check else Icons.Filled.DoneAll,
                      contentDescription = bubble.status,
                      tint = if (bubble.status == "read") AppPrimaryGreen else AppTextSecondary,
                      modifier = Modifier.size(14.dp)
                    )
                  }
                }
              }
            }
          }
        }
      }
    }

    HorizontalDivider(color = AppSubtleDivider, thickness = 0.7.dp)

    // Barre d'écriture fixée juste au-dessus du clavier avec aperçu complet de ce qu'on tape
    Surface(
      color = AppWhite,
      shadowElevation = 6.dp,
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.Bottom
      ) {
        Surface(
          shape = RoundedCornerShape(22.dp),
          color = AppSearchBarBg,
          border = BorderStroke(
            width = if (isInputFocused) 1.4.dp else 0.8.dp,
            color = if (isInputFocused) AppPrimaryGreen else AppSubtleDivider
          ),
          modifier = Modifier.weight(1f)
        ) {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 10.dp)
          ) {
            if (draftText.isEmpty()) {
              Text(
                text = "Écrire un message à ${chat.senderName}...",
                fontFamily = FontFamily.SansSerif,
                fontSize = 13.5.sp,
                color = AppTextSecondary
              )
            }
            BasicTextField(
              value = draftText,
              onValueChange = { draftText = it },
              maxLines = 4,
              textStyle = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontSize = 14.sp,
                color = AppTextPrimary
              ),
              keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
              keyboardActions = KeyboardActions(onSend = { submitDraftMessage() }),
              cursorBrush = SolidColor(AppPrimaryGreen),
              modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { isInputFocused = it.isFocused }
                .testTag("conversation_message_input")
            )
          }
        }

        Spacer(modifier = Modifier.width(8.dp))

        IconButton(
          onClick = { submitDraftMessage() },
          modifier = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(if (draftText.isNotBlank()) AppPrimaryGreen else AppSearchBarBg)
            .testTag("conversation_send_button")
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.Send,
            contentDescription = "Envoyer le message",
            tint = if (draftText.isNotBlank()) Color.White else AppTextSecondary,
            modifier = Modifier.size(19.dp)
          )
        }
      }
    }
  }
}

/**
 * Dialogue de création d'une « Nouvelle discussion » (ouvert par le bouton flottant ou l'état vide).
 * S'ajuste automatiquement avec le clavier pour voir clairement ce qu'on tape.
 */
@Composable
fun NewDiscussionComposeDialog(
  selectedLocation: String,
  onCreateDiscussion: (recipient: String, message: String) -> Unit,
  onDismiss: () -> Unit
) {
  var recipient by remember { mutableStateOf("Kivu Solaire & Énergie Goma") }
  var messageText by remember { mutableStateOf("") }

  AlertDialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(decorFitsSystemWindows = true),
    containerColor = AppWhite,
    titleContentColor = AppTextPrimary,
    textContentColor = AppTextSecondary,
    modifier = Modifier.imePadding(),
    title = {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Filled.Edit,
          contentDescription = null,
          tint = AppPrimaryGreen,
          modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Nouvelle discussion",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.5.sp,
          color = AppTextPrimary
        )
      }
    },
    text = {
      Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.verticalScroll(rememberScrollState())
      ) {
        OutlinedTextField(
          value = recipient,
          onValueChange = { recipient = it },
          label = { Text("Destinataire ou groupe ($selectedLocation)", fontSize = 12.sp) },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
          value = messageText,
          onValueChange = { messageText = it },
          label = { Text("Votre message", fontSize = 12.sp) },
          placeholder = { Text("Bonjour ! Je souhaite commander...", fontSize = 12.sp) },
          maxLines = 4,
          modifier = Modifier.fillMaxWidth()
        )
      }
    },
    confirmButton = {
      Button(
        onClick = {
          val finalMsg = messageText.ifBlank { "Bonjour, êtes-vous disponible à $selectedLocation ?" }
          onCreateDiscussion(recipient.ifBlank { "Prestataire Goma" }, finalMsg)
        },
        colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.Send,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(15.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text("Envoyer", color = Color.White, fontWeight = FontWeight.Bold)
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Annuler", color = AppTextSecondary)
      }
    }
  )
}
