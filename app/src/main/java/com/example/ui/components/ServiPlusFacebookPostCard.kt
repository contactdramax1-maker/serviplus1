package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.ElectricalServices
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.SentimentSatisfiedAlt
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.model.MarketplaceItem
import com.example.model.resolveProductVisualStyle
import com.example.ui.theme.AppBadgeRed
import com.example.ui.theme.AppHighlightBubble
import com.example.ui.theme.AppPrimaryGreen
import com.example.ui.theme.AppScreenBackground
import com.example.ui.theme.AppSearchBarBg
import com.example.ui.theme.AppSecondaryTeal
import com.example.ui.theme.AppSubtleDivider
import com.example.ui.theme.AppTextPrimary
import com.example.ui.theme.AppTextSecondary
import com.example.ui.theme.AppWhite
import com.example.ui.theme.LocalServiColors

/**
 * Modèle de réponse imbriquée à un commentaire style Facebook.
 */
data class FacebookCommentReplyData(
  val id: String,
  val author: String,
  val initials: String,
  val avatarColor: Color,
  val isVendor: Boolean = false,
  val text: String,
  val timeAgo: String,
  val likeCount: Int = 0,
  val isLiked: Boolean = false
)

/**
 * Modèle de commentaire principal style Facebook avec bulle, J'aime, Répondre et sous-réponses.
 */
data class FacebookCommentData(
  val id: String,
  val author: String,
  val initials: String,
  val avatarColor: Color,
  val isVendor: Boolean = false,
  val text: String,
  val timeAgo: String,
  val likeCount: Int = 0,
  val isLiked: Boolean = false,
  val replies: List<FacebookCommentReplyData> = emptyList()
)

/**
 * Produit avec interface de publication comme sur Facebook dans le fil :
 * - En-tête style Facebook (avatar vendeur, nom vérifié, localisation, temps, bouton options)
 * - Visuel produit avec BOUTONS FLOTTANTS :
 *   1. "Discuter" (contact direct vendeur avec icône messagerie)
 *   2. "Acheter" (ajouter au panier en vert #1BAC61 avec icône panier)
 * - Sur le bas :
 *   - Titre, description détaillée, prix et hashtags
 *   - Ligne de statistiques de réactions (likes, commentaires, partages)
 *   - Barre d'action avec les 4 boutons : Liker, Commenter, Favoris et Partager
 */
@Composable
fun FacebookProductPostCard(
  item: MarketplaceItem,
  onAddToCart: () -> Unit,
  onChatClick: (vendorName: String) -> Unit,
  onToggleDarkMode: (() -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  // États interactifs du post Facebook
  var isLiked by remember { mutableStateOf(false) }
  var likeCount by remember { mutableIntStateOf(148) }
  var isFavorited by remember { mutableStateOf(false) }
  var favoriteCount by remember { mutableIntStateOf(42) }
  var showCommentDialog by remember { mutableStateOf(false) }
  var showShareDialog by remember { mutableStateOf(false) }
  var showChatDialog by remember { mutableStateOf(false) }
  var showOptionsMenu by remember { mutableStateOf(false) }
  var showFullScreenPhoto by remember { mutableStateOf(false) }
  var buyConfirmationVisible by remember { mutableStateOf(false) }

  val comments = remember {
    mutableStateListOf(
      FacebookCommentData(
        id = "c1",
        author = "Amani Kivu",
        initials = "AK",
        avatarColor = Color(0xFF1877F2),
        isVendor = false,
        text = "Est-ce que l'onduleur supporte un petit frigo et la télé à Birere ?",
        timeAgo = "22 min",
        likeCount = 6,
        isLiked = false,
        replies = listOf(
          FacebookCommentReplyData(
            id = "r1",
            author = "Kivu Solaire & Énergie Goma",
            initials = "KS",
            avatarColor = Color(0xFF1BAC61),
            isVendor = true,
            text = "Bonjour Amani ! Oui, jusqu'à 250W en continu sans problème, avec garantie complète 2 ans à Goma.",
            timeAgo = "18 min",
            likeCount = 4,
            isLiked = true
          )
        )
      ),
      FacebookCommentData(
        id = "c2",
        author = "Bahati Jacques",
        initials = "BJ",
        avatarColor = Color(0xFF0E7490),
        isVendor = false,
        text = "Livraison aujourd'hui possible vers Himbi près du rond-point ?",
        timeAgo = "14 min",
        likeCount = 3,
        isLiked = false,
        replies = listOf(
          FacebookCommentReplyData(
            id = "r2",
            author = "Kivu Solaire & Énergie Goma",
            initials = "KS",
            avatarColor = Color(0xFF1BAC61),
            isVendor = true,
            text = "Oui Bahati, nos techniciens sont en tournée et livrent en 20 minutes avec installation gratuite.",
            timeAgo = "10 min",
            likeCount = 2,
            isLiked = false
          )
        )
      ),
      FacebookCommentData(
        id = "c3",
        author = "Clarisse Furaha",
        initials = "CF",
        avatarColor = Color(0xFF7C3AED),
        isVendor = false,
        text = "Très bon service ! J'ai acheté le mien la semaine passée à Katindo, ça tient toute la nuit.",
        timeAgo = "5 min",
        likeCount = 9,
        isLiked = true
      )
    )
  }

  val totalCommentsAndRepliesCount = comments.sumOf { 1 + it.replies.size }

  // Le Like et sa badge sont en couleur verte (#1BAC61 / AppPrimaryGreen)
  val likeColor = AppPrimaryGreen
  val isDark = LocalServiColors.current.isDark
  val productStyle = resolveProductVisualStyle(item, isDark)

  val favoriteColor by animateColorAsState(
    targetValue = if (isFavorited) AppBadgeRed else AppTextSecondary,
    label = "favorite_color"
  )

  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = modifier
      .fillMaxWidth()
      .testTag("facebook_product_post_${item.id}")
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {

      // ==========================================
      // 1. EN-TÊTE DU POST (Style Facebook)
      // ==========================================
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Avatar vendeur avec vraie couleur métier du produit (Jaune-Or Solaire)
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(42.dp)
            .clip(CircleShape)
            .background(productStyle.containerBg)
        ) {
          Icon(
            imageVector = productStyle.icon,
            contentDescription = "Vendeur Kivu Solaire",
            tint = productStyle.iconTint,
            modifier = Modifier.size(24.dp)
          )
        }

        Spacer(modifier = Modifier.width(10.dp))

        // Infos vendeur
        Column(modifier = Modifier.weight(1f)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "Kivu Solaire & Énergie Goma",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 13.5.sp,
              color = AppTextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
              imageVector = Icons.Filled.Verified,
              contentDescription = "Boutique certifiée",
              tint = AppPrimaryGreen,
              modifier = Modifier.size(15.dp)
            )
          }

          Text(
            text = "Sponsorisé • ${item.neighborhood} • Il y a 25 min • 🌍 Public",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            color = AppTextSecondary
          )
        }

        // Bouton menu 3 points (Facebook options)
        IconButton(
          onClick = { showOptionsMenu = true },
          modifier = Modifier.size(32.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.MoreHoriz,
            contentDescription = "Options du post",
            tint = AppTextSecondary
          )
        }
      }

      // ==========================================
      // 2. ZONE VISUELLE AVEC BOUTONS FLOTTANTS (Toucher la photo -> Affichage en grand comme sur Facebook)
      // ==========================================
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(210.dp)
          .padding(horizontal = 12.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(AppSearchBarBg)
          .clickable { showFullScreenPhoto = true }
          .testTag("facebook_post_photo_${item.id}")
      ) {
        // Illustration graphique vectorielle du produit (Kit Solaire Goma)
        FacebookProductGraphicIllustration(
          modifier = Modifier.fillMaxSize()
        )

        // Badge Promo en haut à gauche en couleur verte (#1BAC61)
        Surface(
          shape = RoundedCornerShape(50),
          color = AppPrimaryGreen,
          modifier = Modifier
            .align(Alignment.TopStart)
            .padding(10.dp)
        ) {
          Text(
            text = "⚡ VENTE FLASH GOMA -19%",
            fontFamily = FontFamily.SansSerif,
            fontSize = 9.5.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
          )
        }

        // Badge Prix en haut à droite
        Surface(
          shape = RoundedCornerShape(50),
          color = Color(0xCC000000),
          modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(10.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
          ) {
            Text(
              text = "$${String.format("%.2f", item.priceUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 13.sp,
              color = Color.White
            )
            if (item.oldPriceUsd != null) {
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "$${String.format("%.2f", item.oldPriceUsd)}",
                fontFamily = FontFamily.SansSerif,
                fontSize = 10.sp,
                color = Color(0xFFD1D7DB),
                textDecoration = TextDecoration.LineThrough
              )
            }
          }
        }

        // ----------------------------------------------------
        // BOUTONS FLOTTANTS : "DISCUTER" ET "ACHETER"
        // ----------------------------------------------------
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(10.dp)
        ) {
          // Bouton flottant DISCUTER
          Surface(
            onClick = {
              showChatDialog = true
              onChatClick("Kivu Solaire & Énergie Goma")
            },
            shape = RoundedCornerShape(24.dp),
            color = AppWhite,
            shadowElevation = 5.dp,
            border = BorderStroke(1.dp, AppSubtleDivider),
            modifier = Modifier.testTag("floating_button_discuter_${item.id}")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp)
            ) {
              MessengerWaveBubbleIcon(
                tint = AppPrimaryGreen,
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(5.dp))
              Text(
                text = "Discuter",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.5.sp,
                color = AppTextPrimary
              )
            }
          }

          // Bouton flottant COMMANDER
          Surface(
            onClick = {
              onAddToCart()
              buyConfirmationVisible = true
            },
            shape = RoundedCornerShape(24.dp),
            color = AppPrimaryGreen,
            shadowElevation = 5.dp,
            modifier = Modifier.testTag("floating_button_acheter_${item.id}")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.ShoppingCart,
                contentDescription = "Commander le produit",
                tint = Color.White,
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(5.dp))
              Text(
                text = "Commander",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.5.sp,
                color = Color.White
              )
            }
          }
        }

        // Notification visuelle d'ajout au panier flottaire temporaire
        if (buyConfirmationVisible) {
          Surface(
            shape = RoundedCornerShape(50),
            color = AppPrimaryGreen,
            shadowElevation = 6.dp,
            modifier = Modifier.align(Alignment.Center)
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.CheckCircle,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Ajouté au panier !",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = Color.White
              )
            }
          }
        }
      }

      // ==========================================
      // 3. BAS DU POST : DESCRIPTION & PRIX
      // ==========================================
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 14.dp, end = 14.dp, top = 10.dp, bottom = 8.dp)
      ) {
        Text(
          text = item.title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 14.5.sp,
          color = AppTextPrimary
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = "⚡ Arrivage spécial direct à Goma ! Solution complète anti-délestage pour maison et commerce. Alimente TV, ventilateur, éclairage LED, Wi-Fi et recharge rapide téléphones. Garantie 2 ans avec techniciens certifiés et livraison offerte aujourd'hui à Himbi, Katindo, Les Volcans, Birere et Majengo.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.5.sp,
          color = AppTextSecondary,
          lineHeight = 17.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = "#Goma #NordKivu #KivuSolaire #OffreSpeciale #ServiPlusMarket",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Medium,
          fontSize = 11.5.sp,
          color = AppSecondaryTeal
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Ligne des réactions et statistiques (style Facebook)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Badge de réaction Like en vert (#1BAC61)
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(19.dp)
                .clip(CircleShape)
                .background(AppPrimaryGreen)
            ) {
              Icon(
                imageVector = Icons.Filled.ThumbUp,
                contentDescription = "J'aime",
                tint = Color.White,
                modifier = Modifier.size(11.dp)
              )
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "$likeCount",
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.sp,
              fontWeight = if (isLiked) FontWeight.Bold else FontWeight.Normal,
              color = if (isLiked) AppPrimaryGreen else AppTextSecondary
            )
          }

          // Compteurs de commentaires, favoris et partages (cliquable pour ouvrir les commentaires Facebook)
          Text(
            text = "$totalCommentsAndRepliesCount comm. • $favoriteCount favoris • 19 partages",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            color = AppTextSecondary,
            modifier = Modifier.clickable { showCommentDialog = true }
          )
        }
      }

      HorizontalDivider(
        color = AppSubtleDivider,
        thickness = 0.8.dp,
        modifier = Modifier.padding(horizontal = 14.dp)
      )

      // ==========================================
      // 4. LES BOUTONS : LIKER, COMMENTER, FAVORIS, PARTAGER
      // ==========================================
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 4.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
      ) {
        // 1. BOUTON LIKER (en bleu #1877F2 uniquement)
        FacebookActionButton(
          icon = Icons.Filled.ThumbUp,
          label = if (isLiked) "J'aime" else "Liker",
          tint = likeColor,
          testTag = "fb_button_like_${item.id}",
          onClick = {
            isLiked = !isLiked
            likeCount += if (isLiked) 1 else -1
          },
          modifier = Modifier.weight(1f)
        )

        // 2. BOUTON COMMENTER
        FacebookActionButton(
          icon = Icons.Outlined.ChatBubbleOutline,
          label = "Commenter",
          tint = AppTextSecondary,
          testTag = "fb_button_comment_${item.id}",
          onClick = { showCommentDialog = true },
          modifier = Modifier.weight(1f)
        )

        // 3. BOUTON FAVORIS (à côté de Commenter, près de Partager)
        FacebookActionButton(
          icon = if (isFavorited) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
          label = "Favoris",
          tint = favoriteColor,
          testTag = "fb_button_favorite_${item.id}",
          onClick = {
            isFavorited = !isFavorited
            favoriteCount += if (isFavorited) 1 else -1
          },
          modifier = Modifier.weight(1f)
        )

        // 4. BOUTON PARTAGER
        FacebookActionButton(
          icon = Icons.Outlined.Share,
          label = "Partager",
          tint = AppTextSecondary,
          testTag = "fb_button_share_${item.id}",
          onClick = { showShareDialog = true },
          modifier = Modifier.weight(1f)
        )
      }
    }
  }

  // ==========================================
  // DIALOGUES D'INTERACTION (Commenter, Partager, Discuter)
  // ==========================================

  // Visionneuse Photo Plein Écran (style Facebook) quand on touche la photo dans le fil
  if (showFullScreenPhoto) {
    FacebookFullScreenPhotoViewerDialog(
      item = item,
      isLiked = isLiked,
      likeCount = likeCount,
      isFavorited = isFavorited,
      favoriteCount = favoriteCount,
      commentCount = totalCommentsAndRepliesCount,
      onToggleLike = {
        isLiked = !isLiked
        likeCount += if (isLiked) 1 else -1
      },
      onOpenComments = {
        showCommentDialog = true
      },
      onToggleFavorite = {
        isFavorited = !isFavorited
        favoriteCount += if (isFavorited) 1 else -1
      },
      onOpenShare = {
        showShareDialog = true
      },
      onAddToCart = onAddToCart,
      onChatClick = {
        showChatDialog = true
        onChatClick("Kivu Solaire & Énergie Goma")
      },
      onToggleDarkMode = onToggleDarkMode,
      onDismiss = { showFullScreenPhoto = false }
    )
  }

  // Feuille de commentaires style Facebook (avec avatars, bulles, J'aime, Répondre, filtre et champ en bas)
  if (showCommentDialog) {
    FacebookCommentModalDialog(
      postLikeCount = likeCount,
      isPostLiked = isLiked,
      onTogglePostLike = {
        isLiked = !isLiked
        likeCount += if (isLiked) 1 else -1
      },
      comments = comments,
      onToggleCommentLike = { commentId ->
        val index = comments.indexOfFirst { it.id == commentId }
        if (index != -1) {
          val current = comments[index]
          val newLiked = !current.isLiked
          comments[index] = current.copy(
            isLiked = newLiked,
            likeCount = (current.likeCount + if (newLiked) 1 else -1).coerceAtLeast(0)
          )
        }
      },
      onToggleReplyLike = { commentId, replyId ->
        val index = comments.indexOfFirst { it.id == commentId }
        if (index != -1) {
          val current = comments[index]
          val updatedReplies = current.replies.map { reply ->
            if (reply.id == replyId) {
              val newLiked = !reply.isLiked
              reply.copy(
                isLiked = newLiked,
                likeCount = (reply.likeCount + if (newLiked) 1 else -1).coerceAtLeast(0)
              )
            } else {
              reply
            }
          }
          comments[index] = current.copy(replies = updatedReplies)
        }
      },
      onAddComment = { newCommentText, replyToCommentId ->
        if (replyToCommentId != null) {
          val index = comments.indexOfFirst { it.id == replyToCommentId }
          if (index != -1) {
            val current = comments[index]
            val newReply = FacebookCommentReplyData(
              id = "r_${System.currentTimeMillis()}",
              author = "Vous (Client Goma)",
              initials = "VG",
              avatarColor = Color(0xFF1BAC61),
              isVendor = false,
              text = newCommentText,
              timeAgo = "À l'instant",
              likeCount = 0,
              isLiked = false
            )
            comments[index] = current.copy(replies = current.replies + newReply)
          }
        } else {
          comments.add(
            FacebookCommentData(
              id = "c_${System.currentTimeMillis()}",
              author = "Vous (Client Goma)",
              initials = "VG",
              avatarColor = Color(0xFF1BAC61),
              isVendor = false,
              text = newCommentText,
              timeAgo = "À l'instant",
              likeCount = 0,
              isLiked = false
            )
          )
        }
      },
      onDismiss = { showCommentDialog = false }
    )
  }

  // Boîte de dialogue "Partager"
  if (showShareDialog) {
    FacebookShareModalDialog(
      productTitle = item.title,
      price = item.priceUsd,
      onDismiss = { showShareDialog = false }
    )
  }

  // Boîte de dialogue "Discuter" (contact rapide avec le vendeur)
  if (showChatDialog) {
    FacebookChatModalDialog(
      vendorName = "Kivu Solaire & Énergie Goma",
      productTitle = item.title,
      onSendMessage = {
        showChatDialog = false
      },
      onDismiss = { showChatDialog = false }
    )
  }

  // Menu d'options 3 points
  if (showOptionsMenu) {
    AlertDialog(
      onDismissRequest = { showOptionsMenu = false },
      containerColor = AppWhite,
      title = {
        Text("Options du produit", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AppTextPrimary)
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text("• Enregistrer la publication dans les favoris", fontSize = 13.sp, color = AppTextSecondary)
          Text("• Signaler une information incorrecte à Goma", fontSize = 13.sp, color = AppTextSecondary)
          Text("• Afficher tous les produits de Kivu Solaire", fontSize = 13.sp, color = AppTextSecondary)
        }
      },
      confirmButton = {
        TextButton(onClick = { showOptionsMenu = false }) {
          Text("OK", color = AppPrimaryGreen, fontWeight = FontWeight.Bold)
        }
      }
    )
  }
}

/**
 * Visionneuse plein écran style Facebook lorsqu'on touche la photo du produit dans le fil :
 * - S'adapte intégralement au thème actif (Mode Clair ou Mode Sombre)
 * - AUCUN bouton Zoom / Agrandi affiché
 * - La photo elle-même est directement zoomable tactilement (pincement à 2 doigts + double-tap sur l'image + déplacement)
 * - Panneau inférieur avec titre, description, boutons "Discuter" / "Acheter" et barre Liker (bleu) / Commenter / Favoris / Partager
 */
@Composable
private fun FacebookFullScreenPhotoViewerDialog(
  item: MarketplaceItem,
  isLiked: Boolean,
  likeCount: Int,
  isFavorited: Boolean,
  favoriteCount: Int,
  commentCount: Int,
  onToggleLike: () -> Unit,
  onOpenComments: () -> Unit,
  onToggleFavorite: () -> Unit,
  onOpenShare: () -> Unit,
  onAddToCart: () -> Unit,
  onChatClick: () -> Unit,
  onToggleDarkMode: (() -> Unit)? = null,
  onDismiss: () -> Unit
) {
  val isDark = LocalServiColors.current.isDark

  // État du zoom tactile direct sur la photo (pincement à 2 doigts et double-clic sur la photo, sans bouton zoom)
  var zoomScale by remember { mutableFloatStateOf(1f) }
  var panOffset by remember { mutableStateOf(Offset.Zero) }

  val animatedScale by animateFloatAsState(
    targetValue = zoomScale,
    animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
    label = "photo_gesture_zoom_scale"
  )

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(AppScreenBackground)
        .windowInsetsPadding(WindowInsets.statusBars)
        .windowInsetsPadding(WindowInsets.navigationBars)
        .testTag("facebook_fullscreen_photo_viewer")
    ) {
      Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
      ) {
        // 1. Barre supérieure de la visionneuse (sans aucun bouton Zoom/Agrandi)
        Surface(
          color = AppWhite,
          shadowElevation = 2.dp,
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              IconButton(
                onClick = onDismiss,
                modifier = Modifier
                  .size(40.dp)
                  .clip(CircleShape)
                  .background(AppSearchBarBg)
                  .testTag("fullscreen_photo_close_button")
              ) {
                Icon(
                  imageVector = Icons.Filled.Close,
                  contentDescription = "Fermer la photo",
                  tint = AppTextPrimary
                )
              }
              Spacer(modifier = Modifier.width(10.dp))
              Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Text(
                    text = "Kivu Solaire & Énergie Goma",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = AppTextPrimary
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Icon(
                    imageVector = Icons.Filled.Verified,
                    contentDescription = null,
                    tint = AppPrimaryGreen,
                    modifier = Modifier.size(15.dp)
                  )
                }
                Text(
                  text = "${item.neighborhood} • Pincez ou touchez 2× la photo pour zoomer",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.sp,
                  color = AppTextSecondary
                )
              }
            }

            if (onToggleDarkMode != null) {
              IconButton(
                onClick = onToggleDarkMode,
                modifier = Modifier
                  .size(38.dp)
                  .clip(CircleShape)
                  .background(AppSearchBarBg)
                  .testTag("fullscreen_photo_theme_toggle")
              ) {
                Icon(
                  imageVector = if (isDark) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                  contentDescription = if (isDark) "Passer en mode clair" else "Passer en mode sombre",
                  tint = AppTextPrimary,
                  modifier = Modifier.size(20.dp)
                )
              }
            }
          }
        }

        // 2. Photo du produit en grand format au centre — ZOOMABLE par pincement et double-tap (sans bouton zoom)
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .fillMaxWidth()
            .weight(1f)
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(AppSearchBarBg)
            .pointerInput(Unit) {
              detectTapGestures(
                onDoubleTap = {
                  if (zoomScale > 1.05f) {
                    zoomScale = 1f
                    panOffset = Offset.Zero
                  } else {
                    zoomScale = 2.25f
                  }
                }
              )
            }
            .pointerInput(Unit) {
              detectTransformGestures { _, pan, zoom, _ ->
                val newScale = (zoomScale * zoom).coerceIn(1f, 3.5f)
                zoomScale = newScale
                if (newScale > 1f) {
                  val maxPanX = (newScale - 1f) * 320f
                  val maxPanY = (newScale - 1f) * 320f
                  panOffset = Offset(
                    x = (panOffset.x + pan.x).coerceIn(-maxPanX, maxPanX),
                    y = (panOffset.y + pan.y).coerceIn(-maxPanY, maxPanY)
                  )
                } else {
                  panOffset = Offset.Zero
                }
              }
            }
            .testTag("fullscreen_zoomable_photo_area")
        ) {
          FacebookProductGraphicIllustration(
            modifier = Modifier
              .fillMaxWidth()
              .height(350.dp)
              .graphicsLayer(
                scaleX = animatedScale,
                scaleY = animatedScale,
                translationX = panOffset.x,
                translationY = panOffset.y
              )
          )

          // Badge Promo en vert (#1BAC61) et Prix sur la vue grand format
          Surface(
            shape = RoundedCornerShape(50),
            color = AppPrimaryGreen,
            modifier = Modifier
              .align(Alignment.TopStart)
              .padding(14.dp)
          ) {
            Text(
              text = "⚡ VENTE FLASH GOMA -19%",
              fontFamily = FontFamily.SansSerif,
              fontSize = 10.5.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
          }

          Surface(
            shape = RoundedCornerShape(50),
            color = Color(0xCC000000),
            modifier = Modifier
              .align(Alignment.TopEnd)
              .padding(14.dp)
          ) {
            Text(
              text = "$${String.format("%.2f", item.priceUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 15.sp,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
            )
          }
        }

        // 3. Pied de page adapté au thème (Mode Clair ou Mode Sombre) avec description, boutons Discuter/Acheter et barre de réactions
        Surface(
          color = AppWhite,
          shadowElevation = 6.dp,
          shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 12.dp)
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = item.title,
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 15.sp,
                  color = AppTextPrimary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
                Text(
                  text = "Garantie 2 ans • Livraison gratuite à Goma",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  color = AppTextSecondary
                )
              }

              Spacer(modifier = Modifier.width(8.dp))

              Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                  onClick = onChatClick,
                  shape = RoundedCornerShape(20.dp),
                  color = AppSearchBarBg,
                  border = BorderStroke(1.dp, AppSubtleDivider)
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp)
                  ) {
                    MessengerWaveBubbleIcon(
                      tint = AppPrimaryGreen,
                      modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      text = "Discuter",
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                      color = AppTextPrimary
                    )
                  }
                }

                Surface(
                  onClick = onAddToCart,
                  shape = RoundedCornerShape(20.dp),
                  color = AppPrimaryGreen
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                  ) {
                    Icon(
                      imageVector = Icons.Filled.ShoppingCart,
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      text = "Commander",
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color.White
                    )
                  }
                }
              }
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = AppSubtleDivider, thickness = 0.7.dp)
            Spacer(modifier = Modifier.height(4.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceAround,
              verticalAlignment = Alignment.CenterVertically
            ) {
              FacebookActionButton(
                icon = Icons.Filled.ThumbUp,
                label = "Liker ($likeCount)",
                tint = AppPrimaryGreen,
                testTag = "fullscreen_fb_like",
                onClick = onToggleLike,
                modifier = Modifier.weight(1f)
              )
              FacebookActionButton(
                icon = Icons.Outlined.ChatBubbleOutline,
                label = "Comm. ($commentCount)",
                tint = AppTextSecondary,
                testTag = "fullscreen_fb_comment",
                onClick = onOpenComments,
                modifier = Modifier.weight(1f)
              )
              FacebookActionButton(
                icon = if (isFavorited) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                label = "Favoris ($favoriteCount)",
                tint = if (isFavorited) AppBadgeRed else AppTextSecondary,
                testTag = "fullscreen_fb_favorite",
                onClick = onToggleFavorite,
                modifier = Modifier.weight(1f)
              )
              FacebookActionButton(
                icon = Icons.Outlined.Share,
                label = "Partager",
                tint = AppTextSecondary,
                testTag = "fullscreen_fb_share",
                onClick = onOpenShare,
                modifier = Modifier.weight(1f)
              )
            }
          }
        }
      }
    }
  }
}

/**
 * Bouton d'action individuel style Facebook (Liker / Commenter / Favoris / Partager).
 */
@Composable
private fun FacebookActionButton(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
  tint: Color,
  testTag: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Row(
    horizontalArrangement = Arrangement.Center,
    verticalAlignment = Alignment.CenterVertically,
    modifier = modifier
      .clip(RoundedCornerShape(8.dp))
      .clickable(onClick = onClick)
      .padding(vertical = 10.dp)
      .testTag(testTag)
  ) {
    Icon(
      imageVector = icon,
      contentDescription = label,
      tint = tint,
      modifier = Modifier.size(16.dp)
    )
    Spacer(modifier = Modifier.width(4.dp))
    Text(
      text = label,
      fontFamily = FontFamily.SansSerif,
      fontSize = 11.5.sp,
      fontWeight = FontWeight.SemiBold,
      color = tint,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis
    )
  }
}

/**
 * Illustration vectorielle dessinée en Canvas pour le Kit Solaire Hybride (visuel produit attractif).
 */
@Composable
private fun FacebookProductGraphicIllustration(
  modifier: Modifier = Modifier
) {
  val isDark = com.example.ui.theme.LocalServiColors.current.isDark
  val containerBg = if (isDark) Color(0xFF1D2B34) else Color(0xFFF3F6F4)

  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

    // Fond doux avec couleur adaptée au thème
    drawRoundRect(
      color = containerBg,
      topLeft = Offset.Zero,
      size = size,
      cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx())
    )

    // Rayons solaires décoratifs en haut à droite
    val sunCenter = Offset(w * 0.82f, h * 0.28f)
    drawCircle(
      color = Color(0xFFFFE082).copy(alpha = 0.5f),
      radius = w * 0.14f,
      center = sunCenter
    )
    drawCircle(
      color = Color(0xFFFFB300),
      radius = w * 0.07f,
      center = sunCenter
    )

    // Panneau Solaire principal
    val panelLeft = w * 0.12f
    val panelTop = h * 0.22f
    val panelWidth = w * 0.44f
    val panelHeight = h * 0.58f

    drawRoundRect(
      color = Color(0xFF1E293B),
      topLeft = Offset(panelLeft, panelTop),
      size = Size(panelWidth, panelHeight),
      cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
    )

    // Cadre alu du panneau
    drawRoundRect(
      color = Color(0xFF94A3B8),
      topLeft = Offset(panelLeft, panelTop),
      size = Size(panelWidth, panelHeight),
      cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx()),
      style = Stroke(width = 3.dp.toPx())
    )

    // Cellules photovoltaïques (lignes bleues intérieures)
    val cols = 3
    val rows = 4
    val cellW = panelWidth / cols
    val cellH = panelHeight / rows

    for (c in 0 until cols) {
      for (r in 0 until rows) {
        drawRoundRect(
          color = Color(0xFF0284C7).copy(alpha = 0.85f),
          topLeft = Offset(panelLeft + c * cellW + 2.dp.toPx(), panelTop + r * cellH + 2.dp.toPx()),
          size = Size(cellW - 4.dp.toPx(), cellH - 4.dp.toPx()),
          cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
        )
      }
    }

    // Onduleur hybride & batterie station à droite
    val inverterLeft = w * 0.60f
    val inverterTop = h * 0.40f
    val inverterWidth = w * 0.28f
    val inverterHeight = h * 0.44f

    drawRoundRect(
      color = AppPrimaryGreen,
      topLeft = Offset(inverterLeft, inverterTop),
      size = Size(inverterWidth, inverterHeight),
      cornerRadius = CornerRadius(8.dp.toPx(), 8.dp.toPx())
    )

    // Écran LCD de l'onduleur (indicateur de charge)
    drawRoundRect(
      color = Color(0xFF0F172A),
      topLeft = Offset(inverterLeft + inverterWidth * 0.15f, inverterTop + inverterHeight * 0.16f),
      size = Size(inverterWidth * 0.70f, inverterHeight * 0.26f),
      cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
    )

    // Barre verte active sur LCD
    drawRoundRect(
      color = Color(0xFF22C55E),
      topLeft = Offset(inverterLeft + inverterWidth * 0.22f, inverterTop + inverterHeight * 0.22f),
      size = Size(inverterWidth * 0.45f, inverterHeight * 0.12f),
      cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
    )

    // Câble d'interconnexion panneau -> station
    drawLine(
      color = Color(0xFF475569),
      start = Offset(panelLeft + panelWidth, panelTop + panelHeight * 0.75f),
      end = Offset(inverterLeft, inverterTop + inverterHeight * 0.75f),
      strokeWidth = 3.dp.toPx(),
      cap = StrokeCap.Round
    )
  }
}

/**
 * Feuille de commentaires complète style Facebook (Bottom Sheet plein écran 90%) :
 * - Poignée supérieure de glissement (drag handle)
 * - En-tête des réactions Facebook (icône J'aime bleue #1877F2 + nombre de mentions J'aime + bouton J'aime rapide)
 * - Sélecteur de tri ("Les plus pertinents ▾" / "Plus récents ▾")
 * - Fil de commentaires avec :
 *   - Avatar circulaire à gauche
 *   - Bulle de commentaire arrondie avec nom de l'auteur, badge "Auteur" vérifié pour le vendeur et texte
 *   - Petit compteur de "J'aime" bleu flottant sur le coin inférieur droit de la bulle
 *   - Ligne d'actions sous la bulle : Temps ("22 min") • "J'aime" (devient bleu #1877F2) • "Répondre"
 *   - Réponses imbriquées indentées comme sur Facebook
 * - Barre de saisie collée en bas avec avatar utilisateur, zone arrondie "Écrire un commentaire public...", icônes appareil photo/émoji et bouton d'envoi
 */
@Composable
private fun FacebookCommentModalDialog(
  postLikeCount: Int,
  isPostLiked: Boolean,
  onTogglePostLike: () -> Unit,
  comments: List<FacebookCommentData>,
  onToggleCommentLike: (commentId: String) -> Unit,
  onToggleReplyLike: (commentId: String, replyId: String) -> Unit,
  onAddComment: (text: String, replyToCommentId: String?) -> Unit,
  onDismiss: () -> Unit
) {
  var newCommentText by remember { mutableStateOf("") }
  var replyingToComment by remember { mutableStateOf<FacebookCommentData?>(null) }
  var sortMostRelevant by remember { mutableStateOf(true) }

  val displayedComments = if (sortMostRelevant) {
    comments
  } else {
    comments.reversed()
  }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Box(
      contentAlignment = Alignment.BottomCenter,
      modifier = Modifier
        .fillMaxSize()
        .background(Color.Black.copy(alpha = 0.45f))
        .clickable(onClick = onDismiss)
        .windowInsetsPadding(WindowInsets.statusBars)
        .windowInsetsPadding(WindowInsets.navigationBars)
        .imePadding()
        .testTag("facebook_comments_sheet")
    ) {
      Surface(
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        color = AppWhite,
        shadowElevation = 12.dp,
        modifier = Modifier
          .fillMaxWidth()
          .fillMaxHeight(0.88f)
          .clickable(enabled = false) {}
      ) {
        Column(modifier = Modifier.fillMaxSize()) {
          // 1. Poignée supérieure style BottomSheet Facebook
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .fillMaxWidth()
              .padding(top = 10.dp, bottom = 6.dp)
          ) {
            Box(
              modifier = Modifier
                .width(42.dp)
                .height(4.5.dp)
                .clip(RoundedCornerShape(50))
                .background(AppSubtleDivider)
            )
          }

          // 2. En-tête Facebook : Compteur de mentions J'aime en bleu + bouton J'aime rapide + Fermer
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                  .size(22.dp)
                  .clip(CircleShape)
                  .background(AppPrimaryGreen)
              ) {
                Icon(
                  imageVector = Icons.Filled.ThumbUp,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(13.dp)
                )
              }
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "$postLikeCount personnes aiment ça >",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 13.5.sp,
                color = AppTextPrimary
              )
            }

            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              IconButton(
                onClick = onTogglePostLike,
                modifier = Modifier.size(34.dp)
              ) {
                Icon(
                  imageVector = if (isPostLiked) Icons.Filled.ThumbUp else Icons.Outlined.ThumbUp,
                  contentDescription = "J'aime la publication",
                  tint = AppPrimaryGreen,
                  modifier = Modifier.size(20.dp)
                )
              }

              IconButton(
                onClick = onDismiss,
                modifier = Modifier
                  .size(34.dp)
                  .clip(CircleShape)
                  .background(AppSearchBarBg)
                  .testTag("facebook_comments_close_button")
              ) {
                Icon(
                  imageVector = Icons.Filled.Close,
                  contentDescription = "Fermer les commentaires",
                  tint = AppTextPrimary,
                  modifier = Modifier.size(18.dp)
                )
              }
            }
          }

          HorizontalDivider(color = AppSubtleDivider, thickness = 0.7.dp)

          // 3. Sélecteur de filtre style Facebook ("Les plus pertinents ▾")
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .clickable { sortMostRelevant = !sortMostRelevant }
              .padding(horizontal = 16.dp, vertical = 10.dp)
          ) {
            Text(
              text = if (sortMostRelevant) "Les plus pertinents" else "Plus récents",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              color = AppTextPrimary
            )
            Spacer(modifier = Modifier.width(4.dp))
            Icon(
              imageVector = Icons.Filled.KeyboardArrowDown,
              contentDescription = null,
              tint = AppTextPrimary,
              modifier = Modifier.size(18.dp)
            )
          }

          // 4. Liste déroulante des commentaires et sous-réponses style Facebook
          LazyColumn(
            modifier = Modifier
              .fillMaxWidth()
              .weight(1f),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
          ) {
            items(displayedComments, key = { it.id }) { comment ->
              FacebookSingleCommentThread(
                comment = comment,
                onLikeComment = { onToggleCommentLike(comment.id) },
                onReplyToComment = { replyingToComment = comment },
                onLikeReply = { replyId -> onToggleReplyLike(comment.id, replyId) }
              )
            }
          }

          HorizontalDivider(color = AppSubtleDivider, thickness = 0.8.dp)

          // 5. Bandeau "Réponse à ..." si l'utilisateur a cliqué sur "Répondre"
          if (replyingToComment != null) {
            Surface(
              color = AppSearchBarBg,
              modifier = Modifier.fillMaxWidth()
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(
                  text = "Réponse à ${replyingToComment?.author}",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Medium,
                  color = AppTextSecondary
                )
                Text(
                  text = "Annuler",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = AppPrimaryGreen,
                  modifier = Modifier.clickable { replyingToComment = null }
                )
              }
            }
          }

          // 6. Barre de saisie de commentaire style Facebook en bas
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .background(AppWhite)
              .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            // Avatar de l'utilisateur connecté
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(AppPrimaryGreen)
            ) {
              Text(
                text = "VG",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = Color.White
              )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Bulle de saisie arrondie style Facebook
            Surface(
              shape = RoundedCornerShape(24.dp),
              color = AppSearchBarBg,
              border = BorderStroke(0.8.dp, AppSubtleDivider),
              modifier = Modifier.weight(1f)
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
              ) {
                Box(modifier = Modifier.weight(1f)) {
                  if (newCommentText.isEmpty()) {
                    Text(
                      text = if (replyingToComment != null) {
                        "Répondre à ${replyingToComment?.author}..."
                      } else {
                        "Écrire un commentaire public..."
                      },
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 13.sp,
                      color = AppTextSecondary
                    )
                  }
                  BasicTextField(
                    value = newCommentText,
                    onValueChange = { newCommentText = it },
                    singleLine = true,
                    textStyle = TextStyle(
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 13.5.sp,
                      color = AppTextPrimary
                    ),
                    cursorBrush = SolidColor(AppPrimaryGreen),
                    modifier = Modifier
                      .fillMaxWidth()
                      .testTag("facebook_comment_input")
                  )
                }

                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                  imageVector = Icons.Outlined.CameraAlt,
                  contentDescription = null,
                  tint = AppTextSecondary,
                  modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                  imageVector = Icons.Outlined.SentimentSatisfiedAlt,
                  contentDescription = null,
                  tint = AppTextSecondary,
                  modifier = Modifier.size(18.dp)
                )
              }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Bouton d'envoi en vert (#1BAC61) quand actif
            IconButton(
              onClick = {
                if (newCommentText.isNotBlank()) {
                  onAddComment(newCommentText.trim(), replyingToComment?.id)
                  newCommentText = ""
                  replyingToComment = null
                }
              },
              modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(
                  if (newCommentText.isNotBlank()) AppPrimaryGreen else AppSearchBarBg
                )
                .testTag("facebook_comment_send_button")
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "Publier le commentaire",
                tint = if (newCommentText.isNotBlank()) Color.White else AppTextSecondary,
                modifier = Modifier.size(18.dp)
              )
            }
          }
        }
      }
    }
  }
}

/**
 * Un commentaire Facebook individuel avec son avatar, sa bulle arrondie, sa ligne "Temps • J'aime • Répondre"
 * et ses réponses imbriquées.
 */
@Composable
private fun FacebookSingleCommentThread(
  comment: FacebookCommentData,
  onLikeComment: () -> Unit,
  onReplyToComment: () -> Unit,
  onLikeReply: (replyId: String) -> Unit
) {
  Column(modifier = Modifier.fillMaxWidth()) {
    Row(
      verticalAlignment = Alignment.Top,
      modifier = Modifier.fillMaxWidth()
    ) {
      // Avatar circulaire de l'auteur du commentaire
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(36.dp)
          .clip(CircleShape)
          .background(comment.avatarColor)
      ) {
        Text(
          text = comment.initials,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 12.sp,
          color = Color.White
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      Column(modifier = Modifier.weight(1f)) {
        // Bulle de commentaire Facebook avec badge de J'aime flottant
        Box {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = AppSearchBarBg
          ) {
            Column(
              modifier = Modifier.padding(
                start = 12.dp,
                end = 12.dp,
                top = 8.dp,
                bottom = 9.dp
              )
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = comment.author,
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.5.sp,
                  color = AppTextPrimary
                )
                if (comment.isVendor) {
                  Spacer(modifier = Modifier.width(4.dp))
                  Icon(
                    imageVector = Icons.Filled.Verified,
                    contentDescription = "Auteur vérifié",
                    tint = AppPrimaryGreen,
                    modifier = Modifier.size(13.dp)
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Surface(
                    shape = RoundedCornerShape(4.dp),
                    color = AppPrimaryGreen.copy(alpha = 0.14f)
                  ) {
                    Text(
                      text = "Auteur",
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = 9.5.sp,
                      color = AppPrimaryGreen,
                      modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                    )
                  }
                }
              }

              Spacer(modifier = Modifier.height(2.dp))

              Text(
                text = comment.text,
                fontFamily = FontFamily.SansSerif,
                fontSize = 13.sp,
                color = AppTextPrimary,
                lineHeight = 17.sp
              )
            }
          }

          // Petit compteur vert de mentions J'aime sur la bulle
          if (comment.likeCount > 0) {
            Surface(
              shape = RoundedCornerShape(50),
              color = AppWhite,
              shadowElevation = 2.dp,
              border = BorderStroke(0.5.dp, AppSubtleDivider),
              modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 4.dp)
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
              ) {
                Box(
                  contentAlignment = Alignment.Center,
                  modifier = Modifier
                    .size(13.dp)
                    .clip(CircleShape)
                    .background(AppPrimaryGreen)
                ) {
                  Icon(
                    imageVector = Icons.Filled.ThumbUp,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(8.dp)
                  )
                }
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                  text = "${comment.likeCount}",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = AppTextSecondary
                )
              }
            }
          }
        }

        // Ligne d'actions sous la bulle : Temps • J'aime • Répondre
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(14.dp),
          modifier = Modifier.padding(start = 10.dp, top = 4.dp)
        ) {
          Text(
            text = comment.timeAgo,
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppTextSecondary
          )
          Text(
            text = "J'aime",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = if (comment.isLiked) AppPrimaryGreen else AppTextSecondary,
            modifier = Modifier.clickable(onClick = onLikeComment)
          )
          Text(
            text = "Répondre",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = AppTextSecondary,
            modifier = Modifier.clickable(onClick = onReplyToComment)
          )
        }

        // Réponses imbriquées style Facebook
        if (comment.replies.isNotEmpty()) {
          Spacer(modifier = Modifier.height(8.dp))
          Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(start = 6.dp)
          ) {
            comment.replies.forEach { reply ->
              Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
              ) {
                Box(
                  contentAlignment = Alignment.Center,
                  modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(reply.avatarColor)
                ) {
                  Text(
                    text = reply.initials,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    color = Color.White
                  )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                  Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = AppSearchBarBg
                  ) {
                    Column(
                      modifier = Modifier.padding(
                        start = 11.dp,
                        end = 11.dp,
                        top = 7.dp,
                        bottom = 8.dp
                      )
                    ) {
                      Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                          text = reply.author,
                          fontFamily = FontFamily.SansSerif,
                          fontWeight = FontWeight.Bold,
                          fontSize = 12.sp,
                          color = AppTextPrimary
                        )
                        if (reply.isVendor) {
                          Spacer(modifier = Modifier.width(4.dp))
                          Icon(
                            imageVector = Icons.Filled.Verified,
                            contentDescription = "Auteur vérifié",
                            tint = AppPrimaryGreen,
                            modifier = Modifier.size(13.dp)
                          )
                          Spacer(modifier = Modifier.width(4.dp))
                          Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = AppPrimaryGreen.copy(alpha = 0.14f)
                          ) {
                            Text(
                              text = "Auteur",
                              fontFamily = FontFamily.SansSerif,
                              fontWeight = FontWeight.Bold,
                              fontSize = 9.sp,
                              color = AppPrimaryGreen,
                              modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                            )
                          }
                        }
                      }

                      Spacer(modifier = Modifier.height(2.dp))

                      Text(
                        text = reply.text,
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 12.5.sp,
                        color = AppTextPrimary,
                        lineHeight = 16.sp
                      )
                    }
                  }

                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(start = 10.dp, top = 3.dp)
                  ) {
                    Text(
                      text = reply.timeAgo,
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.sp,
                      color = AppTextSecondary
                    )
                    Text(
                      text = if (reply.likeCount > 0) "J'aime (${reply.likeCount})" else "J'aime",
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold,
                      color = if (reply.isLiked) AppPrimaryGreen else AppTextSecondary,
                      modifier = Modifier.clickable { onLikeReply(reply.id) }
                    )
                    Text(
                      text = "Répondre",
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.sp,
                      fontWeight = FontWeight.Bold,
                      color = AppTextSecondary,
                      modifier = Modifier.clickable(onClick = onReplyToComment)
                    )
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}


/**
 * Dialogue de partage style Facebook / WhatsApp.
 */
@Composable
private fun FacebookShareModalDialog(
  productTitle: String,
  price: Double,
  onDismiss: () -> Unit
) {
  var isCopied by remember { mutableStateOf(false) }

  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = AppWhite,
    title = {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Filled.Share,
          contentDescription = null,
          tint = Color(0xFF1877F2),
          modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Partager la publication",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          color = AppTextPrimary
        )
      }
    },
    text = {
      Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(
          text = "Partagez cette offre « $productTitle » ($${String.format("%.2f", price)}) avec vos proches ou contacts à Goma, Nord-Kivu.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.5.sp,
          color = AppTextSecondary
        )

        Button(
          onClick = { isCopied = true },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
          modifier = Modifier.fillMaxWidth()
        ) {
          Icon(Icons.Filled.ContentCopy, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = if (isCopied) "Lien copié dans le presse-papier ✓" else "Copier le lien ServiPlus",
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }

        Surface(
          shape = RoundedCornerShape(10.dp),
          color = AppHighlightBubble,
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = "🔗 https://serviplus.cd/goma/produit/kit-solaire-hybride-500w",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppTextPrimary,
            modifier = Modifier.padding(10.dp)
          )
        }
      }
    },
    confirmButton = {
      TextButton(onClick = onDismiss) {
        Text("Fermer", color = AppTextSecondary, fontWeight = FontWeight.Medium)
      }
    }
  )
}

/**
 * Dialogue de discussion directe avec le vendeur (déclenché par le bouton flottant "Discuter").
 */
@Composable
private fun FacebookChatModalDialog(
  vendorName: String,
  productTitle: String,
  onSendMessage: (String) -> Unit,
  onDismiss: () -> Unit
) {
  var messageDraft by remember {
    mutableStateOf("Bonjour ! Je suis intéressé par votre $productTitle à Goma. Est-il disponible immédiatement ?")
  }

  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = AppWhite,
    title = {
      Row(verticalAlignment = Alignment.CenterVertically) {
        MessengerWaveBubbleIcon(
          tint = AppPrimaryGreen,
          modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Discuter avec le vendeur",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 16.sp,
          color = AppTextPrimary
        )
      }
    },
    text = {
      Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(
          text = "Contact direct avec $vendorName concernant $productTitle.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.sp,
          color = AppTextSecondary
        )

        OutlinedTextField(
          value = messageDraft,
          onValueChange = { messageDraft = it },
          label = { Text("Votre message", fontSize = 12.sp) },
          maxLines = 3,
          modifier = Modifier.fillMaxWidth()
        )
      }
    },
    confirmButton = {
      Button(
        onClick = { onSendMessage(messageDraft) },
        colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
      ) {
        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null, tint = Color.White, modifier = Modifier.size(15.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text("Envoyer le message", color = Color.White, fontWeight = FontWeight.Bold)
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Annuler", color = AppTextSecondary)
      }
    }
  )
}
