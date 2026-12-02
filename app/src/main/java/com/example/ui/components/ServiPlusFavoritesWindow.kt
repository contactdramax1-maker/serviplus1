package com.example.ui.components

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.example.model.FavoriteProductServiceEntry
import com.example.model.FavoriteSupplierEntry
import com.example.model.MarketplaceItem
import com.example.model.ServiPlusSampleData
import com.example.model.resolveCategoryVisualStyle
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
 * Les deux menus du sous-en-tête de la fenêtre « Mes Favoris » :
 * 1. Produits, services
 * 2. Fournisseurs
 */
enum class FavoritesSubHeaderTab(val id: String, val label: String) {
  PRODUITS_SERVICES("produits_services", "Produits, services"),
  FOURNISSEURS("fournisseurs", "Fournisseurs")
}

/**
 * Sous-filtre optionnel pour affiner dans le menu « Produits, services »
 */
enum class ProductServiceTypeFilter(val id: String, val label: String) {
  TOUS("tous", "Tous"),
  PRODUITS("produits", "Produits"),
  SERVICES("services", "Services")
}

@Composable
fun ServiPlusFavoritesFullScreenWindow(
  onAddToCart: (MarketplaceItem) -> Unit,
  onContactSupplier: (String) -> Unit,
  onExploreSupplierCatalog: (String) -> Unit,
  onDismiss: () -> Unit
) {
  val isDark = LocalServiColors.current.isDark
  val view = LocalView.current

  // Garder la barre système d'Android (heure, batterie, réseau) visible dans la fenêtre Mes Favoris
  DisposableEffect(view) {
    val activityWindow = (view.context as? Activity)?.window
    if (activityWindow != null) {
      val controller = WindowCompat.getInsetsController(activityWindow, activityWindow.decorView)
      controller.show(WindowInsetsCompat.Type.statusBars())
    }
    onDispose {}
  }

  var currentSubTab by remember { mutableStateOf(FavoritesSubHeaderTab.PRODUITS_SERVICES) }
  var selectedTypeFilter by remember { mutableStateOf(ProductServiceTypeFilter.TOUS) }

  // États des boutons d'en-tête à droite : « Comparer » et « Gérer »
  var isCompareMode by remember { mutableStateOf(false) }
  var isManageMode by remember { mutableStateOf(false) }

  val favoriteProductServiceList = remember {
    mutableStateListOf<FavoriteProductServiceEntry>().apply {
      addAll(ServiPlusSampleData.favoriteProductsAndServices)
    }
  }

  val favoriteSupplierList = remember {
    mutableStateListOf<FavoriteSupplierEntry>().apply {
      addAll(ServiPlusSampleData.favoriteSuppliers)
    }
  }

  var selectedProductServiceIds by remember { mutableStateOf(setOf<String>()) }
  var selectedSupplierIds by remember { mutableStateOf(setOf<String>()) }

  val displayedProductsAndServices = remember(
    favoriteProductServiceList.size,
    selectedTypeFilter
  ) {
    favoriteProductServiceList.filter { entry ->
      when (selectedTypeFilter) {
        ProductServiceTypeFilter.TOUS -> true
        ProductServiceTypeFilter.PRODUITS -> !entry.isService
        ProductServiceTypeFilter.SERVICES -> entry.isService
      }
    }
  }

  BackHandler {
    when {
      isCompareMode -> isCompareMode = false
      isManageMode -> isManageMode = false
      else -> onDismiss()
    }
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(AppScreenBackground)
      .testTag("favorites_fullscreen_window")
  ) {
    // =========================================================================
    // 1. EN-TÊTE : « Mes Favoris » suivi à droite des deux boutons « Comparer » et « Gérer »
    // =========================================================================
    Surface(
      color = AppWhite,
      shadowElevation = 2.dp,
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .statusBarsPadding()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          // Gauche : Bouton Retour + Titre « Mes Favoris »
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
          ) {
            IconButton(
              onClick = onDismiss,
              modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(AppSearchBarBg)
                .testTag("favorites_back_button")
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Retour",
                tint = AppTextPrimary,
                modifier = Modifier.size(20.dp)
              )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
              text = "Mes Favoris",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 20.sp,
              color = AppTextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.testTag("favorites_window_title")
            )
          }

          // Droite : Deux boutons « Comparer » et « Gérer »
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            // Bouton 1 : Comparer
            Surface(
              onClick = {
                isCompareMode = !isCompareMode
                if (isCompareMode) {
                  isManageMode = false
                  if (currentSubTab == FavoritesSubHeaderTab.PRODUITS_SERVICES && selectedProductServiceIds.size < 2) {
                    selectedProductServiceIds = displayedProductsAndServices.take(2).map { it.id }.toSet()
                  } else if (currentSubTab == FavoritesSubHeaderTab.FOURNISSEURS && selectedSupplierIds.size < 2) {
                    selectedSupplierIds = favoriteSupplierList.take(2).map { it.id }.toSet()
                  }
                }
              },
              shape = RoundedCornerShape(18.dp),
              color = if (isCompareMode) AppPrimaryGreen else AppSearchBarBg,
              border = if (isCompareMode) null else BorderStroke(0.8.dp, AppSubtleDivider),
              modifier = Modifier.testTag("favorites_compare_button")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.CompareArrows,
                  contentDescription = "Comparer les favoris",
                  tint = if (isCompareMode) Color.White else AppTextPrimary,
                  modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "Comparer",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (isCompareMode) Color.White else AppTextPrimary
                )
              }
            }

            // Bouton 2 : Gérer
            Surface(
              onClick = {
                isManageMode = !isManageMode
                if (isManageMode) {
                  isCompareMode = false
                }
              },
              shape = RoundedCornerShape(18.dp),
              color = if (isManageMode) AppPrimaryGreen else AppSearchBarBg,
              border = if (isManageMode) null else BorderStroke(0.8.dp, AppSubtleDivider),
              modifier = Modifier.testTag("favorites_manage_button")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.Tune,
                  contentDescription = "Gérer les favoris",
                  tint = if (isManageMode) Color.White else AppTextPrimary,
                  modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (isManageMode) "Terminer" else "Gérer",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (isManageMode) Color.White else AppTextPrimary
                )
              }
            }
          }
        }

        HorizontalDivider(color = AppSubtleDivider, thickness = 0.7.dp)

        // =========================================================================
        // 2. SOUS-EN-TÊTE : Deux menus « Produits, services » et « Fournisseurs »
        // =========================================================================
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(AppWhite)
            .testTag("favorites_subheader_tabs_row")
        ) {
          FavoritesSubHeaderTab.entries.forEach { tab ->
            val isSelected = currentSubTab == tab
            val count = when (tab) {
              FavoritesSubHeaderTab.PRODUITS_SERVICES -> favoriteProductServiceList.size
              FavoritesSubHeaderTab.FOURNISSEURS -> favoriteSupplierList.size
            }

            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              modifier = Modifier
                .weight(1f)
                .clickable {
                  currentSubTab = tab
                }
                .padding(top = 11.dp)
                .testTag("favorites_tab_${tab.id}")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
              ) {
                Text(
                  text = tab.label,
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 13.5.sp,
                  fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.SemiBold,
                  color = if (isSelected) AppPrimaryGreen else AppTextSecondary
                )
                Spacer(modifier = Modifier.width(6.dp))
                Surface(
                  shape = RoundedCornerShape(50),
                  color = if (isSelected) AppHighlightBubble else AppSearchBarBg
                ) {
                  Text(
                    text = "$count",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) AppSecondaryTeal else AppTextSecondary,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                  )
                }
              }

              Spacer(modifier = Modifier.height(9.dp))

              // Ligne indicatrice active sous le menu sélectionné
              Box(
                modifier = Modifier
                  .fillMaxWidth(0.75f)
                  .height(3.dp)
                  .clip(RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                  .background(if (isSelected) AppPrimaryGreen else Color.Transparent)
              )
            }
          }
        }
      }
    }

    // =========================================================================
    // PANNEAU DE COMPARAISON CÔTE À CÔTE (quand le bouton « Comparer » est actif)
    // =========================================================================
    AnimatedVisibility(
      visible = isCompareMode,
      enter = expandVertically() + fadeIn(),
      exit = shrinkVertically() + fadeOut()
    ) {
      FavoritesComparisonPanel(
        currentSubTab = currentSubTab,
        selectedProductServices = favoriteProductServiceList.filter { it.id in selectedProductServiceIds },
        selectedSuppliers = favoriteSupplierList.filter { it.id in selectedSupplierIds },
        onCloseCompare = { isCompareMode = false }
      )
    }

    // =========================================================================
    // 3. ZONE DE DONNÉES EN BAS (Produits, services OU Fournisseurs)
    // =========================================================================
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
    ) {
      when (currentSubTab) {
        FavoritesSubHeaderTab.PRODUITS_SERVICES -> {
          Column(modifier = Modifier.fillMaxSize()) {
            // Filtres rapides : Tous / Produits / Services
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              ProductServiceTypeFilter.entries.forEach { typeFilter ->
                val active = selectedTypeFilter == typeFilter
                val filterCount = when (typeFilter) {
                  ProductServiceTypeFilter.TOUS -> favoriteProductServiceList.size
                  ProductServiceTypeFilter.PRODUITS -> favoriteProductServiceList.count { !it.isService }
                  ProductServiceTypeFilter.SERVICES -> favoriteProductServiceList.count { it.isService }
                }
                Surface(
                  onClick = { selectedTypeFilter = typeFilter },
                  shape = RoundedCornerShape(16.dp),
                  color = if (active) AppPrimaryGreen else AppWhite,
                  border = if (active) null else BorderStroke(0.7.dp, AppSubtleDivider),
                  modifier = Modifier.testTag("favorites_subfilter_${typeFilter.id}")
                ) {
                  Text(
                    text = "${typeFilter.label} ($filterCount)",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 12.sp,
                    fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                    color = if (active) Color.White else AppTextPrimary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                  )
                }
              }
            }

            if (displayedProductsAndServices.isEmpty()) {
              FavoritesEmptyDataCard(
                title = "Aucun produit ou service en favoris",
                subtitle = "Vous avez retiré tous les éléments de cette liste.",
                onRestoreDefaults = {
                  favoriteProductServiceList.clear()
                  favoriteProductServiceList.addAll(ServiPlusSampleData.favoriteProductsAndServices)
                }
              )
            } else {
              LazyColumn(
                contentPadding = PaddingValues(
                  start = 12.dp,
                  end = 12.dp,
                  top = 2.dp,
                  bottom = if (isManageMode) 92.dp else 28.dp
                ),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                  .fillMaxSize()
                  .testTag("favorites_products_services_list")
              ) {
                items(displayedProductsAndServices, key = { it.id }) { entry ->
                  val isChecked = entry.id in selectedProductServiceIds
                  FavoriteProductServiceRowCard(
                    entry = entry,
                    isDark = isDark,
                    showSelectionBox = isCompareMode || isManageMode,
                    isSelected = isChecked,
                    onToggleSelect = {
                      selectedProductServiceIds = if (isChecked) {
                        selectedProductServiceIds - entry.id
                      } else {
                        selectedProductServiceIds + entry.id
                      }
                    },
                    onRemoveFavorite = {
                      favoriteProductServiceList.remove(entry)
                      selectedProductServiceIds = selectedProductServiceIds - entry.id
                    },
                    onOrderClick = {
                      onAddToCart(entry.item)
                    }
                  )
                }
              }
            }
          }
        }

        FavoritesSubHeaderTab.FOURNISSEURS -> {
          if (favoriteSupplierList.isEmpty()) {
            FavoritesEmptyDataCard(
              title = "Aucun fournisseur en favoris",
              subtitle = "Restaurez vos fournisseurs partenaires vérifiés à Goma.",
              onRestoreDefaults = {
                favoriteSupplierList.clear()
                favoriteSupplierList.addAll(ServiPlusSampleData.favoriteSuppliers)
              }
            )
          } else {
            LazyColumn(
              contentPadding = PaddingValues(
                start = 12.dp,
                end = 12.dp,
                top = 10.dp,
                bottom = if (isManageMode) 92.dp else 28.dp
              ),
              verticalArrangement = Arrangement.spacedBy(10.dp),
              modifier = Modifier
                .fillMaxSize()
                .testTag("favorites_suppliers_list")
            ) {
              items(favoriteSupplierList, key = { it.id }) { supplier ->
                val isChecked = supplier.id in selectedSupplierIds
                FavoriteSupplierRowCard(
                  supplier = supplier,
                  isDark = isDark,
                  showSelectionBox = isCompareMode || isManageMode,
                  isSelected = isChecked,
                  onToggleSelect = {
                    selectedSupplierIds = if (isChecked) {
                      selectedSupplierIds - supplier.id
                    } else {
                      selectedSupplierIds + supplier.id
                    }
                  },
                  onRemoveFavorite = {
                    favoriteSupplierList.remove(supplier)
                    selectedSupplierIds = selectedSupplierIds - supplier.id
                  },
                  onContactClick = {
                    onContactSupplier(supplier.name)
                  },
                  onExploreCatalogClick = {
                    onExploreSupplierCatalog(supplier.name.substringBefore(" "))
                  }
                )
              }
            }
          }
        }
      }

      // Barre d'actions inférieure en mode « Gérer »
      androidx.compose.animation.AnimatedVisibility(
        visible = isManageMode,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut(),
        modifier = Modifier.align(Alignment.BottomCenter)
      ) {
        Surface(
          color = AppWhite,
          shadowElevation = 8.dp,
          modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .testTag("favorites_manage_bottom_bar")
        ) {
          val selectedCount = if (currentSubTab == FavoritesSubHeaderTab.PRODUITS_SERVICES) {
            selectedProductServiceIds.size
          } else {
            selectedSupplierIds.size
          }

          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            // Tout sélectionner / Tout désélectionner
            Surface(
              onClick = {
                if (currentSubTab == FavoritesSubHeaderTab.PRODUITS_SERVICES) {
                  val allIds = displayedProductsAndServices.map { it.id }.toSet()
                  selectedProductServiceIds = if (selectedProductServiceIds.size == allIds.size) {
                    emptySet()
                  } else {
                    allIds
                  }
                } else {
                  val allIds = favoriteSupplierList.map { it.id }.toSet()
                  selectedSupplierIds = if (selectedSupplierIds.size == allIds.size) {
                    emptySet()
                  } else {
                    allIds
                  }
                }
              },
              shape = RoundedCornerShape(12.dp),
              color = AppSearchBarBg,
              modifier = Modifier.testTag("favorites_select_all_button")
            ) {
              Text(
                text = "Tout sélectionner",
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = AppTextPrimary,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
              )
            }

            // Supprimer les éléments sélectionnés
            Surface(
              onClick = {
                if (currentSubTab == FavoritesSubHeaderTab.PRODUITS_SERVICES) {
                  favoriteProductServiceList.removeAll { it.id in selectedProductServiceIds }
                  selectedProductServiceIds = emptySet()
                } else {
                  favoriteSupplierList.removeAll { it.id in selectedSupplierIds }
                  selectedSupplierIds = emptySet()
                }
              },
              shape = RoundedCornerShape(12.dp),
              color = if (selectedCount > 0) AppBadgeRed else AppSearchBarBg,
              modifier = Modifier.testTag("favorites_delete_selected_button")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.DeleteOutline,
                  contentDescription = null,
                  tint = if (selectedCount > 0) Color.White else AppTextSecondary,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "Supprimer ($selectedCount)",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (selectedCount > 0) Color.White else AppTextSecondary
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun FavoriteProductServiceRowCard(
  entry: FavoriteProductServiceEntry,
  isDark: Boolean,
  showSelectionBox: Boolean,
  isSelected: Boolean,
  onToggleSelect: () -> Unit,
  onRemoveFavorite: () -> Unit,
  onOrderClick: () -> Unit
) {
  val item = entry.item
  val productStyle = resolveProductVisualStyle(item, isDark)

  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = if (showSelectionBox && isSelected) BorderStroke(1.4.dp, AppPrimaryGreen) else null,
    modifier = Modifier
      .fillMaxWidth()
      .clickable(enabled = showSelectionBox) { onToggleSelect() }
      .testTag("favorite_ps_card_${entry.id}")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      if (showSelectionBox) {
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(24.dp)
            .clip(CircleShape)
            .background(if (isSelected) AppPrimaryGreen else AppSearchBarBg)
            .clickable { onToggleSelect() }
        ) {
          if (isSelected) {
            Icon(
              imageVector = Icons.Filled.Check,
              contentDescription = "Sélectionné",
              tint = Color.White,
              modifier = Modifier.size(15.dp)
            )
          }
        }
        Spacer(modifier = Modifier.width(10.dp))
      }

      // Vignette avec l'icône et la couleur authentique du produit/service
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(68.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(productStyle.containerBg)
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Icon(
            imageVector = productStyle.icon,
            contentDescription = item.title,
            tint = productStyle.iconTint,
            modifier = Modifier.size(28.dp)
          )
          Spacer(modifier = Modifier.height(4.dp))
          Surface(
            shape = RoundedCornerShape(50),
            color = if (entry.isService) AppSecondaryTeal else AppPrimaryGreen
          ) {
            Text(
              text = if (entry.isService) "Service" else "Produit",
              fontFamily = FontFamily.SansSerif,
              fontSize = 8.5.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(
            text = entry.supplierName,
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = AppSecondaryTeal,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
          )

          IconButton(
            onClick = onRemoveFavorite,
            modifier = Modifier.size(26.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.Favorite,
              contentDescription = "Retirer des favoris",
              tint = AppBadgeRed,
              modifier = Modifier.size(17.dp)
            )
          }
        }

        Text(
          text = item.title,
          fontFamily = FontFamily.SansSerif,
          fontSize = 13.5.sp,
          fontWeight = FontWeight.Bold,
          color = AppTextPrimary,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(3.dp))

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.LocationOn,
              contentDescription = null,
              tint = AppTextSecondary,
              modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(2.dp))
            Text(
              text = item.neighborhood,
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.sp,
              color = AppTextSecondary
            )
          }

          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Filled.Star,
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(2.dp))
            Text(
              text = item.rating.toString(),
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold,
              color = AppTextPrimary
            )
          }

          Text(
            text = "• ${entry.warrantyOrEta}",
            fontFamily = FontFamily.SansSerif,
            fontSize = 10.5.sp,
            color = AppTextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.Bottom) {
            Text(
              text = "$${String.format("%.2f", item.priceUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 15.sp,
              color = AppTextPrimary
            )
            if (item.oldPriceUsd != null) {
              Spacer(modifier = Modifier.width(5.dp))
              Text(
                text = "$${String.format("%.2f", item.oldPriceUsd)}",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.sp,
                color = AppTextSecondary,
                textDecoration = TextDecoration.LineThrough
              )
            }
          }

          Surface(
            onClick = onOrderClick,
            shape = RoundedCornerShape(10.dp),
            color = AppPrimaryGreen,
            modifier = Modifier.testTag("favorite_order_${entry.id}")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.AddShoppingCart,
                contentDescription = "Commander",
                tint = Color.White,
                modifier = Modifier.size(14.dp)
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

@Composable
private fun FavoriteSupplierRowCard(
  supplier: FavoriteSupplierEntry,
  isDark: Boolean,
  showSelectionBox: Boolean,
  isSelected: Boolean,
  onToggleSelect: () -> Unit,
  onRemoveFavorite: () -> Unit,
  onContactClick: () -> Unit,
  onExploreCatalogClick: () -> Unit
) {
  val catStyle = resolveCategoryVisualStyle(supplier.categoryKey, isDark)

  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = if (showSelectionBox && isSelected) BorderStroke(1.4.dp, AppPrimaryGreen) else null,
    modifier = Modifier
      .fillMaxWidth()
      .clickable(enabled = showSelectionBox) { onToggleSelect() }
      .testTag("favorite_supplier_card_${supplier.id}")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        if (showSelectionBox) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(24.dp)
              .clip(CircleShape)
              .background(if (isSelected) AppPrimaryGreen else AppSearchBarBg)
              .clickable { onToggleSelect() }
          ) {
            if (isSelected) {
              Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = "Sélectionné",
                tint = Color.White,
                modifier = Modifier.size(15.dp)
              )
            }
          }
          Spacer(modifier = Modifier.width(10.dp))
        }

        // Avatar fournisseur avec couleur métier
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(54.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(catStyle.containerBg)
        ) {
          Icon(
            imageVector = catStyle.icon,
            contentDescription = supplier.name,
            tint = catStyle.iconTint,
            modifier = Modifier.size(26.dp)
          )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.weight(1f)
            ) {
              Text(
                text = supplier.name,
                fontFamily = FontFamily.SansSerif,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = AppTextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Spacer(modifier = Modifier.width(4.dp))
              Icon(
                imageVector = Icons.Filled.Verified,
                contentDescription = "Fournisseur vérifié",
                tint = AppPrimaryGreen,
                modifier = Modifier.size(15.dp)
              )
            }

            IconButton(
              onClick = onRemoveFavorite,
              modifier = Modifier.size(26.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.Favorite,
                contentDescription = "Retirer ce fournisseur des favoris",
                tint = AppBadgeRed,
                modifier = Modifier.size(17.dp)
              )
            }
          }

          Text(
            text = supplier.specialty,
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            color = AppTextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )

          Spacer(modifier = Modifier.height(4.dp))

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = AppHighlightBubble
            ) {
              Text(
                text = supplier.verifiedBadge,
                fontFamily = FontFamily.SansSerif,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = AppSecondaryTeal,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
              )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = null,
                tint = AppTextSecondary,
                modifier = Modifier.size(12.dp)
              )
              Spacer(modifier = Modifier.width(2.dp))
              Text(
                text = supplier.neighborhood,
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.sp,
                color = AppTextSecondary
              )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = AppPrimaryGreen,
                modifier = Modifier.size(12.dp)
              )
              Spacer(modifier = Modifier.width(2.dp))
              Text(
                text = "${supplier.rating} (${supplier.reviewsCount})",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = AppTextPrimary
              )
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))
      HorizontalDivider(color = AppSubtleDivider, thickness = 0.6.dp)
      Spacer(modifier = Modifier.height(8.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(
          text = "${supplier.catalogCountLabel} • ${supplier.responseTime}",
          fontFamily = FontFamily.SansSerif,
          fontSize = 11.sp,
          color = AppTextSecondary,
          modifier = Modifier.weight(1f)
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          Surface(
            onClick = onExploreCatalogClick,
            shape = RoundedCornerShape(10.dp),
            color = AppSearchBarBg,
            modifier = Modifier.testTag("supplier_catalog_${supplier.id}")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.Storefront,
                contentDescription = null,
                tint = AppTextPrimary,
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "Catalogue",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppTextPrimary
              )
            }
          }

          Surface(
            onClick = onContactClick,
            shape = RoundedCornerShape(10.dp),
            color = AppPrimaryGreen,
            modifier = Modifier.testTag("supplier_contact_${supplier.id}")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.Chat,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "Contacter",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.sp,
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

@Composable
private fun FavoritesComparisonPanel(
  currentSubTab: FavoritesSubHeaderTab,
  selectedProductServices: List<FavoriteProductServiceEntry>,
  selectedSuppliers: List<FavoriteSupplierEntry>,
  onCloseCompare: () -> Unit
) {
  Surface(
    color = AppWhite,
    shadowElevation = 3.dp,
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 12.dp, vertical = 8.dp)
      .clip(RoundedCornerShape(14.dp))
      .testTag("favorites_comparison_panel")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .background(AppHighlightBubble.copy(alpha = 0.55f))
        .padding(12.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.CompareArrows,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = if (currentSubTab == FavoritesSubHeaderTab.PRODUITS_SERVICES) {
              "Comparaison Produits & Services (${selectedProductServices.size})"
            } else {
              "Comparaison Fournisseurs (${selectedSuppliers.size})"
            },
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = AppTextPrimary
          )
        }

        Surface(
          onClick = onCloseCompare,
          shape = RoundedCornerShape(10.dp),
          color = AppWhite
        ) {
          Text(
            text = "Fermer",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = AppSecondaryTeal,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      if (currentSubTab == FavoritesSubHeaderTab.PRODUITS_SERVICES) {
        if (selectedProductServices.size < 2) {
          Text(
            text = "Cochez au moins 2 produits ou services ci-dessous pour comparer leurs prix, garanties et quartiers à Goma.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppTextSecondary
          )
        } else {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            selectedProductServices.take(3).forEach { entry ->
              Surface(
                shape = RoundedCornerShape(10.dp),
                color = AppWhite,
                modifier = Modifier.weight(1f)
              ) {
                Column(modifier = Modifier.padding(9.dp)) {
                  Text(
                    text = entry.item.title,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.5.sp,
                    color = AppTextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = "$${String.format("%.2f", entry.item.priceUsd)} • ★ ${entry.item.rating}",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 12.sp,
                    color = AppPrimaryGreen
                  )
                  Text(
                    text = entry.item.neighborhood,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 10.5.sp,
                    color = AppTextSecondary,
                    maxLines = 1
                  )
                  Text(
                    text = entry.warrantyOrEta,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 10.sp,
                    color = AppSecondaryTeal,
                    maxLines = 1
                  )
                }
              }
            }
          }
        }
      } else {
        if (selectedSuppliers.size < 2) {
          Text(
            text = "Cochez au moins 2 fournisseurs ci-dessous pour comparer leurs notes, délais de réponse et catalogues à Goma.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppTextSecondary
          )
        } else {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            selectedSuppliers.take(3).forEach { sup ->
              Surface(
                shape = RoundedCornerShape(10.dp),
                color = AppWhite,
                modifier = Modifier.weight(1f)
              ) {
                Column(modifier = Modifier.padding(9.dp)) {
                  Text(
                    text = sup.name,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.5.sp,
                    color = AppTextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = "★ ${sup.rating} (${sup.reviewsCount} avis)",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 11.5.sp,
                    color = AppPrimaryGreen
                  )
                  Text(
                    text = sup.responseTime,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 10.5.sp,
                    color = AppSecondaryTeal,
                    maxLines = 1
                  )
                  Text(
                    text = sup.neighborhood,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 10.sp,
                    color = AppTextSecondary,
                    maxLines = 1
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
private fun FavoritesEmptyDataCard(
  title: String,
  subtitle: String,
  onRestoreDefaults: () -> Unit
) {
  Box(
    contentAlignment = Alignment.Center,
    modifier = Modifier
      .fillMaxSize()
      .padding(24.dp)
  ) {
    Card(
      shape = RoundedCornerShape(16.dp),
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
        Icon(
          imageVector = Icons.Filled.CheckCircle,
          contentDescription = null,
          tint = AppPrimaryGreen,
          modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 15.5.sp,
          color = AppTextPrimary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = subtitle,
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.5.sp,
          color = AppTextSecondary
        )
        Spacer(modifier = Modifier.height(14.dp))
        Surface(
          onClick = onRestoreDefaults,
          shape = RoundedCornerShape(12.dp),
          color = AppPrimaryGreen
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.Refresh,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Restaurer les favoris Goma",
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.5.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White
            )
          }
        }
      }
    }
  }
}
