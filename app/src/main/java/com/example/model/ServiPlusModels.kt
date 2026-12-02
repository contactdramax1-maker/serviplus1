package com.example.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Carpenter
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.ElectricalServices
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Plumbing
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.SolarPower
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class ServiPlusTab(
  val route: String,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
  val pageSubtitle: String
) {
  ACCUEIL(
    route = "accueil",
    label = "Accueil",
    selectedIcon = Icons.Filled.Home,
    unselectedIcon = Icons.Outlined.Home,
    testTag = "nav_accueil",
    pageSubtitle = "Services & produits populaires à Goma"
  ),
  CATEGORIE(
    route = "categorie",
    label = "Catégorie",
    selectedIcon = Icons.Outlined.Category,
    unselectedIcon = Icons.Outlined.Category,
    testTag = "nav_categorie",
    pageSubtitle = "Explorez les rayons et métiers du Nord-Kivu"
  ),
  PANIER(
    route = "panier",
    label = "Panier",
    selectedIcon = Icons.Filled.ShoppingCart,
    unselectedIcon = Icons.Outlined.ShoppingCart,
    testTag = "nav_panier_central",
    pageSubtitle = "Votre panier d'achats et réservations ServiPlus"
  ),
  OFFRES(
    route = "offres",
    label = "Offres",
    selectedIcon = Icons.Filled.CardGiftcard,
    unselectedIcon = Icons.Outlined.CardGiftcard,
    testTag = "nav_offres",
    pageSubtitle = "Promotions flash et réductions à Goma"
  ),
  PROFIL(
    route = "profil",
    label = "Profil",
    selectedIcon = Icons.Filled.Person,
    unselectedIcon = Icons.Outlined.Person,
    testTag = "nav_profil",
    pageSubtitle = "Compte client, adresses à Goma et paramètres"
  )
}

data class GomaDistrict(
  val name: String,
  val commune: String,
  val deliveryEta: String
)

data class ServiceCategoryItem(
  val id: String,
  val name: String,
  val countLabel: String,
  val icon: ImageVector
)

data class MarketplaceItem(
  val id: String,
  val title: String,
  val category: String,
  val neighborhood: String,
  val priceUsd: Double,
  val oldPriceUsd: Double? = null,
  val rating: Double,
  val badge: String? = null
)

/**
 * Style visuel authentique (icône + vraie couleur métier + fond doux adapté au thème clair/sombre)
 * pour chaque produit, service et catégorie.
 */
data class ProductIconVisualStyle(
  val icon: ImageVector,
  val iconTint: Color,
  val containerBg: Color
)

fun resolveProductVisualStyle(item: MarketplaceItem, isDark: Boolean): ProductIconVisualStyle {
  return when {
    item.id == "item_1" || item.title.contains("Solaire", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.SolarPower,
      iconTint = Color(0xFFF59E0B), // Jaune-Or Solaire authentique
      containerBg = if (isDark) Color(0xFF382A12) else Color(0xFFFEF3C7)
    )
    item.id == "item_2" || item.title.contains("Fraîcheur", ignoreCase = true) || item.title.contains("Légumes", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.ShoppingBag,
      iconTint = Color(0xFF16A34A), // Vert Nature / Bio Frais
      containerBg = if (isDark) Color(0xFF143323) else Color(0xFFDCFCE7)
    )
    item.id == "item_3" || item.title.contains("Groupe Électrogène", ignoreCase = true) || item.category.contains("Moteur", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.Build,
      iconTint = Color(0xFF2563EB), // Bleu Acier Mécanique / Outillage
      containerBg = if (isDark) Color(0xFF172B4D) else Color(0xFFDBEAFE)
    )
    item.id == "item_4" || item.title.contains("Café", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.LocalCafe,
      iconTint = Color(0xFFB45309), // Brun Café Arabica Torréfié
      containerBg = if (isDark) Color(0xFF362312) else Color(0xFFFEF3C7)
    )
    item.id == "item_5" || item.title.contains("Plomberie", ignoreCase = true) || item.title.contains("Eau", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.Plumbing,
      iconTint = Color(0xFF0284C7), // Bleu Eau / Sanitaire
      containerBg = if (isDark) Color(0xFF102F47) else Color(0xFFE0F2FE)
    )
    item.id == "item_6" || item.title.contains("Livraison", ignoreCase = true) && !item.title.contains("Gaz", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.DirectionsCar,
      iconTint = Color(0xFFEA580C), // Orange Express Transport
      containerBg = if (isDark) Color(0xFF3D2214) else Color(0xFFFFEDD5)
    )
    item.id == "item_7" || item.title.contains("Tilapia", ignoreCase = true) || item.category.contains("Restauration", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.Restaurant,
      iconTint = Color(0xFFE11D48), // Rouge-Corail Gastronomie / Grill
      containerBg = if (isDark) Color(0xFF3B1825) else Color(0xFFFFE4E6)
    )
    item.id == "item_extra_8" || item.title.contains("Menuiserie", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.Carpenter,
      iconTint = Color(0xFFD97706), // Brun-Ambre Bois Massif
      containerBg = if (isDark) Color(0xFF382611) else Color(0xFFFEF3C7)
    )
    item.id == "item_extra_9" || item.title.contains("Gaz", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.LocalFireDepartment,
      iconTint = Color(0xFF0284C7), // Flamme Bleue Gaz Domestique
      containerBg = if (isDark) Color(0xFF102F47) else Color(0xFFE0F2FE)
    )
    else -> resolveCategoryVisualStyle(item.category, isDark)
  }
}

fun resolveCategoryVisualStyle(key: String, isDark: Boolean): ProductIconVisualStyle {
  return when {
    key.contains("cat_1") || key.contains("Solaire", ignoreCase = true) || key.contains("Électricité", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.ElectricalServices,
      iconTint = Color(0xFFF59E0B), // Jaune-Ambre Énergie & Solaire
      containerBg = if (isDark) Color(0xFF382A12) else Color(0xFFFEF3C7)
    )
    key.contains("cat_2") || key.contains("Supermarché", ignoreCase = true) || key.contains("Vivres", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.ShoppingBag,
      iconTint = Color(0xFF16A34A), // Vert Vivres & Produits Frais
      containerBg = if (isDark) Color(0xFF143323) else Color(0xFFDCFCE7)
    )
    key.contains("cat_3") || key.contains("Plomberie", ignoreCase = true) || key.contains("Maison", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.HomeRepairService,
      iconTint = Color(0xFF0284C7), // Bleu Eau & Plomberie
      containerBg = if (isDark) Color(0xFF102F47) else Color(0xFFE0F2FE)
    )
    key.contains("cat_4") || key.contains("Livraison", ignoreCase = true) || key.contains("Transport", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.DirectionsCar,
      iconTint = Color(0xFFEA580C), // Orange Transport & Express
      containerBg = if (isDark) Color(0xFF3D2214) else Color(0xFFFFEDD5)
    )
    key.contains("cat_5") || key.contains("Restauration", ignoreCase = true) || key.contains("Lac", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.Restaurant,
      iconTint = Color(0xFFE11D48), // Rouge-Corail Restaurant & Grill
      containerBg = if (isDark) Color(0xFF3B1825) else Color(0xFFFFE4E6)
    )
    key.contains("cat_6") || key.contains("Beauté", ignoreCase = true) || key.contains("Spa", ignoreCase = true) -> ProductIconVisualStyle(
      icon = Icons.Filled.Spa,
      iconTint = Color(0xFF9333EA), // Violet-Orchidée Bien-être & Spa
      containerBg = if (isDark) Color(0xFF2E1A47) else Color(0xFFF3E8FF)
    )
    else -> ProductIconVisualStyle(
      icon = Icons.Filled.Build,
      iconTint = Color(0xFF2563EB), // Bleu Acier Dépannage & Moteur
      containerBg = if (isDark) Color(0xFF172B4D) else Color(0xFFDBEAFE)
    )
  }
}

data class NotificationEntry(
  val id: String,
  val title: String,
  val body: String,
  val timeAgo: String,
  val unread: Boolean = true
)

data class ChatPreviewEntry(
  val id: String,
  val senderName: String,
  val role: String,
  val lastMessage: String,
  val timeAgo: String,
  val unreadCount: Int,
  val isOutgoing: Boolean = false,
  val isUnanswered: Boolean = false,
  val initials: String = "",
  val outgoingStatus: String = "read" // "sent" (envoyé), "delivered" (remis), "read" (lu)
)

data class ServiPlusStoryItem(
  val id: String,
  val authorName: String,
  val initials: String,
  val neighborhood: String,
  val statusTitle: String,
  val statusSubtitle: String,
  val timeAgo: String,
  val badgeText: String? = null,
  val icon: ImageVector,
  val isOwnStory: Boolean = false,
  val isUnseen: Boolean = true
)

object ServiPlusSampleData {
  val stories by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
    ServiPlusStoryItem(
      id = "story_own",
      authorName = "Mon statut",
      initials = "SP",
      neighborhood = "Goma",
      statusTitle = "Partagez une offre ou un besoin à Goma",
      statusSubtitle = "Publiez une photo ou une annonce visible 24h par les prestataires et clients du Nord-Kivu.",
      timeAgo = "Ajouter un statut",
      badgeText = null,
      icon = Icons.Filled.Person,
      isOwnStory = true,
      isUnseen = false
    ),
    ServiPlusStoryItem(
      id = "story_1",
      authorName = "Kivu Solaire",
      initials = "KS",
      neighborhood = "Himbi, Goma",
      statusTitle = "Arrivage Kits Solaires Hybrides 500W & 1000W",
      statusSubtitle = "Installation express aujourd'hui dans tout Goma avec garantie 2 ans (-19% sur les kits complets).",
      timeAgo = "Il y a 8 min",
      badgeText = "-19%",
      icon = Icons.Filled.ElectricalServices,
      isOwnStory = false,
      isUnseen = true
    ),
    ServiPlusStoryItem(
      id = "story_2",
      authorName = "Virunga Bio",
      initials = "VB",
      neighborhood = "Birere, Goma",
      statusTitle = "Récolte fraîche du matin & Café Arabica Kivu",
      statusSubtitle = "Paniers de légumes bio de Rutshuru, fraises et café fraîchement torréfié disponibles en livraison.",
      timeAgo = "Il y a 19 min",
      badgeText = "Frais",
      icon = Icons.Filled.ShoppingBag,
      isOwnStory = false,
      isUnseen = true
    ),
    ServiPlusStoryItem(
      id = "story_3",
      authorName = "Goma Express",
      initials = "GE",
      neighborhood = "Les Volcans",
      statusTitle = "Livraison moto & auto en 15 min à Goma",
      statusSubtitle = "Nos livreurs sont actifs à Himbi, Katindo, Les Volcans, Birere, Majengo et Ndosho.",
      timeAgo = "Il y a 32 min",
      badgeText = "15 min",
      icon = Icons.Filled.DirectionsCar,
      isOwnStory = false,
      isUnseen = true
    ),
    ServiPlusStoryItem(
      id = "story_4",
      authorName = "Lac Kivu Grill",
      initials = "LK",
      neighborhood = "Bord du Lac",
      statusTitle = "Menu Midi : Tilapia Braisé du Lac Kivu",
      statusSubtitle = "Servi chaud avec bananes plantains, sambaza croustillants et jus naturel passion.",
      timeAgo = "Il y a 45 min",
      badgeText = "Chaud",
      icon = Icons.Filled.Restaurant,
      isOwnStory = false,
      isUnseen = true
    ),
    ServiPlusStoryItem(
      id = "story_5",
      authorName = "Pro Plomberie",
      initials = "PP",
      neighborhood = "Katindo, Goma",
      statusTitle = "Dépannage fuite & pose citerne 1000L",
      statusSubtitle = "Équipe d'intervention rapide disponible 7j/7 pour maisons et bureaux à Goma.",
      timeAgo = "Il y a 1 h",
      badgeText = "Dispo",
      icon = Icons.Filled.HomeRepairService,
      isOwnStory = false,
      isUnseen = false
    ),
    ServiPlusStoryItem(
      id = "story_6",
      authorName = "Kivu Spa",
      initials = "KP",
      neighborhood = "Himbi, Goma",
      statusTitle = "Soins visage & massage relaxant -15%",
      statusSubtitle = "Réservez votre séance bien-être directement depuis ServiPlus Goma.",
      timeAgo = "Il y a 2 h",
      badgeText = "-15%",
      icon = Icons.Filled.Spa,
      isOwnStory = false,
      isUnseen = false
    )
  )
  }

  val gomaDistricts by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
      GomaDistrict("Goma, Nord-Kivu", "Centre-Ville • Himbi", "15–25 min"),
      GomaDistrict("Les Volcans, Goma", "Commune de Goma", "10–20 min"),
      GomaDistrict("Katindo, Goma", "Commune de Goma", "15–30 min"),
      GomaDistrict("Birere / Mikeno, Goma", "Quartier Commercial", "10–20 min"),
      GomaDistrict("Majengo, Goma", "Commune de Karisimbi", "25–35 min"),
      GomaDistrict("Ndosho, Goma", "Commune de Karisimbi", "30–40 min")
    )
  }

  val categories by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
      ServiceCategoryItem("cat_1", "Électricité & Solaire", "48 pros à Goma", Icons.Filled.ElectricalServices),
      ServiceCategoryItem("cat_2", "Supermarché & Vivres", "120+ articles", Icons.Filled.ShoppingBag),
      ServiceCategoryItem("cat_3", "Plomberie & Maison", "35 techniciens", Icons.Filled.HomeRepairService),
      ServiceCategoryItem("cat_4", "Livraison & Transport", "Goma Express", Icons.Filled.DirectionsCar),
      ServiceCategoryItem("cat_5", "Restauration & Lac", "32 restaurants", Icons.Filled.Restaurant),
      ServiceCategoryItem("cat_6", "Beauté & Bien-être", "24 salons", Icons.Filled.Spa),
      ServiceCategoryItem("cat_7", "Dépannage & Moteur", "19 ateliers", Icons.Filled.Build)
    )
  }

  val marketplaceItems by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
    MarketplaceItem(
      id = "item_1",
      title = "Kit Solaire Hybride 500W + Installation",
      category = "Électricité & Solaire",
      neighborhood = "Himbi, Goma",
      priceUsd = 145.0,
      oldPriceUsd = 180.0,
      rating = 4.9,
      badge = "-19%"
    ),
    MarketplaceItem(
      id = "item_2",
      title = "Panier Fraîcheur du Kivu (Légumes & Fruits)",
      category = "Supermarché & Vivres",
      neighborhood = "Marché Birere, Goma",
      priceUsd = 18.5,
      oldPriceUsd = 24.0,
      rating = 4.8,
      badge = "Populaire"
    ),
    MarketplaceItem(
      id = "item_3",
      title = "Maintenance Groupe Électrogène & Inverseur",
      category = "Dépannage & Moteur",
      neighborhood = "Les Volcans, Goma",
      priceUsd = 25.0,
      oldPriceUsd = null,
      rating = 4.7,
      badge = "Express 30m"
    ),
    MarketplaceItem(
      id = "item_4",
      title = "Café Arabica Pur Kivu Torréfié (Lot 1kg)",
      category = "Supermarché & Vivres",
      neighborhood = "Katindo, Goma",
      priceUsd = 12.0,
      oldPriceUsd = 16.0,
      rating = 5.0,
      badge = "-25%"
    ),
    MarketplaceItem(
      id = "item_5",
      title = "Plomberie Sanitaire & Réservoir d'Eau 1000L",
      category = "Plomberie & Maison",
      neighborhood = "Majengo, Goma",
      priceUsd = 35.0,
      oldPriceUsd = 45.0,
      rating = 4.8,
      badge = "Garanti"
    ),
    MarketplaceItem(
      id = "item_6",
      title = "Livraison Express Colis & Courses Goma",
      category = "Livraison & Transport",
      neighborhood = "Rond-Point Signers, Goma",
      priceUsd = 5.0,
      oldPriceUsd = null,
      rating = 4.9,
      badge = "15 min"
    ),
    MarketplaceItem(
      id = "item_7",
      title = "Poisson Tilapia Braisé du Lac Kivu + Accompagnement",
      category = "Restauration & Lac",
      neighborhood = "Bord du Lac, Goma",
      priceUsd = 14.0,
      oldPriceUsd = 18.0,
      rating = 4.9,
      badge = "Chaud"
    )
  )
  }

  val extraMarketplaceItems by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
      MarketplaceItem(
        id = "item_extra_8",
        title = "Menuiserie Sur Mesure & Réparation Portes Bois",
        category = "Plomberie & Maison",
        neighborhood = "Mabanga Sud, Goma",
        priceUsd = 65.00,
        oldPriceUsd = 80.00,
        rating = 4.8,
        badge = "Nouveau"
      ),
      MarketplaceItem(
        id = "item_extra_9",
        title = "Livraison Gaz Domestique 12kg + Installation",
        category = "Électricité & Solaire",
        neighborhood = "Katoyi, Goma",
        priceUsd = 22.00,
        oldPriceUsd = null,
        rating = 4.9,
        badge = "Rapide"
      ),
      MarketplaceItem(
        id = "item_extra_10",
        title = "Smartphone 5G 128Go + Garantie Goma Tech",
        category = "Supermarché & Vivres",
        neighborhood = "Centre-Ville, Goma",
        priceUsd = 165.00,
        oldPriceUsd = 195.00,
        rating = 4.9,
        badge = "Garanti"
      ),
      MarketplaceItem(
        id = "item_extra_11",
        title = "Robe Africaine Chic sur Mesure & Couture Kivu",
        category = "Beauté & Bien-être",
        neighborhood = "Les Volcans, Goma",
        priceUsd = 28.00,
        oldPriceUsd = 35.00,
        rating = 4.9,
        badge = "Mode"
      )
    )
  }

  val allMarketplaceItems: List<MarketplaceItem> by lazy(LazyThreadSafetyMode.NONE) {
    marketplaceItems + extraMarketplaceItems
  }

  /**
   * 10 suggestions courtes et naturelles (mélange de produits et de services)
   * qui défilent automatiquement une par une dans le placeholder de la barre de recherche.
   */
  val animatedSearchPlaceholders = listOf(
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher un téléphone",
      searchKeyword = "Téléphone"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher un plombier",
      searchKeyword = "Plomberie"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher une robe",
      searchKeyword = "Robe"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher un kit solaire",
      searchKeyword = "Solaire"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher un livreur express",
      searchKeyword = "Livraison"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher un tilapia braisé",
      searchKeyword = "Tilapia"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher du café du Kivu",
      searchKeyword = "Café"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher un groupe électrogène",
      searchKeyword = "Groupe Électrogène"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher un menuisier",
      searchKeyword = "Menuiserie"
    ),
    AnimatedSearchPlaceholderEntry(
      placeholderText = "Rechercher du gaz domestique",
      searchKeyword = "Gaz"
    )
  )

  val trendingQuickKeywords = listOf(
    "Téléphone",
    "Plomberie",
    "Robe",
    "Solaire 500W",
    "Livraison 15 min",
    "Tilapia Braisé",
    "Café Kivu",
    "Groupe Électrogène",
    "Gaz 12kg"
  )

  val trendingSuggestions by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
    TrendingServiceSuggestion(
      id = "trend_solaire",
      title = "Kit Solaire Hybride 500W + Installation",
      searchKeyword = "Solaire",
      category = "Électricité & Solaire",
      neighborhood = "Himbi, Goma",
      trendBadge = "🔥 #1 Tendance à Goma",
      demandCountLabel = "68 demandes aujourd'hui",
      activeRequestsCount = 68,
      priceUsd = 145.0,
      rating = 4.9,
      keywords = listOf("solaire", "panneau", "batterie", "inverseur", "courant", "electricite", "energie", "500w", "himbi", "kivu solaire"),
      marketplaceItemId = "item_1"
    ),
    TrendingServiceSuggestion(
      id = "trend_livraison",
      title = "Livraison Express Colis & Courses Goma",
      searchKeyword = "Livraison",
      category = "Livraison & Transport",
      neighborhood = "Rond-Point Signers, Goma",
      trendBadge = "⚡ Express 15 min",
      demandCountLabel = "54 courses en cours",
      activeRequestsCount = 54,
      priceUsd = 5.0,
      rating = 4.9,
      keywords = listOf("livraison", "colis", "courses", "transport", "moto", "express", "signers", "volcans", "coursier"),
      marketplaceItemId = "item_6"
    ),
    TrendingServiceSuggestion(
      id = "trend_panier_bio",
      title = "Panier Fraîcheur du Kivu (Légumes & Fruits)",
      searchKeyword = "Panier Fraîcheur",
      category = "Supermarché & Vivres",
      neighborhood = "Marché Birere, Goma",
      trendBadge = "🌿 Récolte du matin",
      demandCountLabel = "49 commandes ce matin",
      activeRequestsCount = 49,
      priceUsd = 18.5,
      rating = 4.8,
      keywords = listOf("panier", "fraicheur", "legumes", "fruits", "bio", "vivres", "supermarche", "birere", "alimentation", "marche"),
      marketplaceItemId = "item_2"
    ),
    TrendingServiceSuggestion(
      id = "trend_tilapia",
      title = "Poisson Tilapia Braisé du Lac Kivu + Accompagnement",
      searchKeyword = "Tilapia",
      category = "Restauration & Lac",
      neighborhood = "Bord du Lac, Goma",
      trendBadge = "🍽️ Top Midi & Soir",
      demandCountLabel = "43 commandes à Goma",
      activeRequestsCount = 43,
      priceUsd = 14.0,
      rating = 4.9,
      keywords = listOf("tilapia", "poisson", "braise", "restaurant", "repas", "lac kivu", "grill", "sambaza", "manger", "cuisine"),
      marketplaceItemId = "item_7"
    ),
    TrendingServiceSuggestion(
      id = "trend_groupe",
      title = "Maintenance Groupe Électrogène & Inverseur",
      searchKeyword = "Groupe Électrogène",
      category = "Dépannage & Moteur",
      neighborhood = "Les Volcans, Goma",
      trendBadge = "🔧 Intervention 30 min",
      demandCountLabel = "38 dépannages actifs",
      activeRequestsCount = 38,
      priceUsd = 25.0,
      rating = 4.7,
      keywords = listOf("groupe", "electrogene", "moteur", "depannage", "inverseur", "maintenance", "reparation", "mecanicien", "volcans"),
      marketplaceItemId = "item_3"
    ),
    TrendingServiceSuggestion(
      id = "trend_plomberie",
      title = "Plomberie Sanitaire & Réservoir d'Eau 1000L",
      searchKeyword = "Plomberie",
      category = "Plomberie & Maison",
      neighborhood = "Majengo, Goma",
      trendBadge = "💧 Dispo 7j/7",
      demandCountLabel = "34 interventions à Goma",
      activeRequestsCount = 34,
      priceUsd = 35.0,
      rating = 4.8,
      keywords = listOf("plomberie", "plombier", "eau", "reservoir", "citerne", "tank", "fuite", "sanitaire", "robinet", "majengo", "katindo", "tuyau"),
      marketplaceItemId = "item_5"
    ),
    TrendingServiceSuggestion(
      id = "trend_telephone",
      title = "Smartphone 5G 128Go + Garantie Goma Tech",
      searchKeyword = "Téléphone",
      category = "Supermarché & Vivres",
      neighborhood = "Centre-Ville, Goma",
      trendBadge = "📱 Top Produit Goma",
      demandCountLabel = "46 recherches aujourd'hui",
      activeRequestsCount = 46,
      priceUsd = 165.0,
      rating = 4.9,
      keywords = listOf("telephone", "smartphone", "portable", "android", "iphone", "ecran", "reparation telephone", "tech", "goma"),
      marketplaceItemId = "item_extra_10"
    ),
    TrendingServiceSuggestion(
      id = "trend_robe",
      title = "Robe Africaine Chic sur Mesure & Couture Kivu",
      searchKeyword = "Robe",
      category = "Beauté & Bien-être",
      neighborhood = "Les Volcans, Goma",
      trendBadge = "👗 Mode & Couture",
      demandCountLabel = "36 commandes cette semaine",
      activeRequestsCount = 36,
      priceUsd = 28.0,
      rating = 4.9,
      keywords = listOf("robe", "mode", "vetement", "pagne", "couture", "femme", "habit", "boutique", "styliste"),
      marketplaceItemId = "item_extra_11"
    ),
    TrendingServiceSuggestion(
      id = "trend_cafe",
      title = "Café Arabica Pur Kivu Torréfié (Lot 1kg)",
      searchKeyword = "Café",
      category = "Supermarché & Vivres",
      neighborhood = "Katindo, Goma",
      trendBadge = "☕ -25% Torréfaction locale",
      demandCountLabel = "31 achats aujourd'hui",
      activeRequestsCount = 31,
      priceUsd = 12.0,
      rating = 5.0,
      keywords = listOf("cafe", "arabica", "kivu", "torrefie", "boisson", "katindo", "grain", "moulu"),
      marketplaceItemId = "item_4"
    ),
    TrendingServiceSuggestion(
      id = "trend_gaz",
      title = "Livraison Gaz Domestique 12kg + Installation",
      searchKeyword = "Gaz",
      category = "Électricité & Solaire",
      neighborhood = "Katoyi, Goma",
      trendBadge = "🔥 Livraison 20 min",
      demandCountLabel = "27 recharges livrées",
      activeRequestsCount = 27,
      priceUsd = 22.0,
      rating = 4.9,
      keywords = listOf("gaz", "bouteille", "butane", "cuisine", "recharge", "12kg", "katoyi", "feu"),
      marketplaceItemId = "item_extra_9"
    ),
    TrendingServiceSuggestion(
      id = "trend_menuiserie",
      title = "Menuiserie Sur Mesure & Réparation Portes Bois",
      searchKeyword = "Menuiserie",
      category = "Plomberie & Maison",
      neighborhood = "Mabanga Sud, Goma",
      trendBadge = "🪚 Artisan vérifié",
      demandCountLabel = "19 devis cette semaine",
      activeRequestsCount = 19,
      priceUsd = 65.0,
      rating = 4.8,
      keywords = listOf("menuiserie", "menuisier", "bois", "porte", "meuble", "table", "charpente", "reparation", "mabanga", "artisan"),
      marketplaceItemId = "item_extra_8"
    )
  )
  }

  /**
   * Calcule dynamiquement les suggestions de services tendances à Goma au fur et à mesure
   * que l'utilisateur tape dans la barre de recherche.
   */
  fun getDynamicSuggestions(
    query: String,
    selectedLocation: String = "Goma, Nord-Kivu",
    limit: Int = 6
  ): List<TrendingServiceSuggestion> {
    val normalizedQuery = normalizeSearchText(query)
    val districtHint = normalizeSearchText(selectedLocation.substringBefore(","))

    if (normalizedQuery.isBlank()) {
      return trendingSuggestions
        .sortedWith(
          compareByDescending<TrendingServiceSuggestion> {
            districtHint.isNotBlank() && districtHint != "goma" &&
              normalizeSearchText(it.neighborhood).contains(districtHint)
          }.thenByDescending { it.activeRequestsCount }
        )
        .take(limit)
    }

    val queryTokens = normalizedQuery.split(" ").filter { it.isNotBlank() }

    val scored = trendingSuggestions.mapNotNull { suggestion ->
      val normTitle = normalizeSearchText(suggestion.title)
      val normKeyword = normalizeSearchText(suggestion.searchKeyword)
      val normCategory = normalizeSearchText(suggestion.category)
      val normNeighborhood = normalizeSearchText(suggestion.neighborhood)
      val normSynonyms = suggestion.keywords.map { normalizeSearchText(it) }

      var score = 0

      // 1. Correspondances directes sur la requête complète
      if (normTitle.startsWith(normalizedQuery) || normKeyword.startsWith(normalizedQuery)) {
        score += 120
      } else if (normTitle.contains(normalizedQuery) || normKeyword.contains(normalizedQuery)) {
        score += 85
      }

      if (normCategory.contains(normalizedQuery)) {
        score += 65
      }
      if (normNeighborhood.contains(normalizedQuery)) {
        score += 60
      }
      if (normSynonyms.any { it.startsWith(normalizedQuery) }) {
        score += 75
      } else if (normSynonyms.any { it.contains(normalizedQuery) || normalizedQuery.contains(it) }) {
        score += 50
      }

      // 2. Correspondance par mot-clé individuel (multi-mots)
      var matchedTokens = 0
      for (token in queryTokens) {
        val tokenMatched = normTitle.contains(token) ||
          normKeyword.contains(token) ||
          normCategory.contains(token) ||
          normNeighborhood.contains(token) ||
          normSynonyms.any { it.contains(token) }
        if (tokenMatched) {
          matchedTokens++
          score += 30
        }
      }

      // Si plusieurs mots ont été tapés mais que certains seulement matchent, exiger au moins 1 match
      if (score == 0 && matchedTokens == 0) {
        null
      } else {
        // Bonus de proximité avec le quartier sélectionné à Goma
        if (districtHint.isNotBlank() && normNeighborhood.contains(districtHint)) {
          score += 15
        }
        Pair(suggestion, score * 100 + suggestion.activeRequestsCount)
      }
    }

    return scored
      .sortedByDescending { it.second }
      .map { it.first }
      .take(limit)
  }

  val notifications by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
      NotificationEntry("n1", "Commande #SP-409 en route", "Votre livreur est à proximité du Rond-Point Signers, Goma.", "Il y a 2 min"),
      NotificationEntry("n2", "Offre Flash Kivu Solaire", "-20% sur l'installation de panneaux solaires aujourd'hui.", "Il y a 18 min"),
      NotificationEntry("n3", "Nouveau prestataire vérifié", "Goma Tech Réparation a rejoint ServiPlus dans votre quartier.", "Il y a 1 h")
    )
  }

  val messages by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
    ChatPreviewEntry(
      id = "m1",
      senderName = "Amani Kivu Solaire",
      role = "Technicien certifié • Himbi",
      lastMessage = "Bonjour ! Je peux passer installer le régulateur à 14h.",
      timeAgo = "10:15",
      unreadCount = 3,
      isOutgoing = false,
      isUnanswered = true,
      initials = "AK",
      outgoingStatus = "read"
    ),
    ChatPreviewEntry(
      id = "m2",
      senderName = "Coopérative Virunga Bio",
      role = "Vendeur Panier Kivu • Birere",
      lastMessage = "Votre commande de fruits frais et café est prête.",
      timeAgo = "09:42",
      unreadCount = 4,
      isOutgoing = false,
      isUnanswered = false,
      initials = "VB",
      outgoingStatus = "read"
    ),
    ChatPreviewEntry(
      id = "m3",
      senderName = "Goma Express Livraison",
      role = "Livraison moto & auto • Les Volcans",
      lastMessage = "Vous : Pouvez-vous récupérer mon colis au Rond-Point Signers ?",
      timeAgo = "09:10",
      unreadCount = 0,
      isOutgoing = true,
      isUnanswered = true,
      initials = "GE",
      outgoingStatus = "delivered"
    ),
    ChatPreviewEntry(
      id = "m4",
      senderName = "Pro Plomberie Katindo",
      role = "Dépannage & Citerne • Katindo",
      lastMessage = "Vous : Merci, quel est le tarif pour la pose d'un réservoir 1000L ?",
      timeAgo = "Hier",
      unreadCount = 0,
      isOutgoing = true,
      isUnanswered = true,
      initials = "PP",
      outgoingStatus = "sent"
    ),
    ChatPreviewEntry(
      id = "m5",
      senderName = "Support ServiPlus Goma",
      role = "Assistance 24/7 • Nord-Kivu",
      lastMessage = "Bienvenue sur ServiPlus Goma, Nord-Kivu ! Comment vous aider ?",
      timeAgo = "Lun.",
      unreadCount = 2,
      isOutgoing = false,
      isUnanswered = false,
      initials = "SP",
      outgoingStatus = "read"
    ),
    ChatPreviewEntry(
      id = "m6",
      senderName = "Lac Kivu Grill & Traiteur",
      role = "Restauration & Lac • Bord du Lac",
      lastMessage = "Vous : Merci beaucoup, le tilapia braisé était excellent !",
      timeAgo = "06 nov.",
      unreadCount = 0,
      isOutgoing = true,
      isUnanswered = false,
      initials = "LK",
      outgoingStatus = "read"
    )
  )
  }

  val favoriteProductsAndServices by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
    FavoriteProductServiceEntry(
      id = "fav_ps_1",
      item = marketplaceItems[0], // Kit Solaire Hybride 500W + Installation
      isService = false,
      supplierName = "Kivu Solaire Énergie SARL",
      warrantyOrEta = "Garantie 2 ans • Pose 2h",
      availabilityLabel = "En stock à Himbi"
    ),
    FavoriteProductServiceEntry(
      id = "fav_ps_2",
      item = extraMarketplaceItems[2], // Smartphone 5G 128Go + Garantie Goma Tech
      isService = false,
      supplierName = "Goma Tech & Mobile",
      warrantyOrEta = "Garantie 12 mois",
      availabilityLabel = "Dispo Centre-Ville"
    ),
    FavoriteProductServiceEntry(
      id = "fav_ps_3",
      item = marketplaceItems[4], // Plomberie Sanitaire & Réservoir d'Eau 1000L
      isService = true,
      supplierName = "Pro Plomberie Katindo",
      warrantyOrEta = "Intervention 30 min",
      availabilityLabel = "Équipe dispo 7j/7"
    ),
    FavoriteProductServiceEntry(
      id = "fav_ps_4",
      item = marketplaceItems[2], // Maintenance Groupe Électrogène & Inverseur
      isService = true,
      supplierName = "Atelier Moteur Les Volcans",
      warrantyOrEta = "Dépannage 30 min",
      availabilityLabel = "Technicien certifié"
    ),
    FavoriteProductServiceEntry(
      id = "fav_ps_5",
      item = marketplaceItems[1], // Panier Fraîcheur du Kivu (Légumes & Fruits)
      isService = false,
      supplierName = "Coopérative Virunga Bio",
      warrantyOrEta = "Récolte du matin",
      availabilityLabel = "Frais à Birere"
    ),
    FavoriteProductServiceEntry(
      id = "fav_ps_6",
      item = marketplaceItems[5], // Livraison Express Colis & Courses Goma
      isService = true,
      supplierName = "Goma Express Logistique",
      warrantyOrEta = "Course en 15 min",
      availabilityLabel = "Livreurs actifs"
    ),
    FavoriteProductServiceEntry(
      id = "fav_ps_7",
      item = marketplaceItems[3], // Café Arabica Pur Kivu Torréfié (Lot 1kg)
      isService = false,
      supplierName = "Coopérative Virunga Bio",
      warrantyOrEta = "Torréfaction locale",
      availabilityLabel = "Lot 1kg disponible"
    ),
    FavoriteProductServiceEntry(
      id = "fav_ps_8",
      item = extraMarketplaceItems[0], // Menuiserie Sur Mesure & Réparation Portes Bois
      isService = true,
      supplierName = "Menuiserie Bois du Kivu",
      warrantyOrEta = "Devis gratuit 24h",
      availabilityLabel = "Atelier Mabanga Sud"
    )
  )
  }

  val favoriteSuppliers by lazy(LazyThreadSafetyMode.NONE) {
    listOf(
    FavoriteSupplierEntry(
      id = "fav_sup_1",
      name = "Kivu Solaire Énergie SARL",
      initials = "KS",
      specialty = "Électricité, Kits Solaires & Inverseurs",
      categoryKey = "Électricité & Solaire",
      neighborhood = "Himbi, Goma",
      rating = 4.9,
      reviewsCount = 142,
      responseTime = "Répond en ~5 min",
      catalogCountLabel = "24 produits & services",
      yearsInGoma = "6 ans à Goma",
      verifiedBadge = "Fournisseur Or Vérifié"
    ),
    FavoriteSupplierEntry(
      id = "fav_sup_2",
      name = "Coopérative Virunga Bio",
      initials = "VB",
      specialty = "Vivres frais, Légumes Bio & Café Arabica Kivu",
      categoryKey = "Supermarché & Vivres",
      neighborhood = "Marché Birere, Goma",
      rating = 4.8,
      reviewsCount = 98,
      responseTime = "Répond en ~8 min",
      catalogCountLabel = "38 produits locaux",
      yearsInGoma = "4 ans à Goma",
      verifiedBadge = "Producteur Certifié"
    ),
    FavoriteSupplierEntry(
      id = "fav_sup_3",
      name = "Pro Plomberie & Sanitaire Katindo",
      initials = "PP",
      specialty = "Plomberie, Citernes 1000L & Dépannage Fuites",
      categoryKey = "Plomberie & Maison",
      neighborhood = "Katindo, Goma",
      rating = 4.8,
      reviewsCount = 76,
      responseTime = "Répond en ~4 min",
      catalogCountLabel = "15 services pros",
      yearsInGoma = "5 ans à Goma",
      verifiedBadge = "Artisan Certifié"
    ),
    FavoriteSupplierEntry(
      id = "fav_sup_4",
      name = "Goma Express Logistique",
      initials = "GE",
      specialty = "Livraison Moto & Auto Express dans tout Goma",
      categoryKey = "Livraison & Transport",
      neighborhood = "Les Volcans, Goma",
      rating = 4.9,
      reviewsCount = 215,
      responseTime = "Répond en ~2 min",
      catalogCountLabel = "12 formules livraison",
      yearsInGoma = "3 ans à Goma",
      verifiedBadge = "Top Livreur Nord-Kivu"
    ),
    FavoriteSupplierEntry(
      id = "fav_sup_5",
      name = "Lac Kivu Grill & Traiteur",
      initials = "LK",
      specialty = "Restauration, Tilapia Braisé & Service Traiteur",
      categoryKey = "Restauration & Lac",
      neighborhood = "Bord du Lac, Goma",
      rating = 4.9,
      reviewsCount = 164,
      responseTime = "Répond en ~6 min",
      catalogCountLabel = "29 plats & menus",
      yearsInGoma = "7 ans à Goma",
      verifiedBadge = "Restaurant Partenaire"
    ),
    FavoriteSupplierEntry(
      id = "fav_sup_6",
      name = "Atelier Moteur & Électrogène Goma",
      initials = "AM",
      specialty = "Maintenance Groupes Électrogènes & Moteurs",
      categoryKey = "Dépannage & Moteur",
      neighborhood = "Rond-Point Signers, Goma",
      rating = 4.7,
      reviewsCount = 63,
      responseTime = "Répond en ~10 min",
      catalogCountLabel = "18 services techniques",
      yearsInGoma = "5 ans à Goma",
      verifiedBadge = "Technicien Agréé"
    )
  )
  }
}

data class FavoriteProductServiceEntry(
  val id: String,
  val item: MarketplaceItem,
  val isService: Boolean,
  val supplierName: String,
  val warrantyOrEta: String,
  val availabilityLabel: String
)

data class FavoriteSupplierEntry(
  val id: String,
  val name: String,
  val initials: String,
  val specialty: String,
  val categoryKey: String,
  val neighborhood: String,
  val rating: Double,
  val reviewsCount: Int,
  val responseTime: String,
  val catalogCountLabel: String,
  val yearsInGoma: String,
  val verifiedBadge: String
)

/**
 * Entrée de suggestion animée dans le placeholder de la barre de recherche.
 */
data class AnimatedSearchPlaceholderEntry(
  val placeholderText: String,
  val searchKeyword: String
)

/**
 * Suggestion dynamique d'un service ou produit tendance à Goma.
 */
data class TrendingServiceSuggestion(
  val id: String,
  val title: String,
  val searchKeyword: String,
  val category: String,
  val neighborhood: String,
  val trendBadge: String,
  val demandCountLabel: String,
  val activeRequestsCount: Int,
  val priceUsd: Double,
  val rating: Double,
  val keywords: List<String>,
  val marketplaceItemId: String? = null
)

/**
 * Normalise une chaîne pour la recherche dynamique (insensible à la casse et aux accents français).
 */
fun normalizeSearchText(input: String): String {
  if (input.isEmpty()) return ""
  val sb = StringBuilder(input.length)
  for (ch in input.lowercase().trim()) {
    val mapped = when (ch) {
      'à', 'â', 'ä', 'á' -> 'a'
      'é', 'è', 'ê', 'ë' -> 'e'
      'î', 'ï', 'í', 'ì' -> 'i'
      'ô', 'ö', 'ó', 'ò' -> 'o'
      'ù', 'û', 'ü', 'ú' -> 'u'
      'ç' -> 'c'
      'œ' -> 'o'
      '-', '_', '\'', '’' -> ' '
      else -> ch
    }
    sb.append(mapped)
  }
  return sb.toString().replace(Regex("\\s+"), " ").trim()
}

