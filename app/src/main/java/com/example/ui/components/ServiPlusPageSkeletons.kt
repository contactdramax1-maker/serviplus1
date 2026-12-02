package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.AutoAwesomeMosaic
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.ViewQuilt
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.VerticalDivider
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MarketplaceItem
import com.example.model.ServiPlusSampleData
import com.example.model.ServiPlusTab
import com.example.model.ServiceCategoryItem
import com.example.model.normalizeSearchText
import com.example.model.resolveCategoryVisualStyle
import com.example.model.resolveProductVisualStyle
import com.example.ui.theme.AppBadgeRed
import com.example.ui.theme.AppHighlightBubble
import com.example.ui.theme.AppPrimaryGreen
import com.example.ui.theme.AppScreenBackground
import com.example.ui.theme.AppSearchBarBg
import com.example.ui.theme.LocalServiColors
import com.example.ui.theme.AppSecondaryTeal
import com.example.ui.theme.AppSubtleDivider
import com.example.ui.theme.AppTextPrimary
import com.example.ui.theme.AppTextSecondary
import com.example.ui.theme.AppWhite
import com.example.ui.theme.LocalServiColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Brosse animée Shimmer minimaliste (#F0F2F5 -> #FFFFFF -> #F0F2F5) sur fond blanc #FFFFFF.
 */
@Composable
fun rememberServiSkeletonBrush(): Brush {
  val transition = rememberInfiniteTransition(label = "servi_skeleton_shimmer")
  val translateAnim by transition.animateFloat(
    initialValue = -400f,
    targetValue = 1200f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 1050, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "servi_skeleton_translate"
  )
  val isDark = LocalServiColors.current.isDark
  val base = if (isDark) Color(0xFF1D2B34) else AppSearchBarBg
  val highlight = if (isDark) Color(0xFF2B3E4A) else Color(0xFFFFFFFF)
  return Brush.linearGradient(
    colors = listOf(
      base,
      if (isDark) Color(0xFF24343F) else Color(0xFFF7F8FA),
      highlight,
      base
    ),
    start = Offset(translateAnim - 350f, translateAnim - 200f),
    end = Offset(translateAnim, translateAnim + 150f)
  )
}

@Composable
fun ServiPlusPageContainer(
  currentTab: ServiPlusTab,
  isSkeletonPreviewMode: Boolean,
  onToggleSkeletonMode: () -> Unit,
  selectedLocation: String,
  searchQuery: String,
  selectedCategoryId: String?,
  onSelectCategory: (String?) -> Unit,
  cartItems: Map<MarketplaceItem, Int>,
  onAddToCart: (MarketplaceItem) -> Unit,
  onRemoveFromCart: (MarketplaceItem) -> Unit,
  onTabChange: (ServiPlusTab) -> Unit,
  onOpenChatWithVendor: ((String) -> Unit)? = null,
  isDarkTheme: Boolean = false,
  onToggleDarkMode: () -> Unit = {},
  onUpdateSearchQuery: (String) -> Unit = {},
  seenOfferIds: Set<String> = emptySet(),
  onMarkOfferSeen: (String) -> Unit = {},
  seenCouponIds: Set<String> = emptySet(),
  onMarkAllCouponsSeen: () -> Unit = {},
  onApplyCouponSnackbar: (String) -> Unit = {},
  onDeleteItemCompletely: (MarketplaceItem) -> Unit = {},
  onClearAllCart: () -> Unit = {},
  onRestoreDefaultCart: () -> Unit = {},
  onOpenFavorites: () -> Unit = {},
  onOpenMessages: () -> Unit = {},
  onOrderSuccess: (String) -> Unit = {},
  seenProfileSignalIds: Set<String> = emptySet(),
  onMarkProfileSignalSeen: (String) -> Unit = {},
  onResetProfileSignals: () -> Unit = {},
  externalOpenDrcWalletFromHomeTrigger: Int = 0,
  modifier: Modifier = Modifier
) {
  // Conservation de l'état de l'onglet Offres, du Portefeuille DRC et de l'onglet Profil quand on change d'écran
  val offresListState = rememberLazyListState()
  val profilListState = rememberLazyListState()
  var selectedOffresFilterChip by remember { mutableStateOf(OfferFilterChipType.TOUTES) }
  var favoriteOfferIds by remember { mutableStateOf(setOf("promo_1")) }
  var appliedCouponCode by remember { mutableStateOf<String?>(null) }

  // État partagé du Portefeuille DRC (crédits DRC utilisables dans le Panier et les Services)
  var drcBalance by remember { mutableIntStateOf(180) }
  var pendingDrcBalance by remember { mutableIntStateOf(50) }
  var isDrcWalletOpen by remember { mutableStateOf(false) }
  var walletOpenedFromCart by remember { mutableStateOf(false) }
  var walletOpenedFromHome by remember { mutableStateOf(false) }
  var lastHandledHomeWalletTrigger by remember { mutableIntStateOf(0) }
  if (externalOpenDrcWalletFromHomeTrigger > lastHandledHomeWalletTrigger) {
    lastHandledHomeWalletTrigger = externalOpenDrcWalletFromHomeTrigger
    walletOpenedFromHome = true
    walletOpenedFromCart = false
    isDrcWalletOpen = true
  }
  val cartGrossTotalUsd = cartItems.entries.sumOf { (item, qty) -> item.priceUsd * qty }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(AppScreenBackground)
  ) {
    // Changement de page animé au milieu
    AnimatedContent(
      targetState = Triple(currentTab, isSkeletonPreviewMode, searchQuery),
      transitionSpec = {
        fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(180))
      },
      label = "page_switcher_skeleton",
      modifier = Modifier
        .fillMaxSize()
        .background(AppScreenBackground)
        .testTag("page_skeleton_container")
    ) { (tab, skeletonOnly, query) ->
      if (skeletonOnly) {
        PureWireframePageSkeleton(
          tab = tab,
          selectedLocation = selectedLocation,
          onQuickSwitchTab = onTabChange
        )
      } else {
        when (tab) {
          ServiPlusTab.ACCUEIL -> AccueilHybridPage(
            selectedLocation = selectedLocation,
            searchQuery = query,
            selectedCategoryId = selectedCategoryId,
            onSelectCategory = onSelectCategory,
            onAddToCart = onAddToCart,
            onOpenChatWithVendor = onOpenChatWithVendor,
            onToggleDarkMode = onToggleDarkMode,
            onUpdateSearchQuery = onUpdateSearchQuery
          )
          ServiPlusTab.CATEGORIE -> CategorieHybridPage(
            categories = ServiPlusSampleData.categories,
            selectedCategoryId = selectedCategoryId,
            onSelectCategory = { catId -> onSelectCategory(catId) },
            onAddToCart = onAddToCart
          )
          ServiPlusTab.PANIER -> ServiPlusPanierFullScreenPage(
            cartItems = cartItems,
            selectedLocation = selectedLocation,
            initialAppliedCouponCode = appliedCouponCode,
            onAddToCart = onAddToCart,
            onRemoveFromCart = onRemoveFromCart,
            onDeleteItemCompletely = onDeleteItemCompletely,
            onClearAllCart = onClearAllCart,
            onRestoreDefaultCart = onRestoreDefaultCart,
            onBackOrClose = { onTabChange(ServiPlusTab.ACCUEIL) },
            onNavigateToOffers = {
              selectedOffresFilterChip = OfferFilterChipType.COUPONS
              onTabChange(ServiPlusTab.OFFRES)
            },
            onOpenFavorites = onOpenFavorites,
            onOrderSuccess = onOrderSuccess,
            drcBalance = drcBalance,
            onUpdateDrcBalance = { drcBalance = it },
            onRechargeDrcClick = {
              walletOpenedFromCart = true
              walletOpenedFromHome = false
              isDrcWalletOpen = true
              onTabChange(ServiPlusTab.PROFIL)
            }
          )
          ServiPlusTab.OFFRES -> ServiPlusOffresFullScreenPage(
            listState = offresListState,
            selectedFilterChip = selectedOffresFilterChip,
            onSelectFilterChip = { selectedOffresFilterChip = it },
            seenOfferIds = seenOfferIds,
            onMarkOfferSeen = onMarkOfferSeen,
            seenCouponIds = seenCouponIds,
            onMarkAllCouponsSeen = onMarkAllCouponsSeen,
            favoriteOfferIds = favoriteOfferIds,
            onToggleFavoriteOffer = { offerId ->
              favoriteOfferIds = if (offerId in favoriteOfferIds) {
                favoriteOfferIds - offerId
              } else {
                favoriteOfferIds + offerId
              }
            },
            appliedCouponCode = appliedCouponCode,
            onApplyCouponCode = { code ->
              appliedCouponCode = code
              onApplyCouponSnackbar(code)
            },
            onAddToCart = onAddToCart,
            onBackOrClose = { onTabChange(ServiPlusTab.ACCUEIL) },
            onNavigateToProducts = { onTabChange(ServiPlusTab.ACCUEIL) }
          )
          ServiPlusTab.PROFIL -> ServiPlusProfilFullScreenPage(
            listState = profilListState,
            selectedLocation = selectedLocation,
            isDarkTheme = isDarkTheme,
            onToggleDarkMode = onToggleDarkMode,
            seenProfileSignalIds = seenProfileSignalIds,
            onMarkProfileSignalSeen = onMarkProfileSignalSeen,
            onResetProfileSignals = onResetProfileSignals,
            onBackOrClose = { onTabChange(ServiPlusTab.ACCUEIL) },
            onNavigateToOffersCoupons = {
              selectedOffresFilterChip = OfferFilterChipType.COUPONS
              onTabChange(ServiPlusTab.OFFRES)
            },
            onOpenFavoritesWindow = onOpenFavorites,
            onOpenMessagesWindow = onOpenMessages,
            drcBalance = drcBalance,
            pendingDrcBalance = pendingDrcBalance,
            onUpdateDrcBalance = { drcBalance = it },
            isDrcWalletOpen = isDrcWalletOpen,
            onOpenDrcWalletChange = { open ->
              isDrcWalletOpen = open
              if (!open) {
                if (walletOpenedFromHome) {
                  walletOpenedFromHome = false
                  onTabChange(ServiPlusTab.ACCUEIL)
                }
                walletOpenedFromCart = false
              }
            },
            returnedToWalletFromCart = walletOpenedFromCart,
            cartTotalUsd = if (cartGrossTotalUsd > 0.0) cartGrossTotalUsd else 36.50,
            onReturnFromWalletToCart = {
              walletOpenedFromCart = false
              walletOpenedFromHome = false
              isDrcWalletOpen = false
              onTabChange(ServiPlusTab.PANIER)
            },
            onUseDrcInCart = {
              walletOpenedFromCart = false
              walletOpenedFromHome = false
              isDrcWalletOpen = false
              onTabChange(ServiPlusTab.PANIER)
            },
            onShowSnackbar = onOrderSuccess
          )
        }
      }
    }
  }
}

@Composable
fun PureWireframePageSkeleton(
  tab: ServiPlusTab,
  selectedLocation: String,
  onQuickSwitchTab: (ServiPlusTab) -> Unit
) {
  val shimmerBrush = rememberServiSkeletonBrush()

  LazyColumn(
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 110.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .background(AppWhite)
      .testTag("pure_skeleton_view_${tab.route}")
  ) {
    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
          ) {
            Text(
              text = "Squelette • ${tab.label}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 14.sp,
              color = AppTextPrimary,
              modifier = Modifier.testTag("active_page_title")
            )
            Text(
              text = selectedLocation,
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.sp,
              fontWeight = FontWeight.Medium,
              color = AppTextSecondary
            )
          }
          Spacer(modifier = Modifier.height(10.dp))
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(88.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(AppHighlightBubble),
            contentAlignment = Alignment.Center
          ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Text(
                text = "Zone Bannière / Contenu Principal (${tab.label})",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = AppTextPrimary
              )
              Text(
                text = "Transition dynamique de page active",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                color = AppTextSecondary
              )
            }
          }
        }
      }
    }

    items(5) {
      ShimmerMarketplaceCardPlaceholder(shimmerBrush = shimmerBrush)
    }
  }
}

@Composable
private fun SkeletonBar(
  widthFraction: Float,
  height: Dp,
  brush: Brush,
  shape: RoundedCornerShape = RoundedCornerShape(6.dp)
) {
  Box(
    modifier = Modifier
      .fillMaxWidth(widthFraction)
      .height(height)
      .clip(shape)
      .background(brush)
  )
}

/**
 * Carte squelette Shimmer sur fond blanc #FFFFFF avec ombre légère.
 */
@Composable
private fun ShimmerMarketplaceCardPlaceholder(
  shimmerBrush: Brush,
  modifier: Modifier = Modifier
) {
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Box(
        modifier = Modifier
          .size(72.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(shimmerBrush)
      )
      Spacer(modifier = Modifier.width(12.dp))
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(7.dp)
      ) {
        SkeletonBar(widthFraction = 0.38f, height = 11.dp, brush = shimmerBrush)
        SkeletonBar(widthFraction = 0.88f, height = 15.dp, brush = shimmerBrush)
        SkeletonBar(widthFraction = 0.62f, height = 12.dp, brush = shimmerBrush)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Box(
            modifier = Modifier
              .width(68.dp)
              .height(18.dp)
              .clip(RoundedCornerShape(6.dp))
              .background(shimmerBrush)
          )
          Box(
            modifier = Modifier
              .width(84.dp)
              .height(30.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(shimmerBrush)
          )
        }
      }
    }
  }
}

/**
 * Chargement par squelette (Shimmer effect) sur l'écran d'accueil sur fond Blanc #FFFFFF.
 */
@Composable
private fun AccueilShimmerLoadingSkeleton(
  shimmerBrush: Brush,
  modifier: Modifier = Modifier
) {
  LazyColumn(
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 110.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = modifier
      .fillMaxSize()
      .background(AppWhite)
      .testTag("home_shimmer_loading_skeleton")
  ) {
    item {
      Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 4.dp)
      ) {
        repeat(5) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Box(
              modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(shimmerBrush)
            )
            Box(
              modifier = Modifier
                .width(52.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(shimmerBrush)
            )
          }
        }
      }
    }

    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Box(
              modifier = Modifier
                .width(110.dp)
                .height(22.dp)
                .clip(RoundedCornerShape(50))
                .background(shimmerBrush)
            )
            Box(
              modifier = Modifier
                .width(90.dp)
                .height(22.dp)
                .clip(RoundedCornerShape(50))
                .background(shimmerBrush)
            )
          }
          Spacer(modifier = Modifier.height(14.dp))
          SkeletonBar(widthFraction = 0.72f, height = 18.dp, brush = shimmerBrush)
          Spacer(modifier = Modifier.height(8.dp))
          SkeletonBar(widthFraction = 0.92f, height = 13.dp, brush = shimmerBrush)
        }
      }
    }

    item {
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        repeat(4) { idx ->
          Box(
            modifier = Modifier
              .width(if (idx == 0) 88.dp else 110.dp)
              .height(34.dp)
              .clip(RoundedCornerShape(50))
              .background(shimmerBrush)
          )
        }
      }
    }

    items(4) {
      ShimmerMarketplaceCardPlaceholder(shimmerBrush = shimmerBrush)
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AccueilHybridPage(
  selectedLocation: String,
  searchQuery: String,
  selectedCategoryId: String?,
  onSelectCategory: (String?) -> Unit,
  onAddToCart: (MarketplaceItem) -> Unit,
  onOpenChatWithVendor: ((String) -> Unit)? = null,
  onToggleDarkMode: (() -> Unit)? = null,
  onUpdateSearchQuery: (String) -> Unit = {}
) {
  val shimmerBrush = rememberServiSkeletonBrush()
  val listState = rememberLazyListState()
  val coroutineScope = rememberCoroutineScope()
  var isHomeLoading by remember { mutableStateOf(false) }
  var reloadTrigger by remember { mutableIntStateOf(0) }

  // État du geste Pull-to-Refresh sur la liste principale avec animation en vert #1BAC61
  var isPullRefreshing by remember { mutableStateOf(false) }
  var pullRefreshCount by remember { mutableIntStateOf(0) }
  val pullToRefreshState = rememberPullToRefreshState()

  // État de chargement de services supplémentaires en bas de page
  var isLoadingMoreAtBottom by remember { mutableStateOf(false) }
  var hasLoadedExtraItems by remember { mutableStateOf(false) }

  val extraGomaItems = remember {
    ServiPlusSampleData.extraMarketplaceItems
  }

  LaunchedEffect(reloadTrigger) {
    if (reloadTrigger > 0) {
      isHomeLoading = true
      delay(850L)
      isHomeLoading = false
    }
  }

  LaunchedEffect(pullRefreshCount) {
    if (pullRefreshCount > 0) {
      isPullRefreshing = true
      delay(1000L)
      isPullRefreshing = false
    }
  }

  val baseItems = if (hasLoadedExtraItems || searchQuery.isNotBlank()) {
    ServiPlusSampleData.marketplaceItems + extraGomaItems
  } else {
    ServiPlusSampleData.marketplaceItems
  }

  val normalizedQuery = remember(searchQuery) { normalizeSearchText(searchQuery) }
  val matchingSuggestedItemIds = remember(normalizedQuery) {
    if (normalizedQuery.isBlank()) {
      emptySet()
    } else {
      ServiPlusSampleData.getDynamicSuggestions(searchQuery, selectedLocation, limit = 9)
        .mapNotNull { it.marketplaceItemId }
        .toSet()
    }
  }

  val filteredItems = baseItems.filter { item ->
    val matchesQuery = normalizedQuery.isBlank() ||
      normalizeSearchText(item.title).contains(normalizedQuery) ||
      normalizeSearchText(item.category).contains(normalizedQuery) ||
      normalizeSearchText(item.neighborhood).contains(normalizedQuery) ||
      item.id in matchingSuggestedItemIds
    val matchesCat = selectedCategoryId == null ||
      ServiPlusSampleData.categories.find { it.id == selectedCategoryId }?.name == item.category
    matchesQuery && matchesCat
  }

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(AppWhite)
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .background(AppWhite)
    ) {
    // Barre discrète en haut de la liste principale
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text(
        text = "Services disponibles • $selectedLocation",
        fontFamily = FontFamily.SansSerif,
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        color = AppTextSecondary,
        modifier = Modifier.testTag("active_page_title")
      )

      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .clickable { reloadTrigger++ }
          .padding(horizontal = 6.dp, vertical = 4.dp)
          .testTag("trigger_home_shimmer_button")
      ) {
        Icon(
          imageVector = Icons.Filled.Refresh,
          contentDescription = "Simuler l'effet Shimmer",
          tint = AppTextSecondary,
          modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "Effet Shimmer",
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.sp,
          fontWeight = FontWeight.Medium,
          color = AppTextSecondary
        )
      }
    }

    PullToRefreshBox(
      isRefreshing = isPullRefreshing,
      onRefresh = { pullRefreshCount++ },
      state = pullToRefreshState,
      indicator = {
        PullToRefreshDefaults.Indicator(
          modifier = Modifier
            .align(Alignment.TopCenter)
            .testTag("pull_to_refresh_indicator"),
          isRefreshing = isPullRefreshing,
          state = pullToRefreshState,
          containerColor = AppWhite,
          color = AppPrimaryGreen
        )
      },
      modifier = Modifier
        .fillMaxSize()
        .testTag("main_list_pull_to_refresh")
    ) {
      AnimatedContent(
        targetState = isHomeLoading,
        transitionSpec = {
          fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(180))
        },
        label = "accueil_shimmer_transition",
        modifier = Modifier.fillMaxSize()
      ) { loading ->
        if (loading) {
          AccueilShimmerLoadingSkeleton(shimmerBrush = shimmerBrush)
        } else {
        LazyColumn(
          state = listState,
          contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 110.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxSize()
            .background(AppScreenBackground)
            .testTag("page_accueil_content")
        ) {
          // Bulle / zone de contenu mise en avant en Vert très clair #DCF8C6 (plat, sans dégradé)
          item {
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = AppHighlightBubble,
              modifier = Modifier.fillMaxWidth()
            ) {
              Column(modifier = Modifier.padding(16.dp)) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                      imageVector = Icons.Filled.LocationOn,
                      contentDescription = null,
                      tint = AppTextSecondary,
                      modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                      text = selectedLocation,
                      fontFamily = FontFamily.SansSerif,
                      color = AppTextSecondary,
                      fontSize = 12.sp,
                      fontWeight = FontWeight.Medium
                    )
                  }
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = AppPrimaryGreen
                  ) {
                    Text(
                      text = "Livraison Express",
                      fontFamily = FontFamily.SansSerif,
                      color = Color.White,
                      fontSize = 10.5.sp,
                      fontWeight = FontWeight.Bold,
                      modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                  }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                  text = "Bienvenue sur ServiPlus Goma",
                  fontFamily = FontFamily.SansSerif,
                  color = AppTextPrimary,
                  fontWeight = FontWeight.Bold,
                  fontSize = 17.5.sp
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = "Services pros, shopping rapide et messagerie directe dans tout le Nord-Kivu.",
                  fontFamily = FontFamily.SansSerif,
                  color = AppTextSecondary,
                  fontSize = 12.5.sp
                )
              }
            }
          }

          // Filtres rapides plats : Actif en #25D366 texte blanc, inactif en Blanc #FFFFFF texte #111B21
          item {
            LazyRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              modifier = Modifier.fillMaxWidth()
            ) {
              item {
                val allSelected = selectedCategoryId == null
                Surface(
                  onClick = { onSelectCategory(null) },
                  shape = RoundedCornerShape(20.dp),
                  color = if (allSelected) AppPrimaryGreen else AppSearchBarBg,
                  shadowElevation = if (allSelected) 0.dp else 1.dp
                ) {
                  Text(
                    text = "Tout Goma",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 12.5.sp,
                    fontWeight = if (allSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (allSelected) Color.White else AppTextPrimary,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                  )
                }
              }
              items(ServiPlusSampleData.categories) { cat ->
                val isSelected = selectedCategoryId == cat.id
                val isDark = LocalServiColors.current.isDark
                val catStyle = resolveCategoryVisualStyle(cat.id, isDark)
                Surface(
                  onClick = { onSelectCategory(if (isSelected) null else cat.id) },
                  shape = RoundedCornerShape(20.dp),
                  color = if (isSelected) AppPrimaryGreen else AppSearchBarBg,
                  shadowElevation = if (isSelected) 0.dp else 1.dp
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                  ) {
                    Icon(
                      imageVector = cat.icon,
                      contentDescription = null,
                      tint = if (isSelected) Color.White else catStyle.iconTint,
                      modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                      text = cat.name,
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 12.5.sp,
                      fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                      color = if (isSelected) Color.White else AppTextPrimary
                    )
                  }
                }
              }
            }
          }

          // Bandeau de filtre de recherche actif avec bouton de réinitialisation rapide
          if (searchQuery.isNotBlank()) {
            item(key = "active_search_filter_banner") {
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = AppHighlightBubble,
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("active_search_filter_banner")
              ) {
                Row(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = "Recherche active : « $searchQuery »",
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = 13.sp,
                      color = AppTextPrimary
                    )
                    Text(
                      text = "${filteredItems.size} service(s) trouvé(s) à $selectedLocation",
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.5.sp,
                      color = AppTextSecondary
                    )
                  }
                  Surface(
                    onClick = { onUpdateSearchQuery("") },
                    shape = RoundedCornerShape(10.dp),
                    color = AppPrimaryGreen,
                    modifier = Modifier.testTag("clear_active_search_filter")
                  ) {
                    Text(
                      text = "Tout afficher",
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.5.sp,
                      fontWeight = FontWeight.Bold,
                      color = Color.White,
                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                  }
                }
              }
            }
          }

          if (filteredItems.isEmpty()) {
            item(key = "empty_search_trending_recovery") {
              Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = AppWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("empty_search_trending_card")
              ) {
                Column(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                ) {
                  Text(
                    text = "Aucun résultat exact pour « $searchQuery »",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = AppTextPrimary
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = "Essayez l'un des services les plus demandés aujourd'hui à Goma :",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 12.5.sp,
                    color = AppTextSecondary
                  )
                  Spacer(modifier = Modifier.height(10.dp))
                  LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                  ) {
                    items(ServiPlusSampleData.trendingSuggestions.take(5)) { suggestion ->
                      Surface(
                        onClick = { onUpdateSearchQuery(suggestion.searchKeyword) },
                        shape = RoundedCornerShape(16.dp),
                        color = AppSearchBarBg
                      ) {
                        Text(
                          text = "${suggestion.trendBadge.substringBefore(" ")} ${suggestion.searchKeyword}",
                          fontFamily = FontFamily.SansSerif,
                          fontSize = 12.sp,
                          fontWeight = FontWeight.SemiBold,
                          color = AppTextPrimary,
                          modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // Cartes produits dans le fil : Produit en vedette avec interface comme sur Facebook
          items(filteredItems, key = { it.id }) { item ->
            val isFeaturedPost = item.id == "item_1" || (filteredItems.none { it.id == "item_1" } && item.id == filteredItems.firstOrNull()?.id)
            if (isFeaturedPost) {
              FacebookProductPostCard(
                item = item,
                onAddToCart = { onAddToCart(item) },
                onChatClick = { vendor ->
                  onOpenChatWithVendor?.invoke(vendor)
                },
                onToggleDarkMode = onToggleDarkMode
              )
            } else {
              MarketplaceItemCard(
                item = item,
                onAddToCart = { onAddToCart(item) }
              )
            }
          }

          // Section affichée en bas quand l'utilisateur arrive à la fin de la page
          item(key = "accueil_end_of_page_footer") {
            ServiPlusEndOfPageFooter(
              selectedLocation = selectedLocation,
              totalDisplayedCount = filteredItems.size,
              canLoadMore = !hasLoadedExtraItems,
              isLoadingMore = isLoadingMoreAtBottom,
              onLoadMoreClick = {
                if (!isLoadingMoreAtBottom && !hasLoadedExtraItems) {
                  coroutineScope.launch {
                    isLoadingMoreAtBottom = true
                    delay(850L)
                    hasLoadedExtraItems = true
                    isLoadingMoreAtBottom = false
                  }
                }
              },
              onScrollToTopClick = {
                coroutineScope.launch {
                  listState.animateScrollToItem(0)
                }
              }
            )
          }
        }
      }
      }
    }
    }
  }
}

/**
 * Carte produit :
 * - Fond Blanc #FFFFFF avec ombre légère (sans bordure verte)
 * - Texte principal Noir #111B21
 * - Texte secondaire Gris #667781
 * - Catégorie / lien en Vert Teal #128C7E
 * - Bouton principal "Ajouter" en #25D366 avec texte blanc #FFFFFF
 */
@Composable
private fun MarketplaceItemCard(
  item: MarketplaceItem,
  onAddToCart: () -> Unit
) {
  val isDark = LocalServiColors.current.isDark
  val productStyle = resolveProductVisualStyle(item, isDark)

  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("marketplace_card_${item.id}")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Vignette avec la vraie icône du produit et sa vraie couleur métier + badge en vert (#1BAC61)
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(72.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(productStyle.containerBg)
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Icon(
            imageVector = productStyle.icon,
            contentDescription = item.title,
            tint = productStyle.iconTint,
            modifier = Modifier.size(30.dp)
          )
          if (item.badge != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Surface(
              shape = RoundedCornerShape(50),
              color = AppPrimaryGreen
            ) {
              Text(
                text = item.badge,
                fontFamily = FontFamily.SansSerif,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = item.category,
          fontFamily = FontFamily.SansSerif,
          fontSize = 11.sp,
          fontWeight = FontWeight.Medium,
          color = AppTextSecondary
        )
        Text(
          text = item.title,
          fontFamily = FontFamily.SansSerif,
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = AppTextPrimary,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(3.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.LocationOn,
            contentDescription = null,
            tint = AppTextSecondary,
            modifier = Modifier.size(13.dp)
          )
          Spacer(modifier = Modifier.width(2.dp))
          Text(
            text = item.neighborhood,
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppTextSecondary
          )
          Spacer(modifier = Modifier.width(8.dp))
          Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(13.dp)
          )
          Spacer(modifier = Modifier.width(2.dp))
          Text(
            text = item.rating.toString(),
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = AppTextPrimary
          )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(verticalAlignment = Alignment.Bottom) {
            Text(
              text = "$${String.format("%.2f", item.priceUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 15.5.sp,
              color = AppTextPrimary
            )
            if (item.oldPriceUsd != null) {
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "$${String.format("%.2f", item.oldPriceUsd)}",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                color = AppTextSecondary,
                textDecoration = TextDecoration.LineThrough
              )
            }
          }

          Surface(
            onClick = onAddToCart,
            shape = RoundedCornerShape(10.dp),
            color = AppPrimaryGreen,
            modifier = Modifier.testTag("add_to_cart_${item.id}")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.AddShoppingCart,
                contentDescription = "Commander le produit",
                tint = Color.White,
                modifier = Modifier.size(15.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "Commander",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
            }
          }
        }
      }
    }
  }
}

/**
 * Page Catégories — Maquette UI style Wireframe minimaliste et haute fidélité :
 * - Fond blanc épuré (#FFFFFF) et palette neutre monochrome
 * - En-tête supérieur avec le titre « Categories »
 * - Colonne gauche : Barre latérale verticale étroite avec liste de catégories texte et ligne indicatrice verticale sur l'élément sélectionné
 * - Zone principale droite :
 *   1. Bannière promotionnelle rectangulaire horizontale en haut (formes de placeholder wireframe)
 *   2. Titre de section en gras « Recommendations » en dessous
 *   3. Grille de 3 colonnes × 4 lignes (12 éléments) de placeholders d'icônes circulaires avec court libellé texte sous chaque cercle
 * - Aucun logo, aucun nom de marque, aucun détail de produit spécifique.
 */
@Composable
private fun CategorieHybridPage(
  categories: List<ServiceCategoryItem>,
  selectedCategoryId: String?,
  onSelectCategory: (String?) -> Unit,
  onAddToCart: (MarketplaceItem) -> Unit
) {
  val isDark = LocalServiColors.current.isDark

  // Palette neutre wireframe (fond blanc pur en mode clair, ardoise neutre en mode sombre)
  val pageBg = if (isDark) Color(0xFF12161A) else Color(0xFFFFFFFF)
  val sidebarBg = if (isDark) Color(0xFF171C21) else Color(0xFFF6F7F9)
  val placeholderFill = if (isDark) Color(0xFF1E252B) else Color(0xFFF1F3F5)
  val placeholderAccentFill = if (isDark) Color(0xFF283139) else Color(0xFFE5E8EC)
  val wireframeStroke = if (isDark) Color(0xFF333E48) else Color(0xFFD5D9E0)
  val dividerColor = if (isDark) Color(0xFF262F37) else Color(0xFFE6E8EC)
  val primaryNeutralText = if (isDark) Color(0xFFF0F3F6) else Color(0xFF1C2024)
  val secondaryNeutralText = if (isDark) Color(0xFF9099A2) else Color(0xFF687076)

  val sidebarCategories = remember {
    listOf(
      "Category 1",
      "Category 2",
      "Category 3",
      "Category 4",
      "Category 5",
      "Category 6",
      "Category 7",
      "Category 8",
      "Category 9",
      "Category 10"
    )
  }

  var selectedSidebarIndex by remember { mutableIntStateOf(0) }
  var selectedGridItemIndex by remember { mutableIntStateOf(-1) }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(pageBg)
      .testTag("page_categorie_content")
  ) {
    // ========================================================
    // 1. TOP HEADER : Titre "Categories" sur fond blanc épuré
    // ========================================================
    Surface(
      color = pageBg,
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .statusBarsPadding()
      ) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 14.dp),
          contentAlignment = Alignment.CenterStart
        ) {
          Text(
            text = "Categories",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 19.sp,
            letterSpacing = (-0.2).sp,
            color = primaryNeutralText,
            modifier = Modifier.testTag("active_page_title")
          )
        }
        HorizontalDivider(color = dividerColor, thickness = 1.dp)
      }
    }

    // ========================================================
    // 2. CORPS SCINDÉ : Barre latérale étroite à gauche + Contenu principal à droite
    // ========================================================
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
        .background(pageBg)
    ) {
      // --------------------------------------------------------
      // GAUCHE : Barre latérale verticale étroite avec liste de catégories texte
      // et ligne indicatrice verticale sur l'élément sélectionné
      // --------------------------------------------------------
      LazyColumn(
        contentPadding = PaddingValues(top = 6.dp, bottom = 104.dp),
        modifier = Modifier
          .width(106.dp)
          .fillMaxHeight()
          .background(sidebarBg)
          .testTag("categories_left_sidebar")
      ) {
        items(sidebarCategories.size) { index ->
          val label = sidebarCategories[index]
          val isSelected = selectedSidebarIndex == index

          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(50.dp)
              .background(if (isSelected) pageBg else sidebarBg)
              .clickable {
                selectedSidebarIndex = index
                selectedGridItemIndex = -1
                val mappedId = categories.getOrNull(index % categories.size.coerceAtLeast(1))?.id
                onSelectCategory(mappedId)
              }
              .testTag("sidebar_category_$index"),
            contentAlignment = Alignment.CenterStart
          ) {
            // Ligne indicatrice verticale à gauche de l'élément sélectionné
            if (isSelected) {
              Box(
                modifier = Modifier
                  .align(Alignment.CenterStart)
                  .width(3.5.dp)
                  .height(26.dp)
                  .clip(RoundedCornerShape(topEnd = 3.dp, bottomEnd = 3.dp))
                  .background(primaryNeutralText)
                  .testTag("sidebar_selected_indicator")
              )
            }

            Text(
              text = label,
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.5.sp,
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
              color = if (isSelected) primaryNeutralText else secondaryNeutralText,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.padding(start = 14.dp, end = 8.dp)
            )
          }
        }
      }

      VerticalDivider(color = dividerColor, thickness = 1.dp)

      // --------------------------------------------------------
      // DROITE : Zone de contenu principale (Bannière + "Recommendations" + Grille 3x4)
      // --------------------------------------------------------
      Column(
        modifier = Modifier
          .weight(1f)
          .fillMaxHeight()
          .background(pageBg)
          .verticalScroll(rememberScrollState())
          .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 110.dp)
          .testTag("categories_right_main_content")
      ) {
        // A. Bannière promotionnelle rectangulaire horizontale en haut (style wireframe)
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(104.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(placeholderFill)
            .border(
              width = 1.dp,
              color = wireframeStroke,
              shape = RoundedCornerShape(10.dp)
            )
            .testTag("categories_promo_banner_placeholder")
        ) {
          // Dessin wireframe minimaliste neutre (lignes de structure et formes géométriques de placeholder)
          Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Diagonales wireframe subtiles en arrière-plan
            drawLine(
              color = wireframeStroke.copy(alpha = 0.45f),
              start = Offset(0f, 0f),
              end = Offset(w, h),
              strokeWidth = 1.dp.toPx()
            )
            drawLine(
              color = wireframeStroke.copy(alpha = 0.45f),
              start = Offset(w, 0f),
              end = Offset(0f, h),
              strokeWidth = 1.dp.toPx()
            )

            // Cadre central neutre de placeholder d'image
            val boxW = 44.dp.toPx()
            val boxH = 34.dp.toPx()
            val topLeft = Offset((w - boxW) / 2f, (h - boxH) / 2f)
            drawRoundRect(
              color = placeholderFill,
              topLeft = topLeft,
              size = Size(boxW, boxH),
              cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )
            drawRoundRect(
              color = wireframeStroke,
              topLeft = topLeft,
              size = Size(boxW, boxH),
              cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
              style = Stroke(width = 1.3.dp.toPx())
            )

            // Sommets géométriques minimalistes dans le cadre
            val mountainPath = Path().apply {
              moveTo(topLeft.x + boxW * 0.16f, topLeft.y + boxH * 0.78f)
              lineTo(topLeft.x + boxW * 0.42f, topLeft.y + boxH * 0.38f)
              lineTo(topLeft.x + boxW * 0.62f, topLeft.y + boxH * 0.64f)
              lineTo(topLeft.x + boxW * 0.76f, topLeft.y + boxH * 0.48f)
              lineTo(topLeft.x + boxW * 0.86f, topLeft.y + boxH * 0.78f)
              close()
            }
            drawPath(
              path = mountainPath,
              color = wireframeStroke,
              style = Stroke(width = 1.2.dp.toPx())
            )
            drawCircle(
              color = wireframeStroke,
              radius = 3.dp.toPx(),
              center = Offset(topLeft.x + boxW * 0.72f, topLeft.y + boxH * 0.28f),
              style = Stroke(width = 1.2.dp.toPx())
            )
          }

          // Barres horizontales de texte placeholder en bas à gauche de la bannière
          Column(
            verticalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier
              .align(Alignment.BottomStart)
              .padding(12.dp)
          ) {
            Box(
              modifier = Modifier
                .width(84.dp)
                .height(7.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(placeholderAccentFill)
            )
            Box(
              modifier = Modifier
                .width(52.dp)
                .height(6.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(placeholderAccentFill.copy(alpha = 0.75f))
            )
          }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // B. Titre de section en gras "Recommendations"
        Text(
          text = "Recommendations",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 15.5.sp,
          color = primaryNeutralText,
          modifier = Modifier.testTag("categories_recommendations_title")
        )

        Spacer(modifier = Modifier.height(14.dp))

        // C. Grille de 3 colonnes × 4 lignes (12 éléments) de placeholders d'icônes circulaires
        // avec court libellé texte sous chaque cercle
        Column(
          verticalArrangement = Arrangement.spacedBy(18.dp),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("categories_recommendations_grid_3x4")
        ) {
          for (row in 0 until 4) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              for (col in 0 until 3) {
                val itemIndex = row * 3 + col
                val itemNumber = itemIndex + 1
                val isItemSelected = selectedGridItemIndex == itemIndex

                Column(
                  horizontalAlignment = Alignment.CenterHorizontally,
                  modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { selectedGridItemIndex = itemIndex }
                    .padding(vertical = 4.dp, horizontal = 2.dp)
                    .testTag("recommendation_grid_item_$itemNumber")
                ) {
                  // Placeholder d'icône circulaire
                  Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                      .size(58.dp)
                      .clip(CircleShape)
                      .background(if (isItemSelected) placeholderAccentFill else placeholderFill)
                      .border(
                        width = if (isItemSelected) 1.5.dp else 1.dp,
                        color = if (isItemSelected) primaryNeutralText else wireframeStroke,
                        shape = CircleShape
                      )
                  ) {
                    // Forme géométrique interne de placeholder d'icône wireframe (sans logo ni produit)
                    Canvas(modifier = Modifier.size(22.dp)) {
                      val s = size.minDimension
                      val stroke = Stroke(width = 1.3.dp.toPx())
                      when (itemIndex % 4) {
                        0 -> {
                          drawRoundRect(
                            color = secondaryNeutralText.copy(alpha = 0.65f),
                            topLeft = Offset(s * 0.15f, s * 0.15f),
                            size = Size(s * 0.70f, s * 0.70f),
                            cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
                            style = stroke
                          )
                        }
                        1 -> {
                          drawCircle(
                            color = secondaryNeutralText.copy(alpha = 0.65f),
                            radius = s * 0.34f,
                            center = Offset(s / 2f, s / 2f),
                            style = stroke
                          )
                        }
                        2 -> {
                          val tri = Path().apply {
                            moveTo(s * 0.50f, s * 0.16f)
                            lineTo(s * 0.84f, s * 0.80f)
                            lineTo(s * 0.16f, s * 0.80f)
                            close()
                          }
                          drawPath(
                            path = tri,
                            color = secondaryNeutralText.copy(alpha = 0.65f),
                            style = stroke
                          )
                        }
                        else -> {
                          val diamond = Path().apply {
                            moveTo(s * 0.50f, s * 0.14f)
                            lineTo(s * 0.86f, s * 0.50f)
                            lineTo(s * 0.50f, s * 0.86f)
                            lineTo(s * 0.14f, s * 0.50f)
                            close()
                          }
                          drawPath(
                            path = diamond,
                            color = secondaryNeutralText.copy(alpha = 0.65f),
                            style = stroke
                          )
                        }
                      }
                    }
                  }

                  Spacer(modifier = Modifier.height(7.dp))

                  // Court libellé texte sous chaque cercle
                  Text(
                    text = "Item $itemNumber",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 11.5.sp,
                    fontWeight = if (isItemSelected) FontWeight.SemiBold else FontWeight.Normal,
                    color = if (isItemSelected) primaryNeutralText else secondaryNeutralText,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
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

@Composable
private fun PanierHybridPage(
  cartItems: Map<MarketplaceItem, Int>,
  selectedLocation: String,
  onAddToCart: (MarketplaceItem) -> Unit,
  onRemoveFromCart: (MarketplaceItem) -> Unit,
  onExploreClick: () -> Unit
) {
  val totalUsd = cartItems.entries.sumOf { (item, qty) -> item.priceUsd * qty }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(AppScreenBackground)
      .testTag("page_panier_content")
  ) {
    // En-tête fixe du Panier (reste immobile lors du défilement)
    Surface(
      color = AppScreenBackground,
      modifier = Modifier
        .fillMaxWidth()
        .padding(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
    ) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AppHighlightBubble,
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          ServiPlusBrandLogo(size = 40.dp)
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Panier Central ServiPlus",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 15.5.sp,
              color = AppTextPrimary,
              modifier = Modifier.testTag("active_page_title")
            )
            Text(
              text = "Livraison prévue vers $selectedLocation",
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.sp,
              color = AppTextSecondary
            )
          }
        }
      }
    }

    // Liste défilable des articles du panier
    LazyColumn(
      contentPadding = PaddingValues(
        start = 12.dp,
        end = 12.dp,
        top = 6.dp,
        bottom = if (cartItems.isEmpty()) 110.dp else 16.dp
      ),
      verticalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
    ) {
      if (cartItems.isEmpty()) {
        item {
          Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = AppWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
            ) {
              Text(
                text = "Votre panier est vide",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = AppTextPrimary
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = "Ajoutez des produits ou services locaux depuis l'Accueil ou les Offres.",
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.5.sp,
                color = AppTextSecondary
              )
              Spacer(modifier = Modifier.height(14.dp))
              Button(
                onClick = onExploreClick,
                colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
              ) {
                Text("Découvrir les services à Goma", color = Color.White, fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      } else {
        items(cartItems.entries.toList(), key = { it.key.id }) { (item, qty) ->
          Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = AppWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = item.title,
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 14.sp,
                  color = AppTextPrimary
                )
                Text(
                  text = "$${String.format("%.2f", item.priceUsd)} x $qty • ${item.neighborhood}",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  color = AppTextSecondary
                )
              }
              Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                  onClick = { onRemoveFromCart(item) },
                  modifier = Modifier.testTag("cart_minus_${item.id}")
                ) {
                  Icon(
                    imageVector = Icons.Filled.DeleteOutline,
                    contentDescription = "Retirer un article",
                    tint = AppTextSecondary
                  )
                }
                Text(
                  text = qty.toString(),
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 15.sp,
                  color = AppTextPrimary
                )
                IconButton(
                  onClick = { onAddToCart(item) },
                  modifier = Modifier.testTag("cart_plus_${item.id}")
                ) {
                  Icon(
                    imageVector = Icons.Filled.AddShoppingCart,
                    contentDescription = "Ajouter un exemplaire",
                    tint = AppPrimaryGreen
                  )
                }
              }
            }
          }
        }
      }
    }

    // Zone de validation du panier fixe en bas (reste immobile au-dessus de la barre de navigation inférieure)
    if (cartItems.isNotEmpty()) {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 104.dp)
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "Total estimé (Mobile Money / Cash Goma)",
              fontFamily = FontFamily.SansSerif,
              color = AppTextSecondary,
              fontSize = 12.5.sp
            )
            Text(
              text = "$${String.format("%.2f", totalUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 17.5.sp,
              color = AppTextPrimary
            )
          }
          Spacer(modifier = Modifier.height(10.dp))
          Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("checkout_button")
          ) {
            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Confirmer la commande à Goma",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          }
        }
      }
    }
  }
}

@Composable
private fun OffresHybridPage(
  items: List<MarketplaceItem>,
  onAddToCart: (MarketplaceItem) -> Unit
) {
  val listState = rememberLazyListState()
  val coroutineScope = rememberCoroutineScope()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(AppScreenBackground)
      .testTag("page_offres_content")
  ) {
    // En-tête fixe des Offres (reste immobile lors du défilement)
    Surface(
      color = AppScreenBackground,
      modifier = Modifier
        .fillMaxWidth()
        .padding(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
    ) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AppHighlightBubble,
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text(
            text = "OFFRES FLASH NORD-KIVU",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = AppTextPrimary,
            modifier = Modifier.testTag("active_page_title")
          )
          Spacer(modifier = Modifier.height(3.dp))
          Text(
            text = "Remises exclusives jusqu'à -25% chez les partenaires vérifiés de Goma.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.5.sp,
            color = AppTextSecondary
          )
        }
      }
    }

    // Liste défilable des offres sous l'en-tête fixe
    LazyColumn(
      state = listState,
      contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 110.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
    ) {
      items(items, key = { "offer_${it.id}" }) { item ->
        MarketplaceItemCard(item = item, onAddToCart = { onAddToCart(item) })
      }

      item(key = "offres_end_of_page_footer") {
        ServiPlusEndOfPageFooter(
          selectedLocation = "Goma",
          totalDisplayedCount = items.size,
          canLoadMore = false,
          isLoadingMore = false,
          onLoadMoreClick = {},
          onScrollToTopClick = {
            coroutineScope.launch { listState.animateScrollToItem(0) }
          }
        )
      }
    }
  }
}

@Composable
private fun ProfilHybridPage(
  selectedLocation: String,
  isDarkTheme: Boolean = false,
  onToggleDarkMode: () -> Unit = {}
) {
  val listState = rememberLazyListState()
  val coroutineScope = rememberCoroutineScope()

  LazyColumn(
    state = listState,
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 110.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .background(AppScreenBackground)
      .testTag("page_profil_content")
  ) {
    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(58.dp)
                .clip(CircleShape)
                .background(AppPrimaryGreen)
            ) {
              Text(
                text = "SP",
                fontFamily = FontFamily.SansSerif,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp
              )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = "Client ServiPlus Goma",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 16.5.sp,
                  color = AppTextPrimary,
                  modifier = Modifier.testTag("active_page_title")
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                  imageVector = Icons.Filled.VerifiedUser,
                  contentDescription = "Compte vérifié",
                  tint = AppPrimaryGreen,
                  modifier = Modifier.size(18.dp)
                )
              }
              Text(
                text = "Quartier : $selectedLocation",
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.5.sp,
                color = AppTextSecondary
              )
            }
          }
          Spacer(modifier = Modifier.height(14.dp))
          HorizontalDivider(color = AppSubtleDivider)
          Spacer(modifier = Modifier.height(12.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
          ) {
            ProfileStatColumn("14", "Commandes")
            ProfileStatColumn("+9", "Messages")
            ProfileStatColumn("4.9 ★", "Note Client")
          }
        }
      }
    }

    val profileSections = listOf(
      "Mode Sombre & Thème de l'application" to (if (isDarkTheme) "Thème Sombre actif (Goma de nuit) • Appuyez pour changer" else "Thème Clair actif • Appuyez pour passer en mode sombre"),
      "Mes commandes en cours à Goma" to "Suivi en direct et historique d'achats",
      "Adresses enregistrées (Nord-Kivu)" to "Himbi, Les Volcans, Katindo, Birere",
      "Moyens de paiement" to "M-Pesa, Airtel Money, Orange Money, Cash",
      "Prestataires & Boutiques favoris" to "12 partenaires vérifiés sauvegardés",
      "Sécurité & Paramètres du compte" to "Notifications, confidentialité et langue",
      "Aide & Support ServiPlus Goma" to "Assistance locale disponible 24h/24 et 7j/7"
    )

    items(profileSections) { (title, subtitle) ->
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
          .fillMaxWidth()
          .clickable(enabled = title.startsWith("Mode Sombre")) {
            onToggleDarkMode()
          }
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = title,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = AppTextPrimary
          )
          Spacer(modifier = Modifier.height(3.dp))
          Text(
            text = subtitle,
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            color = AppTextSecondary
          )
        }
      }
    }

    item(key = "profil_end_of_page_footer") {
      ServiPlusEndOfPageFooter(
        selectedLocation = selectedLocation,
        totalDisplayedCount = profileSections.size,
        canLoadMore = false,
        isLoadingMore = false,
        onLoadMoreClick = {},
        onScrollToTopClick = {
          coroutineScope.launch { listState.animateScrollToItem(0) }
        }
      )
    }
  }
}

/**
 * Pied de page affiché lorsque l'utilisateur arrive tout en bas de la liste :
 * - Fond Blanc #FFFFFF avec ombre légère
 * - Icône et bouton principal en vert #1BAC61
 * - Titre en noir #111B21 et sous-texte en gris #667781
 * - Permet de charger plus de services ou de remonter en haut de la page
 */
@Composable
private fun ServiPlusEndOfPageFooter(
  selectedLocation: String,
  totalDisplayedCount: Int,
  canLoadMore: Boolean,
  isLoadingMore: Boolean,
  onLoadMoreClick: () -> Unit,
  onScrollToTopClick: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier
      .fillMaxWidth()
      .padding(top = 4.dp)
      .testTag("end_of_page_footer")
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 18.dp)
    ) {
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(42.dp)
          .clip(CircleShape)
          .background(AppHighlightBubble)
      ) {
        if (isLoadingMore) {
          CircularProgressIndicator(
            color = AppPrimaryGreen,
            strokeWidth = 2.5.dp,
            modifier = Modifier
              .size(22.dp)
              .testTag("end_of_page_loading_spinner")
          )
        } else {
          Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = "Fin de la liste",
            tint = AppPrimaryGreen,
            modifier = Modifier.size(24.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      Text(
        text = if (isLoadingMore) {
          "Chargement d'autres services à $selectedLocation..."
        } else {
          "Vous êtes arrivé à la fin de la page"
        },
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 14.5.sp,
        color = AppTextPrimary
      )

      Spacer(modifier = Modifier.height(4.dp))

      Text(
        text = "$totalDisplayedCount éléments affichés pour $selectedLocation • ServiPlus Nord-Kivu",
        fontFamily = FontFamily.SansSerif,
        fontSize = 12.sp,
        color = AppTextSecondary
      )

      Spacer(modifier = Modifier.height(14.dp))

      Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        if (canLoadMore) {
          Surface(
            onClick = onLoadMoreClick,
            shape = RoundedCornerShape(50),
            color = AppHighlightBubble,
            modifier = Modifier.testTag("load_more_bottom_button")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.Refresh,
                contentDescription = null,
                tint = AppPrimaryGreen,
                modifier = Modifier.size(15.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Voir plus de services",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = AppPrimaryGreen
              )
            }
          }
        }

        Surface(
          onClick = onScrollToTopClick,
          shape = RoundedCornerShape(50),
          color = AppPrimaryGreen,
          modifier = Modifier.testTag("scroll_to_top_bottom_button")
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.KeyboardArrowUp,
              contentDescription = "Remonter en haut",
              tint = Color.White,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Remonter en haut",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp,
              color = Color.White
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ProfileStatColumn(value: String, label: String) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Text(
      text = value,
      fontFamily = FontFamily.SansSerif,
      fontWeight = FontWeight.Bold,
      fontSize = 16.sp,
      color = AppPrimaryGreen
    )
    Text(
      text = label,
      fontFamily = FontFamily.SansSerif,
      fontSize = 11.5.sp,
      color = AppTextSecondary
    )
  }
}
