package com.example.ui.components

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ServiPlusStoryItem
import com.example.model.resolveCategoryVisualStyle
import com.example.ui.theme.AppBadgeRed
import com.example.ui.theme.AppHighlightBubble
import com.example.ui.theme.AppPrimaryGreen
import com.example.ui.theme.AppSearchBarBg
import com.example.ui.theme.AppSubtleDivider
import com.example.ui.theme.AppTextPrimary
import com.example.ui.theme.AppTextSecondary
import com.example.ui.theme.AppWhite
import com.example.ui.theme.LocalServiColors

/**
 * Barre horizontale de Stories / Statuts (style WhatsApp & Facebook) placée juste en bas
 * de la barre de recherche :
 * - Fond Blanc #FFFFFF
 * - Cercle actif / non lu en vert #1BAC61 (AppPrimaryGreen)
 * - Cercle déjà vu en gris #D1D7DB
 * - Bouton "+" vert #1BAC61 sur "Mon statut"
 * - Texte principal en noir #111B21 et sous-écriture en gris #667781
 */
@Composable
fun ServiPlusStoriesRow(
  stories: List<ServiPlusStoryItem>,
  seenStoryIds: Set<String>,
  hasCustomOwnStatus: Boolean,
  onStoryClick: (Int) -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    color = AppWhite,
    modifier = modifier
      .fillMaxWidth()
      .testTag("stories_status_bar")
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      LazyRow(
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("stories_lazy_row")
      ) {
        itemsIndexed(stories, key = { _, item -> item.id }) { index, story ->
          val isUnseen = if (story.isOwnStory) {
            hasCustomOwnStatus
          } else {
            story.isUnseen && !seenStoryIds.contains(story.id)
          }

          ServiPlusStoryAvatarItem(
            story = story,
            isUnseen = isUnseen,
            hasCustomOwnStatus = hasCustomOwnStatus,
            onClick = { onStoryClick(index) }
          )
        }
      }
      HorizontalDivider(color = AppSubtleDivider, thickness = 0.7.dp)
    }
  }
}

@Composable
private fun ServiPlusStoryAvatarItem(
  story: ServiPlusStoryItem,
  isUnseen: Boolean,
  hasCustomOwnStatus: Boolean,
  onClick: () -> Unit
) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = Modifier
      .width(72.dp)
      .clickable(onClick = onClick)
      .testTag("story_item_${story.id}")
  ) {
    Box(
      contentAlignment = Alignment.Center,
      modifier = Modifier.size(64.dp)
    ) {
      // Anneau de statut style WhatsApp / Facebook :
      // Vert #1BAC61 (AppPrimaryGreen) en pointillés/segments si non vu, gris discret si déjà vu
      Canvas(modifier = Modifier.size(62.dp)) {
        val strokeWidthPx = if (isUnseen) 2.5.dp.toPx() else 1.5.dp.toPx()
        val ringColor = if (isUnseen) AppPrimaryGreen else Color(0xFFD1D7DB)

        if (story.isOwnStory && !hasCustomOwnStatus) {
          drawCircle(
            color = Color(0xFFD1D7DB),
            style = Stroke(width = 1.5.dp.toPx())
          )
        } else if (isUnseen) {
          // 3 arcs de statut style WhatsApp
          val sweep = 108f
          for (i in 0 until 3) {
            drawArc(
              color = ringColor,
              startAngle = -90f + i * 120f + 6f,
              sweepAngle = sweep,
              useCenter = false,
              style = Stroke(width = strokeWidthPx, cap = StrokeCap.Round)
            )
          }
        } else {
          drawCircle(
            color = ringColor,
            style = Stroke(width = strokeWidthPx)
          )
        }
      }

      val isDark = LocalServiColors.current.isDark
      val storyStyle = resolveCategoryVisualStyle("${story.authorName} ${story.statusTitle}", isDark)

      // Avatar intérieur avec vraie couleur métier de l'icône
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(52.dp)
          .clip(CircleShape)
          .background(if (story.isOwnStory) AppSearchBarBg else storyStyle.containerBg)
      ) {
        Icon(
          imageVector = story.icon,
          contentDescription = story.authorName,
          tint = if (story.isOwnStory && !hasCustomOwnStatus) AppTextSecondary else if (story.isOwnStory) AppPrimaryGreen else storyStyle.iconTint,
          modifier = Modifier.size(25.dp)
        )
      }

      // Badge "+" en bas à droite pour "Mon statut" (style WhatsApp / Facebook)
      if (story.isOwnStory) {
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .align(Alignment.BottomEnd)
            .offset(x = (-2).dp, y = (-2).dp)
            .size(21.dp)
            .clip(CircleShape)
            .background(AppPrimaryGreen)
            .border(2.dp, AppWhite, CircleShape)
            .testTag("add_own_story_badge")
        ) {
          Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Ajouter un statut",
            tint = Color.White,
            modifier = Modifier.size(13.dp)
          )
        }
      } else if (story.badgeText != null) {
        // Petit badge en haut à droite en couleur verte (#1BAC61)
        Surface(
          shape = RoundedCornerShape(50),
          color = AppPrimaryGreen,
          modifier = Modifier
            .align(Alignment.TopEnd)
            .offset(x = 2.dp, y = (-1).dp)
        ) {
          Text(
            text = story.badgeText,
            fontFamily = FontFamily.SansSerif,
            fontSize = 8.5.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(4.dp))

    Text(
      text = story.authorName,
      fontFamily = FontFamily.SansSerif,
      fontSize = 11.5.sp,
      fontWeight = if (isUnseen) FontWeight.Bold else FontWeight.Medium,
      color = AppTextPrimary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      textAlign = TextAlign.Center
    )

    Text(
      text = if (story.isOwnStory) {
        if (hasCustomOwnStatus) "Actif" else "Ajouter"
      } else {
        story.neighborhood.substringBefore(",")
      },
      fontFamily = FontFamily.SansSerif,
      fontSize = 10.sp,
      fontWeight = FontWeight.Normal,
      color = AppTextSecondary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      textAlign = TextAlign.Center
    )
  }
}

/**
 * Visionneuse interactive de Story / Statut lorsqu'on clique sur un cercle de la barre de statuts.
 */
@Composable
fun ServiPlusStoryViewerDialog(
  stories: List<ServiPlusStoryItem>,
  currentIndex: Int,
  customOwnStatusText: String,
  onNavigateIndex: (Int) -> Unit,
  onPublishOwnStatus: (String) -> Unit,
  onExploreStoryOffer: (ServiPlusStoryItem) -> Unit,
  onDismiss: () -> Unit
) {
  val story = stories.getOrNull(currentIndex) ?: return
  var newStatusDraft by remember(story.id) { mutableStateOf(customOwnStatusText) }

  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = AppWhite,
    title = {
      Column(modifier = Modifier.fillMaxWidth()) {
        // Barre de progression segmentée style WhatsApp / Facebook en haut
        Row(
          horizontalArrangement = Arrangement.spacedBy(4.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
        ) {
          stories.forEachIndexed { idx, _ ->
            Box(
              modifier = Modifier
                .weight(1f)
                .height(3.5.dp)
                .clip(RoundedCornerShape(50))
                .background(if (idx <= currentIndex) AppPrimaryGreen else AppSearchBarBg)
            )
          }
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(AppHighlightBubble)
            ) {
              Icon(
                imageVector = story.icon,
                contentDescription = null,
                tint = AppPrimaryGreen,
                modifier = Modifier.size(22.dp)
              )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = story.authorName,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = AppTextPrimary
              )
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Filled.LocationOn,
                  contentDescription = null,
                  tint = AppBadgeRed,
                  modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                  text = "${story.neighborhood} • ${story.timeAgo}",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.5.sp,
                  color = AppTextSecondary
                )
              }
            }
          }

          IconButton(onClick = onDismiss) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = "Fermer le statut",
              tint = AppTextSecondary
            )
          }
        }
      }
    },
    text = {
      Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("story_viewer_dialog")
      ) {
        // Carte visuelle du statut
        Surface(
          shape = RoundedCornerShape(16.dp),
          color = AppHighlightBubble,
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(18.dp)
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(AppWhite)
            ) {
              Icon(
                imageVector = story.icon,
                contentDescription = null,
                tint = AppPrimaryGreen,
                modifier = Modifier.size(30.dp)
              )
            }

            if (story.badgeText != null) {
              Spacer(modifier = Modifier.height(8.dp))
              Surface(
                shape = RoundedCornerShape(50),
                color = AppPrimaryGreen
              ) {
                Text(
                  text = "Statut Vérifié • ${story.badgeText}",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 10.5.sp,
                  color = Color.White,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                )
              }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
              text = if (story.isOwnStory && customOwnStatusText.isNotBlank()) {
                customOwnStatusText
              } else {
                story.statusTitle
              },
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 15.5.sp,
              color = AppTextPrimary,
              textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
              text = story.statusSubtitle,
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.5.sp,
              color = AppTextSecondary,
              textAlign = TextAlign.Center
            )
          }
        }

        if (story.isOwnStory) {
          OutlinedTextField(
            value = newStatusDraft,
            onValueChange = { newStatusDraft = it },
            placeholder = {
              Text(
                text = "Écrivez votre statut ou annonce à Goma...",
                fontSize = 12.sp,
                color = AppTextSecondary
              )
            },
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("own_story_input")
          )
        }

        // Navigation Précédent / Suivant entre les stories
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          TextButton(
            onClick = { if (currentIndex > 0) onNavigateIndex(currentIndex - 1) },
            enabled = currentIndex > 0
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Statut précédent",
              tint = if (currentIndex > 0) AppTextPrimary else AppTextSecondary,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Précédent",
              color = if (currentIndex > 0) AppTextPrimary else AppTextSecondary,
              fontSize = 12.sp
            )
          }

          Text(
            text = "${currentIndex + 1} / ${stories.size}",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppTextSecondary
          )

          TextButton(
            onClick = { if (currentIndex < stories.size - 1) onNavigateIndex(currentIndex + 1) },
            enabled = currentIndex < stories.size - 1
          ) {
            Text(
              text = "Suivant",
              color = if (currentIndex < stories.size - 1) AppTextPrimary else AppTextSecondary,
              fontSize = 12.sp
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = "Statut suivant",
              tint = if (currentIndex < stories.size - 1) AppTextPrimary else AppTextSecondary,
              modifier = Modifier.size(16.dp)
            )
          }
        }
      }
    },
    confirmButton = {
      if (story.isOwnStory) {
        Button(
          onClick = {
            val statusToSave = newStatusDraft.trim().ifEmpty {
              "Disponible sur ServiPlus Goma pour vos commandes et services !"
            }
            onPublishOwnStatus(statusToSave)
            onDismiss()
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
        ) {
          Text(
            text = "Publier mon statut",
            color = Color.White,
            fontWeight = FontWeight.Bold
          )
        }
      } else {
        Button(
          onClick = {
            onExploreStoryOffer(story)
            onDismiss()
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
        ) {
          Text(
            text = "Voir l'offre à Goma",
            color = Color.White,
            fontWeight = FontWeight.Bold
          )
        }
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Fermer", color = AppTextSecondary, fontWeight = FontWeight.Medium)
      }
    }
  )
}
