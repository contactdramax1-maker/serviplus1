package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Cable
import androidx.compose.material.icons.filled.Carpenter
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.ElectricalServices
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.EvStation
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.FireExtinguisher
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.Hardware
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.Icecream
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.LocalBar
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.LocalDining
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.LocalGroceryStore
import androidx.compose.material.icons.filled.LocalLaundryService
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocalPizza
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.MiscellaneousServices
import androidx.compose.material.icons.filled.OutdoorGrill
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Plumbing
import androidx.compose.material.icons.filled.Power
import androidx.compose.material.icons.filled.PropaneTank
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Router
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.SetMeal
import androidx.compose.material.icons.filled.SettingsInputComponent
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SolarPower
import androidx.compose.material.icons.filled.SoupKitchen
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MarketplaceItem
import com.example.model.ServiPlusSampleData
import com.example.model.ServiceCategoryItem
import com.example.model.normalizeSearchText
import com.example.model.resolveProductVisualStyle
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

data class CategorieSubSpecialtyItem(
  val id: String,
  val title: String,
  val subtitleTag: String,
  val priceFromUsd: Double,
  val neighborhood: String,
  val etaOrBadge: String,
  val icon: ImageVector,
  val accentColor: Color,
  val description: String,
  val linkedMarketplaceItem: MarketplaceItem
)

data class CategorieDepartmentEntry(
  val index: Int,
  val categoryId: String?,
  val sidebarTitle: String,
  val fullTitle: String,
  val countBadge: String,
  val icon: ImageVector,
  val accentColor: Color,
  val lightBgColor: Color,
  val darkBgColor: Color,
  val bannerTag: String,
  val bannerTitle: String,
  val bannerSubtitle: String,
  val bannerNeighborhood: String,
  val bannerPriceLabel: String,
  val bannerFeaturedItem: MarketplaceItem,
  val subSpecialties: List<CategorieSubSpecialtyItem>,
  val featuredItems: List<MarketplaceItem>,
  val verifiedPartnerName: String,
  val verifiedPartnerRole: String,
  val verifiedPartnerEta: String,
  val verifiedPartnerRating: Double
)

private enum class CategorieQuickFilter(val label: String) {
  TOUT("Tous les rayons"),
  EXPRESS("Urgence & Express"),
  PRODUITS("Produits & Achats"),
  PROS("Artisans & Devis"),
  PROMOS("Promos -15% à -25%")
}

@Composable
fun ServiPlusRichCategoriePage(
  categories: List<ServiceCategoryItem>,
  selectedCategoryId: String?,
  selectedLocation: String = "Goma",
  onSelectCategory: (String?) -> Unit,
  onAddToCart: (MarketplaceItem) -> Unit,
  onNavigateToHomeWithFilter: (String?, String) -> Unit = { _, _ -> },
  onOpenChatWithVendor: ((String) -> Unit)? = null,
  onBackToHome: () -> Unit = {}
) {
  val isDark = LocalServiColors.current.isDark
  val departments = remember { buildGomaDepartmentsCatalog() }

  var selectedSidebarIndex by rememberSaveable { mutableIntStateOf(0) }
  var selectedGridItemIndex by rememberSaveable { mutableIntStateOf(-1) }
  var searchQuery by rememberSaveable { mutableStateOf("") }
  var activeQuickFilter by rememberSaveable { mutableStateOf(CategorieQuickFilter.TOUT) }

  // Synchroniser la catégorie sélectionnée si elle provient de l'écran d'accueil
  LaunchedEffect(selectedCategoryId) {
    if (selectedCategoryId != null) {
      val matchedIdx = departments.indexOfFirst { it.categoryId == selectedCategoryId }
      if (matchedIdx >= 0 && matchedIdx != selectedSidebarIndex) {
        selectedSidebarIndex = matchedIdx
        selectedGridItemIndex = -1
      }
    }
  }

  val activeDepartment = departments.getOrElse(selectedSidebarIndex) { departments.first() }
  val normalizedSearch = remember(searchQuery) { normalizeSearchText(searchQuery) }

  // Filtrage dynamique des 12 sous-catégories selon la recherche ou le filtre rapide
  val displayedSubSpecialties = remember(activeDepartment, normalizedSearch, activeQuickFilter) {
    val allSubs = if (normalizedSearch.isNotBlank()) {
      departments.flatMap { it.subSpecialties }.distinctBy { it.title }.filter { sub ->
        normalizeSearchText(sub.title).contains(normalizedSearch) ||
          normalizeSearchText(sub.subtitleTag).contains(normalizedSearch) ||
          normalizeSearchText(sub.description).contains(normalizedSearch) ||
          normalizeSearchText(sub.neighborhood).contains(normalizedSearch)
      }
    } else {
      activeDepartment.subSpecialties
    }

    val filteredByChip = when (activeQuickFilter) {
      CategorieQuickFilter.TOUT -> allSubs
      CategorieQuickFilter.EXPRESS -> allSubs.filter {
        it.etaOrBadge.contains("min", ignoreCase = true) ||
          it.etaOrBadge.contains("24/7", ignoreCase = true) ||
          it.etaOrBadge.contains("Express", ignoreCase = true) ||
          it.etaOrBadge.contains("Urgence", ignoreCase = true)
      }
      CategorieQuickFilter.PRODUITS -> allSubs.filter {
        it.priceFromUsd >= 10.0 && !it.subtitleTag.contains("Devis", ignoreCase = true)
      }
      CategorieQuickFilter.PROS -> allSubs.filter {
        it.subtitleTag.contains("Pro", ignoreCase = true) ||
          it.subtitleTag.contains("Pose", ignoreCase = true) ||
          it.subtitleTag.contains("Devis", ignoreCase = true) ||
          it.etaOrBadge.contains("Garanti", ignoreCase = true) ||
          it.etaOrBadge.contains("Artisan", ignoreCase = true)
      }
      CategorieQuickFilter.PROMOS -> allSubs.filter {
        it.etaOrBadge.contains("%") || it.linkedMarketplaceItem.oldPriceUsd != null
      }
    }
    if (filteredByChip.isEmpty()) activeDepartment.subSpecialties else filteredByChip
  }

  val selectedSubSpecialty = displayedSubSpecialties.getOrNull(selectedGridItemIndex)

  val pageBg = AppWhite
  val sidebarBg = if (isDark) Color(0xFF151F27) else Color(0xFFF4F6F8)
  val dividerColor = AppSubtleDivider

  BoxWithConstraints(
    modifier = Modifier
      .fillMaxSize()
      .background(pageBg)
      .testTag("page_categorie_content")
  ) {
    val screenW = maxWidth
    val isCompactPhone = screenW < 360.dp
    val isLargePhone = screenW >= 410.dp

    // Dimensions et tailles de police adaptatives selon la largeur réelle du téléphone
    val sidebarWidth = (screenW * 0.27f).coerceIn(88.dp, 114.dp)
    val rightContentPadding = if (isCompactPhone) 8.dp else 12.dp
    val headerTitleSp = if (isCompactPhone) 16.sp else if (isLargePhone) 18.5.sp else 17.5.sp
    val headerSubSp = if (isCompactPhone) 10.5.sp else 11.5.sp
    val sidebarTitleSp = if (isCompactPhone) 10.sp else 11.sp
    val sidebarTitleLineHeight = if (isCompactPhone) 12.sp else 13.5.sp
    val sidebarBadgeSp = if (isCompactPhone) 8.8.sp else 9.5.sp
    val bannerTitleSp = if (isCompactPhone) 12.5.sp else 13.5.sp
    val bannerSubSp = if (isCompactPhone) 10.5.sp else 11.2.sp
    val sectionTitleSp = if (isCompactPhone) 13.sp else 14.5.sp
    val gridCircleSize = if (isCompactPhone) 44.dp else if (isLargePhone) 54.dp else 50.dp
    val gridIconSize = if (isCompactPhone) 20.dp else 23.dp
    val gridTitleSp = if (isCompactPhone) 10.sp else 11.sp
    val gridTitleLineHeight = if (isCompactPhone) 12.sp else 13.2.sp
    val gridSubSp = if (isCompactPhone) 8.8.sp else 9.5.sp

    Column(
      modifier = Modifier
        .fillMaxSize()
        .background(pageBg)
    ) {
      // ========================================================
      // 1. EN-TÊTE SUPÉRIEUR RICHE : Titre, Localisation Goma, Recherche rapide & Filtres
      // ========================================================
      Surface(
        color = pageBg,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(
              horizontal = if (isCompactPhone) 10.dp else 14.dp,
              vertical = if (isCompactPhone) 8.dp else 10.dp
            )
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.weight(1f)
            ) {
              Surface(
                onClick = onBackToHome,
                shape = CircleShape,
                color = AppSearchBarBg,
                modifier = Modifier.size(if (isCompactPhone) 32.dp else 36.dp)
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Retour à l'accueil",
                    tint = AppTextPrimary,
                    modifier = Modifier.size(if (isCompactPhone) 16.dp else 18.dp)
                  )
                }
              }
              Spacer(modifier = Modifier.width(if (isCompactPhone) 8.dp else 10.dp))
              Column(modifier = Modifier.weight(1f)) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Text(
                    text = "Catégories & Métiers",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = headerTitleSp,
                    lineHeight = (headerTitleSp.value + 3f).sp,
                    color = AppTextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                      .weight(1f, fill = false)
                      .testTag("active_page_title")
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = AppHighlightBubble
                  ) {
                    Text(
                      text = "10 rayons",
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = if (isCompactPhone) 9.sp else 10.sp,
                      color = AppPrimaryGreen,
                      maxLines = 1,
                      modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                  }
                }
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = AppPrimaryGreen,
                    modifier = Modifier.size(12.dp)
                  )
                  Spacer(modifier = Modifier.width(3.dp))
                  Text(
                    text = "$selectedLocation • 310+ prestataires & produits vérifiés",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = headerSubSp,
                    lineHeight = (headerSubSp.value + 3f).sp,
                    color = AppTextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          // Barre de recherche instantanée dans les catégories et métiers
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = AppSearchBarBg,
            modifier = Modifier
              .fillMaxWidth()
              .height(if (isCompactPhone) 36.dp else 40.dp)
              .testTag("categorie_search_bar")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = "Rechercher une catégorie",
                tint = AppTextSecondary,
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
              ) {
                if (searchQuery.isEmpty()) {
                  Text(
                    text = "Chercher dans ${activeDepartment.sidebarTitle} (ex: Solaire, Tilapia...)",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = if (isCompactPhone) 11.sp else 12.sp,
                    color = AppTextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                }
                BasicTextField(
                  value = searchQuery,
                  onValueChange = {
                    searchQuery = it
                    selectedGridItemIndex = -1
                  },
                  singleLine = true,
                  textStyle = TextStyle(
                    fontFamily = FontFamily.SansSerif,
                    fontSize = if (isCompactPhone) 11.5.sp else 12.5.sp,
                    fontWeight = FontWeight.Medium,
                    color = AppTextPrimary
                  ),
                  cursorBrush = SolidColor(AppPrimaryGreen),
                  modifier = Modifier.fillMaxWidth()
                )
              }
              if (searchQuery.isNotEmpty()) {
                IconButton(
                  onClick = {
                    searchQuery = ""
                    selectedGridItemIndex = -1
                  },
                  modifier = Modifier.size(24.dp)
                ) {
                  Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Effacer la recherche",
                    tint = AppTextSecondary,
                    modifier = Modifier.size(14.dp)
                  )
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(7.dp))

          // Puces de filtrage rapide par type de besoin à Goma
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            items(CategorieQuickFilter.entries) { filter ->
              val isSelected = activeQuickFilter == filter
              Surface(
                onClick = {
                  activeQuickFilter = filter
                  selectedGridItemIndex = -1
                },
                shape = RoundedCornerShape(50),
                color = if (isSelected) AppPrimaryGreen else AppSearchBarBg
              ) {
                Text(
                  text = filter.label,
                  fontFamily = FontFamily.SansSerif,
                  fontSize = if (isCompactPhone) 10.2.sp else 11.sp,
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                  color = if (isSelected) Color.White else AppTextPrimary,
                  maxLines = 1,
                  modifier = Modifier.padding(
                    horizontal = if (isCompactPhone) 9.dp else 11.dp,
                    vertical = 5.dp
                  )
                )
              }
            }
          }
        }
      }

      HorizontalDivider(color = dividerColor, thickness = 1.dp)

      // ========================================================
      // 2. CORPS SCINDÉ : Barre latérale des 10 rayons à gauche + Contenu enrichi à droite
      // ========================================================
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .weight(1f)
          .background(pageBg)
      ) {
        // --------------------------------------------------------
        // GAUCHE : Barre latérale verticale adaptative avec icônes métier, compteurs et indicateur actif
        // --------------------------------------------------------
        LazyColumn(
          contentPadding = PaddingValues(top = 6.dp, bottom = 110.dp),
          modifier = Modifier
            .width(sidebarWidth)
            .fillMaxHeight()
            .background(sidebarBg)
            .testTag("categories_left_sidebar")
        ) {
          items(departments.size) { index ->
            val dept = departments[index]
            val isSelected = selectedSidebarIndex == index
            val iconContainerBg = if (isSelected) {
              dept.accentColor.copy(alpha = if (isDark) 0.25f else 0.14f)
            } else {
              Color.Transparent
            }

            Box(
              modifier = Modifier
                .fillMaxWidth()
                .background(if (isSelected) pageBg else sidebarBg)
                .clickable {
                  selectedSidebarIndex = index
                  selectedGridItemIndex = -1
                  searchQuery = ""
                  onSelectCategory(dept.categoryId)
                }
                .padding(vertical = if (isCompactPhone) 6.dp else 8.dp)
                .testTag("sidebar_category_$index"),
              contentAlignment = Alignment.CenterStart
            ) {
              if (isSelected) {
                Box(
                  modifier = Modifier
                    .align(Alignment.CenterStart)
                    .width(3.5.dp)
                    .height(34.dp)
                    .clip(RoundedCornerShape(topEnd = 4.dp, bottomEnd = 4.dp))
                    .background(dept.accentColor)
                    .testTag("sidebar_selected_indicator")
                )
              }

              Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = if (isCompactPhone) 4.dp else 6.dp)
              ) {
                Box(
                  contentAlignment = Alignment.Center,
                  modifier = Modifier
                    .size(if (isCompactPhone) 30.dp else 34.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(iconContainerBg)
                ) {
                  Icon(
                    imageVector = dept.icon,
                    contentDescription = dept.sidebarTitle,
                    tint = if (isSelected) dept.accentColor else AppTextSecondary,
                    modifier = Modifier.size(if (isCompactPhone) 17.dp else 19.dp)
                  )
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = dept.sidebarTitle,
                  fontFamily = FontFamily.SansSerif,
                  fontSize = sidebarTitleSp,
                  lineHeight = sidebarTitleLineHeight,
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                  color = if (isSelected) AppTextPrimary else AppTextSecondary,
                  textAlign = TextAlign.Center,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(1.5.dp))
                Text(
                  text = dept.countBadge,
                  fontFamily = FontFamily.SansSerif,
                  fontSize = sidebarBadgeSp,
                  lineHeight = (sidebarBadgeSp.value + 2f).sp,
                  fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                  color = if (isSelected) dept.accentColor else AppTextSecondary.copy(alpha = 0.75f),
                  textAlign = TextAlign.Center,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
              }
            }
          }
        }

        VerticalDivider(color = dividerColor, thickness = 1.dp)

        // --------------------------------------------------------
        // DROITE : Contenu principal du rayon sélectionné
        // --------------------------------------------------------
        Column(
          modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .background(pageBg)
            .verticalScroll(rememberScrollState())
            .padding(
              start = rightContentPadding,
              end = rightContentPadding,
              top = 10.dp,
              bottom = 114.dp
            )
            .testTag("categories_right_main_content")
        ) {
          // A. BANNIÈRE VEDETTE DU RAYON (avec offre réelle, quartier Goma et bouton d'action)
          val bannerBg = if (isDark) activeDepartment.darkBgColor else activeDepartment.lightBgColor
          Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = bannerBg),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            modifier = Modifier
              .fillMaxWidth()
              .border(
                width = 1.dp,
                color = activeDepartment.accentColor.copy(alpha = 0.28f),
                shape = RoundedCornerShape(14.dp)
              )
              .testTag("categories_promo_banner_placeholder")
          ) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(if (isCompactPhone) 10.dp else 12.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Surface(
                  shape = RoundedCornerShape(50),
                  color = activeDepartment.accentColor
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.5.dp)
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Bolt,
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(11.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                      text = activeDepartment.bannerTag,
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = if (isCompactPhone) 9.sp else 10.sp,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis,
                      color = Color.White
                    )
                  }
                }

                Spacer(modifier = Modifier.width(4.dp))

                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.weight(1f, fill = false)
                ) {
                  Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = activeDepartment.accentColor,
                    modifier = Modifier.size(11.dp)
                  )
                  Spacer(modifier = Modifier.width(2.dp))
                  Text(
                    text = activeDepartment.bannerNeighborhood,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = if (isCompactPhone) 9.5.sp else 10.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = AppTextPrimary
                  )
                }
              }

              Spacer(modifier = Modifier.height(7.dp))

              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
              ) {
                Box(
                  contentAlignment = Alignment.Center,
                  modifier = Modifier
                    .size(if (isCompactPhone) 40.dp else 44.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(activeDepartment.accentColor.copy(alpha = 0.16f))
                ) {
                  Icon(
                    imageVector = activeDepartment.icon,
                    contentDescription = activeDepartment.fullTitle,
                    tint = activeDepartment.accentColor,
                    modifier = Modifier.size(if (isCompactPhone) 21.dp else 24.dp)
                  )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = activeDepartment.bannerTitle,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = bannerTitleSp,
                    lineHeight = (bannerTitleSp.value + 3.2f).sp,
                    color = AppTextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                  )
                  Spacer(modifier = Modifier.height(2.dp))
                  Text(
                    text = activeDepartment.bannerSubtitle,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = bannerSubSp,
                    lineHeight = (bannerSubSp.value + 3f).sp,
                    color = AppTextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                  )
                }
              }

              Spacer(modifier = Modifier.height(8.dp))

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(
                  text = activeDepartment.bannerPriceLabel,
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = if (isCompactPhone) 11.sp else 12.sp,
                  lineHeight = 14.5.sp,
                  color = activeDepartment.accentColor,
                  maxLines = 2,
                  overflow = TextOverflow.Ellipsis,
                  modifier = Modifier
                    .weight(1f)
                    .padding(end = 6.dp)
                )

                Surface(
                  onClick = { onAddToCart(activeDepartment.bannerFeaturedItem) },
                  shape = RoundedCornerShape(8.dp),
                  color = AppPrimaryGreen
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(
                      horizontal = if (isCompactPhone) 8.dp else 10.dp,
                      vertical = 6.dp
                    )
                  ) {
                    Icon(
                      imageVector = Icons.Filled.AddShoppingCart,
                      contentDescription = "Commander l'offre vedette",
                      tint = Color.White,
                      modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                      text = "Commander",
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = if (isCompactPhone) 10.sp else 11.sp,
                      maxLines = 1,
                      color = Color.White
                    )
                  }
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          // B. EN-TÊTE DE LA GRILLE 3x4 DES SOUS-CATÉGORIES & MÉTIERS
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column(
              modifier = Modifier
                .weight(1f)
                .padding(end = 6.dp)
            ) {
              Text(
                text = activeDepartment.fullTitle,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = sectionTitleSp,
                lineHeight = (sectionTitleSp.value + 3f).sp,
                color = AppTextPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.testTag("categories_recommendations_title")
              )
              Text(
                text = "Touchez une spécialité pour voir le tarif & commander",
                fontFamily = FontFamily.SansSerif,
                fontSize = if (isCompactPhone) 10.sp else 11.sp,
                lineHeight = 13.5.sp,
                color = AppTextSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
              )
            }
            Surface(
              shape = RoundedCornerShape(50),
              color = AppSearchBarBg
            ) {
              Text(
                text = "${displayedSubSpecialties.size} choix",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.SemiBold,
                fontSize = if (isCompactPhone) 9.5.sp else 10.5.sp,
                maxLines = 1,
                color = AppTextSecondary,
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
              )
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // C. GRILLE 3 COLONNES × 4 LIGNES (12 SPÉCIALITÉS RÉELLES PAR CATÉGORIE)
          val gridItems = displayedSubSpecialties.take(12)
          val rowCount = ((gridItems.size + 2) / 3).coerceAtLeast(1)

          Column(
            verticalArrangement = Arrangement.spacedBy(if (isCompactPhone) 8.dp else 11.dp),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("categories_recommendations_grid_3x4")
          ) {
            for (row in 0 until rowCount) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(if (isCompactPhone) 4.dp else 6.dp)
              ) {
                for (col in 0 until 3) {
                  val itemIndex = row * 3 + col
                  val itemNumber = itemIndex + 1
                  val subItem = gridItems.getOrNull(itemIndex)

                  if (subItem != null) {
                    val isItemSelected = selectedGridItemIndex == itemIndex
                    val circleBg = if (isItemSelected) {
                      subItem.accentColor.copy(alpha = if (isDark) 0.30f else 0.18f)
                    } else {
                      subItem.accentColor.copy(alpha = if (isDark) 0.16f else 0.10f)
                    }

                    Column(
                      horizontalAlignment = Alignment.CenterHorizontally,
                      modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                          if (isItemSelected) {
                            subItem.accentColor.copy(alpha = if (isDark) 0.14f else 0.07f)
                          } else {
                            Color.Transparent
                          }
                        )
                        .border(
                          width = if (isItemSelected) 1.2.dp else 0.dp,
                          color = if (isItemSelected) subItem.accentColor else Color.Transparent,
                          shape = RoundedCornerShape(10.dp)
                        )
                        .clickable {
                          selectedGridItemIndex = if (isItemSelected) -1 else itemIndex
                        }
                        .padding(vertical = 5.dp, horizontal = 2.dp)
                        .testTag("recommendation_grid_item_$itemNumber")
                    ) {
                      Box(contentAlignment = Alignment.TopEnd) {
                        Box(
                          contentAlignment = Alignment.Center,
                          modifier = Modifier
                            .size(gridCircleSize)
                            .clip(CircleShape)
                            .background(circleBg)
                            .border(
                              width = if (isItemSelected) 1.5.dp else 1.dp,
                              color = if (isItemSelected) subItem.accentColor else subItem.accentColor.copy(alpha = 0.25f),
                              shape = CircleShape
                            )
                        ) {
                          Icon(
                            imageVector = subItem.icon,
                            contentDescription = subItem.title,
                            tint = subItem.accentColor,
                            modifier = Modifier.size(gridIconSize)
                          )
                        }

                        // Petit badge de tarif en haut à droite du cercle
                        Surface(
                          shape = RoundedCornerShape(50),
                          color = if (isItemSelected) subItem.accentColor else AppSearchBarBg,
                          shadowElevation = 1.dp
                        ) {
                          Text(
                            text = "$${subItem.priceFromUsd.toInt()}",
                            fontFamily = FontFamily.SansSerif,
                            fontSize = if (isCompactPhone) 8.sp else 8.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            color = if (isItemSelected) Color.White else AppTextPrimary,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                          )
                        }
                      }

                      Spacer(modifier = Modifier.height(4.dp))

                      Text(
                        text = subItem.title,
                        fontFamily = FontFamily.SansSerif,
                        fontSize = gridTitleSp,
                        lineHeight = gridTitleLineHeight,
                        fontWeight = if (isItemSelected) FontWeight.Bold else FontWeight.SemiBold,
                        color = AppTextPrimary,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth()
                      )

                      Spacer(modifier = Modifier.height(1.dp))

                      Text(
                        text = subItem.etaOrBadge,
                        fontFamily = FontFamily.SansSerif,
                        fontSize = gridSubSp,
                        lineHeight = (gridSubSp.value + 2f).sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isItemSelected) subItem.accentColor else AppTextSecondary,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.fillMaxWidth()
                      )
                    }
                  } else {
                    Spacer(modifier = Modifier.weight(1f))
                  }
                }
              }
            }
          }

          // D. FICHE DÉTAILLÉE INTERACTIVE DE LA SPÉCIALITÉ SÉLECTIONNÉE DANS LA GRILLE 3x4
          AnimatedVisibility(
            visible = selectedSubSpecialty != null,
            enter = expandVertically(tween(220)) + fadeIn(tween(180)),
            exit = shrinkVertically(tween(180)) + fadeOut(tween(140))
          ) {
            val sub = selectedSubSpecialty
            if (sub != null) {
              Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                  containerColor = if (isDark) Color(0xFF1A2630) else Color(0xFFF6FBF8)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(top = 12.dp)
                  .border(
                    width = 1.dp,
                    color = sub.accentColor.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(14.dp)
                  )
                  .testTag("selected_subspecialty_detail_card")
              ) {
                Column(modifier = Modifier.padding(if (isCompactPhone) 10.dp else 12.dp)) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      modifier = Modifier
                        .weight(1f)
                        .padding(end = 6.dp)
                    ) {
                      Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                          .size(if (isCompactPhone) 34.dp else 38.dp)
                          .clip(RoundedCornerShape(10.dp))
                          .background(sub.accentColor.copy(alpha = 0.16f))
                      ) {
                        Icon(
                          imageVector = sub.icon,
                          contentDescription = sub.title,
                          tint = sub.accentColor,
                          modifier = Modifier.size(if (isCompactPhone) 18.dp else 20.dp)
                        )
                      }
                      Spacer(modifier = Modifier.width(8.dp))
                      Column(modifier = Modifier.weight(1f)) {
                        Text(
                          text = sub.title,
                          fontFamily = FontFamily.SansSerif,
                          fontWeight = FontWeight.ExtraBold,
                          fontSize = if (isCompactPhone) 12.5.sp else 13.5.sp,
                          lineHeight = 16.sp,
                          color = AppTextPrimary,
                          maxLines = 2,
                          overflow = TextOverflow.Ellipsis
                        )
                        Text(
                          text = "${sub.subtitleTag} • ${sub.neighborhood}",
                          fontFamily = FontFamily.SansSerif,
                          fontSize = if (isCompactPhone) 10.sp else 11.sp,
                          lineHeight = 13.5.sp,
                          color = AppTextSecondary,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis
                        )
                      }
                    }
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = sub.accentColor.copy(alpha = 0.15f)
                    ) {
                      Text(
                        text = sub.etaOrBadge,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (isCompactPhone) 9.sp else 10.sp,
                        maxLines = 1,
                        color = sub.accentColor,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                      )
                    }
                  }

                  Spacer(modifier = Modifier.height(7.dp))

                  Text(
                    text = sub.description,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = if (isCompactPhone) 10.8.sp else 11.5.sp,
                    lineHeight = if (isCompactPhone) 14.5.sp else 15.5.sp,
                    color = AppTextSecondary
                  )

                  Spacer(modifier = Modifier.height(9.dp))

                  Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Column(
                      modifier = Modifier
                        .weight(1f)
                        .padding(end = 6.dp)
                    ) {
                      Text(
                        text = "Tarif indicatif Goma",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 9.5.sp,
                        color = AppTextSecondary,
                        maxLines = 1
                      )
                      Text(
                        text = "Dès $${String.format("%.2f", sub.priceFromUsd)}",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = if (isCompactPhone) 13.sp else 14.5.sp,
                        color = AppTextPrimary,
                        maxLines = 1
                      )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                      if (onOpenChatWithVendor != null) {
                        Surface(
                          onClick = { onOpenChatWithVendor(activeDepartment.verifiedPartnerName) },
                          shape = RoundedCornerShape(8.dp),
                          color = AppSearchBarBg
                        ) {
                          Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(
                              horizontal = if (isCompactPhone) 7.dp else 9.dp,
                              vertical = 6.dp
                            )
                          ) {
                            Icon(
                              imageVector = Icons.Filled.ChatBubbleOutline,
                              contentDescription = "Discuter avec le prestataire",
                              tint = AppTextPrimary,
                              modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                              text = "Devis",
                              fontFamily = FontFamily.SansSerif,
                              fontWeight = FontWeight.Bold,
                              fontSize = if (isCompactPhone) 10.sp else 11.sp,
                              maxLines = 1,
                              color = AppTextPrimary
                            )
                          }
                        }
                      }

                      Surface(
                        onClick = { onAddToCart(sub.linkedMarketplaceItem) },
                        shape = RoundedCornerShape(8.dp),
                        color = AppPrimaryGreen,
                        modifier = Modifier.testTag("add_subspecialty_to_cart_button")
                      ) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          modifier = Modifier.padding(
                            horizontal = if (isCompactPhone) 8.dp else 10.dp,
                            vertical = 6.dp
                          )
                        ) {
                          Icon(
                            imageVector = Icons.Filled.AddShoppingCart,
                            contentDescription = "Ajouter au panier",
                            tint = Color.White,
                            modifier = Modifier.size(12.dp)
                          )
                          Spacer(modifier = Modifier.width(3.dp))
                          Text(
                            text = "Commander",
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Bold,
                            fontSize = if (isCompactPhone) 10.sp else 11.sp,
                            maxLines = 1,
                            color = Color.White
                          )
                        }
                      }
                    }
                  }
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(16.dp))

          // E. OFFRES & SERVICES DISPONIBLES DANS CE RAYON À GOMA
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "Offres & Services du rayon",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = if (isCompactPhone) 12.5.sp else 13.5.sp,
              color = AppTextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier
                .weight(1f)
                .padding(end = 6.dp)
            )
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .clickable {
                  onNavigateToHomeWithFilter(activeDepartment.categoryId, "")
                }
                .padding(horizontal = 4.dp, vertical = 2.dp)
            ) {
              Text(
                text = "Voir sur l'accueil",
                fontFamily = FontFamily.SansSerif,
                fontSize = if (isCompactPhone) 10.sp else 11.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                color = AppSecondaryTeal
              )
              Spacer(modifier = Modifier.width(2.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = AppSecondaryTeal,
                modifier = Modifier.size(11.dp)
              )
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            activeDepartment.featuredItems.forEach { item ->
              val style = resolveProductVisualStyle(item, isDark)
              Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                  containerColor = if (isDark) Color(0xFF162028) else Color(0xFFF9FAFB)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .border(
                    width = 1.dp,
                    color = AppSubtleDivider,
                    shape = RoundedCornerShape(12.dp)
                  )
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(if (isCompactPhone) 8.dp else 10.dp)
                ) {
                  Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                      .size(if (isCompactPhone) 42.dp else 48.dp)
                      .clip(RoundedCornerShape(10.dp))
                      .background(style.containerBg)
                  ) {
                    Icon(
                      imageVector = style.icon,
                      contentDescription = item.title,
                      tint = style.iconTint,
                      modifier = Modifier.size(if (isCompactPhone) 20.dp else 23.dp)
                    )
                  }

                  Spacer(modifier = Modifier.width(8.dp))

                  Column(modifier = Modifier.weight(1f)) {
                    Text(
                      text = item.title,
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = if (isCompactPhone) 11.5.sp else 12.5.sp,
                      lineHeight = if (isCompactPhone) 14.sp else 15.5.sp,
                      color = AppTextPrimary,
                      maxLines = 2,
                      overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      modifier = Modifier.fillMaxWidth()
                    ) {
                      Icon(
                        imageVector = Icons.Filled.LocationOn,
                        contentDescription = null,
                        tint = AppTextSecondary,
                        modifier = Modifier.size(11.dp)
                      )
                      Spacer(modifier = Modifier.width(2.dp))
                      Text(
                        text = item.neighborhood,
                        fontFamily = FontFamily.SansSerif,
                        fontSize = if (isCompactPhone) 9.8.sp else 10.5.sp,
                        color = AppTextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                      )
                      Spacer(modifier = Modifier.width(6.dp))
                      Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = AppPrimaryGreen,
                        modifier = Modifier.size(11.dp)
                      )
                      Spacer(modifier = Modifier.width(2.dp))
                      Text(
                        text = item.rating.toString(),
                        fontFamily = FontFamily.SansSerif,
                        fontSize = if (isCompactPhone) 9.8.sp else 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppTextPrimary,
                        maxLines = 1
                      )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                      modifier = Modifier.fillMaxWidth(),
                      horizontalArrangement = Arrangement.SpaceBetween,
                      verticalAlignment = Alignment.CenterVertically
                    ) {
                      Row(
                        verticalAlignment = Alignment.Bottom,
                        modifier = Modifier
                          .weight(1f)
                          .padding(end = 4.dp)
                      ) {
                        Text(
                          text = "$${String.format("%.2f", item.priceUsd)}",
                          fontFamily = FontFamily.SansSerif,
                          fontWeight = FontWeight.ExtraBold,
                          fontSize = if (isCompactPhone) 12.5.sp else 13.5.sp,
                          color = AppTextPrimary,
                          maxLines = 1
                        )
                        if (item.oldPriceUsd != null) {
                          Spacer(modifier = Modifier.width(4.dp))
                          Text(
                            text = "$${String.format("%.2f", item.oldPriceUsd)}",
                            fontFamily = FontFamily.SansSerif,
                            fontSize = if (isCompactPhone) 9.5.sp else 10.5.sp,
                            color = AppTextSecondary,
                            maxLines = 1,
                            textDecoration = TextDecoration.LineThrough
                          )
                        }
                      }

                      Surface(
                        onClick = { onAddToCart(item) },
                        shape = RoundedCornerShape(8.dp),
                        color = AppPrimaryGreen
                      ) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                        ) {
                          Icon(
                            imageVector = Icons.Filled.AddShoppingCart,
                            contentDescription = "Ajouter au panier",
                            tint = Color.White,
                            modifier = Modifier.size(11.dp)
                          )
                          Spacer(modifier = Modifier.width(3.dp))
                          Text(
                            text = "Ajouter",
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Bold,
                            fontSize = if (isCompactPhone) 10.sp else 10.5.sp,
                            maxLines = 1,
                            color = Color.White
                          )
                        }
                      }
                    }
                  }
                }
              }
            }
          }

          Spacer(modifier = Modifier.height(14.dp))

          // F. PARTENAIRE VÉRIFIÉ & DEVIS EXPRESS À GOMA
          Card(
            shape = RoundedCornerShape(13.dp),
            colors = CardDefaults.cardColors(containerColor = AppHighlightBubble),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(modifier = Modifier.padding(if (isCompactPhone) 10.dp else 12.dp)) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier
                    .weight(1f)
                    .padding(end = 6.dp)
                ) {
                  Icon(
                    imageVector = Icons.Filled.Verified,
                    contentDescription = "Partenaire Vérifié Goma",
                    tint = AppPrimaryGreen,
                    modifier = Modifier.size(15.dp)
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = "Partenaire Référent • $selectedLocation",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (isCompactPhone) 10.sp else 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = AppSecondaryTeal
                  )
                }
                Text(
                  text = "★ ${activeDepartment.verifiedPartnerRating}",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = if (isCompactPhone) 10.5.sp else 11.sp,
                  maxLines = 1,
                  color = AppPrimaryGreen
                )
              }

              Spacer(modifier = Modifier.height(4.dp))

              Text(
                text = activeDepartment.verifiedPartnerName,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = if (isCompactPhone) 12.sp else 13.sp,
                lineHeight = 16.sp,
                color = AppTextPrimary
              )
              Text(
                text = "${activeDepartment.verifiedPartnerRole} • ${activeDepartment.verifiedPartnerEta}",
                fontFamily = FontFamily.SansSerif,
                fontSize = if (isCompactPhone) 10.2.sp else 11.sp,
                lineHeight = 14.sp,
                color = AppTextSecondary
              )

              Spacer(modifier = Modifier.height(8.dp))

              Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
              ) {
                if (onOpenChatWithVendor != null) {
                  Surface(
                    onClick = { onOpenChatWithVendor(activeDepartment.verifiedPartnerName) },
                    shape = RoundedCornerShape(9.dp),
                    color = AppPrimaryGreen,
                    modifier = Modifier.fillMaxWidth()
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      horizontalArrangement = Arrangement.Center,
                      modifier = Modifier.padding(vertical = 7.dp, horizontal = 8.dp)
                    ) {
                      Icon(
                        imageVector = Icons.Filled.SupportAgent,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                      )
                      Spacer(modifier = Modifier.width(5.dp))
                      Text(
                        text = "Contacter en direct",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (isCompactPhone) 10.5.sp else 11.sp,
                        maxLines = 1,
                        color = Color.White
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
}

private fun buildGomaDepartmentsCatalog(): List<CategorieDepartmentEntry> {
  val items = ServiPlusSampleData.allMarketplaceItems
  val itemSolaire = items[0]
  val itemPanierBio = items[1]
  val itemGroupe = items[2]
  val itemCafe = items[3]
  val itemPlomberie = items[4]
  val itemLivraison = items[5]
  val itemTilapia = items[6]
  val itemMenuiserie = items[7]
  val itemGaz = items[8]
  val itemSmartphone = items[9]
  val itemRobe = items[10]

  return listOf(
    // 0. Pour Vous (Tendances Goma)
    CategorieDepartmentEntry(
      index = 0,
      categoryId = null,
      sidebarTitle = "Pour Vous",
      fullTitle = "Recommandations à Goma",
      countBadge = "Top 12",
      icon = Icons.Filled.AutoAwesome,
      accentColor = Color(0xFF1BAC61),
      lightBgColor = Color(0xFFEAFBF1),
      darkBgColor = Color(0xFF132A20),
      bannerTag = "TOP TENDANCES GOMA",
      bannerTitle = "Services & Achats les plus demandés au Nord-Kivu",
      bannerSubtitle = "Livraison en 15-30 min à Himbi, Les Volcans, Katindo, Birere et Majengo.",
      bannerNeighborhood = "Tout Goma",
      bannerPriceLabel = "Remises jusqu'à -25% • Garantie ServiPlus",
      bannerFeaturedItem = itemSolaire,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("pv_1", "Kit Solaire 500W", "Énergie Himbi", 145.0, "Himbi, Goma", "-19% Pose", Icons.Filled.SolarPower, Color(0xFFF59E0B), "Kit solaire hybride 500W avec batterie gel/lithium, onduleur et installation complète à domicile.", itemSolaire),
        CategorieSubSpecialtyItem("pv_2", "Panier Bio Kivu", "Récolte fraîche", 18.5, "Birere, Goma", "Frais matin", Icons.Filled.ShoppingBag, Color(0xFF16A34A), "Assortiment de légumes frais de Rutshuru, avocats, tomates, pommes de terre et fruits de saison.", itemPanierBio),
        CategorieSubSpecialtyItem("pv_3", "Coursier 15 min", "Goma Express", 5.0, "Signers, Goma", "15 min", Icons.Filled.TwoWheeler, Color(0xFFEA580C), "Course express par moto vérifiée pour vos colis, documents, repas et achats urgents dans tout Goma.", itemLivraison),
        CategorieSubSpecialtyItem("pv_4", "Tilapia Braisé", "Bord du Lac", 14.0, "Bord du Lac", "Chaud", Icons.Filled.Restaurant, Color(0xFFE11D48), "Tilapia frais du Lac Kivu braisé au charbon avec plantains, sambaza et sauce pili-pili maison.", itemTilapia),
        CategorieSubSpecialtyItem("pv_5", "Plombier 24/7", "Fuites & Tank", 35.0, "Katindo, Goma", "Dispo 7j/7", Icons.Filled.Plumbing, Color(0xFF0284C7), "Dépannage urgent de fuites d'eau, pose de citerne 1000L et robinetterie sanitaire à Goma.", itemPlomberie),
        CategorieSubSpecialtyItem("pv_6", "Café Arabica 1kg", "Torréfié Kivu", 12.0, "Katindo, Goma", "-25% Lot", Icons.Filled.LocalCafe, Color(0xFFB45309), "Café 100% Arabica cultivé sur les rives du Lac Kivu, torréfaction artisanale en grains ou moulu.", itemCafe),
        CategorieSubSpecialtyItem("pv_7", "Groupe & Moteur", "Dépannage 30m", 25.0, "Les Volcans", "Express 30m", Icons.Filled.Build, Color(0xFF2563EB), "Entretien, vidange et réparation de groupes électrogènes essence/diesel et inverseurs automatiques.", itemGroupe),
        CategorieSubSpecialtyItem("pv_8", "Gaz Cuisine 12kg", "Recharge & Pose", 22.0, "Katoyi, Goma", "Livré 20m", Icons.Filled.LocalFireDepartment, Color(0xFF0284C7), "Recharge bouteille de gaz butane 12kg avec livraison sécurisée et vérification du détendeur.", itemGaz),
        CategorieSubSpecialtyItem("pv_9", "Smartphone 5G", "Garantie 1 an", 165.0, "Centre-Ville", "Garanti", Icons.Filled.Smartphone, Color(0xFF4F46E5), "Smartphone 5G 128Go neuf avec garantie locale Goma Tech, coque et film protecteur inclus.", itemSmartphone),
        CategorieSubSpecialtyItem("pv_10", "Menuiserie Bois", "Portes & Meubles", 65.0, "Mabanga Sud", "Sur mesure", Icons.Filled.Carpenter, Color(0xFFD97706), "Fabrication et réparation de portes en bois massif du Kivu, lits, tables et armoires sur mesure.", itemMenuiserie),
        CategorieSubSpecialtyItem("pv_11", "Couture & Mode", "Robes & Pagne", 28.0, "Les Volcans", "Sur mesure", Icons.Filled.Checkroom, Color(0xFF9333EA), "Création de robes africaines chics, ensembles en pagne et retouches express par stylistes de Goma.", itemRobe),
        CategorieSubSpecialtyItem("pv_12", "Starlink & Wi-Fi", "Antenne & Réseau", 45.0, "Himbi, Goma", "Pro Réseau", Icons.Filled.Wifi, Color(0xFF0D9488), "Installation et configuration d'antenne Starlink, routeurs Mesh Wi-Fi et réseau bureau à Goma.", itemSmartphone)
      ),
      featuredItems = listOf(itemSolaire, itemPanierBio, itemLivraison, itemTilapia),
      verifiedPartnerName = "Réseau Partenaires Certifiés ServiPlus",
      verifiedPartnerRole = "Assistance & Garantie Qualité Nord-Kivu",
      verifiedPartnerEta = "Réponse immédiate 7j/7",
      verifiedPartnerRating = 4.9
    ),

    // 1. Électricité & Solaire (cat_1)
    CategorieDepartmentEntry(
      index = 1,
      categoryId = "cat_1",
      sidebarTitle = "Électricité & Solaire",
      fullTitle = "Énergie Solaire & Électricité",
      countBadge = "48 pros",
      icon = Icons.Filled.ElectricalServices,
      accentColor = Color(0xFFF59E0B),
      lightBgColor = Color(0xFFFFFBEB),
      darkBgColor = Color(0xFF2D2210),
      bannerTag = "-19% KIVU SOLAIRE",
      bannerTitle = "Kit Solaire Hybride 500W & 1000W + Pose à domicile",
      bannerSubtitle = "Autonomie garantie pour éclairage, TV, frigo et ordinateurs à Goma.",
      bannerNeighborhood = "Himbi, Goma",
      bannerPriceLabel = "Dès $145.00 (au lieu de $180.00)",
      bannerFeaturedItem = itemSolaire,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("el_1", "Kits Solaires 500W", "Maison & Bureau", 145.0, "Himbi, Goma", "-19% Pose", Icons.Filled.SolarPower, Color(0xFFF59E0B), "Kit complet panneau monocristallin, régulateur MPPT, batterie et pose par ingénieur solaire.", itemSolaire),
        CategorieSubSpecialtyItem("el_2", "Batteries LiFePO4", "Lithium & Gel", 110.0, "Himbi, Goma", "Garantie 3a", Icons.Filled.BatteryChargingFull, Color(0xFF16A34A), "Batteries solaires Gel 150Ah/200Ah et Lithium LiFePO4 haute durée de vie pour maisons à Goma.", itemSolaire),
        CategorieSubSpecialtyItem("el_3", "Onduleurs Hybrides", "Convertisseurs", 85.0, "Centre-Ville", "Pur Sinus", Icons.Filled.Power, Color(0xFFD97706), "Convertisseurs et onduleurs hybrides 1kVA à 5kVA avec basculement automatique SNEL/Virunga.", itemSolaire),
        CategorieSubSpecialtyItem("el_4", "Panneaux 450W", "Monocristallin", 75.0, "Himbi, Goma", "Haut rend.", Icons.Filled.SolarPower, Color(0xFFF59E0B), "Panneaux solaires Half-Cut 300W à 550W résistants aux intempéries du bassin du Kivu.", itemSolaire),
        CategorieSubSpecialtyItem("el_5", "Électricien 24/7", "Dépannage panne", 15.0, "Katindo, Goma", "Urgence 25m", Icons.Filled.Bolt, Color(0xFFEA580C), "Recherche de court-circuit, remise en état du tableau électrique et dépannage coupure à Goma.", itemSolaire),
        CategorieSubSpecialtyItem("el_6", "Câblage Maison", "Installation neuve", 40.0, "Majengo, Goma", "Devis Pro", Icons.Filled.Cable, Color(0xFF2563EB), "Câblage électrique complet aux normes pour chantiers, appartements et boutiques à Goma.", itemSolaire),
        CategorieSubSpecialtyItem("el_7", "Projecteurs LED", "Solaire extérieur", 22.0, "Birere, Goma", "Auto nuit", Icons.Filled.Lightbulb, Color(0xFFF59E0B), "Projecteurs solaires LED 100W-300W avec détecteur de mouvement et télécommande.", itemSolaire),
        CategorieSubSpecialtyItem("el_8", "Régulateurs MPPT", "Contrôleurs 60A", 35.0, "Himbi, Goma", "En stock", Icons.Filled.SettingsInputComponent, Color(0xFF0284C7), "Régulateurs de charge solaire MPPT intelligents 30A, 40A et 60A avec écran LCD.", itemSolaire),
        CategorieSubSpecialtyItem("el_9", "Inverseur Auto", "Bascule réseau", 30.0, "Les Volcans", "Pose 1h", Icons.Filled.FlashOn, Color(0xFFD97706), "Installation d'inverseur automatique entre courant Virunga/SNEL, solaire et groupe électrogène.", itemGroupe),
        CategorieSubSpecialtyItem("el_10", "Lampadaires", "Cour & Parcelle", 38.0, "Ndosho, Goma", "Étanche IP66", Icons.Filled.Lightbulb, Color(0xFFF59E0B), "Lampadaires solaires autonomes sur mât pour sécuriser cours, hôtels et résidences.", itemSolaire),
        CategorieSubSpecialtyItem("el_11", "Protection Surtension", "Stabilisateur", 28.0, "Katindo, Goma", "Sécurité", Icons.Filled.Shield, Color(0xFF0D9488), "Régulateurs de tension et parafoudres pour protéger frigos et TV contre les variations.", itemSolaire),
        CategorieSubSpecialtyItem("el_12", "Audit Énergie", "Bilan puissance", 10.0, "Tout Goma", "Devis 24h", Icons.Filled.Engineering, Color(0xFF4F46E5), "Calcul précis de votre consommation à domicile par un technicien Kivu Solaire.", itemSolaire)
      ),
      featuredItems = listOf(itemSolaire, itemGaz, itemGroupe),
      verifiedPartnerName = "Kivu Solaire Énergie SARL",
      verifiedPartnerRole = "Fournisseur Or Vérifié • Himbi, Goma",
      verifiedPartnerEta = "Intervention en ~25 min • Garantie 2 ans",
      verifiedPartnerRating = 4.9
    ),

    // 2. Supermarché & Vivres (cat_2)
    CategorieDepartmentEntry(
      index = 2,
      categoryId = "cat_2",
      sidebarTitle = "Supermarché & Vivres",
      fullTitle = "Supermarché, Bio & Terroir Kivu",
      countBadge = "120+ art.",
      icon = Icons.Filled.ShoppingBag,
      accentColor = Color(0xFF16A34A),
      lightBgColor = Color(0xFFECFDF5),
      darkBgColor = Color(0xFF122C20),
      bannerTag = "RÉCOLTE DU MATIN",
      bannerTitle = "Paniers Fraîcheur de Rutshuru & Café Arabica du Kivu",
      bannerSubtitle = "Fruits, légumes bio, fromage de Masisi, miel et épicerie livrés chez vous.",
      bannerNeighborhood = "Marché Birere, Goma",
      bannerPriceLabel = "Paniers complets dès $18.50",
      bannerFeaturedItem = itemPanierBio,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("sv_1", "Panier Légumes Bio", "Récolte Rutshuru", 18.5, "Birere, Goma", "Populaire", Icons.Filled.ShoppingBasket, Color(0xFF16A34A), "Panier familial de légumes frais du jour : tomates, oignons, carottes, choux, haricots verts et avocats.", itemPanierBio),
        CategorieSubSpecialtyItem("sv_2", "Café Arabica Kivu", "Grain ou Moulu", 12.0, "Katindo, Goma", "-25% Lot 1kg", Icons.Filled.LocalCafe, Color(0xFFB45309), "Café Arabica d'altitude du Nord-Kivu fraîchement torréfié à Goma, arôme riche et chocolaté.", itemCafe),
        CategorieSubSpecialtyItem("sv_3", "Fromage de Masisi", "Gouda & Frais", 9.5, "Himbi, Goma", "Terroir Kivu", Icons.Filled.LocalDining, Color(0xFFD97706), "Véritable fromage artisanal des pâturages de Masisi, disponible en meule ou portions.", itemPanierBio),
        CategorieSubSpecialtyItem("sv_4", "Fruits & Fraises", "Kivu & Idjwi", 11.0, "Birere, Goma", "Frais du jour", Icons.Filled.LocalFlorist, Color(0xFFE11D48), "Fraises fraîches, fruits de la passion (maracuja), ananas, papayes et bananes douces.", itemPanierBio),
        CategorieSubSpecialtyItem("sv_5", "Riz, Farine & Huile", "Provisions sac", 24.0, "Birere, Goma", "Prix gros", Icons.Filled.Inventory2, Color(0xFFCA8A04), "Sacs de riz 25kg, farine de maïs/manioc Semoule et bidons d'huile végétale livrés à domicile.", itemPanierBio),
        CategorieSubSpecialtyItem("sv_6", "Miel Pur Virunga", "100% Naturel", 8.0, "Katindo, Goma", "Artisanal", Icons.Filled.LocalDrink, Color(0xFFF59E0B), "Miel sauvage naturel récolté dans le Nord-Kivu, riche et non sucré artificiellement.", itemCafe),
        CategorieSubSpecialtyItem("sv_7", "Boulangerie & Pain", "Viennoiseries", 4.5, "Centre-Ville", "Chaud 7h", Icons.Filled.BakeryDining, Color(0xFFB45309), "Pain frais du matin, croissants au beurre, brioches et gâteaux sur commande à Goma.", itemPanierBio),
        CategorieSubSpecialtyItem("sv_8", "Viande & Volaille", "Boucherie fraîche", 14.0, "Les Volcans", "Contrôlé", Icons.Filled.SetMeal, Color(0xFFDC2626), "Bœuf frais de Masisi, poulet fermier, chèvre et charcuterie locale sous chaîne du froid.", itemPanierBio),
        CategorieSubSpecialtyItem("sv_9", "Poissons Frais", "Tilapia & Sambaza", 10.5, "Bord du Lac", "Pêche du jour", Icons.Filled.SetMeal, Color(0xFF0284C7), "Tilapia frais nettoyé et sambaza du Lac Kivu prêts à cuisiner, livrés en glacière.", itemTilapia),
        CategorieSubSpecialtyItem("sv_10", "Eau & Boissons", "Packs & Jus", 6.0, "Tout Goma", "Livré 20m", Icons.Filled.LocalDrink, Color(0xFF0284C7), "Packs d'eau minérale, jus naturels de maracuja/gingembre et boissons fraîches.", itemPanierBio),
        CategorieSubSpecialtyItem("sv_11", "Épices & Pili-Pili", "Saveurs Kivu", 5.0, "Birere, Goma", "Local", Icons.Filled.SoupKitchen, Color(0xFFEA580C), "Pili-pili artisanal, gingembre, ail, poivre du Kivu et herbes aromatiques fraîches.", itemCafe),
        CategorieSubSpecialtyItem("sv_12", "Courses Supermarché", "Panier sur liste", 15.0, "Centre-Ville", "Express 30m", Icons.Filled.LocalGroceryStore, Color(0xFF16A34A), "Envoyez votre liste de courses : un préparateur ServiPlus achète et vous livre en 30 min.", itemPanierBio)
      ),
      featuredItems = listOf(itemPanierBio, itemCafe, itemTilapia),
      verifiedPartnerName = "Coopérative Virunga Bio",
      verifiedPartnerRole = "Producteur Certifié • Marché Birere, Goma",
      verifiedPartnerEta = "Livraison fraîcheur en ~20 min",
      verifiedPartnerRating = 4.8
    ),

    // 3. Plomberie & Maison (cat_3)
    CategorieDepartmentEntry(
      index = 3,
      categoryId = "cat_3",
      sidebarTitle = "Plomberie & Maison",
      fullTitle = "Plomberie, Menuiserie & Habitat",
      countBadge = "35 pros",
      icon = Icons.Filled.HomeRepairService,
      accentColor = Color(0xFF0284C7),
      lightBgColor = Color(0xFFF0F9FF),
      darkBgColor = Color(0xFF102637),
      bannerTag = "ARTISANS VÉRIFIÉS 7J/7",
      bannerTitle = "Pose Citernes 1000L, Dépannage Fuites & Menuiserie Bois",
      bannerSubtitle = "Techniciens qualifiés pour la maison, plomberie sanitaire et rénovation à Goma.",
      bannerNeighborhood = "Katindo & Majengo",
      bannerPriceLabel = "Intervention garantie dès $15.00",
      bannerFeaturedItem = itemPlomberie,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("pm_1", "Citerne Eau 1000L", "Pose & Socle", 35.0, "Majengo, Goma", "Garanti", Icons.Filled.WaterDrop, Color(0xFF0284C7), "Installation de réservoir tank d'eau 1000L à 5000L avec tuyauterie, flotteur et surpresseur.", itemPlomberie),
        CategorieSubSpecialtyItem("pm_2", "Urgence Fuite Eau", "Plombier 30 min", 15.0, "Katindo, Goma", "Dispo 7j/7", Icons.Filled.Plumbing, Color(0xFF0284C7), "Réparation immédiate de fuites de tuyauterie, robinets cassés et canalisations bouchées.", itemPlomberie),
        CategorieSubSpecialtyItem("pm_3", "Menuiserie Bois", "Portes & Fenêtres", 65.0, "Mabanga Sud", "Artisan", Icons.Filled.Carpenter, Color(0xFFD97706), "Conception et pose de portes en bois massif, cadres, placards et mobilier sur mesure.", itemMenuiserie),
        CategorieSubSpecialtyItem("pm_4", "Peinture & Déco", "Intérieur & Façade", 45.0, "Himbi, Goma", "Devis 24h", Icons.Filled.FormatPaint, Color(0xFF9333EA), "Rafraîchissement peinture salon, façade étanche anti-humidité et enduits décoratifs.", itemMenuiserie),
        CategorieSubSpecialtyItem("pm_5", "Serrurerie & Clés", "Ouverture & Pose", 18.0, "Centre-Ville", "Urgence 20m", Icons.Filled.Lock, Color(0xFF475569), "Remplacement de serrures de sécurité, déblocage de porte et blindage métallique à Goma.", itemPlomberie),
        CategorieSubSpecialtyItem("pm_6", "Sanitaires & Douche", "WC, Lavabo, Chauffe-eau", 28.0, "Les Volcans", "Pose Pro", Icons.Filled.Kitchen, Color(0xFF0284C7), "Installation de chauffe-eau, colonne de douche, lavabo et cuvette WC avec étanchéité.", itemPlomberie),
        CategorieSubSpecialtyItem("pm_7", "Soudure Métallique", "Portails & Grilles", 50.0, "Birere, Goma", "Atelier Pro", Icons.Filled.Hardware, Color(0xFF2563EB), "Fabrication et réparation de portails métalliques, grilles de protection et charpentes.", itemMenuiserie),
        CategorieSubSpecialtyItem("pm_8", "Maçonnerie & Pavés", "Mur & Carrelage", 40.0, "Ndosho, Goma", "Chantier", Icons.Filled.Handyman, Color(0xFFD97706), "Pose de carrelage, réparation de murs en pierre volcanique de Goma et pavage de cour.", itemPlomberie),
        CategorieSubSpecialtyItem("pm_9", "Nettoyage Pro", "Maison & Bureaux", 20.0, "Himbi, Goma", "Équipe 2h", Icons.Filled.CleaningServices, Color(0xFF16A34A), "Grand ménage résidentiel, nettoyage de fin de chantier, vitres et canapés à domicile.", itemPlomberie),
        CategorieSubSpecialtyItem("pm_10", "Pompe & Surpresseur", "Pression eau", 32.0, "Katindo, Goma", "Technique", Icons.Filled.Speed, Color(0xFF0284C7), "Installation et entretien de pompe hydrophore pour alimenter les étages depuis la citerne.", itemPlomberie),
        CategorieSubSpecialtyItem("pm_11", "Climatisation", "Pose & Entretien", 35.0, "Les Volcans", "Frigoriste", Icons.Filled.AcUnit, Color(0xFF0D9488), "Installation, recharge gaz et nettoyage de climatiseurs Split et chambres froides.", itemPlomberie),
        CategorieSubSpecialtyItem("pm_12", "Toiture & Gouttières", "Étanchéité pluie", 38.0, "Majengo, Goma", "Anti-fuite", Icons.Filled.HomeRepairService, Color(0xFF2563EB), "Réfection de tôles, pose de gouttières de récupération d'eau de pluie et étanchéité.", itemPlomberie)
      ),
      featuredItems = listOf(itemPlomberie, itemMenuiserie),
      verifiedPartnerName = "Pro Plomberie & Sanitaire Katindo",
      verifiedPartnerRole = "Artisan Certifié • Katindo & Mabanga",
      verifiedPartnerEta = "Arrivée sur place en ~30 min",
      verifiedPartnerRating = 4.8
    ),

    // 4. Livraison & Transport (cat_4)
    CategorieDepartmentEntry(
      index = 4,
      categoryId = "cat_4",
      sidebarTitle = "Livraison & Transport",
      fullTitle = "Livraison Express & Logistique Goma",
      countBadge = "54 livreurs",
      icon = Icons.Filled.DirectionsCar,
      accentColor = Color(0xFFEA580C),
      lightBgColor = Color(0xFFFFF7ED),
      darkBgColor = Color(0xFF2E1D12),
      bannerTag = "EXPRESS 15 MIN",
      bannerTitle = "Goma Express : Coursiers Moto, Colis & Déménagement",
      bannerSubtitle = "Suivi en direct dans tous les quartiers de Goma (Signers, Himbi, Volcans, Ndosho).",
      bannerNeighborhood = "Rond-Point Signers",
      bannerPriceLabel = "Course express dès $5.00",
      bannerFeaturedItem = itemLivraison,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("lt_1", "Coursier Moto 15m", "Colis & Plis", 5.0, "Signers, Goma", "15 min", Icons.Filled.TwoWheeler, Color(0xFFEA580C), "Livraison ultra-rapide de colis, clés, documents ou achats entre deux quartiers de Goma.", itemLivraison),
        CategorieSubSpecialtyItem("lt_2", "Courses & Marché", "Achat + Livraison", 6.5, "Birere, Goma", "25 min", Icons.Filled.DeliveryDining, Color(0xFF16A34A), "Le livreur récupère votre commande au marché ou supermarché et vous la livre à domicile.", itemLivraison),
        CategorieSubSpecialtyItem("lt_3", "Camionnette Pick-up", "Marchandises", 25.0, "Birere, Goma", "Gros volume", Icons.Filled.LocalShipping, Color(0xFF2563EB), "Transport de matériaux, meubles, citernes ou sacs de vivres par camionnette avec chauffeur.", itemLivraison),
        CategorieSubSpecialtyItem("lt_4", "Déménagement Goma", "Camion + Manutention", 55.0, "Tout Goma", "Équipe 3p", Icons.Filled.LocalShipping, Color(0xFFD97706), "Service complet de déménagement résidentiel ou bureau avec porteurs et emballage sécurisé.", itemLivraison),
        CategorieSubSpecialtyItem("lt_5", "Navette Aéroport", "Aéroport de Goma", 15.0, "Aéroport Goma", "Ponctuel", Icons.Filled.DirectionsCar, Color(0xFF0284C7), "Véhicule confortable avec chauffeur pour transfert vers/depuis l'Aéroport International de Goma.", itemLivraison),
        CategorieSubSpecialtyItem("lt_6", "Navette Port Lac", "Bateaux Bukavu", 10.0, "Port de Goma", "Dès 6h00", Icons.Filled.DirectionsCar, Color(0xFF0D9488), "Transport rapide de passagers et bagages vers les embarcadères des bateaux Goma-Bukavu.", itemLivraison),
        CategorieSubSpecialtyItem("lt_7", "Livraison Repas", "Chaud en sac iso", 3.5, "Les Volcans", "15-20 min", Icons.Filled.DeliveryDining, Color(0xFFE11D48), "Récupération de vos plats chauds dans les restaurants du Bord du Lac et livraison en sac isotherme.", itemLivraison),
        CategorieSubSpecialtyItem("lt_8", "Livraison Pharmacie", "Urgence 24/7", 5.0, "Katindo, Goma", "Prioritaire", Icons.Filled.Bolt, Color(0xFF16A34A), "Course prioritaire de jour comme de nuit pour récupérer vos produits en pharmacie de garde.", itemLivraison),
        CategorieSubSpecialtyItem("lt_9", "Location 4x4 Jour", "Avec Chauffeur", 75.0, "Himbi, Goma", "Tout-terrain", Icons.Filled.DirectionsCar, Color(0xFF475569), "Location de véhicule 4x4 Land Cruiser / Prado avec chauffeur expérimenté pour Goma et environs.", itemLivraison),
        CategorieSubSpecialtyItem("lt_10", "Expédition Lac Kivu", "Fret Goma-Bukavu", 18.0, "Port de Goma", "Quotidien", Icons.Filled.Inventory2, Color(0xFF0284C7), "Envoi sécurisé de colis et marchandises par bateau rapide entre Goma, Idjwi et Bukavu.", itemLivraison),
        CategorieSubSpecialtyItem("lt_11", "Coursier Entreprise", "Forfait journée", 30.0, "Centre-Ville", "Dédié 8h", Icons.Filled.ReceiptLong, Color(0xFF4F46E5), "Mise à disposition d'un coursier dédié pour vos livraisons clients et démarches toute la journée.", itemLivraison),
        CategorieSubSpecialtyItem("lt_12", "Transport Gaz/Eau", "Charges lourdes", 7.0, "Katoyi, Goma", "20 min", Icons.Filled.PropaneTank, Color(0xFFEA580C), "Transport sécurisé de bouteilles de gaz, bidons d'eau et batteries solaires à domicile.", itemGaz)
      ),
      featuredItems = listOf(itemLivraison, itemGaz),
      verifiedPartnerName = "Goma Express Logistique",
      verifiedPartnerRole = "Top Livreur Nord-Kivu • Les Volcans",
      verifiedPartnerEta = "Prise en charge en ~10 min",
      verifiedPartnerRating = 4.9
    ),

    // 5. Restauration & Lac (cat_5)
    CategorieDepartmentEntry(
      index = 5,
      categoryId = "cat_5",
      sidebarTitle = "Restauration & Lac",
      fullTitle = "Restaurants, Grillades & Saveurs du Lac",
      countBadge = "32 restos",
      icon = Icons.Filled.Restaurant,
      accentColor = Color(0xFFE11D48),
      lightBgColor = Color(0xFFFFF1F2),
      darkBgColor = Color(0xFF2F151D),
      bannerTag = "CHAUD & FRAIS DU LAC",
      bannerTitle = "Tilapia Braisé du Lac Kivu, Sambaza & Grillades",
      bannerSubtitle = "Commandez vos plats chauds préparés par les meilleurs chefs du Bord du Lac.",
      bannerNeighborhood = "Bord du Lac, Goma",
      bannerPriceLabel = "Menu complet dès $14.00",
      bannerFeaturedItem = itemTilapia,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("rl_1", "Tilapia Braisé", "Spécialité Lac Kivu", 14.0, "Bord du Lac", "Chaud 25m", Icons.Filled.Restaurant, Color(0xFFE11D48), "Tilapia entier du Lac Kivu braisé aux épices, servi avec bananes plantains, frites ou foufou.", itemTilapia),
        CategorieSubSpecialtyItem("rl_2", "Sambaza Croustillants", "Friture du Lac", 9.0, "Bord du Lac", "Top Apéro", Icons.Filled.SetMeal, Color(0xFFD97706), "Portion généreuse de sambaza frais du Lac Kivu frits et croustillants avec citron et sauce.", itemTilapia),
        CategorieSubSpecialtyItem("rl_3", "Brochettes &Chèvre", "Muchomo Grill", 11.5, "Les Volcans", "Grill charbon", Icons.Filled.OutdoorGrill, Color(0xFFEA580C), "Brochettes de chèvre (Ntaba) et bœuf grillées au feu de bois avec oignons et plantains.", itemTilapia),
        CategorieSubSpecialtyItem("rl_4", "Poulet Mayo Goma", "Braisé ou Mayo", 15.0, "Himbi, Goma", "Familial", Icons.Filled.LocalDining, Color(0xFFE11D48), "Poulet fermier entier à la mayonnaise ou braisé aux herbes pour 2 à 4 personnes.", itemTilapia),
        CategorieSubSpecialtyItem("rl_5", "Pizza Feu de Bois", "Artisanale Goma", 12.5, "Les Volcans", "Chaud 20m", Icons.Filled.LocalPizza, Color(0xFFDC2626), "Pizzas cuites au feu de bois avec fromage de Masisi, garnitures fraîches et pâte fine.", itemTilapia),
        CategorieSubSpecialtyItem("rl_6", "Plats Congolais", "Pondu, Haricots, Riz", 8.5, "Katindo, Goma", "Menu Midi", Icons.Filled.SoupKitchen, Color(0xFF16A34A), "Cuisine traditionnelle : sombé/pondu, haricots de Rutshuru, viande en sauce, riz et semoule.", itemTilapia),
        CategorieSubSpecialtyItem("rl_7", "Burgers & Shawarma", "Snack Express", 7.5, "Centre-Ville", "15 min", Icons.Filled.Fastfood, Color(0xFFD97706), "Burgers gourmet au bœuf de Masisi, shawarmas poulet et frites maison livrés chauds.", itemTilapia),
        CategorieSubSpecialtyItem("rl_8", "Café & Pâtisserie", "Salon Kivu Arabica", 6.0, "Himbi, Goma", "Pause café", Icons.Filled.LocalCafe, Color(0xFFB45309), "Expresso Arabica du Kivu, cappuccino, gaufres, crêpes et pâtisseries fines.", itemCafe),
        CategorieSubSpecialtyItem("rl_9", "Jus Naturels Frais", "Maracuja & Gingembre", 4.0, "Bord du Lac", "100% Pur", Icons.Filled.LocalBar, Color(0xFF16A34A), "Jus pressés minute : fruit de la passion, ananas-gingembre, tamarin et bissap frais.", itemTilapia),
        CategorieSubSpecialtyItem("rl_10", "Service Traiteur", "Buffet & Réception", 95.0, "Tout Goma", "Sur devis", Icons.Filled.RestaurantMenu, Color(0xFF9333EA), "Organisation complète de buffets pour mariages, conférences et fêtes d'entreprise à Goma.", itemTilapia),
        CategorieSubSpecialtyItem("rl_11", "Glaces & Desserts", "Artisanal Kivu", 5.5, "Les Volcans", "Fraîcheur", Icons.Filled.Icecream, Color(0xFFEC4899), "Crèmes glacées artisanales à la vanille, fraise du Kivu, chocolat et mangue.", itemTilapia),
        CategorieSubSpecialtyItem("rl_12", "Petit-Déjeuner", "Livré dès 7h00", 9.0, "Himbi, Goma", "Matin", Icons.Filled.LocalCafe, Color(0xFFF59E0B), "Formule complète : café du Kivu, omelette au fromage de Masisi, viennoiseries et jus frais.", itemCafe)
      ),
      featuredItems = listOf(itemTilapia, itemCafe, itemPanierBio),
      verifiedPartnerName = "Lac Kivu Grill & Traiteur",
      verifiedPartnerRole = "Restaurant Partenaire • Bord du Lac",
      verifiedPartnerEta = "Préparation & livraison chaude en ~25 min",
      verifiedPartnerRating = 4.9
    ),

    // 6. Beauté, Mode & Spa (cat_6)
    CategorieDepartmentEntry(
      index = 6,
      categoryId = "cat_6",
      sidebarTitle = "Beauté & Mode",
      fullTitle = "Couture, Beauté & Bien-être à Goma",
      countBadge = "24 salons",
      icon = Icons.Filled.Spa,
      accentColor = Color(0xFF9333EA),
      lightBgColor = Color(0xFFFAF5FF),
      darkBgColor = Color(0xFF261738),
      bannerTag = "MODE & BIEN-ÊTRE KIVU",
      bannerTitle = "Couture Pagne sur Mesure, Coiffure & Soins Kivu Spa",
      bannerSubtitle = "Stylistes, salons de coiffure et séances bien-être à domicile ou en institut.",
      bannerNeighborhood = "Les Volcans & Himbi",
      bannerPriceLabel = "Créations & soins dès $15.00 (-15%)",
      bannerFeaturedItem = itemRobe,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("bm_1", "Robes & Couture", "Sur mesure Kivu", 28.0, "Les Volcans", "Mode Chic", Icons.Filled.Checkroom, Color(0xFF9333EA), "Confection sur mesure de robes africaines, tailleurs en pagne wax et tenues de cérémonie.", itemRobe),
        CategorieSubSpecialtyItem("bm_2", "Massage & Spa", "Kivu Spa Himbi", 25.0, "Himbi, Goma", "-15% Relax", Icons.Filled.Spa, Color(0xFF9333EA), "Séance de massage relaxant aux huiles essentielles, gommage corporel et sauna à Himbi.", itemRobe),
        CategorieSubSpecialtyItem("bm_3", "Coiffure & Tresses", "Salon ou Domicile", 15.0, "Katindo, Goma", "Sur RDV", Icons.Filled.ContentCut, Color(0xFFEC4899), "Tresses africaines, tissages, brushing et soins capillaires en salon ou chez vous à Goma.", itemRobe),
        CategorieSubSpecialtyItem("bm_4", "Barbier & Coiffure H", "Coupe & Barbe", 8.0, "Centre-Ville", "Sans attente", Icons.Filled.ContentCut, Color(0xFF2563EB), "Coupe homme moderne, taille de barbe au rasoir chaud et soin visage express.", itemRobe),
        CategorieSubSpecialtyItem("bm_5", "Maquillage Pro", "Mariage & Soirée", 20.0, "Les Volcans", "À domicile", Icons.Filled.AutoAwesome, Color(0xFFE11D48), "Maquillage professionnel longue tenue pour mariées, shootings photo et événements à Goma.", itemRobe),
        CategorieSubSpecialtyItem("bm_6", "Pagnes & Tissus", "Wax & Hollandais", 22.0, "Birere, Goma", "Nouveautés", Icons.Filled.LocalMall, Color(0xFFD97706), "Sélection de pagnes Wax, Super-Wax, dentelles et tissus de qualité livrés chez vous.", itemRobe),
        CategorieSubSpecialtyItem("bm_7", "Soins du Visage", "Éclat & Naturel", 18.0, "Himbi, Goma", "Bio Kivu", Icons.Filled.Spa, Color(0xFF16A34A), "Nettoyage dermatologique, masque hydratant à l'argile et soins anti-imperfections.", itemRobe),
        CategorieSubSpecialtyItem("bm_8", "Manucure & Ongles", "Gel & Pédicure", 12.0, "Les Volcans", "Pro Nails", Icons.Filled.AutoAwesome, Color(0xFFEC4899), "Pose vernis semi-permanent, gel UV, manucure et pédicure spa complète.", itemRobe),
        CategorieSubSpecialtyItem("bm_9", "Pressing & Laverie", "Collecte + Retour", 10.0, "Himbi, Goma", "Livré 24h", Icons.Filled.LocalLaundryService, Color(0xFF0284C7), "Nettoyage à sec, lavage et repassage impeccable de vos costumes, robes et linge de maison.", itemRobe),
        CategorieSubSpecialtyItem("bm_10", "Chaussures & Sacs", "Maroquinerie", 30.0, "Centre-Ville", "Tendance", Icons.Filled.ShoppingBag, Color(0xFFB45309), "Chaussures de ville, sandales artisanales en cuir et sacs à main livrés à Goma.", itemRobe),
        CategorieSubSpecialtyItem("bm_11", "Parfums & Cosmétiques", "Authentiques", 24.0, "Les Volcans", "Certifié", Icons.Filled.LocalFlorist, Color(0xFF9333EA), "Parfums, laits corporels hydratants et huiles naturelles de coco/karité.", itemRobe),
        CategorieSubSpecialtyItem("bm_12", "Retouches Express", "Ourlet & Ajustement", 6.0, "Katindo, Goma", "En 2h", Icons.Filled.Checkroom, Color(0xFF0D9488), "Ajustement rapide de pantalons, chemises, fermetures éclair et robes par couturier.", itemRobe)
      ),
      featuredItems = listOf(itemRobe),
      verifiedPartnerName = "Atelier Couture & Kivu Spa Himbi",
      verifiedPartnerRole = "Mode & Institut Certifié • Les Volcans",
      verifiedPartnerEta = "Réservation instantanée • Livraison à domicile",
      verifiedPartnerRating = 4.9
    ),

    // 7. Dépannage & Moteur (cat_7)
    CategorieDepartmentEntry(
      index = 7,
      categoryId = "cat_7",
      sidebarTitle = "Dépannage & Moteur",
      fullTitle = "Groupes Électrogènes, Auto & Moto",
      countBadge = "19 ateliers",
      icon = Icons.Filled.Build,
      accentColor = Color(0xFF2563EB),
      lightBgColor = Color(0xFFEFF6FF),
      darkBgColor = Color(0xFF132238),
      bannerTag = "INTERVENTION 30 MIN",
      bannerTitle = "Maintenance Groupes Électrogènes, Mécanique Auto & Moto",
      bannerSubtitle = "Techniciens motoristes prêts à intervenir sur site ou en atelier à Goma.",
      bannerNeighborhood = "Les Volcans & Signers",
      bannerPriceLabel = "Diagnostic & maintenance dès $25.00",
      bannerFeaturedItem = itemGroupe,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("dm_1", "Groupe Électrogène", "Essence & Diesel", 25.0, "Les Volcans", "Express 30m", Icons.Filled.Build, Color(0xFF2563EB), "Révision complète, nettoyage carburateur/injecteurs, vidange et réparation d'alternateur.", itemGroupe),
        CategorieSubSpecialtyItem("dm_2", "Inverseur Groupe", "Tableau auto ATS", 35.0, "Himbi, Goma", "Garanti", Icons.Filled.ElectricalServices, Color(0xFFF59E0B), "Réparation et pose de coffret d'inversion automatique (ATS) pour groupe électrogène.", itemGroupe),
        CategorieSubSpecialtyItem("dm_3", "Mécanique Auto 4x4", "Toyota, Nissan...", 30.0, "Signers, Goma", "Atelier Pro", Icons.Filled.DirectionsCar, Color(0xFF2563EB), "Entretien moteur, freins, suspension et embrayage adapté aux routes volcaniques de Goma.", itemGroupe),
        CategorieSubSpecialtyItem("dm_4", "Dépannage Batterie", "Booster & Charge", 12.0, "Tout Goma", "En 20 min", Icons.Filled.BatteryChargingFull, Color(0xFF16A34A), "Démarrage batterie à plat sur place et livraison de batteries auto/groupe neuves.", itemGroupe),
        CategorieSubSpecialtyItem("dm_5", "Mécanique Moto", "TVS, Boxer, Haojue", 10.0, "Birere, Goma", "Rapide", Icons.Filled.TwoWheeler, Color(0xFFEA580C), "Réparation moteur moto, kit chaîne, freins et entretien régulier par mécanicien qualifié.", itemGroupe),
        CategorieSubSpecialtyItem("dm_6", "Vidange à Domicile", "Huile + Filtres", 22.0, "Himbi, Goma", "Sur site", Icons.Filled.LocalGasStation, Color(0xFFD97706), "Vidange complète de votre véhicule ou groupe électrogène directement dans votre parcelle.", itemGroupe),
        CategorieSubSpecialtyItem("dm_7", "Pneus & Crevaison", "Vulcanisation", 8.0, "Katindo, Goma", "Urgence", Icons.Filled.Speed, Color(0xFF475569), "Réparation de pneu crevé, équilibrage et remplacement de pneus 4x4 et berlines.", itemGroupe),
        CategorieSubSpecialtyItem("dm_8", "Diagnostic OBD2", "Scanner auto", 20.0, "Centre-Ville", "Électronique", Icons.Filled.Memory, Color(0xFF4F46E5), "Lecture et effacement des voyants moteur par valise de diagnostic électronique.", itemGroupe),
        CategorieSubSpecialtyItem("dm_9", "Pièces Détachées", "Origine & Filtres", 18.0, "Birere, Goma", "En stock", Icons.Filled.SettingsInputComponent, Color(0xFF2563EB), "Livraison de bougies, filtres à huile/air, courroies et plaquettes de frein à Goma.", itemGroupe),
        CategorieSubSpecialtyItem("dm_10", "Bobinage Moteur", "Alternateur & Pompe", 45.0, "Mabanga Sud", "Atelier", Icons.Filled.Engineering, Color(0xFF0284C7), "Rebobinage professionnel de moteurs électriques, pompes à eau et génératrices.", itemGroupe),
        CategorieSubSpecialtyItem("dm_11", "Lavage Auto Pro", "Intérieur & Moteur", 10.0, "Les Volcans", "À domicile", Icons.Filled.WaterDrop, Color(0xFF0284C7), "Lavage haute pression, shampoing sièges et nettoyage complet sans déplacer votre voiture.", itemGroupe),
        CategorieSubSpecialtyItem("dm_12", "Location Groupe", "5kVA à 40kVA", 60.0, "Tout Goma", "Événement", Icons.Filled.Power, Color(0xFFF59E0B), "Location de groupe électrogène silencieux à la journée pour événements ou chantiers.", itemGroupe)
      ),
      featuredItems = listOf(itemGroupe, itemSolaire),
      verifiedPartnerName = "Atelier Moteur & Électrogène Goma",
      verifiedPartnerRole = "Technicien Agréé • Rond-Point Signers",
      verifiedPartnerEta = "Dépannage sur site en ~30 min",
      verifiedPartnerRating = 4.7
    ),

    // 8. High-Tech & Mobile (cat_8)
    CategorieDepartmentEntry(
      index = 8,
      categoryId = "cat_2",
      sidebarTitle = "High-Tech & Mobile",
      fullTitle = "Smartphones, Ordinateurs & Internet Goma",
      countBadge = "28 boutiques",
      icon = Icons.Filled.Smartphone,
      accentColor = Color(0xFF4F46E5),
      lightBgColor = Color(0xFFEEF2FF),
      darkBgColor = Color(0xFF191C38),
      bannerTag = "GARANTIE GOMA TECH",
      bannerTitle = "Smartphones 5G, Installation Starlink & Réparation Express",
      bannerSubtitle = "Téléphones neufs garantis, accessoires originaux et maintenance informatique.",
      bannerNeighborhood = "Centre-Ville, Goma",
      bannerPriceLabel = "Smartphones 5G dès $165.00 (Garantie 12 mois)",
      bannerFeaturedItem = itemSmartphone,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("ht_1", "Smartphones 5G", "128Go / 256Go", 165.0, "Centre-Ville", "Garanti 1a", Icons.Filled.Smartphone, Color(0xFF4F46E5), "Smartphones Android & iPhone vérifiés avec garantie locale 12 mois chez Goma Tech.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_2", "Réparation Écran", "iPhone, Samsung...", 25.0, "Centre-Ville", "En 45 min", Icons.Filled.PhoneAndroid, Color(0xFF0284C7), "Remplacement d'écran cassé, connecteur de charge et batterie de téléphone en 45 minutes.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_3", "Antenne Starlink", "Kit & Pose Toit", 45.0, "Himbi, Goma", "Haut débit", Icons.Filled.Wifi, Color(0xFF0D9488), "Installation sur mât, orientation optimale et configuration de votre kit Starlink à Goma.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_4", "Ordinateurs & PC", "Laptops Pro", 240.0, "Les Volcans", "SSD Rapide", Icons.Filled.Computer, Color(0xFF2563EB), "Ordinateurs portables professionnels Core i5/i7 avec SSD, chargeur et garantie.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_5", "Routeurs & Wi-Fi", "4G LTE & Mesh", 35.0, "Centre-Ville", "En stock", Icons.Filled.Router, Color(0xFF0284C7), "Modems 4G à batterie intégrée et répéteurs Wi-Fi pour couvrir toute la maison.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_6", "Powerbank Solaire", "20000mAh / 30000mAh", 18.0, "Birere, Goma", "Charge rapide", Icons.Filled.BatteryChargingFull, Color(0xFFF59E0B), "Batteries externes haute capacité à charge rapide USB-C pour ne jamais manquer d'autonomie.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_7", "Caméras Sécurité", "CCTV & Wi-Fi Solaire", 55.0, "Himbi, Goma", "Vue mobile", Icons.Filled.Security, Color(0xFF16A34A), "Installation de caméras de surveillance IP et solaires avec vision nocturne sur smartphone.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_8", "Maintenance PC", "Windows, SSD, Virus", 15.0, "Katindo, Goma", "À domicile", Icons.Filled.Build, Color(0xFF4F46E5), "Accélération PC par disque SSD, réinstallation système, récupération de données et antivirus.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_9", "Écouteurs & Audio", "Casques & Enceintes", 16.0, "Centre-Ville", "Original", Icons.Filled.Headphones, Color(0xFF9333EA), "Écouteurs sans fil Bluetooth, casques antibruit et enceintes portables.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_10", "Imprimantes & Encre", "Bureau Goma", 28.0, "Les Volcans", "Livré 30m", Icons.Filled.ReceiptLong, Color(0xFFEA580C), "Cartouches de toner, bouteilles d'encre Epson/HP, rames de papier A4 et dépannage imprimante.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_11", "Tablettes & Écoles", "Éducation & Pro", 95.0, "Centre-Ville", "Garanti", Icons.Filled.Devices, Color(0xFF0284C7), "Tablettes tactiles 10 pouces pour étudiants, points de vente (POS) et télétravail.", itemSmartphone),
        CategorieSubSpecialtyItem("ht_12", "Chargeurs & Câbles", "Charge Rapide 65W", 9.0, "Birere, Goma", "Certifié", Icons.Filled.Cable, Color(0xFF16A34A), "Chargeurs originaux USB-C 25W/65W, adaptateurs universels et câbles renforcés.", itemSmartphone)
      ),
      featuredItems = listOf(itemSmartphone, itemSolaire),
      verifiedPartnerName = "Goma Tech & Mobile Center",
      verifiedPartnerRole = "Boutique & Labo Certifié • Centre-Ville",
      verifiedPartnerEta = "Livraison ou dépannage en ~30 min",
      verifiedPartnerRating = 4.9
    ),

    // 9. Gaz & Énergie Cuisine (cat_9)
    CategorieDepartmentEntry(
      index = 9,
      categoryId = "cat_1",
      sidebarTitle = "Gaz & Cuisine",
      fullTitle = "Gaz Domestique & Énergie Cuisine",
      countBadge = "16 dépôts",
      icon = Icons.Filled.LocalFireDepartment,
      accentColor = Color(0xFF0D9488),
      lightBgColor = Color(0xFFF0FDFA),
      darkBgColor = Color(0xFF102A29),
      bannerTag = "LIVRAISON GAZ 20 MIN",
      bannerTitle = "Recharge Gaz Domestique 6kg & 12kg + Test d'Étanchéité",
      bannerSubtitle = "Livraison à domicile et raccordement sécurisé dans tous les quartiers de Goma.",
      bannerNeighborhood = "Katoyi & Himbi",
      bannerPriceLabel = "Recharge 12kg livrée dès $22.00",
      bannerFeaturedItem = itemGaz,
      subSpecialties = listOf(
        CategorieSubSpecialtyItem("gc_1", "Recharge Gaz 12kg", "Livraison + Pose", 22.0, "Katoyi, Goma", "En 20 min", Icons.Filled.PropaneTank, Color(0xFF0284C7), "Échange standard ou recharge de votre bouteille de gaz 12kg avec contrôle anti-fuite à la pose.", itemGaz),
        CategorieSubSpecialtyItem("gc_2", "Recharge Gaz 6kg", "Format compact", 11.5, "Birere, Goma", "En 20 min", Icons.Filled.PropaneTank, Color(0xFF0D9488), "Recharge rapide de bouteille 6kg avec brûleur ou détendeur vérifié à domicile.", itemGaz),
        CategorieSubSpecialtyItem("gc_3", "Kit Bouteille Neuve", "Consigne + Gaz", 48.0, "Katoyi, Goma", "Complet", Icons.Filled.LocalFireDepartment, Color(0xFFEA580C), "Bouteille de gaz pleine neuve avec tuyau blindé, colliers et détendeur de sécurité.", itemGaz),
        CategorieSubSpecialtyItem("gc_4", "Cuisinière & Four", "Installation Gaz", 18.0, "Himbi, Goma", "Technicien", Icons.Filled.Kitchen, Color(0xFF2563EB), "Raccordement sécurisé, réglage des gicleurs et entretien de cuisinière à gaz et four.", itemGaz),
        CategorieSubSpecialtyItem("gc_5", "Détendeur & Tuyau", "Haute sécurité", 9.5, "Katindo, Goma", "Certifié", Icons.Filled.Shield, Color(0xFF16A34A), "Remplacement de tuyau souple périmé et pose de détendeur à clapet de sécurité.", itemGaz),
        CategorieSubSpecialtyItem("gc_6", "Briquettes Éco Kivu", "Charbon écologique", 10.0, "Majengo, Goma", "Sans fumée", Icons.Filled.LocalFireDepartment, Color(0xFF16A34A), "Sac de briquettes écologiques longue combustion produites à Goma (alternative propre au makala).", itemGaz),
        CategorieSubSpecialtyItem("gc_7", "Réchaud 2 Feux", "Inox économique", 24.0, "Birere, Goma", "Garanti", Icons.Filled.OutdoorGrill, Color(0xFFD97706), "Réchaud à gaz 2 feux en acier inoxydable à allumage piézo automatique.", itemGaz),
        CategorieSubSpecialtyItem("gc_8", "Extincteur Maison", "Sécurité cuisine", 28.0, "Centre-Ville", "Homologué", Icons.Filled.FireExtinguisher, Color(0xFFDC2626), "Extincteur poudre ABC 2kg/6kg pour cuisine, boutique ou bureau avec support mural.", itemGaz),
        CategorieSubSpecialtyItem("gc_9", "Gaz Restaurant Pro", "Bouteilles 25kg/38kg", 45.0, "Bord du Lac", "B2B Pro", Icons.Filled.PropaneTank, Color(0xFF0284C7), "Approvisionnement prioritaire en gaz grand format pour restaurants, hôtels et boulangeries.", itemGaz),
        CategorieSubSpecialtyItem("gc_10", "Chauffe-Eau à Gaz", "Eau chaude instant.", 65.0, "Les Volcans", "Pose incluse", Icons.Filled.WaterDrop, Color(0xFF0D9488), "Fourniture et pose de chauffe-eau à gaz instantané très économe en électricité.", itemPlomberie),
        CategorieSubSpecialtyItem("gc_11", "Urgence Odeur Gaz", "Contrôle sécurité", 12.0, "Tout Goma", "Urgence 15m", Icons.Filled.Bolt, Color(0xFFDC2626), "Intervention prioritaire d'un technicien gaz pour détecter et supprimer toute fuite.", itemGaz),
        CategorieSubSpecialtyItem("gc_12", "Abonnement Mensuel", "Livraison programmée", 20.0, "Tout Goma", "-10% Abonné", Icons.Filled.Schedule, Color(0xFF4F46E5), "Recharge automatique programmée chaque mois avec tarif préférentiel et livraison gratuite.", itemGaz)
      ),
      featuredItems = listOf(itemGaz, itemSolaire),
      verifiedPartnerName = "Kivu Gaz & Énergie Domestique",
      verifiedPartnerRole = "Dépôt Agréé • Katoyi & Himbi",
      verifiedPartnerEta = "Livraison & pose sécurisée en ~20 min",
      verifiedPartnerRating = 4.9
    )
  )
}
