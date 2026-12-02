package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import kotlin.math.roundToInt
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MarketplaceItem
import com.example.model.ServiPlusSampleData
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Variantes / Livrables de la Fenêtre Panier.
 */
enum class CartScreenVariant(val label: String) {
  DEFAULT("Maquette par défaut"),
  PROMO_APPLIED("Code promo appliqué"),
  ITEM_UNAVAILABLE("Article indisponible"),
  CART_MODIFIED("Panier modifié"),
  EMPTY_CART("Panier vide"),
  LOADING("Chargement (Squelettes)"),
  OFFLINE_ERROR("Erreur / Hors ligne"),
  COMPONENT_SPECS("Specs Composants")
}

/**
 * Métadonnées enrichies d'une ligne d'article du panier (variante, vendeur, stock faible, baisse de prix).
 */
data class CartLineMetadata(
  val itemId: String,
  val selectedVariant: String,
  val availableVariants: List<String>,
  val sellerName: String,
  val lowStockCount: Int? = null,
  val priceDropSignal: String? = null,
  val discountPercent: Int? = null,
  val oldUnitPriceUsd: Double? = null
)

/**
 * Données de démonstration pour les métadonnées des articles du panier et les suggestions.
 */
object ServiPlusPanierSampleData {
  const val FREE_SHIPPING_THRESHOLD_USD = 50.0
  const val STANDARD_SHIPPING_FEE_USD = 3.50
  const val TAX_RATE = 0.05 // 5 % TVA locale estimée

  val defaultMetadataByItemId = mapOf(
    "item_1" to CartLineMetadata(
      itemId = "item_1",
      selectedVariant = "200W • Batterie Gel 100Ah",
      availableVariants = listOf(
        "200W • Batterie Gel 100Ah",
        "300W • Batterie Lithium 120Ah",
        "150W • Kit Éco Standard"
      ),
      sellerName = "Virunga Solar • Himbi, Goma",
      lowStockCount = 2,
      priceDropSignal = "Prix en baisse (-15 $)",
      discountPercent = 27,
      oldUnitPriceUsd = 165.00
    ),
    "item_2" to CartLineMetadata(
      itemId = "item_2",
      selectedVariant = "Format Famille 12 kg • Bio",
      availableVariants = listOf(
        "Format Famille 12 kg • Bio",
        "Format Duo 6 kg • Bio",
        "Panier Légumes + Fruits 15 kg"
      ),
      sellerName = "Kivu Fresh Market • Katindo",
      lowStockCount = 3,
      priceDropSignal = "Prix en baisse (-3,50 $)",
      discountPercent = 22,
      oldUnitPriceUsd = 22.00
    ),
    "item_3" to CartLineMetadata(
      itemId = "item_3",
      selectedVariant = "Groupe 5kVA • Forfait Complet",
      availableVariants = listOf(
        "Groupe 5kVA • Forfait Complet",
        "Groupe 10kVA • Industriel",
        "Diagnostic Rapide à Domicile"
      ),
      sellerName = "Moteur Express • Les Volcans",
      lowStockCount = null,
      priceDropSignal = null,
      discountPercent = 20,
      oldUnitPriceUsd = 42.00
    ),
    "item_4" to CartLineMetadata(
      itemId = "item_4",
      selectedVariant = "Grain Torréfié • Pack 2 kg",
      availableVariants = listOf(
        "Grain Torréfié • Pack 2 kg",
        "Moulu Fin • Pack 2 kg",
        "Moulu Espresso • 1 kg"
      ),
      sellerName = "Café Kivu Coop • Centre-Ville",
      lowStockCount = 2,
      priceDropSignal = "Prix en baisse (-2,00 $)",
      discountPercent = 25,
      oldUnitPriceUsd = 16.00
    )
  )

  fun resolveMetadata(item: MarketplaceItem, customVariant: String?): CartLineMetadata {
    val base = defaultMetadataByItemId[item.id] ?: CartLineMetadata(
      itemId = item.id,
      selectedVariant = "Standard • Garanti Goma",
      availableVariants = listOf(
        "Standard • Garanti Goma",
        "Format Express Prioritaire",
        "Pack Économique Familial"
      ),
      sellerName = "Partenaire Vérifié • ${item.neighborhood}",
      lowStockCount = 3,
      priceDropSignal = null,
      discountPercent = if (item.oldPriceUsd != null && item.oldPriceUsd > item.priceUsd) {
        (((item.oldPriceUsd - item.priceUsd) / item.oldPriceUsd) * 100).toInt()
      } else {
        20
      },
      oldUnitPriceUsd = item.oldPriceUsd ?: (item.priceUsd * 1.25)
    )
    return if (customVariant != null) base.copy(selectedVariant = customVariant) else base
  }

  val initialSavedForLaterItems = listOf(
    MarketplaceItem(
      id = "item_4",
      title = "Café Arabica Torréfié du Lac Kivu (2 kg)",
      category = "Supermarché & Vivres",
      neighborhood = "Centre-Ville, Goma",
      priceUsd = 12.00,
      oldPriceUsd = 16.00,
      rating = 4.9,
      badge = "-25%"
    )
  )

  val youMightAlsoLikeItems = listOf(
    MarketplaceItem(
      id = "item_5",
      title = "Urgence Plomberie & Détection Fuite",
      category = "Dépannage & Maison",
      neighborhood = "Mabanga Sud, Goma",
      priceUsd = 15.00,
      oldPriceUsd = 25.00,
      rating = 4.6,
      badge = "-40%"
    ),
    MarketplaceItem(
      id = "item_7",
      title = "Menu Tilapia Braisé du Lac + Plantains",
      category = "Restauration & Grill",
      neighborhood = "Himbi, Goma",
      priceUsd = 10.80,
      oldPriceUsd = 15.00,
      rating = 4.9,
      badge = "-28%"
    ),
    MarketplaceItem(
      id = "item_6",
      title = "Livraison Express Moto Goma",
      category = "Transport & Livraison",
      neighborhood = "Birere, Goma",
      priceUsd = 2.50,
      oldPriceUsd = 4.00,
      rating = 4.8,
      badge = "-38%"
    )
  )
}

/**
 * État de validation du code promo dans le panier.
 */
enum class CouponValidationState {
  NONE,
  VALID,
  INVALID_OR_EXPIRED
}

/**
 * Fenêtre Panier complète (plein écran sur mobile, 2 colonnes sur desktop/tablette).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ServiPlusPanierFullScreenPage(
  cartItems: Map<MarketplaceItem, Int>,
  selectedLocation: String,
  initialAppliedCouponCode: String?,
  onAddToCart: (MarketplaceItem) -> Unit,
  onRemoveFromCart: (MarketplaceItem) -> Unit,
  onDeleteItemCompletely: (MarketplaceItem) -> Unit,
  onClearAllCart: () -> Unit,
  onRestoreDefaultCart: () -> Unit,
  onBackOrClose: () -> Unit,
  onNavigateToOffers: () -> Unit,
  onOpenFavorites: () -> Unit,
  onOrderSuccess: (String) -> Unit,
  drcBalance: Int = 180,
  onUpdateDrcBalance: (Int) -> Unit = {},
  onRechargeDrcClick: () -> Unit = {},
  modifier: Modifier = Modifier
) {
  val focusManager = LocalFocusManager.current
  val coroutineScope = rememberCoroutineScope()
  val isDark = LocalServiColors.current.isDark

  // Variante de démonstration / livrable actif
  var currentVariant by rememberSaveable { mutableStateOf(CartScreenVariant.DEFAULT) }

  // Signaux (« Prix en baisse », « Stock faible ») qui s'effacent après consultation
  var priceSignalsSeen by rememberSaveable { mutableStateOf(false) }

  // Bandeau « Certains articles ont changé » à confirmer avant la commande
  var hasUnconfirmedCartChanges by rememberSaveable { mutableStateOf(false) }

  // Article indisponible simulé ou réel
  var unavailableItemId by rememberSaveable { mutableStateOf<String?>(null) }

  // Variantes personnalisées choisies par l'utilisateur par ID d'article
  val customVariantsMap = remember { mutableStateMapOf<String, String>() }
  var editingVariantForItem by remember { mutableStateOf<MarketplaceItem?>(null) }

  // Fiche produit ouverte au tap sur l'image ou le nom
  var inspectedCartItem by remember { mutableStateOf<MarketplaceItem?>(null) }

  // Confirmation « Vider le panier »
  var showClearCartConfirmDialog by rememberSaveable { mutableStateOf(false) }

  // Article récemment supprimé avec option « Annuler » (Undo)
  var lastRemovedEntry by remember { mutableStateOf<Pair<MarketplaceItem, Int>?>(null) }

  // Liste « Enregistrés pour plus tard » repliable
  val savedForLaterList = remember {
    mutableStateListOf<MarketplaceItem>().apply {
      addAll(ServiPlusPanierSampleData.initialSavedForLaterItems)
    }
  }
  var isSavedForLaterExpanded by rememberSaveable { mutableStateOf(true) }

  // Champ Code Promo & Validation
  var couponInputText by rememberSaveable { mutableStateOf(initialAppliedCouponCode ?: "") }
  var activeCouponCode by rememberSaveable { mutableStateOf(initialAppliedCouponCode) }
  var couponValidationState by rememberSaveable {
    mutableStateOf(
      if (initialAppliedCouponCode != null) CouponValidationState.VALID else CouponValidationState.NONE
    )
  }
  var couponFeedbackMessage by rememberSaveable {
    mutableStateOf(
      if (initialAppliedCouponCode != null) {
        "Code $initialAppliedCouponCode appliqué avec succès"
      } else {
        ""
      }
    )
  }

  // Synchronisation automatique lors du changement de variante de démonstration
  LaunchedEffect(currentVariant) {
    when (currentVariant) {
      CartScreenVariant.DEFAULT -> {
        unavailableItemId = null
        hasUnconfirmedCartChanges = false
        if (cartItems.isEmpty()) onRestoreDefaultCart()
      }
      CartScreenVariant.PROMO_APPLIED -> {
        unavailableItemId = null
        hasUnconfirmedCartChanges = false
        if (cartItems.isEmpty()) onRestoreDefaultCart()
        couponInputText = "SOLAIRE30"
        activeCouponCode = "SOLAIRE30"
        couponValidationState = CouponValidationState.VALID
        couponFeedbackMessage = "Code SOLAIRE30 appliqué : -20 % de réduction immédiate"
      }
      CartScreenVariant.ITEM_UNAVAILABLE -> {
        if (cartItems.isEmpty()) onRestoreDefaultCart()
        unavailableItemId = cartItems.keys.firstOrNull()?.id ?: "item_1"
        hasUnconfirmedCartChanges = false
      }
      CartScreenVariant.CART_MODIFIED -> {
        if (cartItems.isEmpty()) onRestoreDefaultCart()
        unavailableItemId = null
        hasUnconfirmedCartChanges = true
        priceSignalsSeen = false
      }
      CartScreenVariant.EMPTY_CART -> {
        unavailableItemId = null
        hasUnconfirmedCartChanges = false
      }
      CartScreenVariant.LOADING -> Unit
      CartScreenVariant.OFFLINE_ERROR -> Unit
      CartScreenVariant.COMPONENT_SPECS -> Unit
    }
  }

  // Liste effective des articles selon la variante (vide forcé si variante EMPTY_CART)
  val displayedCartEntries = if (currentVariant == CartScreenVariant.EMPTY_CART) {
    emptyList()
  } else {
    cartItems.entries.toList()
  }

  val totalArticlesCount = displayedCartEntries.sumOf { it.value }
  val hasUnavailableItem = displayedCartEntries.any { it.key.id == unavailableItemId }

  // Calculs financiers du Récapitulatif
  val rawSubtotalUsd = displayedCartEntries
    .filter { it.key.id != unavailableItemId }
    .sumOf { (item, qty) ->
      val meta = ServiPlusPanierSampleData.resolveMetadata(item, customVariantsMap[item.id])
      (meta.oldUnitPriceUsd ?: item.priceUsd) * qty
    }

  val currentItemsSubtotalUsd = displayedCartEntries
    .filter { it.key.id != unavailableItemId }
    .sumOf { (item, qty) -> item.priceUsd * qty }

  val catalogAutomaticSavingsUsd = (rawSubtotalUsd - currentItemsSubtotalUsd).coerceAtLeast(0.0)

  val couponDiscountUsd = when (activeCouponCode?.uppercase()) {
    "SOLAIRE30" -> currentItemsSubtotalUsd * 0.20
    "KIVUBIO20" -> currentItemsSubtotalUsd * 0.15
    "DEPANN10" -> 10.0.coerceAtMost(currentItemsSubtotalUsd)
    else -> 0.0
  }

  val totalDiscountsUsd = catalogAutomaticSavingsUsd + couponDiscountUsd
  val netAfterDiscountUsd = (currentItemsSubtotalUsd - couponDiscountUsd).coerceAtLeast(0.0)

  val isFreeShippingUnlocked = netAfterDiscountUsd >= ServiPlusPanierSampleData.FREE_SHIPPING_THRESHOLD_USD ||
    activeCouponCode.equals("GOMALIV0", ignoreCase = true)

  val remainingForFreeShippingUsd =
    (ServiPlusPanierSampleData.FREE_SHIPPING_THRESHOLD_USD - netAfterDiscountUsd).coerceAtLeast(0.0)

  val shippingFeeUsd = if (displayedCartEntries.isEmpty() || isFreeShippingUnlocked) {
    0.0
  } else {
    ServiPlusPanierSampleData.STANDARD_SHIPPING_FEE_USD
  }

  val taxesUsd = netAfterDiscountUsd * ServiPlusPanierSampleData.TAX_RATE
  val orderGrossTotalUsd = if (displayedCartEntries.isEmpty()) 0.0 else netAfterDiscountUsd + shippingFeeUsd + taxesUsd

  // Option « Payer avec DRC » (Portefeuille DRC : 1 DRC = 0,10 USD)
  var useDrcPayment by rememberSaveable { mutableStateOf(true) }
  val requiredDrcForFullOrder = (orderGrossTotalUsd * 10.0).roundToInt().coerceAtLeast(0)
  val maxUsableDrc = drcBalance.coerceAtMost(requiredDrcForFullOrder)
  var selectedDrcToUse by rememberSaveable(drcBalance, requiredDrcForFullOrder) {
    mutableIntStateOf(maxUsableDrc)
  }
  val effectiveDrcUsed = if (useDrcPayment && displayedCartEntries.isNotEmpty()) {
    selectedDrcToUse.coerceIn(0, maxUsableDrc)
  } else {
    0
  }
  val drcAppliedDiscountUsd = effectiveDrcUsed * 0.10
  val finalTotalUsd = (orderGrossTotalUsd - drcAppliedDiscountUsd).coerceAtLeast(0.0)
  val isDrcBalanceInsufficientForFull = drcBalance < requiredDrcForFullOrder && displayedCartEntries.isNotEmpty()

  // Fonction de validation d'un code promo saisi
  val applyCouponAction: (String) -> Unit = { rawCode ->
    val code = rawCode.trim().uppercase()
    focusManager.clearFocus()
    when (code) {
      "SOLAIRE30" -> {
        activeCouponCode = "SOLAIRE30"
        couponValidationState = CouponValidationState.VALID
        couponFeedbackMessage = "Coupon SOLAIRE30 appliqué : -20 % sur votre commande"
      }
      "GOMALIV0" -> {
        activeCouponCode = "GOMALIV0"
        couponValidationState = CouponValidationState.VALID
        couponFeedbackMessage = "Coupon GOMALIV0 appliqué : Livraison 100 % Offerte à $selectedLocation"
      }
      "KIVUBIO20" -> {
        activeCouponCode = "KIVUBIO20"
        couponValidationState = CouponValidationState.VALID
        couponFeedbackMessage = "Coupon KIVUBIO20 appliqué : -15 % de remise immédiate"
      }
      "DEPANN10" -> {
        activeCouponCode = "DEPANN10"
        couponValidationState = CouponValidationState.VALID
        couponFeedbackMessage = "Coupon DEPANN10 appliqué : -10,00 $ déduits du total"
      }
      "" -> {
        activeCouponCode = null
        couponValidationState = CouponValidationState.INVALID_OR_EXPIRED
        couponFeedbackMessage = "Veuillez saisir un code promo (ex. SOLAIRE30, GOMALIV0)."
      }
      else -> {
        activeCouponCode = null
        couponValidationState = CouponValidationState.INVALID_OR_EXPIRED
        couponFeedbackMessage = "Code « $code » invalide ou expiré. Essayez SOLAIRE30 ou GOMALIV0."
      }
    }
  }

  BoxWithConstraints(
    modifier = modifier
      .fillMaxSize()
      .background(AppScreenBackground)
      .testTag("page_panier_content")
  ) {
    val isDesktopLayout = maxWidth >= 700.dp
    val isCompactPhone = maxWidth < 360.dp

    Column(modifier = Modifier.fillMaxSize()) {
      // =========================================================================
      // 1. EN-TÊTE FIXE DE LA FENÊTRE PANIER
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
            .padding(
              horizontal = if (isCompactPhone) 8.dp else 12.dp,
              vertical = 8.dp
            )
        ) {
          // Ligne supérieure : Bouton Retour/Fermer + Titre « Panier (X articles) » + Action « Vider le panier »
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
            ) {
              IconButton(
                onClick = onBackOrClose,
                modifier = Modifier
                  .size(if (isCompactPhone) 36.dp else 40.dp)
                  .testTag("panier_back_close_button")
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                  contentDescription = "Retour ou fermer le panier",
                  tint = AppTextPrimary,
                  modifier = Modifier.size(if (isCompactPhone) 20.dp else 22.dp)
                )
              }

              Spacer(modifier = Modifier.width(2.dp))

              Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Text(
                    text = "Panier",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = if (isCompactPhone) 18.sp else 20.5.sp,
                    color = AppTextPrimary,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.testTag("active_page_title")
                  )
                  Spacer(modifier = Modifier.width(6.dp))
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = AppHighlightBubble
                  ) {
                    Text(
                      text = if (totalArticlesCount <= 1) "$totalArticlesCount article" else "$totalArticlesCount articles",
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = if (isCompactPhone) 10.5.sp else 11.5.sp,
                      color = AppPrimaryGreen,
                      maxLines = 1,
                      softWrap = false,
                      modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                  }
                }
                Text(
                  text = "Livraison prévue vers $selectedLocation",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = if (isCompactPhone) 10.sp else 11.sp,
                  color = AppTextSecondary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
              }
            }

            // Action secondaire : « Vider le panier » (avec confirmation)
            if (displayedCartEntries.isNotEmpty()) {
              Surface(
                onClick = { showClearCartConfirmDialog = true },
                shape = RoundedCornerShape(10.dp),
                color = AppSearchBarBg,
                modifier = Modifier.testTag("panier_clear_all_button")
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.padding(
                    horizontal = if (isCompactPhone) 8.dp else 10.dp,
                    vertical = 7.dp
                  )
                ) {
                  Icon(
                    imageVector = Icons.Filled.DeleteOutline,
                    contentDescription = "Vider le panier",
                    tint = AppBadgeRed,
                    modifier = Modifier.size(if (isCompactPhone) 15.dp else 16.dp)
                  )
                  Spacer(modifier = Modifier.width(4.dp))
                  Text(
                    text = "Vider le panier",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (isCompactPhone) 10.5.sp else 11.5.sp,
                    color = AppBadgeRed,
                    maxLines = 1,
                    softWrap = false
                  )
                }
              }
            }
          }

          // Bandeau d'information : progression vers la livraison offerte
          if (displayedCartEntries.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            val shippingProgress = (netAfterDiscountUsd / ServiPlusPanierSampleData.FREE_SHIPPING_THRESHOLD_USD)
              .toFloat()
              .coerceIn(0f, 1f)

            Surface(
              shape = RoundedCornerShape(10.dp),
              color = AppHighlightBubble,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("panier_free_shipping_banner")
            ) {
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 10.dp, vertical = 7.dp)
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                  ) {
                    Icon(
                      imageVector = Icons.Filled.LocalShipping,
                      contentDescription = null,
                      tint = AppPrimaryGreen,
                      modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                      text = if (isFreeShippingUnlocked) {
                        "Livraison gratuite débloquée vers $selectedLocation !"
                      } else {
                        "Plus que $${String.format("%.2f", remainingForFreeShippingUsd)} pour la livraison gratuite"
                      },
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = if (isCompactPhone) 11.sp else 11.5.sp,
                      color = AppTextPrimary,
                      maxLines = 1,
                      overflow = TextOverflow.Ellipsis
                    )
                  }
                  Text(
                    text = "${(shippingProgress * 100).toInt()} %",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 10.5.sp,
                    color = AppPrimaryGreen,
                    maxLines = 1,
                    softWrap = false
                  )
                }
                Spacer(modifier = Modifier.height(5.dp))
                LinearProgressIndicator(
                  progress = { shippingProgress },
                  color = AppPrimaryGreen,
                  trackColor = AppWhite,
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(50))
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(6.dp))

          // Sélecteur de variantes et livrables (Par défaut, Code promo, Indisponible, Modifié, Vide, Chargement, Hors ligne, Specs)
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("panier_deliverable_variants_row")
          ) {
            item {
              Text(
                text = "Variantes :",
                fontFamily = FontFamily.SansSerif,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Bold,
                color = AppTextSecondary,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.padding(end = 2.dp)
              )
            }
            items(CartScreenVariant.entries) { variant ->
              val selected = currentVariant == variant
              Surface(
                onClick = { currentVariant = variant },
                shape = RoundedCornerShape(8.dp),
                color = if (selected) AppTextPrimary else AppSearchBarBg,
                modifier = Modifier.testTag("panier_variant_${variant.name.lowercase()}")
              ) {
                Text(
                  text = variant.label,
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 10.5.sp,
                  fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                  color = if (selected) AppWhite else AppTextSecondary,
                  maxLines = 1,
                  softWrap = false,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
              }
            }
          }
        }
      }

      // =========================================================================
      // CONTENU CENTRAL & BARRE D'ACTION (Adaptatif Mobile vs Desktop 2 colonnes)
      // =========================================================================
      when (currentVariant) {
        CartScreenVariant.LOADING -> {
          CartLoadingSkeletonsView(modifier = Modifier.weight(1f))
        }

        CartScreenVariant.COMPONENT_SPECS -> {
          CartComponentSpecificationsView(
            onBackToDefault = { currentVariant = CartScreenVariant.DEFAULT },
            modifier = Modifier.weight(1f)
          )
        }

        else -> {
          if (displayedCartEntries.isEmpty()) {
            CartEmptyStateView(
              savedForLaterItems = savedForLaterList,
              onMoveSavedToCart = { item ->
                savedForLaterList.remove(item)
                onAddToCart(item)
                currentVariant = CartScreenVariant.DEFAULT
              },
              onDiscoverOffers = onNavigateToOffers,
              onViewFavorites = onOpenFavorites,
              onRestoreDemoItems = {
                onRestoreDefaultCart()
                currentVariant = CartScreenVariant.DEFAULT
              },
              modifier = Modifier.weight(1f)
            )
          } else if (isDesktopLayout) {
            // -----------------------------------------------------------------
            // DESKTOP / TABLETTE : 2 COLONNES (Articles à gauche, Récapitulatif collant à droite)
            // -----------------------------------------------------------------
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
              // Colonne gauche : Liste des articles + Enregistrés pour plus tard + Vous aimerez aussi
              LazyColumn(
                contentPadding = PaddingValues(bottom = 110.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                  .weight(1.35f)
                  .fillMaxHeight()
              ) {
                // Bandeau Hors ligne (le panier local reste consultable !)
                if (currentVariant == CartScreenVariant.OFFLINE_ERROR) {
                  item(key = "offline_banner") {
                    CartOfflineConsultableBanner(
                      onRetry = {
                        coroutineScope.launch {
                          currentVariant = CartScreenVariant.LOADING
                          delay(600L)
                          currentVariant = CartScreenVariant.DEFAULT
                        }
                      }
                    )
                  }
                }

                // Bandeau « Certains articles ont changé » à confirmer avant la commande
                if (hasUnconfirmedCartChanges) {
                  item(key = "modified_banner") {
                    CartModifiedConfirmationBanner(
                      onConfirmChanges = {
                        hasUnconfirmedCartChanges = false
                        priceSignalsSeen = true
                      }
                    )
                  }
                }

                // Notification d'annulation après suppression (« Article supprimé • Annuler »)
                if (lastRemovedEntry != null) {
                  item(key = "undo_removed_banner") {
                    CartUndoDeletedBanner(
                      itemTitle = lastRemovedEntry!!.first.title,
                      onUndo = {
                        val (item, qty) = lastRemovedEntry!!
                        repeat(qty) { onAddToCart(item) }
                        lastRemovedEntry = null
                      },
                      onDismiss = { lastRemovedEntry = null }
                    )
                  }
                }

                items(displayedCartEntries, key = { it.key.id }) { (item, qty) ->
                  val meta = ServiPlusPanierSampleData.resolveMetadata(item, customVariantsMap[item.id])
                  val isUnavailable = item.id == unavailableItemId
                  CartLineItemCardComponent(
                    item = item,
                    quantity = qty,
                    metadata = meta,
                    isUnavailable = isUnavailable,
                    showPriceDropSignal = !priceSignalsSeen && meta.priceDropSignal != null,
                    onOpenProductDetail = {
                      priceSignalsSeen = true
                      inspectedCartItem = item
                    },
                    onOpenVariantPicker = {
                      priceSignalsSeen = true
                      editingVariantForItem = item
                    },
                    onDecreaseQty = {
                      priceSignalsSeen = true
                      if (qty <= 1) {
                        lastRemovedEntry = item to 1
                      }
                      onRemoveFromCart(item)
                    },
                    onIncreaseQty = {
                      priceSignalsSeen = true
                      onAddToCart(item)
                    },
                    onSaveForLater = {
                      priceSignalsSeen = true
                      if (savedForLaterList.none { it.id == item.id }) {
                        savedForLaterList.add(0, item)
                      }
                      onDeleteItemCompletely(item)
                    },
                    onDeleteLine = {
                      priceSignalsSeen = true
                      lastRemovedEntry = item to qty
                      onDeleteItemCompletely(item)
                      if (unavailableItemId == item.id) {
                        unavailableItemId = null
                      }
                    }
                  )
                }

                // Section complémentaire 1 : Enregistrés pour plus tard
                item(key = "saved_for_later_section") {
                  CartSavedForLaterSection(
                    savedItems = savedForLaterList,
                    expanded = isSavedForLaterExpanded,
                    onToggleExpand = { isSavedForLaterExpanded = !isSavedForLaterExpanded },
                    onMoveToCart = { savedItem ->
                      savedForLaterList.remove(savedItem)
                      onAddToCart(savedItem)
                    },
                    onRemoveSaved = { savedItem ->
                      savedForLaterList.remove(savedItem)
                    }
                  )
                }

                // Section complémentaire 2 : Vous aimerez aussi
                item(key = "you_might_also_like_section") {
                  CartYouMightAlsoLikeCarousel(
                    suggestions = ServiPlusPanierSampleData.youMightAlsoLikeItems,
                    onAddSuggested = onAddToCart
                  )
                }
              }

              // Colonne droite collante : Coupon + Récapitulatif + Barre d'action
              Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                  .weight(1f)
                  .fillMaxHeight()
                  .verticalScroll(rememberScrollState())
                  .padding(bottom = 110.dp)
              ) {
                CartCouponAndSummaryBlockComponent(
                  couponInputText = couponInputText,
                  onCouponInputChange = { couponInputText = it },
                  activeCouponCode = activeCouponCode,
                  validationState = couponValidationState,
                  feedbackMessage = couponFeedbackMessage,
                  onApplyCoupon = { applyCouponAction(couponInputText) },
                  onRemoveCoupon = {
                    activeCouponCode = null
                    couponInputText = ""
                    couponValidationState = CouponValidationState.NONE
                    couponFeedbackMessage = ""
                  },
                  onViewMyCoupons = onNavigateToOffers,
                  subtotalUsd = currentItemsSubtotalUsd,
                  discountsUsd = totalDiscountsUsd,
                  shippingFeeUsd = shippingFeeUsd,
                  isFreeShipping = isFreeShippingUnlocked,
                  taxesUsd = taxesUsd,
                  totalUsd = finalTotalUsd,
                  selectedLocation = selectedLocation,
                  drcBalance = drcBalance,
                  requiredDrcForFullOrder = requiredDrcForFullOrder,
                  useDrcPayment = useDrcPayment,
                  onToggleUseDrcPayment = { enabled ->
                    useDrcPayment = enabled
                    if (enabled && selectedDrcToUse == 0) {
                      selectedDrcToUse = maxUsableDrc
                    }
                  },
                  selectedDrcToUse = effectiveDrcUsed,
                  maxUsableDrc = maxUsableDrc,
                  onSelectedDrcChange = { selectedDrcToUse = it },
                  drcAppliedDiscountUsd = drcAppliedDiscountUsd,
                  isDrcBalanceInsufficient = isDrcBalanceInsufficientForFull,
                  onRechargeDrcClick = onRechargeDrcClick
                )

                CartStickyActionBarComponent(
                  totalUsd = finalTotalUsd,
                  totalSavingsUsd = totalDiscountsUsd + drcAppliedDiscountUsd,
                  drcUsedCount = effectiveDrcUsed,
                  isCartEmpty = displayedCartEntries.isEmpty(),
                  hasUnavailableItem = hasUnavailableItem,
                  hasUnconfirmedChanges = hasUnconfirmedCartChanges,
                  isCompactPhone = false,
                  onPlaceOrder = {
                    priceSignalsSeen = true
                    if (effectiveDrcUsed > 0) {
                      onUpdateDrcBalance((drcBalance - effectiveDrcUsed).coerceAtLeast(0))
                      onOrderSuccess(
                        "Commande validée ! $effectiveDrcUsed DRC utilisés • Reste payé : $${String.format("%.2f", finalTotalUsd)}"
                      )
                    } else {
                      onOrderSuccess("Commande de $${String.format("%.2f", finalTotalUsd)} validée à $selectedLocation !")
                    }
                  }
                )
              }
            }
          } else {
            // -----------------------------------------------------------------
            // MOBILE : LISTE EMPILÉE + BARRE D'ACTION COLLÉE EN BAS
            // -----------------------------------------------------------------
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
            ) {
              LazyColumn(
                contentPadding = PaddingValues(
                  start = if (isCompactPhone) 8.dp else 12.dp,
                  end = if (isCompactPhone) 8.dp else 12.dp,
                  top = 10.dp,
                  bottom = 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .weight(1f)
                  .testTag("panier_items_lazy_column")
              ) {
                // Bandeau Hors ligne (le panier local reste consultable !)
                if (currentVariant == CartScreenVariant.OFFLINE_ERROR) {
                  item(key = "offline_banner") {
                    CartOfflineConsultableBanner(
                      onRetry = {
                        coroutineScope.launch {
                          currentVariant = CartScreenVariant.LOADING
                          delay(600L)
                          currentVariant = CartScreenVariant.DEFAULT
                        }
                      }
                    )
                  }
                }

                // Bandeau « Certains articles ont changé » à confirmer avant la commande
                if (hasUnconfirmedCartChanges) {
                  item(key = "modified_banner") {
                    CartModifiedConfirmationBanner(
                      onConfirmChanges = {
                        hasUnconfirmedCartChanges = false
                        priceSignalsSeen = true
                      }
                    )
                  }
                }

                // Notification d'annulation après suppression (« Article supprimé • Annuler »)
                if (lastRemovedEntry != null) {
                  item(key = "undo_removed_banner") {
                    CartUndoDeletedBanner(
                      itemTitle = lastRemovedEntry!!.first.title,
                      onUndo = {
                        val (item, qty) = lastRemovedEntry!!
                        repeat(qty) { onAddToCart(item) }
                        lastRemovedEntry = null
                      },
                      onDismiss = { lastRemovedEntry = null }
                    )
                  }
                }

                // 2. LISTE DES ARTICLES
                items(displayedCartEntries, key = { it.key.id }) { (item, qty) ->
                  val meta = ServiPlusPanierSampleData.resolveMetadata(item, customVariantsMap[item.id])
                  val isUnavailable = item.id == unavailableItemId
                  CartLineItemCardComponent(
                    item = item,
                    quantity = qty,
                    metadata = meta,
                    isUnavailable = isUnavailable,
                    showPriceDropSignal = !priceSignalsSeen && meta.priceDropSignal != null,
                    onOpenProductDetail = {
                      priceSignalsSeen = true
                      inspectedCartItem = item
                    },
                    onOpenVariantPicker = {
                      priceSignalsSeen = true
                      editingVariantForItem = item
                    },
                    onDecreaseQty = {
                      priceSignalsSeen = true
                      if (qty <= 1) {
                        lastRemovedEntry = item to 1
                      }
                      onRemoveFromCart(item)
                    },
                    onIncreaseQty = {
                      priceSignalsSeen = true
                      onAddToCart(item)
                    },
                    onSaveForLater = {
                      priceSignalsSeen = true
                      if (savedForLaterList.none { it.id == item.id }) {
                        savedForLaterList.add(0, item)
                      }
                      onDeleteItemCompletely(item)
                    },
                    onDeleteLine = {
                      priceSignalsSeen = true
                      lastRemovedEntry = item to qty
                      onDeleteItemCompletely(item)
                      if (unavailableItemId == item.id) {
                        unavailableItemId = null
                      }
                    }
                  )
                }

                // 3. COUPON, PAIEMENT DRC ET RÉCAPITULATIF
                item(key = "coupon_and_summary_block") {
                  CartCouponAndSummaryBlockComponent(
                    couponInputText = couponInputText,
                    onCouponInputChange = { couponInputText = it },
                    activeCouponCode = activeCouponCode,
                    validationState = couponValidationState,
                    feedbackMessage = couponFeedbackMessage,
                    onApplyCoupon = { applyCouponAction(couponInputText) },
                    onRemoveCoupon = {
                      activeCouponCode = null
                      couponInputText = ""
                      couponValidationState = CouponValidationState.NONE
                      couponFeedbackMessage = ""
                    },
                    onViewMyCoupons = onNavigateToOffers,
                    subtotalUsd = currentItemsSubtotalUsd,
                    discountsUsd = totalDiscountsUsd,
                    shippingFeeUsd = shippingFeeUsd,
                    isFreeShipping = isFreeShippingUnlocked,
                    taxesUsd = taxesUsd,
                    totalUsd = finalTotalUsd,
                    selectedLocation = selectedLocation,
                    drcBalance = drcBalance,
                    requiredDrcForFullOrder = requiredDrcForFullOrder,
                    useDrcPayment = useDrcPayment,
                    onToggleUseDrcPayment = { enabled ->
                      useDrcPayment = enabled
                      if (enabled && selectedDrcToUse == 0) {
                        selectedDrcToUse = maxUsableDrc
                      }
                    },
                    selectedDrcToUse = effectiveDrcUsed,
                    maxUsableDrc = maxUsableDrc,
                    onSelectedDrcChange = { selectedDrcToUse = it },
                    drcAppliedDiscountUsd = drcAppliedDiscountUsd,
                    isDrcBalanceInsufficient = isDrcBalanceInsufficientForFull,
                    onRechargeDrcClick = onRechargeDrcClick
                  )
                }

                // SECTION COMPLÉMENTAIRE 1 : ENREGISTRÉS POUR PLUS TARD
                item(key = "saved_for_later_section") {
                  CartSavedForLaterSection(
                    savedItems = savedForLaterList,
                    expanded = isSavedForLaterExpanded,
                    onToggleExpand = { isSavedForLaterExpanded = !isSavedForLaterExpanded },
                    onMoveToCart = { savedItem ->
                      savedForLaterList.remove(savedItem)
                      onAddToCart(savedItem)
                    },
                    onRemoveSaved = { savedItem ->
                      savedForLaterList.remove(savedItem)
                    }
                  )
                }

                // SECTION COMPLÉMENTAIRE 2 : VOUS AIMEREZ AUSSI
                item(key = "you_might_also_like_section") {
                  CartYouMightAlsoLikeCarousel(
                    suggestions = ServiPlusPanierSampleData.youMightAlsoLikeItems,
                    onAddSuggested = onAddToCart
                  )
                }
              }

              // 4. BARRE D'ACTION FIXE EN BAS (au-dessus de la barre de navigation inférieure)
              Box(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(bottom = 90.dp)
              ) {
                CartStickyActionBarComponent(
                  totalUsd = finalTotalUsd,
                  totalSavingsUsd = totalDiscountsUsd + drcAppliedDiscountUsd,
                  drcUsedCount = effectiveDrcUsed,
                  isCartEmpty = displayedCartEntries.isEmpty(),
                  hasUnavailableItem = hasUnavailableItem,
                  hasUnconfirmedChanges = hasUnconfirmedCartChanges,
                  isCompactPhone = isCompactPhone,
                  onPlaceOrder = {
                    priceSignalsSeen = true
                    if (effectiveDrcUsed > 0) {
                      onUpdateDrcBalance((drcBalance - effectiveDrcUsed).coerceAtLeast(0))
                      onOrderSuccess(
                        "Commande validée ! $effectiveDrcUsed DRC utilisés • Reste payé : $${String.format("%.2f", finalTotalUsd)}"
                      )
                    } else {
                      onOrderSuccess("Commande de $${String.format("%.2f", finalTotalUsd)} validée à $selectedLocation !")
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

  // ===========================================================================
  // DIALOGUE DE CONFIRMATION « VIDER LE PANIER »
  // ===========================================================================
  if (showClearCartConfirmDialog) {
    AlertDialog(
      onDismissRequest = { showClearCartConfirmDialog = false },
      containerColor = AppWhite,
      title = {
        Text(
          text = "Vider le panier ?",
          fontWeight = FontWeight.ExtraBold,
          fontSize = 17.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Text(
          text = "Êtes-vous sûr de vouloir retirer tous les articles ($totalArticlesCount) de votre panier ServiPlus ?",
          fontSize = 13.sp,
          color = AppTextSecondary
        )
      },
      dismissButton = {
        TextButton(onClick = { showClearCartConfirmDialog = false }) {
          Text("Annuler", fontWeight = FontWeight.Bold, color = AppTextPrimary)
        }
      },
      confirmButton = {
        Button(
          onClick = {
            showClearCartConfirmDialog = false
            onClearAllCart()
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppBadgeRed)
        ) {
          Text("Vider le panier", fontWeight = FontWeight.Bold, color = Color.White)
        }
      }
    )
  }

  // ===========================================================================
  // PETIT PANNEAU DE CHOIX DE VARIANTE (Taille, capacité, formule)
  // ===========================================================================
  val variantItem = editingVariantForItem
  if (variantItem != null) {
    val meta = ServiPlusPanierSampleData.resolveMetadata(variantItem, customVariantsMap[variantItem.id])
    AlertDialog(
      onDismissRequest = { editingVariantForItem = null },
      containerColor = AppWhite,
      title = {
        Text(
          text = "Modifier la variante",
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.5.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = variantItem.title,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = AppTextSecondary
          )
          meta.availableVariants.forEach { option ->
            val isSelected = meta.selectedVariant == option
            Surface(
              onClick = {
                customVariantsMap[variantItem.id] = option
                editingVariantForItem = null
              },
              shape = RoundedCornerShape(10.dp),
              color = if (isSelected) AppHighlightBubble else AppSearchBarBg,
              modifier = Modifier
                .fillMaxWidth()
                .border(
                  width = 1.dp,
                  color = if (isSelected) AppPrimaryGreen else Color.Transparent,
                  shape = RoundedCornerShape(10.dp)
                )
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
              ) {
                Text(
                  text = option,
                  fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                  fontSize = 12.5.sp,
                  color = AppTextPrimary,
                  modifier = Modifier.weight(1f)
                )
                if (isSelected) {
                  Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "Sélectionné",
                    tint = AppPrimaryGreen,
                    modifier = Modifier.size(18.dp)
                  )
                }
              }
            }
          }
        }
      },
      confirmButton = {
        TextButton(onClick = { editingVariantForItem = null }) {
          Text("Fermer", fontWeight = FontWeight.Bold, color = AppPrimaryGreen)
        }
      }
    )
  }

  // ===========================================================================
  // FICHE PRODUIT (Ouverte au tap sur l'image ou le nom de l'article)
  // ===========================================================================
  val detailItem = inspectedCartItem
  if (detailItem != null) {
    val meta = ServiPlusPanierSampleData.resolveMetadata(detailItem, customVariantsMap[detailItem.id])
    val visualStyle = resolveProductVisualStyle(detailItem, isDark)
    AlertDialog(
      onDismissRequest = { inspectedCartItem = null },
      containerColor = AppWhite,
      title = {
        Text(
          text = detailItem.title,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .fillMaxWidth()
              .height(110.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(visualStyle.containerBg)
          ) {
            Icon(
              imageVector = visualStyle.icon,
              contentDescription = null,
              tint = visualStyle.iconTint,
              modifier = Modifier.size(48.dp)
            )
          }
          Text(
            text = "Variante : ${meta.selectedVariant}",
            fontWeight = FontWeight.Bold,
            fontSize = 12.5.sp,
            color = AppTextPrimary
          )
          Text(
            text = "Vendeur : ${meta.sellerName}",
            fontSize = 12.sp,
            color = AppTextSecondary
          )
          Row(verticalAlignment = Alignment.Bottom) {
            Text(
              text = "$${String.format("%.2f", detailItem.priceUsd)}",
              fontWeight = FontWeight.ExtraBold,
              fontSize = 18.sp,
              color = AppPrimaryGreen
            )
            if (meta.oldUnitPriceUsd != null) {
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = "$${String.format("%.2f", meta.oldUnitPriceUsd)}",
                fontSize = 13.sp,
                color = AppTextSecondary,
                textDecoration = TextDecoration.LineThrough
              )
            }
          }
        }
      },
      confirmButton = {
        Button(
          onClick = { inspectedCartItem = null },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
        ) {
          Text("Fermer la fiche", color = Color.White, fontWeight = FontWeight.Bold)
        }
      }
    )
  }
}

/**
 * Composant 1 : Ligne d'article du panier (`CartLineItemCardComponent`)
 * - Image du produit
 * - Nom, variante (cliquable) et vendeur marketplace
 * - Prix unitaire, ancien prix barré et libellé de remise si promo
 * - Sélecteur de quantité (- / valeur / +) accessible
 * - Libellé de stock (« Plus que 2 en stock ») ou de changement de prix (« Prix en baisse »)
 * - Actions : « Enregistrer pour plus tard » et « Supprimer »
 * - État « Indisponible » : ligne grisée avec mention « Indisponible » et bouton « Retirer »
 */
@Composable
fun CartLineItemCardComponent(
  item: MarketplaceItem,
  quantity: Int,
  metadata: CartLineMetadata,
  isUnavailable: Boolean,
  showPriceDropSignal: Boolean,
  onOpenProductDetail: () -> Unit,
  onOpenVariantPicker: () -> Unit,
  onDecreaseQty: () -> Unit,
  onIncreaseQty: () -> Unit,
  onSaveForLater: () -> Unit,
  onDeleteLine: () -> Unit,
  modifier: Modifier = Modifier
) {
  val isDark = LocalServiColors.current.isDark
  val visualStyle = resolveProductVisualStyle(item, isDark)

  val a11yDescription = buildString {
    append("${item.title}, variante ${metadata.selectedVariant}, vendeur ${metadata.sellerName}. ")
    if (isUnavailable) {
      append("Article indisponible. ")
    } else {
      append("Prix unitaire ${String.format("%.2f", item.priceUsd)} dollars")
      if (metadata.oldUnitPriceUsd != null) {
        append(", ancien prix barré ${String.format("%.2f", metadata.oldUnitPriceUsd)} dollars")
      }
      if (metadata.discountPercent != null) {
        append(", remise de moins ${metadata.discountPercent} pour cent")
      }
      append(". Quantité : $quantity.")
    }
  }

  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isUnavailable) AppSearchBarBg.copy(alpha = 0.7f) else AppWhite
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = if (isUnavailable) 0.dp else 2.dp),
    modifier = modifier
      .fillMaxWidth()
      .alpha(if (isUnavailable) 0.68f else 1f)
      .semantics { contentDescription = a11yDescription }
      .testTag("cart_line_card_${item.id}")
  ) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
      val isCompactCard = maxWidth < 330.dp

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(if (isCompactCard) 10.dp else 12.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.Top
        ) {
          // Image du produit (tap ouvre la fiche produit)
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(if (isCompactCard) 68.dp else 76.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(
                if (isUnavailable) Color(0xFFD1D5DB).copy(alpha = 0.5f) else visualStyle.containerBg
              )
              .clickable(onClick = onOpenProductDetail)
              .testTag("cart_item_image_${item.id}")
          ) {
            Icon(
              imageVector = visualStyle.icon,
              contentDescription = "Voir la fiche de ${item.title}",
              tint = if (isUnavailable) AppTextSecondary else visualStyle.iconTint,
              modifier = Modifier.size(if (isCompactCard) 30.dp else 34.dp)
            )

            if (isUnavailable) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFF374151),
                modifier = Modifier
                  .align(Alignment.BottomCenter)
                  .padding(3.dp)
              ) {
                Text(
                  text = "Indisponible",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 8.5.sp,
                  color = Color.White,
                  maxLines = 1,
                  softWrap = false,
                  modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                )
              }
            } else if (metadata.discountPercent != null) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = AppBadgeRed,
                modifier = Modifier
                  .align(Alignment.TopStart)
                  .padding(4.dp)
              ) {
                Text(
                  text = "-${metadata.discountPercent} %",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = 9.sp,
                  color = Color.White,
                  maxLines = 1,
                  softWrap = false,
                  modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                )
              }
            }
          }

          Spacer(modifier = Modifier.width(10.dp))

          // Colonne centrale : Nom, Variante, Vendeur, Prix, Signaux de stock / prix
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = item.title,
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = if (isCompactCard) 13.sp else 14.sp,
              color = AppTextPrimary,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier
                .clickable(onClick = onOpenProductDetail)
                .testTag("cart_item_title_${item.id}")
            )

            Spacer(modifier = Modifier.height(3.dp))

            // Sélecteur de variante cliquable (Taille, couleur, capacité)
            Surface(
              onClick = onOpenVariantPicker,
              shape = RoundedCornerShape(6.dp),
              color = AppSearchBarBg,
              modifier = Modifier.testTag("cart_item_variant_${item.id}")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
              ) {
                Text(
                  text = metadata.selectedVariant,
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = AppTextPrimary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                  modifier = Modifier.weight(1f, fill = false)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  imageVector = Icons.Filled.Edit,
                  contentDescription = "Modifier la variante de ${item.title}",
                  tint = AppPrimaryGreen,
                  modifier = Modifier.size(11.dp)
                )
              }
            }

            Spacer(modifier = Modifier.height(3.dp))

            // Vendeur marketplace
            Text(
              text = "Vendu par ${metadata.sellerName}",
              fontFamily = FontFamily.SansSerif,
              fontSize = 10.5.sp,
              color = AppTextSecondary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(5.dp))

            // Prix unitaire + Ancien prix barré + Libellé de remise
            Row(
              verticalAlignment = Alignment.Bottom,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              modifier = Modifier.semantics(mergeDescendants = true) {
                contentDescription = if (metadata.oldUnitPriceUsd != null) {
                  "Prix unitaire ${String.format("%.2f", item.priceUsd)} dollars au lieu de ${String.format("%.2f", metadata.oldUnitPriceUsd)} dollars"
                } else {
                  "Prix unitaire ${String.format("%.2f", item.priceUsd)} dollars"
                }
              }
            ) {
              Text(
                text = "$${String.format("%.2f", item.priceUsd)}",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = if (isCompactCard) 14.5.sp else 15.5.sp,
                color = if (isUnavailable) AppTextSecondary else AppPrimaryGreen,
                maxLines = 1,
                softWrap = false
              )
              if (metadata.oldUnitPriceUsd != null) {
                Text(
                  text = "$${String.format("%.2f", metadata.oldUnitPriceUsd)}",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.5.sp,
                  color = AppTextSecondary,
                  textDecoration = TextDecoration.LineThrough,
                  maxLines = 1,
                  softWrap = false
                )
              }
            }

            // Signaux directs sur la ligne (sans cloche) : « Stock faible » ou « Prix en baisse »
            if (!isUnavailable && (metadata.lowStockCount != null || showPriceDropSignal)) {
              Spacer(modifier = Modifier.height(5.dp))
              Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                if (metadata.lowStockCount != null) {
                  Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFFFF7ED)
                  ) {
                    Text(
                      text = "Plus que ${metadata.lowStockCount} en stock",
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = 9.5.sp,
                      color = Color(0xFFEA580C),
                      maxLines = 1,
                      softWrap = false,
                      modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                  }
                }

                if (showPriceDropSignal && metadata.priceDropSignal != null) {
                  Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = AppHighlightBubble
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                      Icon(
                        imageVector = Icons.Filled.TrendingDown,
                        contentDescription = null,
                        tint = AppPrimaryGreen,
                        modifier = Modifier.size(11.dp)
                      )
                      Spacer(modifier = Modifier.width(3.dp))
                      Text(
                        text = metadata.priceDropSignal,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 9.5.sp,
                        color = AppPrimaryGreen,
                        maxLines = 1,
                        softWrap = false
                      )
                    }
                  }
                }
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider(color = AppSubtleDivider.copy(alpha = 0.6f))
        Spacer(modifier = Modifier.height(8.dp))

        // Barre inférieure de la ligne : Actions (« Enregistrer pour plus tard », « Supprimer ») + Sélecteur de quantité (ou bouton « Retirer » si indisponible)
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.weight(1f)
          ) {
            // Action 1 : Enregistrer pour plus tard
            Surface(
              onClick = onSaveForLater,
              shape = RoundedCornerShape(8.dp),
              color = AppSearchBarBg,
              modifier = Modifier
                .semantics {
                  contentDescription = "Enregistrer ${item.title} pour plus tard"
                }
                .testTag("cart_save_later_${item.id}")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.BookmarkBorder,
                  contentDescription = null,
                  tint = AppTextPrimary,
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (isCompactCard) "Plus tard" else "Enregistrer pour plus tard",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = AppTextPrimary,
                  maxLines = 1,
                  softWrap = false
                )
              }
            }

            // Action 2 : Supprimer
            Surface(
              onClick = onDeleteLine,
              shape = RoundedCornerShape(8.dp),
              color = AppSearchBarBg,
              modifier = Modifier
                .semantics {
                  contentDescription = "Supprimer ${item.title}"
                }
                .testTag("cart_delete_line_${item.id}")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.DeleteOutline,
                  contentDescription = null,
                  tint = AppBadgeRed,
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                  text = "Supprimer",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 10.5.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = AppBadgeRed,
                  maxLines = 1,
                  softWrap = false
                )
              }
            }
          }

          Spacer(modifier = Modifier.width(8.dp))

          if (isUnavailable) {
            // Bouton « Retirer » mis en avant si l'article est devenu indisponible
            Surface(
              onClick = onDeleteLine,
              shape = RoundedCornerShape(10.dp),
              color = AppBadgeRed,
              modifier = Modifier.testTag("cart_remove_unavailable_${item.id}")
            ) {
              Text(
                text = "Retirer",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.5.sp,
                color = Color.White,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
              )
            }
          } else {
            // Composant 2 : Sélecteur de quantité (- / valeur / +) avec cibles >= 44px et libellés TalkBack
            CartQuantitySelectorComponent(
              productTitle = item.title,
              quantity = quantity,
              onDecrease = onDecreaseQty,
              onIncrease = onIncreaseQty,
              itemId = item.id
            )
          }
        }
      }
    }
  }
}

/**
 * Composant 2 : Sélecteur de quantité (- / valeur / +) avec accessibilité et zones de toucher >= 44dp.
 */
@Composable
fun CartQuantitySelectorComponent(
  productTitle: String,
  quantity: Int,
  onDecrease: () -> Unit,
  onIncrease: () -> Unit,
  itemId: String,
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(10.dp),
    color = AppSearchBarBg,
    modifier = modifier.border(
      width = 1.dp,
      color = AppSubtleDivider,
      shape = RoundedCornerShape(10.dp)
    )
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically
    ) {
      IconButton(
        onClick = onDecrease,
        modifier = Modifier
          .size(36.dp)
          .minimumInteractiveComponentSize()
          .semantics {
            contentDescription = "Diminuer la quantité de $productTitle"
          }
          .testTag("cart_minus_$itemId")
      ) {
        Icon(
          imageVector = Icons.Filled.Remove,
          contentDescription = null,
          tint = AppTextPrimary,
          modifier = Modifier.size(16.dp)
        )
      }

      Text(
        text = quantity.toString(),
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 13.5.sp,
        color = AppTextPrimary,
        maxLines = 1,
        softWrap = false,
        modifier = Modifier
          .padding(horizontal = 6.dp)
          .semantics {
            contentDescription = "Quantité actuelle $quantity"
          }
      )

      IconButton(
        onClick = onIncrease,
        modifier = Modifier
          .size(36.dp)
          .minimumInteractiveComponentSize()
          .semantics {
            contentDescription = "Augmenter la quantité de $productTitle"
          }
          .testTag("cart_plus_$itemId")
      ) {
        Icon(
          imageVector = Icons.Filled.Add,
          contentDescription = null,
          tint = AppPrimaryGreen,
          modifier = Modifier.size(16.dp)
        )
      }
    }
  }
}

/**
 * Composant 3 & 4 : Champ code promo + Bloc Récapitulatif complet.
 */
@Composable
fun CartCouponAndSummaryBlockComponent(
  couponInputText: String,
  onCouponInputChange: (String) -> Unit,
  activeCouponCode: String?,
  validationState: CouponValidationState,
  feedbackMessage: String,
  onApplyCoupon: () -> Unit,
  onRemoveCoupon: () -> Unit,
  onViewMyCoupons: () -> Unit,
  subtotalUsd: Double,
  discountsUsd: Double,
  shippingFeeUsd: Double,
  isFreeShipping: Boolean,
  taxesUsd: Double,
  totalUsd: Double,
  selectedLocation: String,
  drcBalance: Int = 180,
  requiredDrcForFullOrder: Int = 0,
  useDrcPayment: Boolean = false,
  onToggleUseDrcPayment: (Boolean) -> Unit = {},
  selectedDrcToUse: Int = 0,
  maxUsableDrc: Int = 0,
  onSelectedDrcChange: (Int) -> Unit = {},
  drcAppliedDiscountUsd: Double = 0.0,
  isDrcBalanceInsufficient: Boolean = false,
  onRechargeDrcClick: () -> Unit = {},
  modifier: Modifier = Modifier
) {
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = modifier
      .fillMaxWidth()
      .testTag("panier_coupon_and_summary_card")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp)
    ) {
      // En-tête Coupon + Lien « Voir mes coupons » qui renvoie vers l'écran Offres
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f)
        ) {
          Icon(
            imageVector = Icons.Filled.ConfirmationNumber,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(17.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "Code promo / Coupon",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppTextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }

        TextButton(
          onClick = onViewMyCoupons,
          contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp),
          modifier = Modifier.testTag("panier_view_my_coupons_link")
        ) {
          Text(
            text = "Voir mes coupons",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 11.5.sp,
            color = AppPrimaryGreen,
            maxLines = 1,
            softWrap = false
          )
          Spacer(modifier = Modifier.width(3.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(13.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Champ de saisie du code promo + bouton « Appliquer »
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = AppSearchBarBg,
          modifier = Modifier
            .weight(1f)
            .height(40.dp)
            .border(
              width = 1.dp,
              color = when (validationState) {
                CouponValidationState.VALID -> AppPrimaryGreen
                CouponValidationState.INVALID_OR_EXPIRED -> AppBadgeRed
                CouponValidationState.NONE -> AppSubtleDivider
              },
              shape = RoundedCornerShape(10.dp)
            )
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .fillMaxSize()
              .padding(horizontal = 10.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.LocalOffer,
              contentDescription = null,
              tint = AppTextSecondary,
              modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Box(
              contentAlignment = Alignment.CenterStart,
              modifier = Modifier.weight(1f)
            ) {
              if (couponInputText.isEmpty()) {
                Text(
                  text = "Ex: SOLAIRE30, GOMALIV0",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  color = AppTextSecondary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
              }
              BasicTextField(
                value = couponInputText,
                onValueChange = onCouponInputChange,
                singleLine = true,
                textStyle = TextStyle(
                  fontFamily = FontFamily.Monospace,
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.5.sp,
                  color = AppTextPrimary
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { onApplyCoupon() }),
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("panier_coupon_input")
              )
            }
            if (couponInputText.isNotEmpty()) {
              IconButton(
                onClick = onRemoveCoupon,
                modifier = Modifier.size(24.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.Close,
                  contentDescription = "Effacer le code promo",
                  tint = AppTextSecondary,
                  modifier = Modifier.size(14.dp)
                )
              }
            }
          }
        }

        Surface(
          onClick = onApplyCoupon,
          shape = RoundedCornerShape(10.dp),
          color = AppPrimaryGreen,
          modifier = Modifier
            .height(40.dp)
            .testTag("panier_apply_coupon_button")
        ) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 14.dp)
          ) {
            Text(
              text = "Appliquer",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp,
              color = Color.White,
              maxLines = 1,
              softWrap = false
            )
          }
        }
      }

      // Message de validation ou d'erreur du code promo
      if (validationState != CouponValidationState.NONE && feedbackMessage.isNotBlank()) {
        Spacer(modifier = Modifier.height(6.dp))
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.testTag("panier_coupon_feedback")
        ) {
          Icon(
            imageVector = if (validationState == CouponValidationState.VALID) {
              Icons.Filled.CheckCircle
            } else {
              Icons.Filled.ErrorOutline
            },
            contentDescription = null,
            tint = if (validationState == CouponValidationState.VALID) AppPrimaryGreen else AppBadgeRed,
            modifier = Modifier.size(14.dp)
          )
          Spacer(modifier = Modifier.width(5.dp))
          Text(
            text = feedbackMessage,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.SemiBold,
            fontSize = 11.sp,
            color = if (validationState == CouponValidationState.VALID) AppPrimaryGreen else AppBadgeRed
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))
      HorizontalDivider(color = AppSubtleDivider)
      Spacer(modifier = Modifier.height(10.dp))

      // =======================================================================
      // 5. OPTION « PAYER AVEC DRC » (PORTEFEUILLE DRC) AU PANIER ET AU PAIEMENT
      // =======================================================================
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (useDrcPayment) AppHighlightBubble.copy(alpha = 0.65f) else AppSearchBarBg,
        modifier = Modifier
          .fillMaxWidth()
          .border(
            width = 1.dp,
            color = if (useDrcPayment) AppPrimaryGreen else AppSubtleDivider,
            shape = RoundedCornerShape(12.dp)
          )
          .semantics {
            contentDescription =
              "Option Payer avec DRC. Solde disponible : $drcBalance DRC, soit environ ${String.format("%.2f", drcBalance * 0.10)} dollars."
          }
          .testTag("panier_pay_with_drc_block")
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(11.dp)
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
              Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                  .size(34.dp)
                  .clip(RoundedCornerShape(9.dp))
                  .background(AppPrimaryGreen.copy(alpha = 0.16f))
              ) {
                Icon(
                  imageVector = Icons.Filled.AccountBalanceWallet,
                  contentDescription = null,
                  tint = AppPrimaryGreen,
                  modifier = Modifier.size(18.dp)
                )
              }
              Spacer(modifier = Modifier.width(8.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Payer avec DRC",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = 13.sp,
                  color = AppTextPrimary
                )
                Text(
                  text = "Solde disponible : $drcBalance DRC (≈ $${String.format("%.2f", drcBalance * 0.10)})",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.SemiBold,
                  fontSize = 11.sp,
                  color = AppTextSecondary
                )
              }
            }

            Switch(
              checked = useDrcPayment && drcBalance > 0,
              onCheckedChange = { onToggleUseDrcPayment(it) },
              enabled = drcBalance > 0,
              colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = AppPrimaryGreen
              ),
              modifier = Modifier.testTag("panier_toggle_drc_switch")
            )
          }

          if (useDrcPayment && maxUsableDrc > 0) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "Utiliser : $selectedDrcToUse DRC (-$${String.format("%.2f", drcAppliedDiscountUsd)})",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.5.sp,
                color = AppPrimaryGreen
              )
              Text(
                text = if (totalUsd <= 0.01) {
                  "100 % couvert en DRC"
                } else {
                  "Reste à payer : $${String.format("%.2f", totalUsd)}"
                },
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 11.5.sp,
                color = AppTextPrimary
              )
            }

            if (maxUsableDrc >= 5) {
              Slider(
                value = selectedDrcToUse.toFloat(),
                onValueChange = { onSelectedDrcChange(it.roundToInt()) },
                valueRange = 0f..maxUsableDrc.toFloat(),
                colors = SliderDefaults.colors(
                  thumbColor = AppPrimaryGreen,
                  activeTrackColor = AppPrimaryGreen
                ),
                modifier = Modifier
                  .fillMaxWidth()
                  .height(28.dp)
                  .testTag("panier_drc_slider")
              )
            }
          }

          // Si le solde est insuffisant pour couvrir la totalité (ou si l'utilisateur veut recharger) : bouton « Recharger »
          if (isDrcBalanceInsufficient || drcBalance <= 25) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = if (drcBalance == 0) {
                  "Solde DRC à 0 • Rechargez pour payer sans frais"
                } else {
                  "Manque ${(requiredDrcForFullOrder - drcBalance).coerceAtLeast(1)} DRC pour tout couvrir"
                },
                fontFamily = FontFamily.SansSerif,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFD97706),
                modifier = Modifier
                  .weight(1f)
                  .padding(end = 8.dp)
              )

              Surface(
                onClick = onRechargeDrcClick,
                shape = RoundedCornerShape(8.dp),
                color = AppPrimaryGreen,
                modifier = Modifier.testTag("panier_recharge_drc_button")
              ) {
                Text(
                  text = "Recharger",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = 11.sp,
                  color = Color.White,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
              }
            }
          }
        }
      }

      Spacer(modifier = Modifier.height(12.dp))
      HorizontalDivider(color = AppSubtleDivider)
      Spacer(modifier = Modifier.height(10.dp))

      // Récapitulatif de la commande
      Text(
        text = "Récapitulatif de la commande",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 14.sp,
        color = AppTextPrimary
      )

      Spacer(modifier = Modifier.height(8.dp))

      SummaryPriceRow(
        label = "Sous-total articles",
        valueText = "$${String.format("%.2f", subtotalUsd)}",
        valueColor = AppTextPrimary
      )

      if (discountsUsd > 0.0) {
        Spacer(modifier = Modifier.height(5.dp))
        SummaryPriceRow(
          label = if (activeCouponCode != null) "Réductions (Promo + $activeCouponCode)" else "Réductions articles",
          valueText = "-$${String.format("%.2f", discountsUsd)}",
          valueColor = AppPrimaryGreen,
          isBold = true
        )
      }

      Spacer(modifier = Modifier.height(5.dp))
      SummaryPriceRow(
        label = "Frais de livraison ($selectedLocation)",
        valueText = if (isFreeShipping) "Offerts" else "$${String.format("%.2f", shippingFeeUsd)}",
        valueColor = if (isFreeShipping) AppPrimaryGreen else AppTextPrimary,
        isBold = isFreeShipping
      )

      Spacer(modifier = Modifier.height(5.dp))
      SummaryPriceRow(
        label = "Taxes estimées (5 %)",
        valueText = "$${String.format("%.2f", taxesUsd)}",
        valueColor = AppTextSecondary
      )

      if (drcAppliedDiscountUsd > 0.0) {
        Spacer(modifier = Modifier.height(5.dp))
        SummaryPriceRow(
          label = "Payé avec Portefeuille DRC ($selectedDrcToUse DRC)",
          valueText = "-$${String.format("%.2f", drcAppliedDiscountUsd)}",
          valueColor = AppPrimaryGreen,
          isBold = true
        )
      }

      Spacer(modifier = Modifier.height(8.dp))
      HorizontalDivider(color = AppSubtleDivider)
      Spacer(modifier = Modifier.height(8.dp))

      // Total mis en avant et annoncé clairement aux lecteurs d'écran
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .semantics(mergeDescendants = true) {
            contentDescription =
              "Reste à payer ${String.format("%.2f", totalUsd)} dollars, incluant ${String.format("%.2f", discountsUsd)} dollars de réduction et $selectedDrcToUse crédits DRC utilisés"
          },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(
            text = if (drcAppliedDiscountUsd > 0.0) "Reste à payer" else "Total à payer",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 15.5.sp,
            color = AppTextPrimary
          )
          Text(
            text = "Livraison estimée : Aujourd'hui sous 45 min à $selectedLocation",
            fontFamily = FontFamily.SansSerif,
            fontSize = 10.5.sp,
            color = AppTextSecondary
          )
        }

        Text(
          text = "$${String.format("%.2f", totalUsd)}",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 19.sp,
          color = AppPrimaryGreen,
          maxLines = 1,
          softWrap = false
        )
      }
    }
  }
}

@Composable
private fun SummaryPriceRow(
  label: String,
  valueText: String,
  valueColor: Color,
  isBold: Boolean = false
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Text(
      text = label,
      fontFamily = FontFamily.SansSerif,
      fontSize = 12.sp,
      color = AppTextSecondary,
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier
        .weight(1f)
        .padding(end = 8.dp)
    )
    Text(
      text = valueText,
      fontFamily = FontFamily.SansSerif,
      fontWeight = if (isBold) FontWeight.ExtraBold else FontWeight.SemiBold,
      fontSize = 12.5.sp,
      color = valueColor,
      maxLines = 1,
      softWrap = false
    )
  }
}

/**
 * Composant 5 : Barre d'action fixe en bas (`CartStickyActionBarComponent`)
 * - Total toujours visible
 * - Bouton principal : « Passer la commande »
 * - Bouton désactivé si le panier est vide, si un article est indisponible ou si des changements sont non confirmés, avec explication
 * - Mentions de confiance : paiement sécurisé, retours gratuits
 */
@Composable
fun CartStickyActionBarComponent(
  totalUsd: Double,
  totalSavingsUsd: Double,
  drcUsedCount: Int = 0,
  isCartEmpty: Boolean,
  hasUnavailableItem: Boolean,
  hasUnconfirmedChanges: Boolean,
  isCompactPhone: Boolean,
  onPlaceOrder: () -> Unit,
  modifier: Modifier = Modifier
) {
  val canOrder = !isCartEmpty && !hasUnavailableItem && !hasUnconfirmedChanges

  val disabledExplanation = when {
    isCartEmpty -> "Ajoutez au moins un article pour passer la commande."
    hasUnavailableItem -> "Retirez l'article indisponible de votre panier pour continuer."
    hasUnconfirmedChanges -> "Veuillez confirmer les changements de prix ou de stock ci-dessus."
    else -> null
  }

  Surface(
    color = AppWhite,
    shadowElevation = 8.dp,
    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
    modifier = modifier
      .fillMaxWidth()
      .testTag("panier_sticky_action_bar")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(
          horizontal = if (isCompactPhone) 10.dp else 14.dp,
          vertical = 10.dp
        )
    ) {
      // Explication claire lorsque le bouton « Passer la commande » est désactivé
      if (disabledExplanation != null) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = Color(0xFFFEF2F2),
          modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .testTag("panier_disabled_explanation")
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.WarningAmber,
              contentDescription = null,
              tint = AppBadgeRed,
              modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = disabledExplanation,
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 11.sp,
              color = AppBadgeRed
            )
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        // Total toujours visible à gauche
        Column(
          modifier = Modifier
            .weight(1f)
            .padding(end = 10.dp)
        ) {
          Text(
            text = if (drcUsedCount > 0) "Reste à payer ($drcUsedCount DRC appliqués)" else "Total TTC",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            color = AppTextSecondary,
            maxLines = 1,
            softWrap = false
          )
          Text(
            text = "$${String.format("%.2f", totalUsd)}",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = if (isCompactPhone) 17.5.sp else 19.5.sp,
            color = AppTextPrimary,
            maxLines = 1,
            softWrap = false
          )
          if (totalSavingsUsd > 0.0) {
            Text(
              text = "Économies + DRC : -$${String.format("%.2f", totalSavingsUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 10.sp,
              color = AppPrimaryGreen,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }

        // Bouton principal : « Passer la commande »
        Button(
          onClick = onPlaceOrder,
          enabled = canOrder,
          colors = ButtonDefaults.buttonColors(
            containerColor = AppPrimaryGreen,
            disabledContainerColor = AppSubtleDivider
          ),
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.testTag("checkout_button")
        ) {
          Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = null,
            tint = if (canOrder) Color.White else AppTextSecondary,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "Passer la commande",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = if (isCompactPhone) 12.sp else 13.sp,
            color = if (canOrder) Color.White else AppTextSecondary,
            maxLines = 1,
            softWrap = false
          )
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Mentions de confiance : paiement sécurisé, retours gratuits
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(
          imageVector = Icons.Filled.Lock,
          contentDescription = null,
          tint = AppPrimaryGreen,
          modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = "Paiement sécurisé (DRC, M-Pesa, Airtel, Cash) • Retours gratuits sous 7j",
          fontFamily = FontFamily.SansSerif,
          fontSize = 10.sp,
          fontWeight = FontWeight.Medium,
          color = AppTextSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }
    }
  }
}

/**
 * Section complémentaire 1 : « Enregistrés pour plus tard » (liste repliable sous le panier).
 */
@Composable
private fun CartSavedForLaterSection(
  savedItems: List<MarketplaceItem>,
  expanded: Boolean,
  onToggleExpand: () -> Unit,
  onMoveToCart: (MarketplaceItem) -> Unit,
  onRemoveSaved: (MarketplaceItem) -> Unit
) {
  val isDark = LocalServiColors.current.isDark

  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("panier_saved_for_later_section")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp)
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clickable(onClick = onToggleExpand),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.BookmarkAdd,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(18.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Enregistrés pour plus tard (${savedItems.size})",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppTextPrimary
          )
        }

        Icon(
          imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
          contentDescription = if (expanded) "Replier" else "Déplier",
          tint = AppTextSecondary
        )
      }

      AnimatedVisibility(
        visible = expanded,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut()
      ) {
        Column(
          verticalArrangement = Arrangement.spacedBy(8.dp),
          modifier = Modifier.padding(top = 10.dp)
        ) {
          if (savedItems.isEmpty()) {
            Text(
              text = "Aucun article mis de côté pour le moment.",
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.sp,
              color = AppTextSecondary
            )
          } else {
            savedItems.forEach { savedItem ->
              val style = resolveProductVisualStyle(savedItem, isDark)
              Surface(
                shape = RoundedCornerShape(10.dp),
                color = AppSearchBarBg.copy(alpha = 0.65f),
                modifier = Modifier.fillMaxWidth()
              ) {
                Row(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                      .weight(1f)
                      .padding(end = 8.dp)
                  ) {
                    Box(
                      contentAlignment = Alignment.Center,
                      modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(style.containerBg)
                    ) {
                      Icon(
                        imageVector = style.icon,
                        contentDescription = null,
                        tint = style.iconTint,
                        modifier = Modifier.size(22.dp)
                      )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                      Text(
                        text = savedItem.title,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.5.sp,
                        color = AppTextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                      )
                      Text(
                        text = "$${String.format("%.2f", savedItem.priceUsd)} • ${savedItem.neighborhood}",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 11.sp,
                        color = AppTextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                      )
                    }
                  }

                  Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                      onClick = { onRemoveSaved(savedItem) },
                      modifier = Modifier.size(28.dp)
                    ) {
                      Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Retirer ${savedItem.title}",
                        tint = AppTextSecondary,
                        modifier = Modifier.size(15.dp)
                      )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Surface(
                      onClick = { onMoveToCart(savedItem) },
                      shape = RoundedCornerShape(8.dp),
                      color = AppPrimaryGreen
                    ) {
                      Text(
                        text = "Au panier",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color.White,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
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

/**
 * Section complémentaire 2 : « Vous aimerez aussi » (carrousel horizontal de suggestions).
 */
@Composable
private fun CartYouMightAlsoLikeCarousel(
  suggestions: List<MarketplaceItem>,
  onAddSuggested: (MarketplaceItem) -> Unit
) {
  val isDark = LocalServiColors.current.isDark

  Column(
    verticalArrangement = Arrangement.spacedBy(8.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("panier_you_might_also_like_section")
  ) {
    Text(
      text = "Vous aimerez aussi",
      fontFamily = FontFamily.SansSerif,
      fontWeight = FontWeight.ExtraBold,
      fontSize = 15.sp,
      color = AppTextPrimary
    )

    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(10.dp),
      contentPadding = PaddingValues(horizontal = 2.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      items(suggestions, key = { "suggest_${it.id}" }) { item ->
        val style = resolveProductVisualStyle(item, isDark)
        Card(
          shape = RoundedCornerShape(12.dp),
          colors = CardDefaults.cardColors(containerColor = AppWhite),
          elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
          modifier = Modifier.width(185.dp)
        ) {
          Column(modifier = Modifier.padding(10.dp)) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .fillMaxWidth()
                .height(74.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(style.containerBg)
            ) {
              Icon(
                imageVector = style.icon,
                contentDescription = null,
                tint = style.iconTint,
                modifier = Modifier.size(32.dp)
              )
              if (item.badge != null) {
                Surface(
                  shape = RoundedCornerShape(6.dp),
                  color = AppBadgeRed,
                  modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(4.dp)
                ) {
                  Text(
                    text = item.badge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp,
                    color = Color.White,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                  )
                }
              }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = item.title,
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp,
              color = AppTextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(3.dp))
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "$${String.format("%.2f", item.priceUsd)}",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 13.sp,
                color = AppPrimaryGreen
              )
              Surface(
                onClick = { onAddSuggested(item) },
                shape = RoundedCornerShape(8.dp),
                color = AppPrimaryGreen
              ) {
                Text(
                  text = "+ Ajouter",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 10.5.sp,
                  color = Color.White,
                  maxLines = 1,
                  softWrap = false,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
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
 * Bandeau « Article supprimé » avec bouton « Annuler » (Undo).
 */
@Composable
private fun CartUndoDeletedBanner(
  itemTitle: String,
  onUndo: () -> Unit,
  onDismiss: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = Color(0xFF111B21),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("panier_undo_deleted_banner")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp, vertical = 9.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Text(
        text = "Article supprimé : $itemTitle",
        fontFamily = FontFamily.SansSerif,
        fontSize = 12.sp,
        color = Color.White,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier
          .weight(1f)
          .padding(end = 8.dp)
      )

      Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(
          onClick = onUndo,
          shape = RoundedCornerShape(8.dp),
          color = AppPrimaryGreen,
          modifier = Modifier.testTag("panier_undo_button")
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.Undo,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Annuler",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 11.5.sp,
              color = Color.White,
              maxLines = 1,
              softWrap = false
            )
          }
        }
        Spacer(modifier = Modifier.width(4.dp))
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.size(24.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.Close,
            contentDescription = "Fermer",
            tint = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.size(14.dp)
          )
        }
      }
    }
  }
}

/**
 * Bandeau « Certains articles ont changé » à confirmer avant la commande.
 */
@Composable
private fun CartModifiedConfirmationBanner(
  onConfirmChanges: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = Color(0xFFFFF7ED),
    modifier = Modifier
      .fillMaxWidth()
      .border(1.dp, Color(0xFFEA580C), RoundedCornerShape(12.dp))
      .testTag("panier_modified_banner")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .weight(1f)
          .padding(end = 8.dp)
      ) {
        Icon(
          imageVector = Icons.Filled.WarningAmber,
          contentDescription = null,
          tint = Color(0xFFEA580C),
          modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
          Text(
            text = "Certains articles ont changé",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 13.sp,
            color = Color(0xFF9A3412)
          )
          Text(
            text = "Un prix a baissé (-15 $) et le stock a été mis à jour. Confirmez pour commander.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            color = Color(0xFF9A3412)
          )
        }
      }

      Surface(
        onClick = onConfirmChanges,
        shape = RoundedCornerShape(8.dp),
        color = Color(0xFFEA580C),
        modifier = Modifier.testTag("panier_confirm_changes_button")
      ) {
        Text(
          text = "Confirmer",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 11.5.sp,
          color = Color.White,
          maxLines = 1,
          softWrap = false,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
      }
    }
  }
}

/**
 * Bandeau Erreur / Hors ligne avec bouton « Réessayer » (le panier local reste consultable).
 */
@Composable
private fun CartOfflineConsultableBanner(
  onRetry: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = Color(0xFFFEF2F2),
    modifier = Modifier
      .fillMaxWidth()
      .border(1.dp, AppBadgeRed, RoundedCornerShape(12.dp))
      .testTag("panier_offline_banner")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .weight(1f)
          .padding(end = 8.dp)
      ) {
        Icon(
          imageVector = Icons.Filled.CloudOff,
          contentDescription = null,
          tint = AppBadgeRed,
          modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
          Text(
            text = "Mode hors ligne • Synchronisation en attente",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 12.5.sp,
            color = AppBadgeRed
          )
          Text(
            text = "Votre panier local reste consultable et modifiable.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            color = AppTextSecondary
          )
        }
      }

      Surface(
        onClick = onRetry,
        shape = RoundedCornerShape(8.dp),
        color = AppBadgeRed,
        modifier = Modifier.testTag("panier_offline_retry_button")
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.Refresh,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(13.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = "Réessayer",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            color = Color.White,
            maxLines = 1,
            softWrap = false
          )
        }
      }
    }
  }
}

/**
 * État Panier Vide : illustration, texte « Votre panier est vide », boutons « Découvrir les offres » et « Voir mes favoris ».
 */
@Composable
private fun CartEmptyStateView(
  savedForLaterItems: List<MarketplaceItem>,
  onMoveSavedToCart: (MarketplaceItem) -> Unit,
  onDiscoverOffers: () -> Unit,
  onViewFavorites: () -> Unit,
  onRestoreDemoItems: () -> Unit,
  modifier: Modifier = Modifier
) {
  LazyColumn(
    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 110.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    modifier = modifier
      .fillMaxSize()
      .testTag("panier_empty_state_view")
  ) {
    item {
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
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(72.dp)
              .clip(CircleShape)
              .background(AppHighlightBubble)
          ) {
            Icon(
              imageVector = Icons.Filled.ShoppingCart,
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(34.dp)
            )
          }

          Spacer(modifier = Modifier.height(14.dp))

          Text(
            text = "Votre panier est vide",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 17.sp,
            color = AppTextPrimary,
            textAlign = TextAlign.Center
          )

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = "Explorez les promotions en cours à Goma ou retrouvez vos produits et fournisseurs enregistrés dans vos favoris.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.5.sp,
            color = AppTextSecondary,
            textAlign = TextAlign.Center
          )

          Spacer(modifier = Modifier.height(18.dp))

          Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Button(
              onClick = onDiscoverOffers,
              colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier.testTag("panier_empty_discover_offers_btn")
            ) {
              Icon(
                imageVector = Icons.Filled.LocalOffer,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(15.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Découvrir les offres",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = Color.White,
                maxLines = 1,
                softWrap = false
              )
            }

            OutlinedButton(
              onClick = onViewFavorites,
              shape = RoundedCornerShape(10.dp),
              modifier = Modifier.testTag("panier_empty_view_favorites_btn")
            ) {
              Icon(
                imageVector = Icons.Filled.FavoriteBorder,
                contentDescription = null,
                tint = AppTextPrimary,
                modifier = Modifier.size(15.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "Voir mes favoris",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = AppTextPrimary,
                maxLines = 1,
                softWrap = false
              )
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          TextButton(onClick = onRestoreDemoItems) {
            Icon(
              imageVector = Icons.Filled.Restore,
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Restaurer les articles de démonstration",
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Bold,
              color = AppPrimaryGreen
            )
          }
        }
      }
    }

    if (savedForLaterItems.isNotEmpty()) {
      item {
        CartSavedForLaterSection(
          savedItems = savedForLaterItems,
          expanded = true,
          onToggleExpand = {},
          onMoveToCart = onMoveSavedToCart,
          onRemoveSaved = {}
        )
      }
    }
  }
}

/**
 * État Chargement : squelettes de lignes animés.
 */
@Composable
private fun CartLoadingSkeletonsView(
  modifier: Modifier = Modifier
) {
  val shimmerBrush = rememberServiSkeletonBrush()

  LazyColumn(
    contentPadding = PaddingValues(12.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = modifier
      .fillMaxSize()
      .testTag("panier_loading_skeletons_view")
  ) {
    items(3) {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(12.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(72.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(shimmerBrush)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
              Box(
                modifier = Modifier
                  .fillMaxWidth(0.75f)
                  .height(15.dp)
                  .clip(RoundedCornerShape(4.dp))
                  .background(shimmerBrush)
              )
              Spacer(modifier = Modifier.height(8.dp))
              Box(
                modifier = Modifier
                  .fillMaxWidth(0.50f)
                  .height(12.dp)
                  .clip(RoundedCornerShape(4.dp))
                  .background(shimmerBrush)
              )
              Spacer(modifier = Modifier.height(8.dp))
              Box(
                modifier = Modifier
                  .fillMaxWidth(0.35f)
                  .height(16.dp)
                  .clip(RoundedCornerShape(4.dp))
                  .background(shimmerBrush)
              )
            }
          }
          Spacer(modifier = Modifier.height(12.dp))
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(32.dp)
              .clip(RoundedCornerShape(8.dp))
              .background(shimmerBrush)
          )
        }
      }
    }
  }
}

/**
 * Livrable : Spécifications des 5 composants clés de la Fenêtre Panier
 * (Ligne d'article, Sélecteur de quantité, Champ coupon, Bloc récapitulatif, Barre d'action).
 */
@Composable
private fun CartComponentSpecificationsView(
  onBackToDefault: () -> Unit,
  modifier: Modifier = Modifier
) {
  val sampleItem = ServiPlusSampleData.marketplaceItems.first()
  val sampleMeta = ServiPlusPanierSampleData.resolveMetadata(sampleItem, null)

  LazyColumn(
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 110.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    modifier = modifier
      .fillMaxSize()
      .testTag("panier_component_specs_view")
  ) {
    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppHighlightBubble),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Spécifications des composants • Fenêtre Panier",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 14.5.sp,
              color = AppTextPrimary
            )
            Text(
              text = "Ligne d'article, sélecteur quantité, champ coupon, récapitulatif et barre d'action",
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              color = AppTextSecondary
            )
          }
          Surface(
            onClick = onBackToDefault,
            shape = RoundedCornerShape(8.dp),
            color = AppPrimaryGreen
          ) {
            Text(
              text = "Voir le panier",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 11.sp,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            )
          }
        }
      }
    }

    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = "1. Ligne d'article & 2. Sélecteur de quantité",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppTextPrimary
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "• Image + Nom + Sélecteur de variante + Vendeur Marketplace\n• Prix unitaire, prix barré, remise (-27 %), signaux « Plus que 2 en stock » et « Prix en baisse »\n• Libellés TalkBack : « Augmenter la quantité de [produit] », « Supprimer [produit] »",
            fontSize = 11.5.sp,
            color = AppTextSecondary
          )
          Spacer(modifier = Modifier.height(10.dp))
          CartLineItemCardComponent(
            item = sampleItem,
            quantity = 2,
            metadata = sampleMeta,
            isUnavailable = false,
            showPriceDropSignal = true,
            onOpenProductDetail = {},
            onOpenVariantPicker = {},
            onDecreaseQty = {},
            onIncreaseQty = {},
            onSaveForLater = {},
            onDeleteLine = {}
          )
        }
      }
    }

    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = "3. Champ coupon, 4. Bloc récapitulatif & 5. Barre d'action",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppTextPrimary
          )
          Spacer(modifier = Modifier.height(8.dp))
          CartCouponAndSummaryBlockComponent(
            couponInputText = "SOLAIRE30",
            onCouponInputChange = {},
            activeCouponCode = "SOLAIRE30",
            validationState = CouponValidationState.VALID,
            feedbackMessage = "Coupon SOLAIRE30 appliqué : -20 %",
            onApplyCoupon = {},
            onRemoveCoupon = {},
            onViewMyCoupons = {},
            subtotalUsd = 140.0,
            discountsUsd = 28.0,
            shippingFeeUsd = 0.0,
            isFreeShipping = true,
            taxesUsd = 5.60,
            totalUsd = 117.60,
            selectedLocation = "Goma"
          )
          Spacer(modifier = Modifier.height(10.dp))
          CartStickyActionBarComponent(
            totalUsd = 117.60,
            totalSavingsUsd = 28.0,
            isCartEmpty = false,
            hasUnavailableItem = false,
            hasUnconfirmedChanges = false,
            isCompactPhone = false,
            onPlaceOrder = {}
          )
        }
      }
    }
  }
}
