package com.example.ui.components

import android.provider.Settings
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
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
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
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
import com.example.model.normalizeSearchText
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Puces de filtre principales de la Fenêtre Offres (sélection unique, défilable horizontalement).
 */
enum class OfferFilterChipType(
  val id: String,
  val label: String
) {
  TOUTES("toutes", "Toutes"),
  FLASH("flash", "Flash"),
  NOUVEAUTES("nouveautes", "Nouveautés"),
  POUR_MOI("pour_moi", "Pour moi"),
  COUPONS("coupons", "Coupons"),
  BIENTOT_TERMINEES("bientot_terminees", "Bientôt terminées")
}

/**
 * États / variantes de démonstration de la Fenêtre Offres.
 */
enum class OfferScreenViewState(val label: String) {
  DEFAULT("Maquette par défaut"),
  LOADING("Chargement (Squelettes)"),
  EMPTY("État vide"),
  OFFLINE_ERROR("Erreur / Hors ligne"),
  COMPONENT_SPECS("Specs Composants")
}

/**
 * Options de tri dans le panneau « Trier / Filtrer ».
 */
enum class OfferSortOption(val label: String) {
  PERTINENCE("Pertinence"),
  REMISE_MAX("Remise la plus forte"),
  PRIX_CROISSANT("Prix croissant"),
  FIN_PROCHE("Bientôt terminées")
}

/**
 * Modèle de produit ou service en promotion dans la Fenêtre Offres.
 */
data class PromoOfferProduct(
  val id: String,
  val title: String,
  val category: String,
  val brand: String,
  val neighborhood: String,
  val currentPriceUsd: Double,
  val oldPriceUsd: Double,
  val discountPercent: Int,
  val rating: Double,
  val lowStockCount: Int? = null, // ex: 3 -> « Plus que 3 »
  val remainingSeconds: Long = 7200L,
  val isFlash: Boolean = false,
  val isNewOffer: Boolean = false,
  val isForYou: Boolean = false,
  val isEndingSoon: Boolean = false,
  val isExpired: Boolean = false,
  val soldRatio: Float = 0.65f,
  val description: String = "",
  val marketplaceItem: MarketplaceItem
)

/**
 * Modèle de coupon promotionnel disponible.
 */
data class PromoCouponItem(
  val id: String,
  val code: String,
  val discountHeadline: String,
  val conditionText: String,
  val expirationDateText: String,
  val category: String,
  val isNewCoupon: Boolean = false
)

/**
 * Modèle de remise maximale par catégorie.
 */
data class CategoryBestDiscountItem(
  val id: String,
  val categoryName: String,
  val bestDiscountLabel: String,
  val activeOffersCount: Int,
  val highlightSubtitle: String
)

/**
 * Données de démonstration riches pour la Fenêtre Offres (Goma / Nord-Kivu).
 */
object ServiPlusOffresSampleData {
  val searchAnimatedSuggestions = listOf(
    "Rechercher une offre ou un produit",
    "Rechercher un kit solaire -30 %",
    "Rechercher un coupon livraison gratuite",
    "Rechercher un plombier express -25 %",
    "Rechercher un panier bio frais -20 %",
    "Rechercher un groupe électrogène en promo",
    "Rechercher un café Arabica Kivu -15 %"
  )

  val initialOffers = listOf(
    PromoOfferProduct(
      id = "promo_1",
      title = "Kit Panneau Solaire 200W + Batterie Gel",
      category = "Énergie & Solaire",
      brand = "Virunga Solar",
      neighborhood = "Himbi, Goma",
      currentPriceUsd = 115.50,
      oldPriceUsd = 165.00,
      discountPercent = 30,
      rating = 4.9,
      lowStockCount = 3,
      remainingSeconds = 5420L, // 01h 30m 20s
      isFlash = true,
      isNewOffer = true,
      isForYou = true,
      isEndingSoon = false,
      soldRatio = 0.82f,
      description = "Installation complète avec onduleur hybride, câblage anti-surtension et garantie 24 mois à Goma.",
      marketplaceItem = MarketplaceItem(
        id = "item_1",
        title = "Kit Panneau Solaire 200W + Batterie Gel",
        category = "Énergie & Solaire",
        neighborhood = "Himbi, Goma",
        priceUsd = 115.50,
        oldPriceUsd = 165.00,
        rating = 4.9,
        badge = "-30%"
      )
    ),
    PromoOfferProduct(
      id = "promo_2",
      title = "Panier Fraîcheur Bio du Kivu (12 kg)",
      category = "Supermarché & Vivres",
      brand = "Kivu Fresh Market",
      neighborhood = "Katindo, Goma",
      currentPriceUsd = 14.00,
      oldPriceUsd = 20.00,
      discountPercent = 30,
      rating = 4.8,
      lowStockCount = 2,
      remainingSeconds = 2145L, // 00h 35m 45s
      isFlash = true,
      isNewOffer = true,
      isForYou = true,
      isEndingSoon = true,
      soldRatio = 0.91f,
      description = "Assortiment récolté du matin à Masisi et Rutshuru : pommes de terre, avocats, tomates, haricots verts et fruits frais.",
      marketplaceItem = MarketplaceItem(
        id = "item_2",
        title = "Panier Fraîcheur Bio du Kivu (12 kg)",
        category = "Supermarché & Vivres",
        neighborhood = "Katindo, Goma",
        priceUsd = 14.00,
        oldPriceUsd = 20.00,
        rating = 4.8,
        badge = "-30%"
      )
    ),
    PromoOfferProduct(
      id = "promo_3",
      title = "Maintenance Groupe Électrogène 5kVA",
      category = "Dépannage & Maison",
      brand = "Moteur Express",
      neighborhood = "Les Volcans, Goma",
      currentPriceUsd = 26.25,
      oldPriceUsd = 35.00,
      discountPercent = 25,
      rating = 4.7,
      lowStockCount = 4,
      remainingSeconds = 8910L, // 02h 28m 30s
      isFlash = true,
      isNewOffer = false,
      isForYou = true,
      isEndingSoon = false,
      soldRatio = 0.68f,
      description = "Vidange complète, remplacement des filtres, réglage tension AVR et test de charge à domicile.",
      marketplaceItem = MarketplaceItem(
        id = "item_3",
        title = "Maintenance Groupe Électrogène 5kVA",
        category = "Dépannage & Maison",
        neighborhood = "Les Volcans, Goma",
        priceUsd = 26.25,
        oldPriceUsd = 35.00,
        rating = 4.7,
        badge = "-25%"
      )
    ),
    PromoOfferProduct(
      id = "promo_4",
      title = "Café Arabica Torréfié du Lac Kivu (Pack 2 kg)",
      category = "Supermarché & Vivres",
      brand = "Café Kivu Coop",
      neighborhood = "Centre-Ville, Goma",
      currentPriceUsd = 11.20,
      oldPriceUsd = 16.00,
      discountPercent = 30,
      rating = 4.9,
      lowStockCount = 3,
      remainingSeconds = 1620L, // 00h 27m 00s
      isFlash = false,
      isNewOffer = true,
      isForYou = true,
      isEndingSoon = true,
      soldRatio = 0.88f,
      description = "Grain 100 % Arabica cultivé en altitude sur les rives du Lac Kivu, torréfaction artisanale ambrée.",
      marketplaceItem = MarketplaceItem(
        id = "item_4",
        title = "Café Arabica Torréfié du Lac Kivu (Pack 2 kg)",
        category = "Supermarché & Vivres",
        neighborhood = "Centre-Ville, Goma",
        priceUsd = 11.20,
        oldPriceUsd = 16.00,
        rating = 4.9,
        badge = "-30%"
      )
    ),
    PromoOfferProduct(
      id = "promo_5",
      title = "Urgence Plomberie & Détection Fuite",
      category = "Dépannage & Maison",
      brand = "AquaKivu Pro",
      neighborhood = "Mabanga Sud, Goma",
      currentPriceUsd = 15.00,
      oldPriceUsd = 25.00,
      discountPercent = 40,
      rating = 4.6,
      lowStockCount = 2,
      remainingSeconds = 1180L, // 00h 19m 40s
      isFlash = true,
      isNewOffer = false,
      isForYou = false,
      isEndingSoon = true,
      soldRatio = 0.94f,
      description = "Déplacement en 25 min à Goma, réparation tuyauterie PPR/cuivre, chauffe-eau et suppresseur.",
      marketplaceItem = MarketplaceItem(
        id = "item_5",
        title = "Urgence Plomberie & Détection Fuite",
        category = "Dépannage & Maison",
        neighborhood = "Mabanga Sud, Goma",
        priceUsd = 15.00,
        oldPriceUsd = 25.00,
        rating = 4.6,
        badge = "-40%"
      )
    ),
    PromoOfferProduct(
      id = "promo_6",
      title = "Menu Tilapia Braisé du Lac + Plantains",
      category = "Restauration & Grill",
      brand = "Saveurs du Kivu",
      neighborhood = "Himbi, Goma",
      currentPriceUsd = 10.80,
      oldPriceUsd = 15.00,
      discountPercent = 28,
      rating = 4.9,
      lowStockCount = 5,
      remainingSeconds = 3540L,
      isFlash = false,
      isNewOffer = true,
      isForYou = true,
      isEndingSoon = true,
      soldRatio = 0.77f,
      description = "Tilapia frais du Lac Kivu braisé au feu de bois, servi avec makemba dorés, kachumbari et pilipili maison.",
      marketplaceItem = MarketplaceItem(
        id = "item_7",
        title = "Menu Tilapia Braisé du Lac + Plantains",
        category = "Restauration & Grill",
        neighborhood = "Himbi, Goma",
        priceUsd = 10.80,
        oldPriceUsd = 15.00,
        rating = 4.9,
        badge = "-28%"
      )
    ),
    PromoOfferProduct(
      id = "promo_7_expired",
      title = "Recharge Gaz Domestique 12 kg + Détendeur",
      category = "Énergie & Solaire",
      brand = "Virunga Solar",
      neighborhood = "Ndosho, Goma",
      currentPriceUsd = 16.50,
      oldPriceUsd = 24.00,
      discountPercent = 31,
      rating = 4.8,
      lowStockCount = 0,
      remainingSeconds = 0L,
      isFlash = true,
      isNewOffer = false,
      isForYou = false,
      isEndingSoon = true,
      isExpired = true,
      soldRatio = 1.0f,
      description = "Offre flash épuisée : bouteille de gaz 12 kg vérifiée avec livraison express à domicile.",
      marketplaceItem = MarketplaceItem(
        id = "item_extra_9",
        title = "Recharge Gaz Domestique 12 kg + Détendeur",
        category = "Énergie & Solaire",
        neighborhood = "Ndosho, Goma",
        priceUsd = 16.50,
        oldPriceUsd = 24.00,
        rating = 4.8,
        badge = "Terminée"
      )
    )
  )

  val extraProgressiveOffers = listOf(
    PromoOfferProduct(
      id = "promo_extra_8",
      title = "Fabrication Porte Bois Massif sur Mesure",
      category = "Dépannage & Maison",
      brand = "Atelier Kivu Bois",
      neighborhood = "Majengo, Goma",
      currentPriceUsd = 58.50,
      oldPriceUsd = 78.00,
      discountPercent = 25,
      rating = 4.7,
      lowStockCount = 2,
      remainingSeconds = 6400L,
      isFlash = false,
      isNewOffer = true,
      isForYou = true,
      isEndingSoon = false,
      soldRatio = 0.60f,
      description = "Menuiserie artisanale en bois rouge séché, vernis haute protection et pose incluse à Goma.",
      marketplaceItem = MarketplaceItem(
        id = "item_extra_8",
        title = "Fabrication Porte Bois Massif sur Mesure",
        category = "Dépannage & Maison",
        neighborhood = "Majengo, Goma",
        priceUsd = 58.50,
        oldPriceUsd = 78.00,
        rating = 4.7,
        badge = "-25%"
      )
    ),
    PromoOfferProduct(
      id = "promo_extra_9",
      title = "Livraison Express Colis & Courses Goma",
      category = "Transport & Livraison",
      brand = "Goma Moto Express",
      neighborhood = "Birere, Goma",
      currentPriceUsd = 2.50,
      oldPriceUsd = 4.00,
      discountPercent = 38,
      rating = 4.8,
      lowStockCount = 3,
      remainingSeconds = 1890L,
      isFlash = true,
      isNewOffer = false,
      isForYou = true,
      isEndingSoon = true,
      soldRatio = 0.85f,
      description = "Course express en moins de 30 minutes dans toutes les communes de Goma (Karisimbi et Goma).",
      marketplaceItem = MarketplaceItem(
        id = "item_6",
        title = "Livraison Express Colis & Courses Goma",
        category = "Transport & Livraison",
        neighborhood = "Birere, Goma",
        priceUsd = 2.50,
        oldPriceUsd = 4.00,
        rating = 4.8,
        badge = "-38%"
      )
    )
  )

  val availableCoupons = listOf(
    PromoCouponItem(
      id = "coup_1",
      code = "SOLAIRE30",
      discountHeadline = "-30 % sur l'Énergie Solaire",
      conditionText = "Valable dès 80 $ d'achat sur les kits et batteries",
      expirationDateText = "Expire le 30 nov.",
      category = "Énergie & Solaire",
      isNewCoupon = true
    ),
    PromoCouponItem(
      id = "coup_2",
      code = "GOMALIV0",
      discountHeadline = "Livraison 100 % Gratuite",
      conditionText = "Sans minimum sur Himbi, Les Volcans et Katindo",
      expirationDateText = "Expire dans 48h",
      category = "Transport & Livraison",
      isNewCoupon = true
    ),
    PromoCouponItem(
      id = "coup_3",
      code = "KIVUBIO20",
      discountHeadline = "-20 % Panier Vivres & Café",
      conditionText = "Dès 15 $ au rayon Supermarché & Vivres Frais",
      expirationDateText = "Expire le 25 nov.",
      category = "Supermarché & Vivres",
      isNewCoupon = false
    ),
    PromoCouponItem(
      id = "coup_4",
      code = "DEPANN10",
      discountHeadline = "-10 $ sur Dépannage Maison",
      conditionText = "Plomberie, électricité ou groupe électrogène",
      expirationDateText = "Expire dimanche",
      category = "Dépannage & Maison",
      isNewCoupon = false
    )
  )

  val categoryBestDiscounts = listOf(
    CategoryBestDiscountItem(
      id = "cat_disc_1",
      categoryName = "Énergie & Solaire",
      bestDiscountLabel = "Jusqu'à -35 %",
      activeOffersCount = 14,
      highlightSubtitle = "Panneaux 200W, onduleurs et batteries Gel"
    ),
    CategoryBestDiscountItem(
      id = "cat_disc_2",
      categoryName = "Dépannage & Maison",
      bestDiscountLabel = "Jusqu'à -40 %",
      activeOffersCount = 19,
      highlightSubtitle = "Plomberie urgente, menuiserie et groupes"
    ),
    CategoryBestDiscountItem(
      id = "cat_disc_3",
      categoryName = "Supermarché & Vivres",
      bestDiscountLabel = "Jusqu'à -30 %",
      activeOffersCount = 23,
      highlightSubtitle = "Paniers bio du Kivu, café Arabica et frais"
    ),
    CategoryBestDiscountItem(
      id = "cat_disc_4",
      categoryName = "Restauration & Grill",
      bestDiscountLabel = "Jusqu'à -28 %",
      activeOffersCount = 11,
      highlightSubtitle = "Tilapia braisé du lac, grillades et jus locaux"
    ),
    CategoryBestDiscountItem(
      id = "cat_disc_5",
      categoryName = "Transport & Livraison",
      bestDiscountLabel = "Jusqu'à -38 %",
      activeOffersCount = 9,
      highlightSubtitle = "Courses express moto et déménagement Goma"
    )
  )

  val allCategoriesFilter = listOf(
    "Toutes",
    "Énergie & Solaire",
    "Supermarché & Vivres",
    "Dépannage & Maison",
    "Restauration & Grill",
    "Transport & Livraison"
  )

  val allBrandsFilter = listOf(
    "Toutes",
    "Virunga Solar",
    "Kivu Fresh Market",
    "Moteur Express",
    "Café Kivu Coop",
    "AquaKivu Pro",
    "Saveurs du Kivu"
  )

  val minDiscountOptions = listOf(0, 15, 25, 30, 40)

  val priceRangeOptions = listOf(
    "Tous les prix" to (0.0..1000.0),
    "Moins de 20 $" to (0.0..20.0),
    "20 $ à 50 $" to (20.0..50.0),
    "Plus de 50 $" to (50.0..1000.0)
  )
}

/**
 * Formatte un nombre de secondes en `HH:MM:SS` pour le compte à rebours temps réel.
 */
fun formatCountdownHms(totalSeconds: Long): String {
  if (totalSeconds <= 0L) return "00:00:00"
  val hours = totalSeconds / 3600L
  val minutes = (totalSeconds % 3600L) / 60L
  val seconds = totalSeconds % 60L
  return String.format("%02d:%02d:%02d", hours, minutes, seconds)
}

/**
 * Fenêtre Offres complète (plein écran sur mobile, mise en page adaptative avec barre latérale sur desktop/tablette).
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ServiPlusOffresFullScreenPage(
  listState: LazyListState,
  selectedFilterChip: OfferFilterChipType,
  onSelectFilterChip: (OfferFilterChipType) -> Unit,
  seenOfferIds: Set<String>,
  onMarkOfferSeen: (String) -> Unit,
  seenCouponIds: Set<String>,
  onMarkAllCouponsSeen: () -> Unit,
  favoriteOfferIds: Set<String>,
  onToggleFavoriteOffer: (String) -> Unit,
  appliedCouponCode: String?,
  onApplyCouponCode: (String) -> Unit,
  onAddToCart: (MarketplaceItem) -> Unit,
  onBackOrClose: () -> Unit,
  onNavigateToProducts: () -> Unit,
  modifier: Modifier = Modifier
) {
  val context = LocalContext.current
  val clipboardManager = LocalClipboardManager.current
  val focusManager = LocalFocusManager.current
  val coroutineScope = rememberCoroutineScope()
  val isDark = LocalServiColors.current.isDark

  // Recherche locale dans la fenêtre Offres
  var offerSearchQuery by rememberSaveable { mutableStateOf("") }
  var isSearchFocused by remember { mutableStateOf(false) }

  // État d'affichage / variante de maquette (Par défaut, Chargement, Vide, Hors ligne, Specs)
  var screenState by rememberSaveable { mutableStateOf(OfferScreenViewState.DEFAULT) }

  // Filtres avancés et tri
  var showSortFilterSheet by rememberSaveable { mutableStateOf(false) }
  var showMyCouponsDialog by rememberSaveable { mutableStateOf(false) }
  var selectedSortOption by rememberSaveable { mutableStateOf(OfferSortOption.PERTINENCE) }
  var selectedCategoryFilter by rememberSaveable { mutableStateOf("Toutes") }
  var selectedMinDiscount by rememberSaveable { mutableIntStateOf(0) }
  var selectedPriceRangeIndex by rememberSaveable { mutableIntStateOf(0) }
  var selectedBrandFilter by rememberSaveable { mutableStateOf("Toutes") }

  // Fiche produit / offre sélectionnée (modal de détail)
  var inspectedOfferId by rememberSaveable { mutableStateOf<String?>(null) }

  // Chargement progressif et Pull-to-Refresh
  var hasLoadedMoreOffers by rememberSaveable { mutableStateOf(false) }
  var isLoadingMoreOffers by remember { mutableStateOf(false) }
  var isRefreshing by remember { mutableStateOf(false) }
  val pullToRefreshState = rememberPullToRefreshState()

  // Compte à rebours temps réel (tick chaque seconde)
  var elapsedSeconds by remember { mutableLongStateOf(0L) }
  LaunchedEffect(Unit) {
    while (true) {
      delay(1000L)
      elapsedSeconds += 1L
    }
  }

  // Liste complète des offres avec temps restant mis à jour en temps réel
  val allOffers = remember(hasLoadedMoreOffers, elapsedSeconds) {
    val base = if (hasLoadedMoreOffers) {
      ServiPlusOffresSampleData.initialOffers + ServiPlusOffresSampleData.extraProgressiveOffers
    } else {
      ServiPlusOffresSampleData.initialOffers
    }
    base.map { offer ->
      if (offer.isExpired) {
        offer
      } else {
        val updatedRemaining = (offer.remainingSeconds - elapsedSeconds).coerceAtLeast(0L)
        offer.copy(
          remainingSeconds = updatedRemaining,
          isExpired = updatedRemaining == 0L
        )
      }
    }
  }

  val coupons = ServiPlusOffresSampleData.availableCoupons

  // Calcul des signaux de notification (sans cloche) : nouveaux coupons et offres non vues
  val unseenCouponsCount = coupons.count { it.isNewCoupon && it.id !in seenCouponIds }
  val hasUnseenFlash = allOffers.any { it.isFlash && it.isNewOffer && it.id !in seenOfferIds }
  val hasUnseenNew = allOffers.any { it.isNewOffer && it.id !in seenOfferIds }
  val hasUnseenForYou = allOffers.any { it.isForYou && it.isNewOffer && it.id !in seenOfferIds }
  val hasUnseenEndingSoon = allOffers.any { it.isEndingSoon && it.isNewOffer && it.id !in seenOfferIds }

  // Nombre de filtres avancés actifs
  val activeAdvancedFiltersCount =
    (if (selectedSortOption != OfferSortOption.PERTINENCE) 1 else 0) +
      (if (selectedCategoryFilter != "Toutes") 1 else 0) +
      (if (selectedMinDiscount > 0) 1 else 0) +
      (if (selectedPriceRangeIndex != 0) 1 else 0) +
      (if (selectedBrandFilter != "Toutes") 1 else 0)

  // Application des filtres de recherche, puce active et panneau Trier/Filtrer
  val selectedPriceRange = ServiPlusOffresSampleData.priceRangeOptions
    .getOrElse(selectedPriceRangeIndex) { ServiPlusOffresSampleData.priceRangeOptions.first() }
    .second

  val filteredOffers = remember(
    allOffers,
    offerSearchQuery,
    selectedFilterChip,
    selectedSortOption,
    selectedCategoryFilter,
    selectedMinDiscount,
    selectedPriceRange,
    selectedBrandFilter
  ) {
    val normQuery = normalizeSearchText(offerSearchQuery)
    val matching = allOffers.filter { offer ->
      val matchesQuery = normQuery.isBlank() ||
        normalizeSearchText(offer.title).contains(normQuery) ||
        normalizeSearchText(offer.category).contains(normQuery) ||
        normalizeSearchText(offer.brand).contains(normQuery)

      val matchesChip = when (selectedFilterChip) {
        OfferFilterChipType.TOUTES -> true
        OfferFilterChipType.FLASH -> offer.isFlash
        OfferFilterChipType.NOUVEAUTES -> offer.isNewOffer
        OfferFilterChipType.POUR_MOI -> offer.isForYou
        OfferFilterChipType.COUPONS -> true
        OfferFilterChipType.BIENTOT_TERMINEES -> offer.isEndingSoon
      }

      val matchesCat = selectedCategoryFilter == "Toutes" ||
        offer.category.equals(selectedCategoryFilter, ignoreCase = true)

      val matchesDiscount = offer.discountPercent >= selectedMinDiscount
      val matchesPrice = offer.currentPriceUsd in selectedPriceRange
      val matchesBrand = selectedBrandFilter == "Toutes" ||
        offer.brand.equals(selectedBrandFilter, ignoreCase = true)

      matchesQuery && matchesChip && matchesCat && matchesDiscount && matchesPrice && matchesBrand
    }

    when (selectedSortOption) {
      OfferSortOption.PERTINENCE -> matching
      OfferSortOption.REMISE_MAX -> matching.sortedByDescending { it.discountPercent }
      OfferSortOption.PRIX_CROISSANT -> matching.sortedBy { it.currentPriceUsd }
      OfferSortOption.FIN_PROCHE -> matching.sortedBy { if (it.isExpired) Long.MAX_VALUE else it.remainingSeconds }
    }
  }

  val filteredCoupons = remember(coupons, offerSearchQuery, selectedCategoryFilter) {
    val normQuery = normalizeSearchText(offerSearchQuery)
    coupons.filter { coupon ->
      val matchesQuery = normQuery.isBlank() ||
        normalizeSearchText(coupon.code).contains(normQuery) ||
        normalizeSearchText(coupon.discountHeadline).contains(normQuery) ||
        normalizeSearchText(coupon.conditionText).contains(normQuery)
      val matchesCat = selectedCategoryFilter == "Toutes" ||
        coupon.category.equals(selectedCategoryFilter, ignoreCase = true)
      matchesQuery && matchesCat
    }
  }

  BoxWithConstraints(
    modifier = modifier
      .fillMaxSize()
      .background(AppScreenBackground)
      .testTag("page_offres_content")
  ) {
    val isDesktopLayout = maxWidth >= 700.dp
    val isCompactPhone = maxWidth < 360.dp
    val isMediumPhone = maxWidth < 400.dp

    Column(modifier = Modifier.fillMaxSize()) {
      // =========================================================================
      // 1. EN-TÊTE FIXE DE LA FENÊTRE OFFRES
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
          // Ligne supérieure : Bouton Retour/Fermer + Titre « Offres » à gauche (weight 1f) + Accès rapide « Mes coupons » à droite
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
                  .testTag("offres_back_close_button")
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                  contentDescription = "Retour ou fermer la fenêtre Offres",
                  tint = AppTextPrimary,
                  modifier = Modifier.size(if (isCompactPhone) 20.dp else 22.dp)
                )
              }

              Spacer(modifier = Modifier.width(2.dp))

              Column(modifier = Modifier.weight(1f)) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier.fillMaxWidth()
                ) {
                  Text(
                    text = "Offres",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = if (isCompactPhone) 18.sp else if (isMediumPhone) 19.5.sp else 21.sp,
                    color = AppTextPrimary,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.testTag("active_page_title")
                  )
                  if (appliedCouponCode != null) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = AppHighlightBubble
                    ) {
                      Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                      ) {
                        Icon(
                          imageVector = Icons.Filled.CheckCircle,
                          contentDescription = null,
                          tint = AppPrimaryGreen,
                          modifier = Modifier.size(11.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                          text = appliedCouponCode,
                          fontFamily = FontFamily.SansSerif,
                          fontSize = 9.5.sp,
                          fontWeight = FontWeight.Bold,
                          color = AppPrimaryGreen,
                          maxLines = 1,
                          softWrap = false,
                          overflow = TextOverflow.Ellipsis
                        )
                      }
                    }
                  }
                }
                Text(
                  text = "Promotions, coupons & ventes flash à Goma",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = if (isCompactPhone) 10.sp else 11.sp,
                  color = AppTextSecondary,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis
                )
              }
            }

            // Accès rapide : icône « Mes coupons » avec badge accessible ("2 nouveaux coupons"), toujours sur 1 seule ligne
            val couponsA11yLabel = if (unseenCouponsCount > 0) {
              "Mes coupons, $unseenCouponsCount nouveaux coupons"
            } else {
              "Mes coupons, aucun nouveau coupon"
            }

            Surface(
              onClick = {
                onMarkAllCouponsSeen()
                showMyCouponsDialog = true
              },
              shape = RoundedCornerShape(12.dp),
              color = AppSearchBarBg,
              modifier = Modifier
                .semantics(mergeDescendants = true) {
                  contentDescription = couponsA11yLabel
                }
                .testTag("offres_my_coupons_button")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(
                  horizontal = if (isCompactPhone) 8.dp else 10.dp,
                  vertical = 7.dp
                )
              ) {
                BadgedBox(
                  badge = {
                    if (unseenCouponsCount > 0) {
                      Badge(
                        containerColor = AppBadgeRed,
                        contentColor = Color.White,
                        modifier = Modifier.offset(x = 2.dp, y = (-2).dp)
                      ) {
                        Text(
                          text = unseenCouponsCount.toString(),
                          fontSize = 9.sp,
                          fontWeight = FontWeight.ExtraBold,
                          color = Color.White,
                          maxLines = 1,
                          softWrap = false
                        )
                      }
                    }
                  }
                ) {
                  Icon(
                    imageVector = Icons.Filled.ConfirmationNumber,
                    contentDescription = null,
                    tint = AppPrimaryGreen,
                    modifier = Modifier.size(if (isCompactPhone) 17.dp else 19.dp)
                  )
                }
                Spacer(modifier = Modifier.width(if (isCompactPhone) 5.dp else 6.dp))
                Text(
                  text = "Mes coupons",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = if (isCompactPhone) 11.sp else 12.sp,
                  color = AppTextPrimary,
                  maxLines = 1,
                  softWrap = false,
                  overflow = TextOverflow.Ellipsis
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          // Barre de recherche avec placeholder animé (« Rechercher une offre ou un produit »)
          OffresAnimatedSearchBar(
            query = offerSearchQuery,
            onQueryChange = { offerSearchQuery = it },
            isFocused = isSearchFocused,
            onFocusChange = { isSearchFocused = it },
            onSubmit = { focusManager.clearFocus() },
            onClear = { offerSearchQuery = "" }
          )

          Spacer(modifier = Modifier.height(8.dp))

          // =========================================================================
          // 2. FILTRES ET TRI (Puces défilables + bouton « Trier / Filtrer » à droite)
          // =========================================================================
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
          ) {
            LazyRow(
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              contentPadding = PaddingValues(end = 6.dp),
              modifier = Modifier
                .weight(1f)
                .testTag("offres_filter_chips_row")
            ) {
              items(OfferFilterChipType.entries) { chip ->
                val isSelected = selectedFilterChip == chip
                val hasUnseenDot = when (chip) {
                  OfferFilterChipType.TOUTES -> false
                  OfferFilterChipType.FLASH -> hasUnseenFlash
                  OfferFilterChipType.NOUVEAUTES -> hasUnseenNew
                  OfferFilterChipType.POUR_MOI -> hasUnseenForYou
                  OfferFilterChipType.COUPONS -> unseenCouponsCount > 0
                  OfferFilterChipType.BIENTOT_TERMINEES -> hasUnseenEndingSoon
                }

                OfferFilterChipComponent(
                  chip = chip,
                  selected = isSelected,
                  hasUnseenSignal = hasUnseenDot,
                  onClick = {
                    onSelectFilterChip(chip)
                    if (chip == OfferFilterChipType.COUPONS) {
                      onMarkAllCouponsSeen()
                    }
                    if (screenState == OfferScreenViewState.EMPTY) {
                      screenState = OfferScreenViewState.DEFAULT
                    }
                  }
                )
              }
            }

            // Bouton « Trier / Filtrer » à droite (toujours sur une seule ligne adaptée à l'écran)
            Surface(
              onClick = { showSortFilterSheet = true },
              shape = RoundedCornerShape(10.dp),
              color = if (activeAdvancedFiltersCount > 0) AppHighlightBubble else AppSearchBarBg,
              modifier = Modifier
                .border(
                  width = 1.dp,
                  color = if (activeAdvancedFiltersCount > 0) AppPrimaryGreen else AppSubtleDivider,
                  shape = RoundedCornerShape(10.dp)
                )
                .testTag("offres_sort_filter_button")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(
                  horizontal = if (isCompactPhone) 8.dp else 10.dp,
                  vertical = 7.dp
                )
              ) {
                Icon(
                  imageVector = Icons.Filled.Tune,
                  contentDescription = "Trier et filtrer les offres",
                  tint = if (activeAdvancedFiltersCount > 0) AppPrimaryGreen else AppTextPrimary,
                  modifier = Modifier.size(if (isCompactPhone) 14.dp else 16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = if (activeAdvancedFiltersCount > 0) {
                    "Trier / Filtrer ($activeAdvancedFiltersCount)"
                  } else {
                    "Trier / Filtrer"
                  },
                  fontFamily = FontFamily.SansSerif,
                  fontSize = if (isCompactPhone) 10.5.sp else 11.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = if (activeAdvancedFiltersCount > 0) AppPrimaryGreen else AppTextPrimary,
                  maxLines = 1,
                  softWrap = false
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(6.dp))

          // Sélecteur interactif de variantes et livrables (Maquette par défaut, Squelettes, Vide, Hors ligne, Specs)
          LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("offres_deliverable_variants_row")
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
            items(OfferScreenViewState.entries) { stateItem ->
              val selected = screenState == stateItem
              Surface(
                onClick = { screenState = stateItem },
                shape = RoundedCornerShape(8.dp),
                color = if (selected) AppTextPrimary else AppSearchBarBg,
                modifier = Modifier.testTag("offres_variant_${stateItem.name.lowercase()}")
              ) {
                Text(
                  text = stateItem.label,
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
      // 3. ZONE DE CONTENU (Mobile empilé vs Desktop avec barre latérale)
      // =========================================================================
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .weight(1f)
      ) {
        // Barre latérale de filtres fixe sur Desktop / Tablette large
        if (isDesktopLayout) {
          Surface(
            color = AppWhite,
            modifier = Modifier
              .width(250.dp)
              .fillMaxHeight()
          ) {
            OfferFilterAndSortPanelContent(
              selectedSortOption = selectedSortOption,
              onSelectSortOption = { selectedSortOption = it },
              selectedCategory = selectedCategoryFilter,
              onSelectCategory = { selectedCategoryFilter = it },
              selectedMinDiscount = selectedMinDiscount,
              onSelectMinDiscount = { selectedMinDiscount = it },
              selectedPriceRangeIndex = selectedPriceRangeIndex,
              onSelectPriceRangeIndex = { selectedPriceRangeIndex = it },
              selectedBrand = selectedBrandFilter,
              onSelectBrand = { selectedBrandFilter = it },
              onResetAll = {
                selectedSortOption = OfferSortOption.PERTINENCE
                selectedCategoryFilter = "Toutes"
                selectedMinDiscount = 0
                selectedPriceRangeIndex = 0
                selectedBrandFilter = "Toutes"
              },
              onApply = {},
              isSidebarMode = true
            )
          }
          VerticalDivider(color = AppSubtleDivider)
        }

        // Contenu principal selon la variante active (Chargement, Hors ligne, Vide, Specs ou Par défaut)
        Box(
          modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
        ) {
          when (screenState) {
            OfferScreenViewState.LOADING -> {
              OffresLoadingSkeletonsView()
            }

            OfferScreenViewState.OFFLINE_ERROR -> {
              OffresOfflineErrorView(
                onRetry = {
                  coroutineScope.launch {
                    screenState = OfferScreenViewState.LOADING
                    delay(650L)
                    screenState = OfferScreenViewState.DEFAULT
                  }
                }
              )
            }

            OfferScreenViewState.EMPTY -> {
              OffresEmptyStateView(
                activeChip = selectedFilterChip,
                searchQuery = offerSearchQuery,
                onResetFilters = {
                  offerSearchQuery = ""
                  onSelectFilterChip(OfferFilterChipType.TOUTES)
                  selectedCategoryFilter = "Toutes"
                  selectedMinDiscount = 0
                  selectedPriceRangeIndex = 0
                  selectedBrandFilter = "Toutes"
                  screenState = OfferScreenViewState.DEFAULT
                },
                onViewAllProducts = onNavigateToProducts
              )
            }

            OfferScreenViewState.COMPONENT_SPECS -> {
              OffresComponentSpecificationsView(
                sampleOffer = allOffers.first(),
                sampleCoupon = coupons.first(),
                isFavorite = allOffers.first().id in favoriteOfferIds,
                onToggleFavorite = { onToggleFavoriteOffer(allOffers.first().id) },
                onAddToCart = { onAddToCart(allOffers.first().marketplaceItem) },
                onBackToDefault = { screenState = OfferScreenViewState.DEFAULT }
              )
            }

            OfferScreenViewState.DEFAULT -> {
              val isContentEmpty = if (selectedFilterChip == OfferFilterChipType.COUPONS) {
                filteredCoupons.isEmpty()
              } else {
                filteredOffers.isEmpty() && filteredCoupons.isEmpty()
              }

              if (isContentEmpty) {
                OffresEmptyStateView(
                  activeChip = selectedFilterChip,
                  searchQuery = offerSearchQuery,
                  onResetFilters = {
                    offerSearchQuery = ""
                    onSelectFilterChip(OfferFilterChipType.TOUTES)
                    selectedCategoryFilter = "Toutes"
                    selectedMinDiscount = 0
                    selectedPriceRangeIndex = 0
                    selectedBrandFilter = "Toutes"
                  },
                  onViewAllProducts = onNavigateToProducts
                )
              } else {
                PullToRefreshBox(
                  isRefreshing = isRefreshing,
                  onRefresh = {
                    coroutineScope.launch {
                      isRefreshing = true
                      delay(700L)
                      elapsedSeconds = 0L
                      isRefreshing = false
                    }
                  },
                  state = pullToRefreshState,
                  indicator = {
                    PullToRefreshDefaults.Indicator(
                      state = pullToRefreshState,
                      isRefreshing = isRefreshing,
                      containerColor = AppWhite,
                      color = AppPrimaryGreen,
                      modifier = Modifier.align(Alignment.TopCenter)
                    )
                  },
                  modifier = Modifier.fillMaxSize()
                ) {
                  LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(
                      start = 12.dp,
                      end = 12.dp,
                      top = 10.dp,
                      bottom = 116.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                      .fillMaxSize()
                      .testTag("offres_sections_lazy_column")
                  ) {
                    // Résumé des filtres avancés actifs (si l'utilisateur a filtré via le panneau)
                    if (activeAdvancedFiltersCount > 0 || offerSearchQuery.isNotBlank()) {
                      item(key = "active_filters_banner") {
                        ActiveOfferFiltersSummaryRow(
                          searchQuery = offerSearchQuery,
                          selectedSort = selectedSortOption,
                          selectedCategory = selectedCategoryFilter,
                          selectedMinDiscount = selectedMinDiscount,
                          selectedBrand = selectedBrandFilter,
                          resultsCount = filteredOffers.size,
                          onClearAll = {
                            offerSearchQuery = ""
                            selectedSortOption = OfferSortOption.PERTINENCE
                            selectedCategoryFilter = "Toutes"
                            selectedMinDiscount = 0
                            selectedPriceRangeIndex = 0
                            selectedBrandFilter = "Toutes"
                          }
                        )
                      }
                    }

                    // -----------------------------------------------------------------
                    // SECTION 1 : OFFRES FLASH (Carrousel horizontal avec compte à rebours)
                    // -----------------------------------------------------------------
                    val flashOffers = filteredOffers.filter { it.isFlash }
                    if (
                      flashOffers.isNotEmpty() &&
                      (selectedFilterChip == OfferFilterChipType.TOUTES ||
                        selectedFilterChip == OfferFilterChipType.FLASH ||
                        selectedFilterChip == OfferFilterChipType.NOUVEAUTES)
                    ) {
                      item(key = "section_flash_offers") {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                          OfferSectionHeader(
                            title = "Offres Flash",
                            subtitle = "Remises immédiates à durée limitée",
                            hasUnseenDot = hasUnseenFlash,
                            countdownSeconds = flashOffers.filter { !it.isExpired }
                              .minOfOrNull { it.remainingSeconds },
                            onSeeAllClick = { onSelectFilterChip(OfferFilterChipType.FLASH) }
                          )

                          LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(horizontal = 2.dp),
                            modifier = Modifier
                              .fillMaxWidth()
                              .testTag("offres_flash_carousel")
                          ) {
                            items(flashOffers, key = { "flash_${it.id}" }) { offer ->
                              PromoProductCardComponent(
                                offer = offer,
                                isSeen = offer.id in seenOfferIds,
                                isFavorite = offer.id in favoriteOfferIds,
                                onCardClick = {
                                  onMarkOfferSeen(offer.id)
                                  inspectedOfferId = offer.id
                                },
                                onToggleFavorite = { onToggleFavoriteOffer(offer.id) },
                                onAddToCart = {
                                  onMarkOfferSeen(offer.id)
                                  onAddToCart(offer.marketplaceItem)
                                },
                                modifier = Modifier.width(if (isDesktopLayout) 250.dp else 222.dp)
                              )
                            }
                          }
                        }
                      }
                    }

                    // -----------------------------------------------------------------
                    // SECTION 2 : COUPONS DISPONIBLES (Code, condition, expiration, Appliquer/Copier)
                    // -----------------------------------------------------------------
                    if (
                      filteredCoupons.isNotEmpty() &&
                      (selectedFilterChip == OfferFilterChipType.TOUTES ||
                        selectedFilterChip == OfferFilterChipType.COUPONS ||
                        selectedFilterChip == OfferFilterChipType.POUR_MOI)
                    ) {
                      item(key = "section_coupons") {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                          OfferSectionHeader(
                            title = "Coupons disponibles",
                            subtitle = "Codes promo cumulables à Goma",
                            hasUnseenDot = unseenCouponsCount > 0,
                            onSeeAllClick = {
                              onMarkAllCouponsSeen()
                              onSelectFilterChip(OfferFilterChipType.COUPONS)
                            }
                          )

                          if (selectedFilterChip == OfferFilterChipType.COUPONS) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                              filteredCoupons.forEach { coupon ->
                                PromoCouponCardComponent(
                                  coupon = coupon,
                                  isUnseen = coupon.isNewCoupon && coupon.id !in seenCouponIds,
                                  isApplied = appliedCouponCode == coupon.code,
                                  onApplyClick = {
                                    onMarkAllCouponsSeen()
                                    onApplyCouponCode(coupon.code)
                                  },
                                  onCopyClick = {
                                    onMarkAllCouponsSeen()
                                    clipboardManager.setText(AnnotatedString(coupon.code))
                                    onApplyCouponCode(coupon.code)
                                  },
                                  modifier = Modifier.fillMaxWidth()
                                )
                              }
                            }
                          } else {
                            LazyRow(
                              horizontalArrangement = Arrangement.spacedBy(12.dp),
                              contentPadding = PaddingValues(horizontal = 2.dp),
                              modifier = Modifier
                                .fillMaxWidth()
                                .testTag("offres_coupons_carousel")
                            ) {
                              items(filteredCoupons, key = { it.id }) { coupon ->
                                PromoCouponCardComponent(
                                  coupon = coupon,
                                  isUnseen = coupon.isNewCoupon && coupon.id !in seenCouponIds,
                                  isApplied = appliedCouponCode == coupon.code,
                                  onApplyClick = {
                                    onMarkAllCouponsSeen()
                                    onApplyCouponCode(coupon.code)
                                  },
                                  onCopyClick = {
                                    onMarkAllCouponsSeen()
                                    clipboardManager.setText(AnnotatedString(coupon.code))
                                    onApplyCouponCode(coupon.code)
                                  },
                                  modifier = Modifier.width(292.dp)
                                )
                              }
                            }
                          }
                        }
                      }
                    }

                    // -----------------------------------------------------------------
                    // SECTION 3 : SÉLECTION POUR VOUS (Grille de produits personnalisée)
                    // -----------------------------------------------------------------
                    val forYouOffers = when (selectedFilterChip) {
                      OfferFilterChipType.POUR_MOI -> filteredOffers.filter { it.isForYou }
                      OfferFilterChipType.NOUVEAUTES -> filteredOffers.filter { it.isNewOffer }
                      else -> filteredOffers.filter { it.isForYou || selectedFilterChip != OfferFilterChipType.TOUTES }
                    }
                    if (
                      forYouOffers.isNotEmpty() &&
                      selectedFilterChip != OfferFilterChipType.COUPONS &&
                      selectedFilterChip != OfferFilterChipType.BIENTOT_TERMINEES
                    ) {
                      item(key = "section_for_you_grid") {
                        val columnsCount = if (isDesktopLayout) 3 else 2
                        val chunkedRows = forYouOffers.chunked(columnsCount)

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                          OfferSectionHeader(
                            title = if (selectedFilterChip == OfferFilterChipType.NOUVEAUTES) {
                              "Nouveautés en promotion"
                            } else {
                              "Sélection pour vous"
                            },
                            subtitle = "Recommandations personnalisées selon vos achats à Goma",
                            hasUnseenDot = hasUnseenForYou,
                            onSeeAllClick = { onSelectFilterChip(OfferFilterChipType.POUR_MOI) }
                          )

                          Column(
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                              .fillMaxWidth()
                              .testTag("offres_for_you_grid")
                          ) {
                            chunkedRows.forEach { rowOffers ->
                              Row(
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.fillMaxWidth()
                              ) {
                                rowOffers.forEach { offer ->
                                  PromoProductCardComponent(
                                    offer = offer,
                                    isSeen = offer.id in seenOfferIds,
                                    isFavorite = offer.id in favoriteOfferIds,
                                    onCardClick = {
                                      onMarkOfferSeen(offer.id)
                                      inspectedOfferId = offer.id
                                    },
                                    onToggleFavorite = { onToggleFavoriteOffer(offer.id) },
                                    onAddToCart = {
                                      onMarkOfferSeen(offer.id)
                                      onAddToCart(offer.marketplaceItem)
                                    },
                                    modifier = Modifier.weight(1f)
                                  )
                                }
                                repeat(columnsCount - rowOffers.size) {
                                  Spacer(modifier = Modifier.weight(1f))
                                }
                              }
                            }
                          }
                        }
                      }
                    }

                    // -----------------------------------------------------------------
                    // SECTION 4 : PAR CATÉGORIE (Liste de catégories avec leur meilleure remise)
                    // -----------------------------------------------------------------
                    if (selectedFilterChip == OfferFilterChipType.TOUTES) {
                      item(key = "section_by_category") {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                          OfferSectionHeader(
                            title = "Par catégorie",
                            subtitle = "Meilleures remises par rayon à Goma",
                            hasUnseenDot = false,
                            onSeeAllClick = { showSortFilterSheet = true }
                          )

                          Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                              .fillMaxWidth()
                              .testTag("offres_by_category_list")
                          ) {
                            ServiPlusOffresSampleData.categoryBestDiscounts.forEach { catItem ->
                              val isCategorySelected = selectedCategoryFilter.equals(catItem.categoryName, ignoreCase = true)
                              val catStyle = resolveCategoryVisualStyle(catItem.categoryName, isDark)
                              Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = AppWhite),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
                                modifier = Modifier
                                  .fillMaxWidth()
                                  .clickable {
                                    selectedCategoryFilter = if (isCategorySelected) {
                                      "Toutes"
                                    } else {
                                      catItem.categoryName
                                    }
                                  }
                                  .testTag("offres_category_row_${catItem.id}")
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
                                    modifier = Modifier.weight(1f)
                                  ) {
                                    Box(
                                      contentAlignment = Alignment.Center,
                                      modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(catStyle.containerBg)
                                    ) {
                                      Icon(
                                        imageVector = catStyle.icon,
                                        contentDescription = null,
                                        tint = catStyle.iconTint,
                                        modifier = Modifier.size(22.dp)
                                      )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                      Text(
                                        text = catItem.categoryName,
                                        fontFamily = FontFamily.SansSerif,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = AppTextPrimary
                                      )
                                      Text(
                                        text = "${catItem.highlightSubtitle} • ${catItem.activeOffersCount} offres",
                                        fontFamily = FontFamily.SansSerif,
                                        fontSize = 11.5.sp,
                                        color = AppTextSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                      )
                                    }
                                  }

                                  Spacer(modifier = Modifier.width(8.dp))

                                  Surface(
                                    shape = RoundedCornerShape(50),
                                    color = if (isCategorySelected) AppPrimaryGreen else AppHighlightBubble
                                  ) {
                                    Text(
                                      text = catItem.bestDiscountLabel,
                                      fontFamily = FontFamily.SansSerif,
                                      fontWeight = FontWeight.ExtraBold,
                                      fontSize = 11.5.sp,
                                      color = if (isCategorySelected) Color.White else AppPrimaryGreen,
                                      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }

                    // -----------------------------------------------------------------
                    // SECTION 5 : BIENTÔT TERMINÉES (Liste avec le temps restant et état expiré)
                    // -----------------------------------------------------------------
                    val endingSoonOffers = filteredOffers.filter { it.isEndingSoon || it.isExpired }
                    if (
                      endingSoonOffers.isNotEmpty() &&
                      (selectedFilterChip == OfferFilterChipType.TOUTES ||
                        selectedFilterChip == OfferFilterChipType.BIENTOT_TERMINEES ||
                        selectedFilterChip == OfferFilterChipType.FLASH)
                    ) {
                      item(key = "section_ending_soon") {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                          OfferSectionHeader(
                            title = "Bientôt terminées",
                            subtitle = "Dernières heures et stocks limités avant expiration",
                            hasUnseenDot = hasUnseenEndingSoon,
                            onSeeAllClick = { onSelectFilterChip(OfferFilterChipType.BIENTOT_TERMINEES) }
                          )

                          Column(
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier
                              .fillMaxWidth()
                              .testTag("offres_ending_soon_list")
                          ) {
                            endingSoonOffers.forEach { offer ->
                              EndingSoonHorizontalOfferRow(
                                offer = offer,
                                isSeen = offer.id in seenOfferIds,
                                isFavorite = offer.id in favoriteOfferIds,
                                onCardClick = {
                                  onMarkOfferSeen(offer.id)
                                  inspectedOfferId = offer.id
                                },
                                onToggleFavorite = { onToggleFavoriteOffer(offer.id) },
                                onAddToCart = {
                                  onMarkOfferSeen(offer.id)
                                  onAddToCart(offer.marketplaceItem)
                                }
                              )
                            }
                          }
                        }
                      }
                    }

                    // -----------------------------------------------------------------
                    // CHARGEMENT PROGRESSIF EN BAS DE PAGE
                    // -----------------------------------------------------------------
                    item(key = "offres_progressive_loading_footer") {
                      OffresProgressiveFooterCard(
                        displayedCount = filteredOffers.size,
                        canLoadMore = !hasLoadedMoreOffers,
                        isLoadingMore = isLoadingMoreOffers,
                        onLoadMore = {
                          if (!isLoadingMoreOffers && !hasLoadedMoreOffers) {
                            coroutineScope.launch {
                              isLoadingMoreOffers = true
                              delay(700L)
                              hasLoadedMoreOffers = true
                              isLoadingMoreOffers = false
                            }
                          }
                        },
                        onOpenSpecs = { screenState = OfferScreenViewState.COMPONENT_SPECS }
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

  // ===========================================================================
  // PANNEAU « TRIER / FILTRER » (ModalBottomSheet)
  // ===========================================================================
  if (showSortFilterSheet) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = { showSortFilterSheet = false },
      sheetState = sheetState,
      containerColor = AppWhite
    ) {
      OfferFilterAndSortPanelContent(
        selectedSortOption = selectedSortOption,
        onSelectSortOption = { selectedSortOption = it },
        selectedCategory = selectedCategoryFilter,
        onSelectCategory = { selectedCategoryFilter = it },
        selectedMinDiscount = selectedMinDiscount,
        onSelectMinDiscount = { selectedMinDiscount = it },
        selectedPriceRangeIndex = selectedPriceRangeIndex,
        onSelectPriceRangeIndex = { selectedPriceRangeIndex = it },
        selectedBrand = selectedBrandFilter,
        onSelectBrand = { selectedBrandFilter = it },
        onResetAll = {
          selectedSortOption = OfferSortOption.PERTINENCE
          selectedCategoryFilter = "Toutes"
          selectedMinDiscount = 0
          selectedPriceRangeIndex = 0
          selectedBrandFilter = "Toutes"
        },
        onApply = { showSortFilterSheet = false },
        isSidebarMode = false
      )
    }
  }

  // ===========================================================================
  // FENÊTRE MODALE « MES COUPONS » (Accès rapide depuis l'en-tête)
  // ===========================================================================
  if (showMyCouponsDialog) {
    AlertDialog(
      onDismissRequest = { showMyCouponsDialog = false },
      containerColor = AppWhite,
      title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.ConfirmationNumber,
            contentDescription = null,
            tint = AppPrimaryGreen
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Mes coupons (${coupons.size})",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 17.sp,
            color = AppTextPrimary
          )
        }
      },
      text = {
        Column(
          verticalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
          coupons.forEach { coupon ->
            PromoCouponCardComponent(
              coupon = coupon,
              isUnseen = false,
              isApplied = appliedCouponCode == coupon.code,
              onApplyClick = {
                onApplyCouponCode(coupon.code)
                showMyCouponsDialog = false
              },
              onCopyClick = {
                clipboardManager.setText(AnnotatedString(coupon.code))
                onApplyCouponCode(coupon.code)
              },
              modifier = Modifier.fillMaxWidth()
            )
          }
        }
      },
      confirmButton = {
        TextButton(onClick = { showMyCouponsDialog = false }) {
          Text("Fermer", fontWeight = FontWeight.Bold, color = AppPrimaryGreen)
        }
      }
    )
  }

  // ===========================================================================
  // FICHE PRODUIT / PAGE DE L'OFFRE (Ouverte au tap sur une carte)
  // ===========================================================================
  val inspectedOffer = allOffers.find { it.id == inspectedOfferId }
  if (inspectedOffer != null) {
    OfferProductDetailDialog(
      offer = inspectedOffer,
      isFavorite = inspectedOffer.id in favoriteOfferIds,
      onToggleFavorite = { onToggleFavoriteOffer(inspectedOffer.id) },
      onAddToCart = {
        onAddToCart(inspectedOffer.marketplaceItem)
        inspectedOfferId = null
      },
      onDismiss = { inspectedOfferId = null }
    )
  }
}

/**
 * Barre de recherche de la Fenêtre Offres avec placeholder animé défilant une suggestion à la fois.
 */
@Composable
private fun OffresAnimatedSearchBar(
  query: String,
  onQueryChange: (String) -> Unit,
  isFocused: Boolean,
  onFocusChange: (Boolean) -> Unit,
  onSubmit: () -> Unit,
  onClear: () -> Unit
) {
  val context = LocalContext.current
  val reduceMotionEnabled = remember(context) {
    try {
      Settings.Global.getFloat(
        context.contentResolver,
        Settings.Global.ANIMATOR_DURATION_SCALE,
        1f
      ) == 0f
    } catch (_: Throwable) {
      false
    }
  }

  val suggestions = ServiPlusOffresSampleData.searchAnimatedSuggestions
  var currentIndex by remember { mutableIntStateOf(0) }
  val shouldAnimate = query.isEmpty() && !isFocused && !reduceMotionEnabled

  LaunchedEffect(shouldAnimate) {
    while (shouldAnimate) {
      delay(2600L)
      currentIndex = (currentIndex + 1) % suggestions.size
    }
  }

  Surface(
    shape = RoundedCornerShape(12.dp),
    color = AppSearchBarBg,
    modifier = Modifier
      .fillMaxWidth()
      .height(42.dp)
      .semantics {
        contentDescription = "Rechercher une offre ou un produit"
      }
      .testTag("offres_search_bar")
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 12.dp)
    ) {
      Icon(
        imageVector = Icons.Filled.Search,
        contentDescription = null,
        tint = AppPrimaryGreen,
        modifier = Modifier.size(18.dp)
      )

      Spacer(modifier = Modifier.width(8.dp))

      Box(
        contentAlignment = Alignment.CenterStart,
        modifier = Modifier.weight(1f)
      ) {
        if (query.isEmpty() && !isFocused) {
          val displayedSuggestion = if (reduceMotionEnabled) {
            "Rechercher une offre ou un produit"
          } else {
            suggestions[currentIndex % suggestions.size]
          }

          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .fillMaxWidth()
              .clearAndSetSemantics { }
          ) {
            AnimatedContent(
              targetState = displayedSuggestion,
              transitionSpec = {
                (slideInVertically(animationSpec = tween(320)) { h -> h } +
                  fadeIn(animationSpec = tween(320))) togetherWith
                  (slideOutVertically(animationSpec = tween(320)) { h -> -h } +
                    fadeOut(animationSpec = tween(240))) using SizeTransform(clip = true)
              },
              label = "offres_search_placeholder_anim",
              modifier = Modifier.weight(1f, fill = false)
            ) { placeholderText ->
              Text(
                text = placeholderText,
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
          value = query,
          onValueChange = onQueryChange,
          singleLine = true,
          textStyle = TextStyle(
            fontFamily = FontFamily.SansSerif,
            color = AppTextPrimary,
            fontSize = 13.5.sp,
            fontWeight = FontWeight.Medium
          ),
          keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
          keyboardActions = KeyboardActions(onSearch = { onSubmit() }),
          modifier = Modifier
            .fillMaxWidth()
            .onFocusChanged { onFocusChange(it.isFocused) }
            .semantics {
              contentDescription = "Rechercher une offre ou un produit"
            }
            .testTag("offres_search_input")
        )
      }

      if (query.isNotEmpty()) {
        IconButton(
          onClick = onClear,
          modifier = Modifier.size(28.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.Close,
            contentDescription = "Effacer la recherche d'offres",
            tint = AppTextSecondary,
            modifier = Modifier.size(16.dp)
          )
        }
      }
    }
  }
}

/**
 * Composant 3 : Puce de filtre (avec pastille d'offres non vues, sans cloche).
 */
@Composable
fun OfferFilterChipComponent(
  chip: OfferFilterChipType,
  selected: Boolean,
  hasUnseenSignal: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val a11yDescription = buildString {
    append("Filtre ${chip.label}")
    if (selected) append(", sélectionné")
    if (hasUnseenSignal) append(", contient de nouvelles offres non consultées")
  }

  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(50),
    color = if (selected) AppPrimaryGreen else AppSearchBarBg,
    modifier = modifier
      .semantics(mergeDescendants = true) {
        contentDescription = a11yDescription
      }
      .testTag("offres_chip_${chip.id}")
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp)
    ) {
      if (chip == OfferFilterChipType.FLASH) {
        Icon(
          imageVector = Icons.Filled.Bolt,
          contentDescription = null,
          tint = if (selected) Color.White else Color(0xFFF59E0B),
          modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(3.dp))
      }
      Text(
        text = chip.label,
        fontFamily = FontFamily.SansSerif,
        fontSize = 11.5.sp,
        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
        color = if (selected) Color.White else AppTextPrimary,
        maxLines = 1,
        softWrap = false
      )
      if (hasUnseenSignal) {
        Spacer(modifier = Modifier.width(6.dp))
        // Pastille lumineuse sans cloche
        Box(
          modifier = Modifier
            .size(7.dp)
            .clip(CircleShape)
            .background(if (selected) Color.White else AppBadgeRed)
            .testTag("offres_chip_unseen_dot_${chip.id}")
        )
      }
    }
  }
}

/**
 * Composant 4 : Compte à rebours temps réel.
 */
@Composable
fun OfferCountdownBadgeComponent(
  remainingSeconds: Long,
  isExpired: Boolean = remainingSeconds <= 0L,
  compact: Boolean = false,
  modifier: Modifier = Modifier
) {
  val formatted = formatCountdownHms(remainingSeconds)
  val isUrgent = !isExpired && remainingSeconds < 3600L

  val bgColor = when {
    isExpired -> Color(0xFF6B7280)
    isUrgent -> AppBadgeRed
    else -> Color(0xFF111B21)
  }

  Surface(
    shape = RoundedCornerShape(8.dp),
    color = bgColor,
    modifier = modifier.semantics(mergeDescendants = true) {
      contentDescription = if (isExpired) {
        "Offre terminée"
      } else {
        "Temps restant $formatted"
      }
    }
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.padding(
        horizontal = if (compact) 6.dp else 8.dp,
        vertical = if (compact) 2.5.dp else 4.dp
      )
    ) {
      Icon(
        imageVector = Icons.Filled.Schedule,
        contentDescription = null,
        tint = Color.White,
        modifier = Modifier.size(if (compact) 10.dp else 12.dp)
      )
      Spacer(modifier = Modifier.width(3.dp))
      Text(
        text = if (isExpired) "Terminée" else formatted,
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.ExtraBold,
        fontSize = if (compact) 10.sp else 11.sp,
        color = Color.White,
        maxLines = 1,
        softWrap = false
      )
    }
  }
}

/**
 * En-tête d'une section d'offres (Titre + Pastille sans cloche + Compte à rebours optionnel + Lien « Voir tout »).
 */
@Composable
private fun OfferSectionHeader(
  title: String,
  subtitle: String,
  hasUnseenDot: Boolean,
  countdownSeconds: Long? = null,
  onSeeAllClick: () -> Unit
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Column(
      modifier = Modifier
        .weight(1f)
        .padding(end = 8.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
      ) {
        Text(
          text = title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 15.5.sp,
          color = AppTextPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f, fill = false)
        )
        if (hasUnseenDot) {
          Spacer(modifier = Modifier.width(6.dp))
          Box(
            modifier = Modifier
              .size(8.dp)
              .clip(CircleShape)
              .background(AppBadgeRed)
          )
        }
        if (countdownSeconds != null && countdownSeconds > 0L) {
          Spacer(modifier = Modifier.width(6.dp))
          OfferCountdownBadgeComponent(
            remainingSeconds = countdownSeconds,
            compact = true
          )
        }
      }
      Text(
        text = subtitle,
        fontFamily = FontFamily.SansSerif,
        fontSize = 11.sp,
        color = AppTextSecondary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    }

    TextButton(
      onClick = onSeeAllClick,
      contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp)
    ) {
      Text(
        text = "Voir tout",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 11.5.sp,
        color = AppPrimaryGreen,
        maxLines = 1,
        softWrap = false
      )
      Spacer(modifier = Modifier.width(2.dp))
      Icon(
        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
        contentDescription = "Voir tout $title",
        tint = AppPrimaryGreen,
        modifier = Modifier.size(13.dp)
      )
    }
  }
}

/**
 * Composant 1 : Carte produit en promo
 * - Image / Vignette métier
 * - Nom du produit
 * - Prix actuel et ancien prix barré (annoncés clairement aux lecteurs d'écran)
 * - Libellé de remise (ex. « -30 % »)
 * - Indicateur de stock faible (« Plus que 3 »)
 * - Libellé « Nouveau » (disparaît une fois consulté)
 * - Icône favori
 * - Bouton « Ajouter au panier »
 * - État « Offre expirée » : carte grisée avec mention « Terminée »
 */
@Composable
fun PromoProductCardComponent(
  offer: PromoOfferProduct,
  isSeen: Boolean,
  isFavorite: Boolean,
  onCardClick: () -> Unit,
  onToggleFavorite: () -> Unit,
  onAddToCart: () -> Unit,
  modifier: Modifier = Modifier
) {
  val isDark = LocalServiColors.current.isDark
  val visualStyle = resolveProductVisualStyle(offer.marketplaceItem, isDark)
  val showNewBadge = offer.isNewOffer && !isSeen && !offer.isExpired

  val a11ySummary = buildString {
    append(offer.title)
    append(". ")
    if (offer.isExpired) {
      append("Offre terminée. ")
    } else {
      append("Prix actuel ${String.format("%.2f", offer.currentPriceUsd)} dollars, ")
      append("ancien prix barré ${String.format("%.2f", offer.oldPriceUsd)} dollars, ")
      append("remise de moins ${offer.discountPercent} pour cent. ")
      if (offer.lowStockCount != null && offer.lowStockCount > 0) {
        append("Plus que ${offer.lowStockCount} en stock. ")
      }
      if (showNewBadge) {
        append("Nouvelle offre.")
      }
    }
  }

  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (offer.isExpired) AppSearchBarBg.copy(alpha = 0.7f) else AppWhite
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = if (offer.isExpired) 0.dp else 2.dp),
    modifier = modifier
      .alpha(if (offer.isExpired) 0.66f else 1f)
      .clickable(onClick = onCardClick)
      .semantics {
        contentDescription = a11ySummary
      }
      .testTag("promo_product_card_${offer.id}")
  ) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
      val isNarrowCard = maxWidth < 168.dp

      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(if (isNarrowCard) 8.dp else 10.dp)
      ) {
        // Zone Image + Badges (-30 %, Nouveau / Terminée, Favori)
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(if (isNarrowCard) 96.dp else 106.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
              if (offer.isExpired) Color(0xFFD1D5DB).copy(alpha = 0.45f) else visualStyle.containerBg
            )
        ) {
          // Icône / Illustration centrale du produit
          Icon(
            imageVector = visualStyle.icon,
            contentDescription = null,
            tint = if (offer.isExpired) AppTextSecondary else visualStyle.iconTint,
            modifier = Modifier
              .size(if (isNarrowCard) 38.dp else 44.dp)
              .align(Alignment.Center)
          )

          // En haut à gauche : Libellé de remise (ex. « -30 % ») + Libellé « Nouveau » (sans cloche)
          Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .align(Alignment.TopStart)
              .padding(start = 5.dp, top = 5.dp, end = 34.dp)
          ) {
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = if (offer.isExpired) Color(0xFF6B7280) else AppBadgeRed
            ) {
              Text(
                text = "-${offer.discountPercent} %",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = if (isNarrowCard) 9.5.sp else 10.5.sp,
                color = Color.White,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
              )
            }

            if (showNewBadge) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = AppPrimaryGreen,
                modifier = Modifier.testTag("promo_new_badge_${offer.id}")
              ) {
                Text(
                  text = "Nouveau",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = if (isNarrowCard) 8.5.sp else 9.5.sp,
                  color = Color.White,
                  maxLines = 1,
                  softWrap = false,
                  modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                )
              }
            }
          }

          // En haut à droite : Icône Favori
          Surface(
            onClick = onToggleFavorite,
            shape = CircleShape,
            color = AppWhite.copy(alpha = 0.90f),
            modifier = Modifier
              .align(Alignment.TopEnd)
              .padding(5.dp)
              .size(if (isNarrowCard) 26.dp else 30.dp)
              .testTag("promo_fav_btn_${offer.id}")
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = if (isFavorite) "Retirer des favoris" else "Ajouter aux favoris",
                tint = if (isFavorite) AppBadgeRed else AppTextPrimary,
                modifier = Modifier.size(if (isNarrowCard) 14.dp else 16.dp)
              )
            }
          }

          // En bas de l'image : Compte à rebours ou mention « Terminée » + Indicateur de stock faible
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .align(Alignment.BottomCenter)
              .padding(5.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            if (offer.isExpired) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFF374151)
              ) {
                Text(
                  text = "Terminée",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 9.5.sp,
                  color = Color.White,
                  maxLines = 1,
                  softWrap = false,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            } else if (offer.isFlash || offer.isEndingSoon) {
              OfferCountdownBadgeComponent(
                remainingSeconds = offer.remainingSeconds,
                compact = true
              )
            } else {
              Spacer(modifier = Modifier.width(1.dp))
            }

            if (!offer.isExpired && offer.lowStockCount != null && offer.lowStockCount > 0) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFFFFF7ED)
              ) {
                Text(
                  text = "Plus que ${offer.lowStockCount}",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = if (isNarrowCard) 8.5.sp else 9.5.sp,
                  color = Color(0xFFEA580C),
                  maxLines = 1,
                  softWrap = false,
                  modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                )
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(7.dp))

        // Marque & Quartier
        Text(
          text = "${offer.brand} • ${offer.neighborhood}",
          fontFamily = FontFamily.SansSerif,
          fontSize = if (isNarrowCard) 9.5.sp else 10.5.sp,
          color = AppTextSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(2.dp))

        // Nom du produit
        Text(
          text = offer.title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = if (isNarrowCard) 12.sp else 13.sp,
          color = AppTextPrimary,
          maxLines = 2,
          minLines = 2,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(5.dp))

        // Prix actuel et ancien prix barré (toujours sur une seule ligne)
        Row(
          verticalAlignment = Alignment.Bottom,
          modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {
              contentDescription =
                "Prix en promotion ${String.format("%.2f", offer.currentPriceUsd)} dollars, au lieu de ${String.format("%.2f", offer.oldPriceUsd)} dollars, remise moins ${offer.discountPercent} pour cent"
            }
        ) {
          Text(
            text = "$${String.format("%.2f", offer.currentPriceUsd)}",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = if (isNarrowCard) 14.sp else 15.5.sp,
            color = if (offer.isExpired) AppTextSecondary else AppPrimaryGreen,
            maxLines = 1,
            softWrap = false
          )
          Spacer(modifier = Modifier.width(5.dp))
          Text(
            text = "$${String.format("%.2f", offer.oldPriceUsd)}",
            fontFamily = FontFamily.SansSerif,
            fontSize = if (isNarrowCard) 10.5.sp else 11.5.sp,
            color = AppTextSecondary,
            textDecoration = TextDecoration.LineThrough,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis
          )
        }

        Spacer(modifier = Modifier.height(7.dp))

        // Bouton « Ajouter au panier » (ou « Terminée » si l'offre est expirée)
        Surface(
          onClick = {
            if (!offer.isExpired) {
              onAddToCart()
            }
          },
          shape = RoundedCornerShape(10.dp),
          color = if (offer.isExpired) AppSubtleDivider else AppPrimaryGreen,
          modifier = Modifier
            .fillMaxWidth()
            .testTag("promo_add_to_cart_${offer.id}")
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 7.dp)
          ) {
            Icon(
              imageVector = if (offer.isExpired) Icons.Filled.Schedule else Icons.Filled.AddShoppingCart,
              contentDescription = null,
              tint = if (offer.isExpired) AppTextSecondary else Color.White,
              modifier = Modifier.size(if (isNarrowCard) 13.dp else 14.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (offer.isExpired) "Terminée" else "Ajouter au panier",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = if (isNarrowCard) 10.5.sp else 11.5.sp,
              color = if (offer.isExpired) AppTextSecondary else Color.White,
              maxLines = 1,
              softWrap = false,
              overflow = TextOverflow.Ellipsis
            )
          }
        }
      }
    }
  }
}

/**
 * Composant 2 : Carte coupon disponible
 * - Code promo
 * - Condition
 * - Date d'expiration
 * - Bouton « Appliquer » et bouton « Copier »
 */
@Composable
fun PromoCouponCardComponent(
  coupon: PromoCouponItem,
  isUnseen: Boolean,
  isApplied: Boolean,
  onApplyClick: () -> Unit,
  onCopyClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = modifier
      .semantics(mergeDescendants = true) {
        contentDescription =
          "Coupon ${coupon.code}, ${coupon.discountHeadline}, ${coupon.conditionText}, ${coupon.expirationDateText}"
      }
      .testTag("promo_coupon_card_${coupon.id}")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Code en pointillés style ticket
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = AppHighlightBubble,
          modifier = Modifier.border(
            width = 1.dp,
            color = AppPrimaryGreen,
            shape = RoundedCornerShape(8.dp)
          )
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.LocalOffer,
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(12.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = coupon.code,
              fontFamily = FontFamily.Monospace,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 12.sp,
              color = AppPrimaryGreen,
              maxLines = 1,
              softWrap = false
            )
          }
        }

        Spacer(modifier = Modifier.width(6.dp))

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.End,
          modifier = Modifier.weight(1f, fill = false)
        ) {
          if (isUnseen) {
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = AppBadgeRed
            ) {
              Text(
                text = "Nouveau",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 9.sp,
                color = Color.White,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
              )
            }
            Spacer(modifier = Modifier.width(5.dp))
          }
          Text(
            text = coupon.expirationDateText,
            fontFamily = FontFamily.SansSerif,
            fontSize = 10.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = AppTextSecondary,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis
          )
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      Text(
        text = coupon.discountHeadline,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 13.5.sp,
        color = AppTextPrimary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )

      Spacer(modifier = Modifier.height(2.dp))

      Text(
        text = coupon.conditionText,
        fontFamily = FontFamily.SansSerif,
        fontSize = 11.5.sp,
        color = AppTextSecondary,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
      )

      Spacer(modifier = Modifier.height(10.dp))

      // Séparateur pointillé style coupon
      Canvas(
        modifier = Modifier
          .fillMaxWidth()
          .height(1.dp)
      ) {
        drawLine(
          color = Color(0xFFCBD5E1),
          start = Offset(0f, 0f),
          end = Offset(size.width, 0f),
          strokeWidth = 2f,
          pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Bouton « Copier »
        Surface(
          onClick = onCopyClick,
          shape = RoundedCornerShape(10.dp),
          color = AppSearchBarBg,
          modifier = Modifier
            .weight(1f)
            .testTag("coupon_copy_${coupon.id}")
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 7.dp, horizontal = 6.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.ContentCopy,
              contentDescription = null,
              tint = AppTextPrimary,
              modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Copier",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 11.5.sp,
              color = AppTextPrimary,
              maxLines = 1,
              softWrap = false
            )
          }
        }

        // Bouton « Appliquer »
        Surface(
          onClick = onApplyClick,
          shape = RoundedCornerShape(10.dp),
          color = if (isApplied) AppSecondaryTeal else AppPrimaryGreen,
          modifier = Modifier
            .weight(1.2f)
            .testTag("coupon_apply_${coupon.id}")
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 7.dp, horizontal = 6.dp)
          ) {
            Icon(
              imageVector = if (isApplied) Icons.Filled.Check else Icons.Filled.ConfirmationNumber,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = if (isApplied) "Appliqué" else "Appliquer",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 11.5.sp,
              color = Color.White,
              maxLines = 1,
              softWrap = false
            )
          }
        }
      }
    }
  }
}

/**
 * Carte horizontale pour la section « Bientôt terminées » (avec compte à rebours temps réel ou mention « Terminée »).
 */
@Composable
private fun EndingSoonHorizontalOfferRow(
  offer: PromoOfferProduct,
  isSeen: Boolean,
  isFavorite: Boolean,
  onCardClick: () -> Unit,
  onToggleFavorite: () -> Unit,
  onAddToCart: () -> Unit
) {
  val isDark = LocalServiColors.current.isDark
  val visualStyle = resolveProductVisualStyle(offer.marketplaceItem, isDark)
  val showNew = offer.isNewOffer && !isSeen && !offer.isExpired

  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (offer.isExpired) AppSearchBarBg.copy(alpha = 0.65f) else AppWhite
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = if (offer.isExpired) 0.dp else 2.dp),
    modifier = Modifier
      .fillMaxWidth()
      .alpha(if (offer.isExpired) 0.65f else 1f)
      .clickable(onClick = onCardClick)
      .semantics {
        contentDescription = if (offer.isExpired) {
          "${offer.title}, offre terminée"
        } else {
          "${offer.title}, remise moins ${offer.discountPercent} pour cent, prix actuel ${String.format("%.2f", offer.currentPriceUsd)} dollars au lieu de ${String.format("%.2f", offer.oldPriceUsd)} dollars, temps restant ${formatCountdownHms(offer.remainingSeconds)}"
        }
      }
      .testTag("ending_soon_row_${offer.id}")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Vignette à gauche
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(76.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(if (offer.isExpired) Color(0xFFD1D5DB).copy(alpha = 0.45f) else visualStyle.containerBg)
      ) {
        Icon(
          imageVector = visualStyle.icon,
          contentDescription = null,
          tint = if (offer.isExpired) AppTextSecondary else visualStyle.iconTint,
          modifier = Modifier.size(32.dp)
        )

        Surface(
          shape = RoundedCornerShape(6.dp),
          color = if (offer.isExpired) Color(0xFF6B7280) else AppBadgeRed,
          modifier = Modifier
            .align(Alignment.TopStart)
            .padding(4.dp)
        ) {
          Text(
            text = "-${offer.discountPercent} %",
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

      Spacer(modifier = Modifier.width(10.dp))

      // Détails au centre
      Column(modifier = Modifier.weight(1f)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier
              .weight(1f)
              .padding(end = 4.dp)
          ) {
            OfferCountdownBadgeComponent(
              remainingSeconds = offer.remainingSeconds,
              isExpired = offer.isExpired,
              compact = true
            )

            if (showNew) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = AppPrimaryGreen
              ) {
                Text(
                  text = "Nouveau",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 8.5.sp,
                  color = Color.White,
                  maxLines = 1,
                  softWrap = false,
                  modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                )
              }
            }

            if (!offer.isExpired && offer.lowStockCount != null && offer.lowStockCount > 0) {
              Text(
                text = "Plus que ${offer.lowStockCount}",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp,
                color = Color(0xFFEA580C),
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis
              )
            }
          }

          IconButton(
            onClick = onToggleFavorite,
            modifier = Modifier.size(26.dp)
          ) {
            Icon(
              imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
              contentDescription = if (isFavorite) "Retirer des favoris" else "Ajouter aux favoris",
              tint = if (isFavorite) AppBadgeRed else AppTextSecondary,
              modifier = Modifier.size(16.dp)
            )
          }
        }

        Spacer(modifier = Modifier.height(3.dp))

        Text(
          text = offer.title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.sp,
          color = AppTextPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Jauge de stock écoulé
        LinearProgressIndicator(
          progress = { offer.soldRatio },
          color = if (offer.isExpired) AppTextSecondary else AppBadgeRed,
          trackColor = AppSearchBarBg,
          modifier = Modifier
            .fillMaxWidth()
            .height(5.dp)
            .clip(RoundedCornerShape(50))
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier
              .weight(1f)
              .padding(end = 6.dp)
          ) {
            Text(
              text = "$${String.format("%.2f", offer.currentPriceUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 14.5.sp,
              color = if (offer.isExpired) AppTextSecondary else AppPrimaryGreen,
              maxLines = 1,
              softWrap = false
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
              text = "$${String.format("%.2f", offer.oldPriceUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.sp,
              color = AppTextSecondary,
              textDecoration = TextDecoration.LineThrough,
              maxLines = 1,
              softWrap = false,
              overflow = TextOverflow.Ellipsis
            )
          }

          Surface(
            onClick = { if (!offer.isExpired) onAddToCart() },
            shape = RoundedCornerShape(9.dp),
            color = if (offer.isExpired) AppSubtleDivider else AppPrimaryGreen
          ) {
            Text(
              text = if (offer.isExpired) "Terminée" else "Ajouter au panier",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 10.5.sp,
              color = if (offer.isExpired) AppTextSecondary else Color.White,
              maxLines = 1,
              softWrap = false,
              modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
            )
          }
        }
      }
    }
  }
}

/**
 * Contenu du panneau « Trier / Filtrer » (utilisé en ModalBottomSheet sur mobile et en barre latérale sur desktop).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OfferFilterAndSortPanelContent(
  selectedSortOption: OfferSortOption,
  onSelectSortOption: (OfferSortOption) -> Unit,
  selectedCategory: String,
  onSelectCategory: (String) -> Unit,
  selectedMinDiscount: Int,
  onSelectMinDiscount: (Int) -> Unit,
  selectedPriceRangeIndex: Int,
  onSelectPriceRangeIndex: (Int) -> Unit,
  selectedBrand: String,
  onSelectBrand: (String) -> Unit,
  onResetAll: () -> Unit,
  onApply: () -> Unit,
  isSidebarMode: Boolean
) {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .verticalScroll(rememberScrollState())
      .padding(horizontal = 16.dp, vertical = 12.dp)
      .testTag("offres_sort_filter_panel")
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Filled.FilterList,
          contentDescription = null,
          tint = AppPrimaryGreen
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = "Trier & Filtrer",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.5.sp,
          color = AppTextPrimary
        )
      }

      TextButton(onClick = onResetAll) {
        Text(
          text = "Réinitialiser",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 12.sp,
          color = AppBadgeRed
        )
      }
    }

    HorizontalDivider(color = AppSubtleDivider, modifier = Modifier.padding(vertical = 8.dp))

    // 1. Tri
    Text(
      text = "Trier par",
      fontFamily = FontFamily.SansSerif,
      fontWeight = FontWeight.Bold,
      fontSize = 13.sp,
      color = AppTextPrimary
    )
    Spacer(modifier = Modifier.height(6.dp))
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      OfferSortOption.entries.forEach { sortOpt ->
        val selected = selectedSortOption == sortOpt
        FilterOptionPill(
          text = sortOpt.label,
          selected = selected,
          onClick = { onSelectSortOption(sortOpt) }
        )
      }
    }

    Spacer(modifier = Modifier.height(14.dp))

    // 2. Catégorie
    Text(
      text = "Catégorie",
      fontFamily = FontFamily.SansSerif,
      fontWeight = FontWeight.Bold,
      fontSize = 13.sp,
      color = AppTextPrimary
    )
    Spacer(modifier = Modifier.height(6.dp))
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      ServiPlusOffresSampleData.allCategoriesFilter.forEach { cat ->
        FilterOptionPill(
          text = cat,
          selected = selectedCategory == cat,
          onClick = { onSelectCategory(cat) }
        )
      }
    }

    Spacer(modifier = Modifier.height(14.dp))

    // 3. Pourcentage de réduction
    Text(
      text = "Pourcentage de réduction",
      fontFamily = FontFamily.SansSerif,
      fontWeight = FontWeight.Bold,
      fontSize = 13.sp,
      color = AppTextPrimary
    )
    Spacer(modifier = Modifier.height(6.dp))
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      ServiPlusOffresSampleData.minDiscountOptions.forEach { disc ->
        val label = if (disc == 0) "Toutes remises" else "-$disc % et plus"
        FilterOptionPill(
          text = label,
          selected = selectedMinDiscount == disc,
          onClick = { onSelectMinDiscount(disc) }
        )
      }
    }

    Spacer(modifier = Modifier.height(14.dp))

    // 4. Fourchette de prix
    Text(
      text = "Fourchette de prix",
      fontFamily = FontFamily.SansSerif,
      fontWeight = FontWeight.Bold,
      fontSize = 13.sp,
      color = AppTextPrimary
    )
    Spacer(modifier = Modifier.height(6.dp))
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      ServiPlusOffresSampleData.priceRangeOptions.forEachIndexed { idx, (label, _) ->
        FilterOptionPill(
          text = label,
          selected = selectedPriceRangeIndex == idx,
          onClick = { onSelectPriceRangeIndex(idx) }
        )
      }
    }

    Spacer(modifier = Modifier.height(14.dp))

    // 5. Marque / Partenaire
    Text(
      text = "Marque / Partenaire à Goma",
      fontFamily = FontFamily.SansSerif,
      fontWeight = FontWeight.Bold,
      fontSize = 13.sp,
      color = AppTextPrimary
    )
    Spacer(modifier = Modifier.height(6.dp))
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      ServiPlusOffresSampleData.allBrandsFilter.forEach { brand ->
        FilterOptionPill(
          text = brand,
          selected = selectedBrand == brand,
          onClick = { onSelectBrand(brand) }
        )
      }
    }

    if (!isSidebarMode) {
      Spacer(modifier = Modifier.height(18.dp))
      Button(
        onClick = onApply,
        colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("offres_apply_filters_button")
      ) {
        Text(
          text = "Appliquer les filtres",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          color = Color.White,
          modifier = Modifier.padding(vertical = 4.dp)
        )
      }
      Spacer(modifier = Modifier.height(16.dp))
    }
  }
}

@Composable
private fun FilterOptionPill(
  text: String,
  selected: Boolean,
  onClick: () -> Unit
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(10.dp),
    color = if (selected) AppPrimaryGreen else AppSearchBarBg
  ) {
    Text(
      text = text,
      fontFamily = FontFamily.SansSerif,
      fontSize = 11.5.sp,
      fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
      color = if (selected) Color.White else AppTextPrimary,
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
    )
  }
}

/**
 * Bandeau récapitulatif des filtres actifs.
 */
@Composable
private fun ActiveOfferFiltersSummaryRow(
  searchQuery: String,
  selectedSort: OfferSortOption,
  selectedCategory: String,
  selectedMinDiscount: Int,
  selectedBrand: String,
  resultsCount: Int,
  onClearAll: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = AppHighlightBubble,
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp, vertical = 9.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = "$resultsCount offre(s) correspondant à vos critères",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 12.5.sp,
          color = AppTextPrimary
        )
        val details = buildList {
          if (searchQuery.isNotBlank()) add("« $searchQuery »")
          if (selectedSort != OfferSortOption.PERTINENCE) add(selectedSort.label)
          if (selectedCategory != "Toutes") add(selectedCategory)
          if (selectedMinDiscount > 0) add("-$selectedMinDiscount% min")
          if (selectedBrand != "Toutes") add(selectedBrand)
        }.joinToString(" • ")
        if (details.isNotEmpty()) {
          Text(
            text = details,
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            color = AppTextSecondary
          )
        }
      }

      Surface(
        onClick = onClearAll,
        shape = RoundedCornerShape(8.dp),
        color = AppPrimaryGreen
      ) {
        Text(
          text = "Effacer",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 11.sp,
          color = Color.White,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
      }
    }
  }
}

/**
 * État Vide adapté au filtre actif avec bouton « Voir les produits ».
 */
@Composable
private fun OffresEmptyStateView(
  activeChip: OfferFilterChipType,
  searchQuery: String,
  onResetFilters: () -> Unit,
  onViewAllProducts: () -> Unit
) {
  val emptyTitle = when {
    searchQuery.isNotBlank() -> "Aucune offre pour « $searchQuery »"
    activeChip == OfferFilterChipType.COUPONS -> "Aucun coupon pour le moment"
    activeChip == OfferFilterChipType.FLASH -> "Aucune vente Flash en cours pour ce filtre"
    activeChip == OfferFilterChipType.NOUVEAUTES -> "Aucune nouvelle offre non vue pour ce filtre"
    activeChip == OfferFilterChipType.BIENTOT_TERMINEES -> "Aucune offre sur le point d'expirer"
    else -> "Aucune promotion ne correspond à ces filtres"
  }

  Box(
    contentAlignment = Alignment.Center,
    modifier = Modifier
      .fillMaxSize()
      .padding(24.dp)
      .testTag("offres_empty_state_view")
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
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(AppHighlightBubble)
        ) {
          Icon(
            imageVector = Icons.Filled.LocalOffer,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(30.dp)
          )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = emptyTitle,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.sp,
          color = AppTextPrimary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
          text = "Explorez l'ensemble du catalogue ServiPlus à Goma ou réinitialisez vos filtres pour retrouver toutes les remises.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.5.sp,
          color = AppTextSecondary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedButton(
            onClick = onResetFilters,
            shape = RoundedCornerShape(10.dp)
          ) {
            Text(
              text = "Tous les filtres",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              color = AppTextPrimary
            )
          }

          Button(
            onClick = onViewAllProducts,
            colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.testTag("offres_empty_view_products_button")
          ) {
            Text(
              text = "Voir les produits",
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

/**
 * État Chargement : squelettes de cartes animés (shimmer).
 */
@Composable
private fun OffresLoadingSkeletonsView() {
  val shimmerBrush = rememberServiSkeletonBrush()

  LazyColumn(
    contentPadding = PaddingValues(12.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("offres_loading_skeletons_view")
  ) {
    item {
      Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        repeat(2) {
          Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = AppWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier.weight(1f)
          ) {
            Column(modifier = Modifier.padding(10.dp)) {
              Box(
                modifier = Modifier
                  .fillMaxWidth()
                  .height(100.dp)
                  .clip(RoundedCornerShape(10.dp))
                  .background(shimmerBrush)
              )
              Spacer(modifier = Modifier.height(10.dp))
              Box(
                modifier = Modifier
                  .fillMaxWidth(0.75f)
                  .height(14.dp)
                  .clip(RoundedCornerShape(4.dp))
                  .background(shimmerBrush)
              )
              Spacer(modifier = Modifier.height(6.dp))
              Box(
                modifier = Modifier
                  .fillMaxWidth(0.50f)
                  .height(14.dp)
                  .clip(RoundedCornerShape(4.dp))
                  .background(shimmerBrush)
              )
              Spacer(modifier = Modifier.height(10.dp))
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

    items(3) {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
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
              .size(72.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(shimmerBrush)
          )
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Box(
              modifier = Modifier
                .fillMaxWidth(0.65f)
                .height(15.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(shimmerBrush)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Box(
              modifier = Modifier
                .fillMaxWidth(0.45f)
                .height(12.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(shimmerBrush)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Box(
              modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(26.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(shimmerBrush)
            )
          }
        }
      }
    }
  }
}

/**
 * État Erreur / Hors ligne avec bouton « Réessayer ».
 */
@Composable
private fun OffresOfflineErrorView(
  onRetry: () -> Unit
) {
  Box(
    contentAlignment = Alignment.Center,
    modifier = Modifier
      .fillMaxSize()
      .padding(24.dp)
      .testTag("offres_offline_error_view")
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
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(Color(0xFFFEE2E2))
        ) {
          Icon(
            imageVector = Icons.Filled.CloudOff,
            contentDescription = null,
            tint = AppBadgeRed,
            modifier = Modifier.size(30.dp)
          )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = "Connexion interrompue / Hors ligne",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.sp,
          color = AppTextPrimary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
          text = "Impossible d'actualiser les offres Flash et les coupons en direct à Goma. Vérifiez votre connexion réseau puis réessayez.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.5.sp,
          color = AppTextSecondary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
          onClick = onRetry,
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.testTag("offres_error_retry_button")
        ) {
          Icon(
            imageVector = Icons.Filled.Refresh,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "Réessayer",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }
    }
  }
}

/**
 * Livrable : Spécifications interactives des 4 composants clés (Carte produit, Carte coupon, Puce de filtre, Compte à rebours).
 */
@Composable
private fun OffresComponentSpecificationsView(
  sampleOffer: PromoOfferProduct,
  sampleCoupon: PromoCouponItem,
  isFavorite: Boolean,
  onToggleFavorite: () -> Unit,
  onAddToCart: () -> Unit,
  onBackToDefault: () -> Unit
) {
  LazyColumn(
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 116.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("offres_component_specs_view")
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
              text = "Spécifications des composants • Fenêtre Offres",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 14.5.sp,
              color = AppTextPrimary
            )
            Text(
              text = "Anatomie UI, états et règles d'accessibilité TalkBack",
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
              text = "Voir la maquette",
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

    // Spec 1 : Carte produit en promo
    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = "1. Carte produit en promo",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppTextPrimary
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "• Image métier + Badge remise (-30 %) + Signal « Nouveau » (sans cloche, disparaît après consultation)\n• Indicateur de stock faible (« Plus que 3 ») + Icône Favori\n• Prix actuel + Ancien prix barré (annoncés explicitement aux lecteurs d'écran)\n• Variante « Offre expirée » : carte grisée avec mention « Terminée »",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppTextSecondary
          )
          Spacer(modifier = Modifier.height(10.dp))
          Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            PromoProductCardComponent(
              offer = sampleOffer,
              isSeen = false,
              isFavorite = isFavorite,
              onCardClick = {},
              onToggleFavorite = onToggleFavorite,
              onAddToCart = onAddToCart,
              modifier = Modifier.weight(1f)
            )
            PromoProductCardComponent(
              offer = sampleOffer.copy(
                id = "spec_expired",
                isExpired = true,
                remainingSeconds = 0L
              ),
              isSeen = true,
              isFavorite = false,
              onCardClick = {},
              onToggleFavorite = {},
              onAddToCart = {},
              modifier = Modifier.weight(1f)
            )
          }
        }
      }
    }

    // Spec 2 : Carte coupon
    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = "2. Carte coupon",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppTextPrimary
          )
          Spacer(modifier = Modifier.height(4.dp))
          Text(
            text = "• Code encadré en police Monospace + Date d'expiration + Condition d'éligibilité\n• Actions : « Copier » (presse-papiers) et « Appliquer » (activation directe au panier)",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppTextSecondary
          )
          Spacer(modifier = Modifier.height(10.dp))
          PromoCouponCardComponent(
            coupon = sampleCoupon,
            isUnseen = true,
            isApplied = false,
            onApplyClick = {},
            onCopyClick = {},
            modifier = Modifier.fillMaxWidth()
          )
        }
      }
    }

    // Spec 3 & 4 : Puce de filtre & Compte à rebours
    item {
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Text(
            text = "3. Puce de filtre & 4. Compte à rebours",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppTextPrimary
          )
          Spacer(modifier = Modifier.height(6.dp))
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OfferFilterChipComponent(
              chip = OfferFilterChipType.TOUTES,
              selected = true,
              hasUnseenSignal = false,
              onClick = {}
            )
            OfferFilterChipComponent(
              chip = OfferFilterChipType.FLASH,
              selected = false,
              hasUnseenSignal = true,
              onClick = {}
            )
          }
          Spacer(modifier = Modifier.height(10.dp))
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OfferCountdownBadgeComponent(remainingSeconds = 5240L)
            OfferCountdownBadgeComponent(remainingSeconds = 1120L)
            OfferCountdownBadgeComponent(remainingSeconds = 0L, isExpired = true)
          }
        }
      }
    }
  }
}

/**
 * Pied de page avec chargement progressif des offres supplémentaires.
 */
@Composable
private fun OffresProgressiveFooterCard(
  displayedCount: Int,
  canLoadMore: Boolean,
  isLoadingMore: Boolean,
  onLoadMore: () -> Unit,
  onOpenSpecs: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("offres_progressive_footer")
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
    ) {
      Text(
        text = "$displayedCount offres en promotion affichées à Goma",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp,
        color = AppTextPrimary
      )
      Spacer(modifier = Modifier.height(8.dp))
      Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        if (canLoadMore) {
          Surface(
            onClick = onLoadMore,
            shape = RoundedCornerShape(50),
            color = AppPrimaryGreen,
            modifier = Modifier.testTag("offres_load_more_button")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
              if (isLoadingMore) {
                CircularProgressIndicator(
                  color = Color.White,
                  strokeWidth = 2.dp,
                  modifier = Modifier.size(14.dp)
                )
              } else {
                Icon(
                  imageVector = Icons.Filled.Refresh,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(14.dp)
                )
              }
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = if (isLoadingMore) "Chargement..." else "Charger plus d'offres",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = Color.White
              )
            }
          }
        }

        Surface(
          onClick = onOpenSpecs,
          shape = RoundedCornerShape(50),
          color = AppSearchBarBg
        ) {
          Text(
            text = "Specs Composants",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = AppTextPrimary,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
          )
        }
      }
    }
  }
}

/**
 * Fiche produit / page détaillée de l'offre ouverte lorsqu'on tape sur une carte.
 */
@Composable
private fun OfferProductDetailDialog(
  offer: PromoOfferProduct,
  isFavorite: Boolean,
  onToggleFavorite: () -> Unit,
  onAddToCart: () -> Unit,
  onDismiss: () -> Unit
) {
  val isDark = LocalServiColors.current.isDark
  val visualStyle = resolveProductVisualStyle(offer.marketplaceItem, isDark)

  AlertDialog(
    onDismissRequest = onDismiss,
    containerColor = AppWhite,
    title = {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = if (offer.isExpired) Color(0xFF6B7280) else AppBadgeRed
        ) {
          Text(
            text = if (offer.isExpired) "Offre Terminée" else "Remise -${offer.discountPercent} %",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 12.sp,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
          )
        }

        OfferCountdownBadgeComponent(
          remainingSeconds = offer.remainingSeconds,
          isExpired = offer.isExpired,
          compact = false
        )
      }
    },
    text = {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(visualStyle.containerBg)
        ) {
          Icon(
            imageVector = visualStyle.icon,
            contentDescription = null,
            tint = visualStyle.iconTint,
            modifier = Modifier.size(54.dp)
          )
        }

        Text(
          text = offer.title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.5.sp,
          color = AppTextPrimary
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.Verified,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(15.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = "${offer.brand} • ${offer.neighborhood}",
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = AppTextSecondary
          )
          Spacer(modifier = Modifier.width(8.dp))
          Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(14.dp)
          )
          Text(
            text = " ${offer.rating}",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = AppTextPrimary
          )
        }

        Text(
          text = offer.description,
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.5.sp,
          color = AppTextSecondary
        )

        Row(
          verticalAlignment = Alignment.Bottom,
          horizontalArrangement = Arrangement.SpaceBetween,
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(verticalAlignment = Alignment.Bottom) {
            Text(
              text = "$${String.format("%.2f", offer.currentPriceUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 20.sp,
              color = AppPrimaryGreen
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "$${String.format("%.2f", offer.oldPriceUsd)}",
              fontFamily = FontFamily.SansSerif,
              fontSize = 13.5.sp,
              color = AppTextSecondary,
              textDecoration = TextDecoration.LineThrough
            )
          }

          if (!offer.isExpired && offer.lowStockCount != null && offer.lowStockCount > 0) {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = Color(0xFFFFF7ED)
            ) {
              Text(
                text = "Plus que ${offer.lowStockCount} en stock",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                color = Color(0xFFEA580C),
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
          }
        }
      }
    },
    dismissButton = {
      TextButton(onClick = onToggleFavorite) {
        Icon(
          imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
          contentDescription = null,
          tint = if (isFavorite) AppBadgeRed else AppTextPrimary,
          modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
          text = if (isFavorite) "Favori" else "Ajouter favori",
          color = AppTextPrimary,
          fontWeight = FontWeight.Bold
        )
      }
    },
    confirmButton = {
      Button(
        onClick = {
          if (!offer.isExpired) onAddToCart() else onDismiss()
        },
        colors = ButtonDefaults.buttonColors(
          containerColor = if (offer.isExpired) AppSubtleDivider else AppPrimaryGreen
        )
      ) {
        Text(
          text = if (offer.isExpired) "Fermer" else "Ajouter au panier",
          color = if (offer.isExpired) AppTextSecondary else Color.White,
          fontWeight = FontWeight.Bold
        )
      }
    }
  )
}
