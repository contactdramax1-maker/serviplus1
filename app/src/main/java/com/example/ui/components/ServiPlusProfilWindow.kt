package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.Message
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.AssignmentReturn
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.GroupAdd
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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

private val AppCardBorder: Color
  @Composable get() = AppSubtleDivider

private val AppTextMuted: Color
  @Composable get() = AppTextSecondary

/**
 * Variantes et états de la Fenêtre Profil (Livrables attendus)
 */
enum class ProfileViewMode(val label: String) {
  DEFAULT_CONNECTED("Connecté (Défaut)"),
  INCOMPLETE_PROFILE("Profil incomplet"),
  UNAUTHENTICATED("Non connecté"),
  LOADING("Chargement"),
  OFFLINE_ERROR("Hors ligne / Erreur"),
  SPECIFICATIONS("Spécifications")
}

/**
 * Identifiants des signaux d'action (sans cloche) qui disparaissent une fois consultés
 */
object ProfileSignalIds {
  const val SIGNAL_SHORTCUT_ORDERS = "sig_shortcut_orders"
  const val SIGNAL_SHORTCUT_COUPONS = "sig_shortcut_coupons"
  const val SIGNAL_SHORTCUT_FAVORITES = "sig_shortcut_favorites"
  const val SIGNAL_SHORTCUT_MESSAGES = "sig_shortcut_messages"
  const val SIGNAL_MENU_DRC_WALLET = "sig_menu_drc_wallet"
  const val SIGNAL_MENU_COMPLETE_PROFILE = "sig_menu_complete_profile"
  const val SIGNAL_MENU_COUPON_RECEIVED = "sig_menu_coupon_received"
  const val SIGNAL_MENU_PENDING_REVIEWS = "sig_menu_pending_reviews"
  const val SIGNAL_MENU_EXPIRED_CARD = "sig_menu_expired_card"
  const val SIGNAL_MENU_NEW_LOYALTY = "sig_menu_new_loyalty"
  const val SIGNAL_MENU_NEW_REFERRAL = "sig_menu_new_referral"

  val allInitialSignalIds = setOf(
    SIGNAL_SHORTCUT_ORDERS,
    SIGNAL_SHORTCUT_COUPONS,
    SIGNAL_SHORTCUT_FAVORITES,
    SIGNAL_SHORTCUT_MESSAGES,
    SIGNAL_MENU_DRC_WALLET,
    SIGNAL_MENU_COMPLETE_PROFILE,
    SIGNAL_MENU_COUPON_RECEIVED,
    SIGNAL_MENU_PENDING_REVIEWS,
    SIGNAL_MENU_EXPIRED_CARD,
    SIGNAL_MENU_NEW_LOYALTY,
    SIGNAL_MENU_NEW_REFERRAL
  )
}

/**
 * Modèle d'une ligne de menu dans la Fenêtre Profil
 */
data class ProfileMenuItemSpec(
  val id: String,
  val sectionId: String,
  val title: String,
  val subtitle: String,
  val icon: ImageVector,
  val signalId: String? = null,
  val actionDotLabel: String? = null,
  val isNewFeature: Boolean = false,
  val trailingValue: String? = null
)

/**
 * Modèle d'une section groupée du menu Profil
 */
data class ProfileMenuSectionSpec(
  val id: String,
  val title: String,
  val items: List<ProfileMenuItemSpec>
)

/**
 * Avatar visuel sélectionné par l'utilisateur
 */
enum class ProfileAvatarStyle(
  val label: String,
  val initials: String,
  val startColor: Color,
  val endColor: Color,
  val hasPhotoBadge: Boolean
) {
  PHOTO_STUDIO("Photo portrait Goma", "PK", Color(0xFF075E54), Color(0xFF25D366), true),
  CAMERA_SELFIE("Photo appareil photo", "PK", Color(0xFF1565C0), Color(0xFF26A69A), true),
  INITIALS_ONLY("Initiales uniquement", "PK", Color(0xFF455A64), Color(0xFF78909C), false)
}

/**
 * Fenêtre Profil complète (plein écran sur mobile, menu latéral à gauche + contenu de la section à droite sur desktop/tablette).
 */
@Composable
fun ServiPlusProfilFullScreenPage(
  listState: LazyListState = rememberLazyListState(),
  selectedLocation: String,
  isDarkTheme: Boolean,
  onToggleDarkMode: () -> Unit,
  seenProfileSignalIds: Set<String>,
  onMarkProfileSignalSeen: (String) -> Unit,
  onResetProfileSignals: () -> Unit,
  onBackOrClose: () -> Unit,
  onNavigateToOffersCoupons: () -> Unit,
  onOpenFavoritesWindow: () -> Unit,
  onOpenMessagesWindow: () -> Unit,
  drcBalance: Int = 180,
  pendingDrcBalance: Int = 50,
  onUpdateDrcBalance: (Int) -> Unit = {},
  isDrcWalletOpen: Boolean = false,
  onOpenDrcWalletChange: (Boolean) -> Unit = {},
  returnedToWalletFromCart: Boolean = false,
  cartTotalUsd: Double = 36.50,
  onReturnFromWalletToCart: () -> Unit = {},
  onUseDrcInCart: () -> Unit = {},
  onShowSnackbar: (String) -> Unit = {},
  modifier: Modifier = Modifier
) {
  var viewMode by rememberSaveable { mutableStateOf(ProfileViewMode.DEFAULT_CONNECTED) }
  var selectedSubPageId by rememberSaveable { mutableStateOf<String?>(null) }

  // États de l'identité utilisateur
  var userName by rememberSaveable { mutableStateOf("Patrick Kabongo") }
  var userEmail by rememberSaveable { mutableStateOf("contactdramax1@gmail.com") }
  var userPhone by rememberSaveable { mutableStateOf("+243 994 120 850") }
  var avatarStyle by rememberSaveable { mutableStateOf(ProfileAvatarStyle.PHOTO_STUDIO) }
  var profileCompletionPercent by rememberSaveable { mutableIntStateOf(70) }
  var nextCompletionStep by rememberSaveable {
    mutableStateOf("Vérifier l'adresse de livraison principale à $selectedLocation (+15 %)")
  }

  // Préférences locales (accessibles même hors ligne)
  var selectedLanguage by rememberSaveable { mutableStateOf("Français (RDC)") }
  var selectedCurrency by rememberSaveable { mutableStateOf("USD ($) & CDF (FC)") }
  var selectedCountry by rememberSaveable { mutableStateOf("RD Congo — $selectedLocation") }
  var pushOrderAlerts by rememberSaveable { mutableStateOf(true) }
  var pushPromoAlerts by rememberSaveable { mutableStateOf(true) }
  var pushFavoritePriceDrops by rememberSaveable { mutableStateOf(true) }
  var pushVendorMessages by rememberSaveable { mutableStateOf(true) }

  // Boîtes de dialogue modales (Avatar, Édition profil, Déconnexion, Suppression compte)
  var showAvatarPickerSheet by rememberSaveable { mutableStateOf(false) }
  var showEditProfileDialog by rememberSaveable { mutableStateOf(false) }
  var showLogoutConfirmDialog by rememberSaveable { mutableStateOf(false) }
  var showDeleteAccountConfirmDialog by rememberSaveable { mutableStateOf(false) }

  // Gestion du retour depuis une sous-page vers Profil sur mobile
  BackHandler(enabled = selectedSubPageId != null && !isDrcWalletOpen) {
    selectedSubPageId = null
  }

  // Si la Fenêtre Portefeuille DRC est ouverte et que l'utilisateur est connecté, on l'affiche en plein écran.
  // Si l'utilisateur n'est pas connecté (UNAUTHENTICATED), le tap sur l'icône mène vers la connexion.
  if ((isDrcWalletOpen || selectedSubPageId == "drc_wallet") && viewMode != ProfileViewMode.UNAUTHENTICATED) {
    ServiPlusDrcWalletFullScreenWindow(
      drcBalance = drcBalance,
      pendingDrcBalance = pendingDrcBalance,
      onUpdateDrcBalance = onUpdateDrcBalance,
      returnedFromCart = returnedToWalletFromCart,
      cartTotalUsd = cartTotalUsd,
      onReturnToProfileOrCart = {
        selectedSubPageId = null
        onOpenDrcWalletChange(false)
        if (returnedToWalletFromCart) {
          onReturnFromWalletToCart()
        }
      },
      onUseDrcInCart = {
        selectedSubPageId = null
        onOpenDrcWalletChange(false)
        onUseDrcInCart()
      },
      onMarkWalletSignalSeen = {
        onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_MENU_DRC_WALLET)
      },
      onShowSnackbar = onShowSnackbar,
      modifier = modifier
    )
    return
  }

  // Définition des sections groupées de menu conformément au cahier des charges
  val menuSections = remember(
    selectedLanguage,
    selectedCurrency,
    selectedCountry,
    isDarkTheme,
    drcBalance,
    pendingDrcBalance
  ) {
    val walletSignalLabel = when {
      drcBalance <= 25 -> "Solde faible"
      pendingDrcBalance > 0 -> "Recharge en attente"
      else -> null
    }

    listOf(
      ProfileMenuSectionSpec(
        id = "mes_achats",
        title = "Mes achats",
        items = listOf(
          ProfileMenuItemSpec(
            id = "orders_active",
            sectionId = "mes_achats",
            title = "Commandes en cours",
            subtitle = "1 colis en route vers Himbi, Goma",
            icon = Icons.Filled.LocalShipping,
            signalId = ProfileSignalIds.SIGNAL_SHORTCUT_ORDERS,
            actionDotLabel = "En livraison"
          ),
          ProfileMenuItemSpec(
            id = "orders_history",
            sectionId = "mes_achats",
            title = "Historique",
            subtitle = "14 commandes livrées et services réalisés",
            icon = Icons.Filled.History
          ),
          ProfileMenuItemSpec(
            id = "orders_returns",
            sectionId = "mes_achats",
            title = "Retours et remboursements",
            subtitle = "Garantie satisfait ou remboursé sous 7 jours",
            icon = Icons.Filled.AssignmentReturn
          ),
          ProfileMenuItemSpec(
            id = "orders_reviews",
            sectionId = "mes_achats",
            title = "Avis à donner",
            subtitle = "Partagez votre expérience avec les vendeurs de Goma",
            icon = Icons.Filled.RateReview,
            signalId = ProfileSignalIds.SIGNAL_MENU_PENDING_REVIEWS,
            actionDotLabel = "2 avis en attente"
          )
        )
      ),
      ProfileMenuSectionSpec(
        id = "mon_compte",
        title = "Mon compte",
        items = listOf(
          ProfileMenuItemSpec(
            id = "drc_wallet",
            sectionId = "mon_compte",
            title = "Portefeuille DRC",
            subtitle = "Crédits DRC pour acheter des marchandises et demander des services",
            icon = Icons.Filled.AccountBalanceWallet,
            signalId = ProfileSignalIds.SIGNAL_MENU_DRC_WALLET,
            actionDotLabel = walletSignalLabel,
            isNewFeature = true,
            trailingValue = "$drcBalance DRC"
          ),
          ProfileMenuItemSpec(
            id = "account_personal_info",
            sectionId = "mon_compte",
            title = "Informations personnelles",
            subtitle = "Identité, téléphone et pièce justificative",
            icon = Icons.Filled.Person,
            signalId = ProfileSignalIds.SIGNAL_MENU_COMPLETE_PROFILE,
            actionDotLabel = "Profil à compléter"
          ),
          ProfileMenuItemSpec(
            id = "account_addresses",
            sectionId = "mon_compte",
            title = "Adresses de livraison",
            subtitle = "Quartier Les Volcans & Avenue du Lac, Goma",
            icon = Icons.Filled.LocationOn
          ),
          ProfileMenuItemSpec(
            id = "account_payments",
            sectionId = "mon_compte",
            title = "Moyens de paiement",
            subtitle = "M-Pesa, Airtel Money, Orange Money, Visa",
            icon = Icons.Filled.CreditCard,
            signalId = ProfileSignalIds.SIGNAL_MENU_EXPIRED_CARD,
            actionDotLabel = "Carte expirée"
          ),
          ProfileMenuItemSpec(
            id = "account_security",
            sectionId = "mon_compte",
            title = "Mot de passe et sécurité",
            subtitle = "Double authentification SMS et appareils connectés",
            icon = Icons.Filled.Lock
          )
        )
      ),
      ProfileMenuSectionSpec(
        id = "avantages",
        title = "Avantages",
        items = listOf(
          ProfileMenuItemSpec(
            id = "perks_loyalty",
            sectionId = "avantages",
            title = "Programme de fidélité",
            subtitle = "Statut Gold • 1 450 pts convertibles en bons d'achat",
            icon = Icons.Filled.WorkspacePremium,
            signalId = ProfileSignalIds.SIGNAL_MENU_NEW_LOYALTY,
            isNewFeature = true
          ),
          ProfileMenuItemSpec(
            id = "perks_referral",
            sectionId = "avantages",
            title = "Parrainage",
            subtitle = "Invitez un ami à Goma et recevez chacun 5 $",
            icon = Icons.Filled.GroupAdd,
            signalId = ProfileSignalIds.SIGNAL_MENU_NEW_REFERRAL,
            isNewFeature = true
          ),
          ProfileMenuItemSpec(
            id = "perks_giftcards",
            sectionId = "avantages",
            title = "Cartes cadeaux",
            subtitle = "Utiliser ou offrir un code cadeau ServiPlus",
            icon = Icons.Filled.CardGiftcard,
            signalId = ProfileSignalIds.SIGNAL_MENU_COUPON_RECEIVED,
            actionDotLabel = "Coupon reçu"
          )
        )
      ),
      ProfileMenuSectionSpec(
        id = "preferences",
        title = "Préférences",
        items = listOf(
          ProfileMenuItemSpec(
            id = "pref_notifications",
            sectionId = "preferences",
            title = "Notifications",
            subtitle = "Choisir les types d'alertes poussées",
            icon = Icons.Filled.Tune,
            trailingValue = "${listOf(pushOrderAlerts, pushPromoAlerts, pushFavoritePriceDrops, pushVendorMessages).count { it }}/4 actives"
          ),
          ProfileMenuItemSpec(
            id = "pref_language",
            sectionId = "preferences",
            title = "Langue",
            subtitle = "Langue de l'interface ServiPlus",
            icon = Icons.Filled.Language,
            trailingValue = selectedLanguage
          ),
          ProfileMenuItemSpec(
            id = "pref_currency",
            sectionId = "preferences",
            title = "Devise",
            subtitle = "Affichage des prix sur le marketplace",
            icon = Icons.Filled.CurrencyExchange,
            trailingValue = selectedCurrency
          ),
          ProfileMenuItemSpec(
            id = "pref_country",
            sectionId = "preferences",
            title = "Pays",
            subtitle = "Zone de livraison et services locaux",
            icon = Icons.Filled.Public,
            trailingValue = selectedCountry
          )
        )
      ),
      ProfileMenuSectionSpec(
        id = "aide",
        title = "Aide",
        items = listOf(
          ProfileMenuItemSpec(
            id = "help_center",
            sectionId = "aide",
            title = "Centre d’aide",
            subtitle = "Questions fréquentes sur la livraison et les services",
            icon = Icons.AutoMirrored.Filled.HelpOutline
          ),
          ProfileMenuItemSpec(
            id = "help_support",
            sectionId = "aide",
            title = "Contacter le support",
            subtitle = "Assistance directe à Goma 7j/7",
            icon = Icons.Filled.SupportAgent
          ),
          ProfileMenuItemSpec(
            id = "help_dispute",
            sectionId = "aide",
            title = "Suivre un litige",
            subtitle = "Aucun dossier en cours • Protection acheteur active",
            icon = Icons.Filled.Gavel
          )
        )
      ),
      ProfileMenuSectionSpec(
        id = "a_propos",
        title = "À propos",
        items = listOf(
          ProfileMenuItemSpec(
            id = "about_terms",
            sectionId = "a_propos",
            title = "Conditions d’utilisation",
            subtitle = "Règles de la marketplace ServiPlus Goma",
            icon = Icons.Filled.Description
          ),
          ProfileMenuItemSpec(
            id = "about_privacy",
            sectionId = "a_propos",
            title = "Confidentialité",
            subtitle = "Protection de vos données et paiements Mobile Money",
            icon = Icons.Filled.PrivacyTip
          ),
          ProfileMenuItemSpec(
            id = "about_version",
            sectionId = "a_propos",
            title = "Version de l’app",
            subtitle = "Mise à jour automatique activée",
            icon = Icons.Filled.Info,
            trailingValue = "v2.4.0"
          )
        )
      )
    )
  }

  val allMenuItems = remember(menuSections) { menuSections.flatMap { it.items } }

  // Nombre de signaux non consultés (affiché aussi sur le badge cumulé de l'onglet Profil en bas)
  val activeUnseenSignalsCount = ProfileSignalIds.allInitialSignalIds.count { it !in seenProfileSignalIds }

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(AppScreenBackground)
      .testTag("profil_fullscreen_window")
  ) {
    // 1. EN-TÊTE FIXE : Bouton retour / fermer, Titre « Profil », Icône Portefeuille DRC + Icône Réglages à droite
    ProfileFixedHeaderBar(
      activeSubPageTitle = allMenuItems.find { it.id == selectedSubPageId }?.title,
      unseenSignalsCount = activeUnseenSignalsCount,
      drcBalance = drcBalance,
      hasUnseenWalletSignal = ProfileSignalIds.SIGNAL_MENU_DRC_WALLET !in seenProfileSignalIds,
      onBackClick = {
        if (selectedSubPageId != null) {
          selectedSubPageId = null
        } else {
          onBackOrClose()
        }
      },
      onWalletClick = {
        onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_MENU_DRC_WALLET)
        onOpenDrcWalletChange(true)
      },
      onSettingsClick = {
        onMarkProfileSignalSeen("settings_visited")
        selectedSubPageId = "pref_notifications"
      }
    )

    // Barre de sélection des variantes et livrables attendus (Connecté, Profil incomplet, Non connecté, Chargement, Hors ligne, Spécifications)
    ProfileVariantSwitcherRow(
      currentMode = viewMode,
      unseenSignalsCount = activeUnseenSignalsCount,
      onSelectMode = { mode ->
        viewMode = mode
        if (mode == ProfileViewMode.INCOMPLETE_PROFILE && profileCompletionPercent >= 100) {
          profileCompletionPercent = 70
        }
      },
      onResetSignals = onResetProfileSignals
    )

    // Contenu principal adaptatif (Mobile : liste verticale plein écran ; Desktop/Tablette >= 700.dp : menu latéral à gauche + contenu de la section choisie à droite)
    BoxWithConstraints(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
    ) {
      val isWideDesktop = maxWidth >= 700.dp

      when (viewMode) {
        ProfileViewMode.LOADING -> {
          ProfileLoadingSkeletonsView()
        }

        ProfileViewMode.UNAUTHENTICATED -> {
          ProfileUnauthenticatedView(
            selectedLanguage = selectedLanguage,
            onSignInClick = {
              viewMode = ProfileViewMode.DEFAULT_CONNECTED
              onShowSnackbar("Connecté en tant que $userName")
            },
            onCreateAccountClick = {
              viewMode = ProfileViewMode.INCOMPLETE_PROFILE
              profileCompletionPercent = 70
              onShowSnackbar("Compte créé ! Complétez votre profil à 100 %")
            },
            onOpenUtilityLink = { itemId ->
              selectedSubPageId = itemId
              viewMode = ProfileViewMode.DEFAULT_CONNECTED
            }
          )
        }

        ProfileViewMode.SPECIFICATIONS -> {
          ProfileComponentSpecificationsView(
            onBackToDefault = { viewMode = ProfileViewMode.DEFAULT_CONNECTED }
          )
        }

        ProfileViewMode.OFFLINE_ERROR,
        ProfileViewMode.DEFAULT_CONNECTED,
        ProfileViewMode.INCOMPLETE_PROFILE -> {
          val isOffline = viewMode == ProfileViewMode.OFFLINE_ERROR
          val highlightIncomplete = viewMode == ProfileViewMode.INCOMPLETE_PROFILE

          if (isWideDesktop) {
            // Mode Desktop / Tablette : Menu latéral à gauche, contenu de la section choisie à droite
            val effectiveDesktopSubPageId = selectedSubPageId ?: "orders_active"
            val activeDesktopItem = allMenuItems.find { it.id == effectiveDesktopSubPageId }
              ?: allMenuItems.first()

            Row(
              modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
              horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
              // Colonne gauche : Carte d'identité + Raccourcis + Sections de menu
              Box(
                modifier = Modifier
                  .weight(0.46f)
                  .fillMaxHeight()
              ) {
                ProfileMainScrollableList(
                  listState = listState,
                  userName = userName,
                  userEmail = userEmail,
                  userPhone = userPhone,
                  avatarStyle = avatarStyle,
                  profileCompletionPercent = profileCompletionPercent,
                  nextCompletionStep = nextCompletionStep,
                  highlightIncompleteBanner = highlightIncomplete,
                  isOfflineMode = isOffline,
                  seenSignalIds = seenProfileSignalIds,
                  menuSections = menuSections,
                  selectedSubPageId = effectiveDesktopSubPageId,
                  onAvatarClick = { showAvatarPickerSheet = true },
                  onEditProfileClick = { showEditProfileDialog = true },
                  onCompleteProfileStepClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_MENU_COMPLETE_PROFILE)
                    if (profileCompletionPercent < 100) {
                      profileCompletionPercent = (profileCompletionPercent + 15).coerceAtMost(100)
                      nextCompletionStep = if (profileCompletionPercent < 100) {
                        "Ajouter un numéro Mobile Money de secours (+15 %)"
                      } else {
                        "Profil vérifié à 100 % !"
                      }
                      onShowSnackbar("Profil mis à jour : $profileCompletionPercent % complété")
                    } else {
                      showEditProfileDialog = true
                    }
                  },
                  onShortcutOrdersClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_SHORTCUT_ORDERS)
                    selectedSubPageId = "orders_active"
                  },
                  onShortcutCouponsClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_SHORTCUT_COUPONS)
                    onNavigateToOffersCoupons()
                  },
                  onShortcutFavoritesClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_SHORTCUT_FAVORITES)
                    onOpenFavoritesWindow()
                  },
                  onShortcutMessagesClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_SHORTCUT_MESSAGES)
                    onOpenMessagesWindow()
                  },
                  drcBalance = drcBalance,
                  pendingDrcBalance = pendingDrcBalance,
                  onOpenDrcWalletClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_MENU_DRC_WALLET)
                    onOpenDrcWalletChange(true)
                  },
                  onMenuItemClick = { item ->
                    item.signalId?.let { onMarkProfileSignalSeen(it) }
                    if (item.id == "drc_wallet") {
                      onOpenDrcWalletChange(true)
                    } else {
                      selectedSubPageId = item.id
                    }
                  },
                  onRetryOnlineClick = {
                    viewMode = ProfileViewMode.DEFAULT_CONNECTED
                    onShowSnackbar("Connexion rétablie avec ServiPlus Goma")
                  },
                  onLogoutClick = { showLogoutConfirmDialog = true },
                  onDeleteAccountClick = { showDeleteAccountConfirmDialog = true }
                )
              }

              // Colonne droite : Contenu détaillé de la section choisie
              Box(
                modifier = Modifier
                  .weight(0.54f)
                  .fillMaxHeight()
                  .padding(top = 8.dp, bottom = 104.dp)
              ) {
                ProfileSubPageDetailPanel(
                  item = activeDesktopItem,
                  isDesktopSidePanel = true,
                  selectedLanguage = selectedLanguage,
                  onSelectLanguage = {
                    selectedLanguage = it
                    onShowSnackbar("Langue définie sur : $it")
                  },
                  selectedCurrency = selectedCurrency,
                  onSelectCurrency = {
                    selectedCurrency = it
                    onShowSnackbar("Devise définie sur : $it")
                  },
                  selectedCountry = selectedCountry,
                  onSelectCountry = {
                    selectedCountry = it
                    onShowSnackbar("Zone définie sur : $it")
                  },
                  pushOrderAlerts = pushOrderAlerts,
                  onToggleOrderAlerts = { pushOrderAlerts = it },
                  pushPromoAlerts = pushPromoAlerts,
                  onTogglePromoAlerts = { pushPromoAlerts = it },
                  pushFavoritePriceDrops = pushFavoritePriceDrops,
                  onToggleFavoritePriceDrops = { pushFavoritePriceDrops = it },
                  pushVendorMessages = pushVendorMessages,
                  onToggleVendorMessages = { pushVendorMessages = it },
                  isDarkTheme = isDarkTheme,
                  onToggleDarkMode = onToggleDarkMode,
                  onEditProfileClick = { showEditProfileDialog = true },
                  onNavigateToOffersCoupons = onNavigateToOffersCoupons,
                  onBackToProfile = { selectedSubPageId = null },
                  onShowSnackbar = onShowSnackbar
                )
              }
            }
          } else {
            // Mode Mobile : Liste verticale plein écran OU sous-page ouverte avec retour vers Profil
            AnimatedContent(
              targetState = selectedSubPageId,
              transitionSpec = {
                fadeIn(tween(200)) togetherWith fadeOut(tween(160))
              },
              label = "profil_mobile_subpage_switcher"
            ) { activeSubId ->
              val subPageItem = allMenuItems.find { it.id == activeSubId }
              if (subPageItem != null) {
                Box(
                  modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .padding(bottom = 96.dp)
                ) {
                  ProfileSubPageDetailPanel(
                    item = subPageItem,
                    isDesktopSidePanel = false,
                    selectedLanguage = selectedLanguage,
                    onSelectLanguage = {
                      selectedLanguage = it
                      onShowSnackbar("Langue définie sur : $it")
                    },
                    selectedCurrency = selectedCurrency,
                    onSelectCurrency = {
                      selectedCurrency = it
                      onShowSnackbar("Devise définie sur : $it")
                    },
                    selectedCountry = selectedCountry,
                    onSelectCountry = {
                      selectedCountry = it
                      onShowSnackbar("Zone définie sur : $it")
                    },
                    pushOrderAlerts = pushOrderAlerts,
                    onToggleOrderAlerts = { pushOrderAlerts = it },
                    pushPromoAlerts = pushPromoAlerts,
                    onTogglePromoAlerts = { pushPromoAlerts = it },
                    pushFavoritePriceDrops = pushFavoritePriceDrops,
                    onToggleFavoritePriceDrops = { pushFavoritePriceDrops = it },
                    pushVendorMessages = pushVendorMessages,
                    onToggleVendorMessages = { pushVendorMessages = it },
                    isDarkTheme = isDarkTheme,
                    onToggleDarkMode = onToggleDarkMode,
                    onEditProfileClick = { showEditProfileDialog = true },
                    onNavigateToOffersCoupons = onNavigateToOffersCoupons,
                    onBackToProfile = { selectedSubPageId = null },
                    onShowSnackbar = onShowSnackbar
                  )
                }
              } else {
                ProfileMainScrollableList(
                  listState = listState,
                  userName = userName,
                  userEmail = userEmail,
                  userPhone = userPhone,
                  avatarStyle = avatarStyle,
                  profileCompletionPercent = profileCompletionPercent,
                  nextCompletionStep = nextCompletionStep,
                  highlightIncompleteBanner = highlightIncomplete,
                  isOfflineMode = isOffline,
                  seenSignalIds = seenProfileSignalIds,
                  menuSections = menuSections,
                  selectedSubPageId = null,
                  onAvatarClick = { showAvatarPickerSheet = true },
                  onEditProfileClick = { showEditProfileDialog = true },
                  onCompleteProfileStepClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_MENU_COMPLETE_PROFILE)
                    if (profileCompletionPercent < 100) {
                      profileCompletionPercent = (profileCompletionPercent + 15).coerceAtMost(100)
                      nextCompletionStep = if (profileCompletionPercent < 100) {
                        "Ajouter un numéro Mobile Money de secours (+15 %)"
                      } else {
                        "Profil vérifié à 100 % !"
                      }
                      onShowSnackbar("Profil mis à jour : $profileCompletionPercent % complété")
                    } else {
                      showEditProfileDialog = true
                    }
                  },
                  onShortcutOrdersClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_SHORTCUT_ORDERS)
                    selectedSubPageId = "orders_active"
                  },
                  onShortcutCouponsClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_SHORTCUT_COUPONS)
                    onNavigateToOffersCoupons()
                  },
                  onShortcutFavoritesClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_SHORTCUT_FAVORITES)
                    onOpenFavoritesWindow()
                  },
                  onShortcutMessagesClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_SHORTCUT_MESSAGES)
                    onOpenMessagesWindow()
                  },
                  drcBalance = drcBalance,
                  pendingDrcBalance = pendingDrcBalance,
                  onOpenDrcWalletClick = {
                    onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_MENU_DRC_WALLET)
                    onOpenDrcWalletChange(true)
                  },
                  onMenuItemClick = { item ->
                    item.signalId?.let { onMarkProfileSignalSeen(it) }
                    if (item.id == "drc_wallet") {
                      onOpenDrcWalletChange(true)
                    } else {
                      selectedSubPageId = item.id
                    }
                  },
                  onRetryOnlineClick = {
                    viewMode = ProfileViewMode.DEFAULT_CONNECTED
                    onShowSnackbar("Connexion rétablie avec ServiPlus Goma")
                  },
                  onLogoutClick = { showLogoutConfirmDialog = true },
                  onDeleteAccountClick = { showDeleteAccountConfirmDialog = true }
                )
              }
            }
          }
        }
      }
    }
  }

  // Boîte de dialogue : Changer la photo d'avatar (Appareil photo, Galerie, Supprimer)
  if (showAvatarPickerSheet) {
    AlertDialog(
      onDismissRequest = { showAvatarPickerSheet = false },
      containerColor = AppWhite,
      title = {
        Text(
          text = "Modifier la photo de profil",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 17.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "Choisissez une source pour votre avatar ServiPlus :",
            fontFamily = FontFamily.SansSerif,
            fontSize = 13.sp,
            color = AppTextSecondary
          )

          AvatarSourceOptionRow(
            icon = Icons.Filled.CameraAlt,
            title = "Prendre une photo (Appareil photo)",
            subtitle = "Capturer un nouveau portrait maintenant",
            selected = avatarStyle == ProfileAvatarStyle.CAMERA_SELFIE,
            onClick = {
              avatarStyle = ProfileAvatarStyle.CAMERA_SELFIE
              showAvatarPickerSheet = false
              onShowSnackbar("Nouvelle photo capturée depuis l'appareil photo")
            }
          )

          AvatarSourceOptionRow(
            icon = Icons.Filled.PhotoLibrary,
            title = "Choisir dans la galerie",
            subtitle = "Sélectionner une photo enregistrée sur le téléphone",
            selected = avatarStyle == ProfileAvatarStyle.PHOTO_STUDIO,
            onClick = {
              avatarStyle = ProfileAvatarStyle.PHOTO_STUDIO
              showAvatarPickerSheet = false
              onShowSnackbar("Photo de profil mise à jour depuis la galerie")
            }
          )

          AvatarSourceOptionRow(
            icon = Icons.Filled.DeleteOutline,
            title = "Supprimer la photo actuelle",
            subtitle = "Afficher uniquement vos initiales (${avatarStyle.initials})",
            selected = avatarStyle == ProfileAvatarStyle.INITIALS_ONLY,
            isDestructive = true,
            onClick = {
              avatarStyle = ProfileAvatarStyle.INITIALS_ONLY
              showAvatarPickerSheet = false
              onShowSnackbar("Photo supprimée • Initiales affichées")
            }
          )
        }
      },
      confirmButton = {
        TextButton(onClick = { showAvatarPickerSheet = false }) {
          Text("Fermer", color = AppSecondaryTeal, fontWeight = FontWeight.Bold)
        }
      }
    )
  }

  // Boîte de dialogue : Modifier le profil (Nom, E-mail, Téléphone)
  if (showEditProfileDialog) {
    var draftName by remember(userName) { mutableStateOf(userName) }
    var draftEmail by remember(userEmail) { mutableStateOf(userEmail) }
    var draftPhone by remember(userPhone) { mutableStateOf(userPhone) }

    AlertDialog(
      onDismissRequest = { showEditProfileDialog = false },
      containerColor = AppWhite,
      title = {
        Text(
          text = "Modifier le profil",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 17.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedTextField(
            value = draftName,
            onValueChange = { draftName = it },
            label = { Text("Nom complet") },
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("profil_edit_name_input")
          )
          OutlinedTextField(
            value = draftEmail,
            onValueChange = { draftEmail = it },
            label = { Text("Adresse e-mail") },
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("profil_edit_email_input")
          )
          OutlinedTextField(
            value = draftPhone,
            onValueChange = { draftPhone = it },
            label = { Text("Numéro de téléphone (Mobile Money)") },
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("profil_edit_phone_input")
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            if (draftName.isNotBlank()) userName = draftName.trim()
            if (draftEmail.isNotBlank()) userEmail = draftEmail.trim()
            if (draftPhone.isNotBlank()) userPhone = draftPhone.trim()
            profileCompletionPercent = 100
            nextCompletionStep = "Profil vérifié à 100 % !"
            onMarkProfileSignalSeen(ProfileSignalIds.SIGNAL_MENU_COMPLETE_PROFILE)
            showEditProfileDialog = false
            onShowSnackbar("Informations du profil enregistrées avec succès")
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
        ) {
          Text("Enregistrer", color = Color.White, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showEditProfileDialog = false }) {
          Text("Annuler", color = AppTextSecondary)
        }
      }
    )
  }

  // Boîte de dialogue de confirmation obligatoire : Déconnexion
  if (showLogoutConfirmDialog) {
    AlertDialog(
      onDismissRequest = { showLogoutConfirmDialog = false },
      containerColor = AppWhite,
      icon = {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.Logout,
          contentDescription = null,
          tint = AppBadgeRed,
          modifier = Modifier.size(28.dp)
        )
      },
      title = {
        Text(
          text = "Se déconnecter de ServiPlus ?",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 17.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Text(
          text = "Vous devrez vous reconnecter pour suivre vos commandes en cours à $selectedLocation, accéder à vos 1 450 points de fidélité et utiliser vos coupons.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 13.5.sp,
          color = AppTextSecondary
        )
      },
      confirmButton = {
        Button(
          onClick = {
            showLogoutConfirmDialog = false
            selectedSubPageId = null
            viewMode = ProfileViewMode.UNAUTHENTICATED
            onShowSnackbar("Vous avez été déconnecté en toute sécurité")
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppBadgeRed),
          modifier = Modifier.testTag("confirm_logout_button")
        ) {
          Text("Se déconnecter", color = Color.White, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showLogoutConfirmDialog = false }) {
          Text("Rester connecté", color = AppTextPrimary, fontWeight = FontWeight.SemiBold)
        }
      }
    )
  }

  // Boîte de dialogue de confirmation obligatoire : Suppression du compte (action sensible)
  if (showDeleteAccountConfirmDialog) {
    AlertDialog(
      onDismissRequest = { showDeleteAccountConfirmDialog = false },
      containerColor = AppWhite,
      icon = {
        Icon(
          imageVector = Icons.Filled.DeleteForever,
          contentDescription = null,
          tint = AppBadgeRed,
          modifier = Modifier.size(30.dp)
        )
      },
      title = {
        Text(
          text = "Supprimer définitivement le compte ?",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 17.sp,
          color = AppBadgeRed
        )
      },
      text = {
        Text(
          text = "Cette action est irréversible. Votre historique d'achats, vos adresses enregistrées et vos 1 450 points Gold seront définitivement supprimés après un délai légal de 14 jours.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 13.5.sp,
          color = AppTextSecondary
        )
      },
      confirmButton = {
        Button(
          onClick = {
            showDeleteAccountConfirmDialog = false
            selectedSubPageId = null
            viewMode = ProfileViewMode.UNAUTHENTICATED
            onShowSnackbar("Demande de suppression enregistrée • Compte déconnecté")
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppBadgeRed),
          modifier = Modifier.testTag("confirm_delete_account_button")
        ) {
          Text("Confirmer la suppression", color = Color.White, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showDeleteAccountConfirmDialog = false }) {
          Text("Annuler", color = AppTextPrimary, fontWeight = FontWeight.SemiBold)
        }
      }
    )
  }
}

/**
 * 1. EN-TÊTE : Bouton retour / fermer, Titre « Profil » (ou titre de sous-page), Icône Portefeuille DRC + Icône Réglages à droite.
 * Zones de toucher >= 48.dp et libellés accessibles.
 */
@Composable
private fun ProfileFixedHeaderBar(
  activeSubPageTitle: String?,
  unseenSignalsCount: Int,
  drcBalance: Int = 180,
  hasUnseenWalletSignal: Boolean = false,
  onBackClick: () -> Unit,
  onWalletClick: () -> Unit = {},
  onSettingsClick: () -> Unit
) {
  Surface(
    color = AppWhite,
    shadowElevation = 2.dp,
    modifier = Modifier
      .fillMaxWidth()
      .windowInsetsPadding(WindowInsets.statusBars)
      .testTag("profil_header_bar")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      // Bouton retour / fermer (cible >= 48.dp)
      Surface(
        onClick = onBackClick,
        shape = CircleShape,
        color = AppSearchBarBg,
        modifier = Modifier
          .size(48.dp)
          .semantics {
            contentDescription = if (activeSubPageTitle != null) {
              "Retour au Profil"
            } else {
              "Fermer la fenêtre Profil"
            }
          }
          .testTag("profil_back_or_close_button")
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = null,
            tint = AppTextPrimary,
            modifier = Modifier.size(22.dp)
          )
        }
      }

      Spacer(modifier = Modifier.width(10.dp))

      // Titre : « Profil » (ou sous-page active avec fil d'Ariane)
      Column(
        modifier = Modifier
          .weight(1f)
          .semantics { heading() }
      ) {
        Text(
          text = activeSubPageTitle ?: "Profil",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 19.sp,
          color = AppTextPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.testTag("profil_header_title")
        )
        if (activeSubPageTitle != null) {
          Text(
            text = "Profil • Sous-page",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppSecondaryTeal,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        } else if (unseenSignalsCount > 0) {
          Text(
            text = "$unseenSignalsCount signal${if (unseenSignalsCount > 1) "s" else ""} actif${if (unseenSignalsCount > 1) "s" else ""} à consulter",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = AppSecondaryTeal,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
      }

      Spacer(modifier = Modifier.width(6.dp))

      // Icône du Portefeuille DRC à côté de l'icône Paramètres (cible >= 48.dp)
      BadgedBox(
        badge = {
          if (hasUnseenWalletSignal) {
            Box(
              modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(AppBadgeRed)
                .border(1.5.dp, AppWhite, CircleShape)
            )
          }
        }
      ) {
        Surface(
          onClick = onWalletClick,
          shape = CircleShape,
          color = Color.Transparent,
          shadowElevation = 3.dp,
          modifier = Modifier
            .size(48.dp)
            .semantics {
              contentDescription = "Ouvrir le Portefeuille DRC, solde disponible $drcBalance DRC"
            }
            .testTag("profil_header_wallet_icon_button")
        ) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .fillMaxSize()
              .background(
                Brush.linearGradient(
                  colors = listOf(Color(0xFF075E54), Color(0xFF128C7E), Color(0xFF1BAC61))
                ),
                shape = CircleShape
              )
          ) {
            Icon(
              imageVector = Icons.Filled.AccountBalanceWallet,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(22.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.width(6.dp))

      // Icône Réglages / Paramètres à droite (cible >= 48.dp)
      Surface(
        onClick = onSettingsClick,
        shape = CircleShape,
        color = AppSearchBarBg,
        modifier = Modifier
          .size(48.dp)
          .semantics {
            contentDescription = "Réglages et préférences du profil"
          }
          .testTag("profil_settings_icon_button")
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Filled.Settings,
            contentDescription = null,
            tint = AppTextPrimary,
            modifier = Modifier.size(22.dp)
          )
        }
      }
    }
  }
}

/**
 * Barre horizontale de bascule entre les livrables et états (Connecté, Profil incomplet, Non connecté, Chargement, Hors ligne, Spécifications)
 */
@Composable
private fun ProfileVariantSwitcherRow(
  currentMode: ProfileViewMode,
  unseenSignalsCount: Int,
  onSelectMode: (ProfileViewMode) -> Unit,
  onResetSignals: () -> Unit
) {
  Surface(
    color = AppWhite,
    modifier = Modifier.fillMaxWidth()
  ) {
    Column {
      LazyRow(
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .fillMaxWidth()
          .testTag("profil_variant_switcher_row")
      ) {
        items(ProfileViewMode.entries) { mode ->
          val selected = mode == currentMode
          Surface(
            onClick = { onSelectMode(mode) },
            shape = RoundedCornerShape(16.dp),
            color = if (selected) AppSecondaryTeal else AppSearchBarBg,
            border = if (selected) null else BorderStroke(1.dp, AppCardBorder),
            modifier = Modifier.testTag("profil_variant_chip_${mode.name.lowercase()}")
          ) {
            Text(
              text = mode.label,
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
              color = if (selected) Color.White else AppTextPrimary,
              maxLines = 1,
              softWrap = false,
              modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
            )
          }
        }

        if (unseenSignalsCount < ProfileSignalIds.allInitialSignalIds.size) {
          item {
            Surface(
              onClick = onResetSignals,
              shape = RoundedCornerShape(16.dp),
              color = AppHighlightBubble,
              border = BorderStroke(1.dp, AppPrimaryGreen.copy(alpha = 0.4f)),
              modifier = Modifier.testTag("profil_reset_signals_chip")
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.Refresh,
                  contentDescription = null,
                  tint = AppSecondaryTeal,
                  modifier = Modifier.size(13.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "Réinitialiser signaux",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.Bold,
                  color = AppSecondaryTeal,
                  maxLines = 1,
                  softWrap = false
                )
              }
            }
          }
        }
      }
      HorizontalDivider(color = AppSubtleDivider, thickness = 0.8.dp)
    }
  }
}

/**
 * Liste verticale principale du Profil (Ordre de focus logique : Bandeau hors ligne éventuel -> Carte d'identité -> Raccourcis rapides -> Sections de menu -> Déconnexion).
 */
@Composable
private fun ProfileMainScrollableList(
  listState: LazyListState,
  userName: String,
  userEmail: String,
  userPhone: String,
  avatarStyle: ProfileAvatarStyle,
  profileCompletionPercent: Int,
  nextCompletionStep: String,
  highlightIncompleteBanner: Boolean,
  isOfflineMode: Boolean,
  seenSignalIds: Set<String>,
  menuSections: List<ProfileMenuSectionSpec>,
  selectedSubPageId: String?,
  onAvatarClick: () -> Unit,
  onEditProfileClick: () -> Unit,
  onCompleteProfileStepClick: () -> Unit,
  onShortcutOrdersClick: () -> Unit,
  onShortcutCouponsClick: () -> Unit,
  onShortcutFavoritesClick: () -> Unit,
  onShortcutMessagesClick: () -> Unit,
  drcBalance: Int = 180,
  pendingDrcBalance: Int = 50,
  onOpenDrcWalletClick: () -> Unit = {},
  onMenuItemClick: (ProfileMenuItemSpec) -> Unit,
  onRetryOnlineClick: () -> Unit,
  onLogoutClick: () -> Unit,
  onDeleteAccountClick: () -> Unit
) {
  LazyColumn(
    state = listState,
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 112.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("profil_main_lazy_column")
  ) {
    // État Erreur / Hors ligne : message avec bouton « Réessayer », les réglages locaux restent accessibles
    if (isOfflineMode) {
      item(key = "offline_banner") {
        ProfileOfflineBannerCard(onRetryClick = onRetryOnlineClick)
      }
    }

    // 2. CARTE D'IDENTITÉ + BARRE DE COMPLÉTION DU PROFIL
    item(key = "identity_card") {
      ProfileIdentityCardComponent(
        userName = userName,
        userEmail = userEmail,
        userPhone = userPhone,
        avatarStyle = avatarStyle,
        loyaltyLevel = "Membre Gold",
        loyaltyPoints = 1450,
        completionPercent = profileCompletionPercent,
        nextStepText = nextCompletionStep,
        highlightIncomplete = highlightIncompleteBanner || profileCompletionPercent < 100,
        isCompleteSignalUnseen = ProfileSignalIds.SIGNAL_MENU_COMPLETE_PROFILE !in seenSignalIds && profileCompletionPercent < 100,
        onAvatarClick = onAvatarClick,
        onEditProfileClick = onEditProfileClick,
        onCompleteClick = onCompleteProfileStepClick
      )
    }

    // 2bis. CARTE D'ACCÈS DIRECT AU « PORTEFEUILLE DRC »
    item(key = "drc_wallet_quick_card") {
      Card(
        onClick = onOpenDrcWalletClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.2.dp, AppPrimaryGreen.copy(alpha = 0.45f)),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("profil_open_drc_wallet_card")
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
              .weight(1f)
              .padding(end = 10.dp)
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                  Brush.linearGradient(
                    colors = listOf(Color(0xFF075E54), Color(0xFF1BAC61))
                  )
                )
            ) {
              Icon(
                imageVector = Icons.Filled.AccountBalanceWallet,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(22.dp)
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = "Portefeuille DRC",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = 15.sp,
                  color = AppTextPrimary
                )
                if (ProfileSignalIds.SIGNAL_MENU_DRC_WALLET !in seenSignalIds) {
                  Spacer(modifier = Modifier.width(6.dp))
                  Surface(
                    shape = RoundedCornerShape(50),
                    color = AppHighlightBubble
                  ) {
                    Text(
                      text = if (drcBalance <= 25) "Solde faible" else "Recharge +$pendingDrcBalance DRC",
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = 10.sp,
                      color = AppSecondaryTeal,
                      modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                  }
                }
              }
              Text(
                text = "Solde : $drcBalance DRC (≈ $${String.format("%.2f", drcBalance * 0.10)}) • Acheter, Payer, Historique",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                color = AppTextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
            }
          }

          Surface(
            shape = RoundedCornerShape(10.dp),
            color = AppPrimaryGreen
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
            ) {
              Text(
                text = "Ouvrir",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 11.5.sp,
                color = Color.White
              )
              Spacer(modifier = Modifier.width(2.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp)
              )
            }
          }
        }
      }
    }

    // 3. RACCOURCIS RAPIDES (Rangée de 4 icônes avec libellé et badge)
    item(key = "quick_shortcuts") {
      ProfileQuickShortcutsRowComponent(
        hasOrdersStatusBadge = ProfileSignalIds.SIGNAL_SHORTCUT_ORDERS !in seenSignalIds,
        newCouponsCount = if (ProfileSignalIds.SIGNAL_SHORTCUT_COUPONS !in seenSignalIds) 2 else 0,
        hasFavoritePromoDot = ProfileSignalIds.SIGNAL_SHORTCUT_FAVORITES !in seenSignalIds,
        unreadMessagesCount = if (ProfileSignalIds.SIGNAL_SHORTCUT_MESSAGES !in seenSignalIds) 3 else 0,
        onOrdersClick = onShortcutOrdersClick,
        onCouponsClick = onShortcutCouponsClick,
        onFavoritesClick = onShortcutFavoritesClick,
        onMessagesClick = onShortcutMessagesClick
      )
    }

    // 4. SECTIONS DE MENU GROUPÉES (Mes achats, Mon compte, Avantages, Préférences, Aide, À propos)
    items(
      items = menuSections,
      key = { it.id }
    ) { section ->
      val isLocalSectionAccessibleOffline = section.id == "preferences" || section.id == "a_propos" || section.id == "aide"
      ProfileGroupedSectionCard(
        section = section,
        seenSignalIds = seenSignalIds,
        selectedSubPageId = selectedSubPageId,
        isDimmedOffline = isOfflineMode && !isLocalSectionAccessibleOffline,
        onItemClick = onMenuItemClick
      )
    }

    // 5. DÉCONNEXION : en bas, séparée visuellement, avec confirmation obligatoire
    item(key = "logout_and_sensitive_zone") {
      Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(top = 4.dp)
      ) {
        Surface(
          onClick = onLogoutClick,
          shape = RoundedCornerShape(16.dp),
          color = AppWhite,
          border = BorderStroke(1.dp, AppBadgeRed.copy(alpha = 0.35f)),
          shadowElevation = 1.dp,
          modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .semantics {
              contentDescription = "Déconnexion du compte, confirmation requise"
            }
            .testTag("profil_logout_button")
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.Logout,
              contentDescription = null,
              tint = AppBadgeRed,
              modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Déconnexion",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 15.sp,
              color = AppBadgeRed
            )
          }
        }

        // Action sensible secondaire : Suppression du compte avec confirmation obligatoire
        TextButton(
          onClick = onDeleteAccountClick,
          modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .heightIn(min = 48.dp)
            .testTag("profil_delete_account_button")
        ) {
          Icon(
            imageVector = Icons.Filled.DeleteOutline,
            contentDescription = null,
            tint = AppTextMuted,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "Supprimer mon compte ServiPlus",
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            color = AppTextMuted,
            fontWeight = FontWeight.Medium
          )
        }
      }
    }
  }
}

/**
 * COMPOSANT 1 & 2 : Carte d'identité + Barre de complétion du profil
 * - Avatar (photo ou initiales) avec bouton de modification (tap ouvre Appareil photo, Galerie, Supprimer)
 * - Nom, e-mail et numéro
 * - Statut fidélité (niveau, points)
 * - Barre de complétion du profil : « Profil complété à 70 % », prochain élément à remplir et bouton « Compléter »
 * - Bouton « Modifier le profil »
 */
@Composable
fun ProfileIdentityCardComponent(
  userName: String,
  userEmail: String,
  userPhone: String,
  avatarStyle: ProfileAvatarStyle,
  loyaltyLevel: String,
  loyaltyPoints: Int,
  completionPercent: Int,
  nextStepText: String,
  highlightIncomplete: Boolean,
  isCompleteSignalUnseen: Boolean,
  onAvatarClick: () -> Unit,
  onEditProfileClick: () -> Unit,
  onCompleteClick: () -> Unit
) {
  val animatedProgress by animateFloatAsState(
    targetValue = (completionPercent / 100f).coerceIn(0f, 1f),
    animationSpec = tween(durationMillis = 450),
    label = "profile_completion_progress"
  )

  Card(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = BorderStroke(
      width = if (highlightIncomplete && completionPercent < 100) 1.5.dp else 1.dp,
      color = if (highlightIncomplete && completionPercent < 100) Color(0xFFF59E0B) else AppCardBorder
    ),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("profil_identity_card")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      // Ligne supérieure : Avatar à bouton d'édition + Identité (Nom, e-mail, téléphone, statut fidélité)
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Avatar cliquable (>= 48.dp) avec bouton caméra superposé
        Box(
          contentAlignment = Alignment.BottomEnd,
          modifier = Modifier
            .size(72.dp)
            .clickable(onClick = onAvatarClick)
            .semantics {
              contentDescription = "Avatar de $userName (${avatarStyle.label}). Appuyer pour modifier la photo"
            }
            .testTag("profil_avatar_button")
        ) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .fillMaxSize()
              .clip(CircleShape)
              .background(
                Brush.linearGradient(
                  colors = listOf(avatarStyle.startColor, avatarStyle.endColor)
                )
              )
              .border(2.dp, AppPrimaryGreen.copy(alpha = 0.45f), CircleShape)
          ) {
            if (avatarStyle.hasPhotoBadge) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                  imageVector = Icons.Filled.Person,
                  contentDescription = null,
                  tint = Color.White.copy(alpha = 0.92f),
                  modifier = Modifier.size(30.dp)
                )
                Text(
                  text = avatarStyle.initials,
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.ExtraBold,
                  fontSize = 11.sp,
                  color = Color.White
                )
              }
            } else {
              Text(
                text = avatarStyle.initials,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 22.sp,
                color = Color.White
              )
            }
          }

          // Bouton de modification sur l'avatar
          Surface(
            shape = CircleShape,
            color = AppPrimaryGreen,
            shadowElevation = 3.dp,
            border = BorderStroke(1.5.dp, AppWhite),
            modifier = Modifier.size(26.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Filled.AddAPhoto,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(13.dp)
              )
            }
          }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Nom, e-mail, téléphone et badge de statut fidélité
        Column(
          modifier = Modifier.weight(1f),
          verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
          ) {
            Text(
              text = userName,
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 17.sp,
              color = AppTextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier
                .weight(1f, fill = false)
                .testTag("profil_user_name")
            )
            Icon(
              imageVector = Icons.Filled.Verified,
              contentDescription = "Compte vérifié",
              tint = AppPrimaryGreen,
              modifier = Modifier.size(16.dp)
            )
          }

          Text(
            text = userEmail,
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.5.sp,
            color = AppTextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )

          Text(
            text = userPhone,
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            color = AppTextMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )

          Spacer(modifier = Modifier.height(3.dp))

          // Statut fidélité (niveau, points)
          Surface(
            shape = RoundedCornerShape(50),
            color = Color(0xFFFFF8E1),
            border = BorderStroke(1.dp, Color(0xFFFFD54F)),
            modifier = Modifier.testTag("profil_loyalty_badge")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.WorkspacePremium,
                contentDescription = null,
                tint = Color(0xFFD97706),
                modifier = Modifier.size(14.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "$loyaltyLevel • $loyaltyPoints pts",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFB45309),
                maxLines = 1,
                softWrap = false
              )
            }
          }
        }
      }

      // Bouton « Modifier le profil » (cible >= 44px)
      OutlinedButton(
        onClick = onEditProfileClick,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, AppSecondaryTeal.copy(alpha = 0.45f)),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
        modifier = Modifier
          .fillMaxWidth()
          .heightIn(min = 44.dp)
          .testTag("profil_edit_profile_button")
      ) {
        Icon(
          imageVector = Icons.Filled.Edit,
          contentDescription = null,
          tint = AppSecondaryTeal,
          modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "Modifier le profil",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.sp,
          color = AppSecondaryTeal,
          maxLines = 1
        )
      }

      // Barre de complétion du profil : « Profil complété à 70 % », prochain élément à remplir et bouton « Compléter »
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (completionPercent < 100 && highlightIncomplete) {
          Color(0xFFFFFBEB)
        } else {
          AppHighlightBubble
        },
        border = BorderStroke(
          1.dp,
          if (completionPercent < 100 && highlightIncomplete) {
            Color(0xFFFCD34D)
          } else {
            AppPrimaryGreen.copy(alpha = 0.3f)
          }
        ),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("profil_completion_bar_card")
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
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
              // Pastille sans cloche si profil à compléter
              if (isCompleteSignalUnseen && completionPercent < 100) {
                Box(
                  modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(AppBadgeRed)
                )
                Spacer(modifier = Modifier.width(6.dp))
              }
              Text(
                text = "Profil complété à $completionPercent %",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 13.5.sp,
                color = AppTextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.testTag("profil_completion_label")
              )
            }

            Surface(
              shape = RoundedCornerShape(50),
              color = if (completionPercent >= 100) AppPrimaryGreen else Color(0xFFD97706)
            ) {
              Text(
                text = if (completionPercent >= 100) "Complet" else "+${100 - completionPercent} % restants",
                fontFamily = FontFamily.SansSerif,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
              )
            }
          }

          LinearProgressIndicator(
            progress = { animatedProgress },
            color = if (completionPercent >= 100) AppPrimaryGreen else AppSecondaryTeal,
            trackColor = Color.White,
            modifier = Modifier
              .fillMaxWidth()
              .height(8.dp)
              .clip(RoundedCornerShape(50))
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(
              text = nextStepText,
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.sp,
              color = AppTextSecondary,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
            )

            if (completionPercent < 100) {
              Button(
                onClick = onCompleteClick,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppSecondaryTeal),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                modifier = Modifier
                  .heightIn(min = 44.dp)
                  .testTag("profil_complete_action_button")
              ) {
                Text(
                  text = "Compléter",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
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
  }
}

/**
 * COMPOSANT 3 : Raccourcis rapides (Rangée de 4 icônes avec libellé et badge)
 * - Commandes (badge si changement de statut)
 * - Coupons (badge si nouveaux coupons)
 * - Favoris (pastille si un article est en promo)
 * - Messages (compteur de non-lus)
 */
@Composable
fun ProfileQuickShortcutsRowComponent(
  hasOrdersStatusBadge: Boolean,
  newCouponsCount: Int,
  hasFavoritePromoDot: Boolean,
  unreadMessagesCount: Int,
  onOrdersClick: () -> Unit,
  onCouponsClick: () -> Unit,
  onFavoritesClick: () -> Unit,
  onMessagesClick: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
    border = BorderStroke(1.dp, AppCardBorder),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("profil_quick_shortcuts_row")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 6.dp, vertical = 10.dp),
      horizontalArrangement = Arrangement.SpaceEvenly,
      verticalAlignment = Alignment.CenterVertically
    ) {
      // 1. Commandes
      ProfileShortcutBadgeItem(
        label = "Commandes",
        icon = Icons.Filled.ShoppingBag,
        badgeText = if (hasOrdersStatusBadge) "1" else null,
        showDotOnly = false,
        accessibleDescription = if (hasOrdersStatusBadge) {
          "Commandes, 1 changement de statut en cours"
        } else {
          "Commandes"
        },
        testTag = "profil_shortcut_orders",
        onClick = onOrdersClick,
        modifier = Modifier.weight(1f)
      )

      // 2. Coupons
      ProfileShortcutBadgeItem(
        label = "Coupons",
        icon = Icons.Filled.ConfirmationNumber,
        badgeText = if (newCouponsCount > 0) newCouponsCount.toString() else null,
        showDotOnly = false,
        accessibleDescription = if (newCouponsCount > 0) {
          "Coupons, $newCouponsCount nouveaux coupons"
        } else {
          "Coupons"
        },
        testTag = "profil_shortcut_coupons",
        onClick = onCouponsClick,
        modifier = Modifier.weight(1f)
      )

      // 3. Favoris (pastille si un article est en promo)
      ProfileShortcutBadgeItem(
        label = "Favoris",
        icon = Icons.Filled.Favorite,
        badgeText = null,
        showDotOnly = hasFavoritePromoDot,
        accessibleDescription = if (hasFavoritePromoDot) {
          "Favoris, 1 article favori en promotion"
        } else {
          "Favoris"
        },
        testTag = "profil_shortcut_favorites",
        onClick = onFavoritesClick,
        modifier = Modifier.weight(1f)
      )

      // 4. Messages (compteur de non-lus)
      ProfileShortcutBadgeItem(
        label = "Messages",
        icon = Icons.AutoMirrored.Filled.Message,
        badgeText = if (unreadMessagesCount > 0) unreadMessagesCount.toString() else null,
        showDotOnly = false,
        accessibleDescription = if (unreadMessagesCount > 0) {
          "Messages, $unreadMessagesCount messages non lus"
        } else {
          "Messages"
        },
        testTag = "profil_shortcut_messages",
        onClick = onMessagesClick,
        modifier = Modifier.weight(1f)
      )
    }
  }
}

@Composable
private fun ProfileShortcutBadgeItem(
  label: String,
  icon: ImageVector,
  badgeText: String?,
  showDotOnly: Boolean,
  accessibleDescription: String,
  testTag: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
    modifier = modifier
      .heightIn(min = 64.dp)
      .clip(RoundedCornerShape(12.dp))
      .clickable(onClick = onClick)
      .padding(vertical = 4.dp, horizontal = 2.dp)
      .semantics(mergeDescendants = true) {
        contentDescription = accessibleDescription
      }
      .testTag(testTag)
  ) {
    BadgedBox(
      badge = {
        if (badgeText != null) {
          Badge(
            containerColor = AppBadgeRed,
            contentColor = Color.White
          ) {
            Text(
              text = badgeText,
              fontFamily = FontFamily.SansSerif,
              fontSize = 10.sp,
              fontWeight = FontWeight.ExtraBold,
              color = Color.White
            )
          }
        } else if (showDotOnly) {
          Box(
            modifier = Modifier
              .size(10.dp)
              .clip(CircleShape)
              .background(AppBadgeRed)
              .border(1.5.dp, AppWhite, CircleShape)
          )
        }
      }
    ) {
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(44.dp)
          .clip(CircleShape)
          .background(AppHighlightBubble)
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = AppSecondaryTeal,
          modifier = Modifier.size(22.dp)
        )
      }
    }

    Spacer(modifier = Modifier.height(6.dp))

    Text(
      text = label,
      fontFamily = FontFamily.SansSerif,
      fontSize = 11.5.sp,
      fontWeight = FontWeight.Bold,
      color = AppTextPrimary,
      maxLines = 1,
      softWrap = false,
      overflow = TextOverflow.Ellipsis
    )
  }
}

/**
 * Section groupée de lignes de menu (Mes achats, Mon compte, Avantages, Préférences, Aide, À propos)
 */
@Composable
private fun ProfileGroupedSectionCard(
  section: ProfileMenuSectionSpec,
  seenSignalIds: Set<String>,
  selectedSubPageId: String?,
  isDimmedOffline: Boolean,
  onItemClick: (ProfileMenuItemSpec) -> Unit
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isDimmedOffline) AppWhite.copy(alpha = 0.78f) else AppWhite
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    border = BorderStroke(1.dp, AppCardBorder),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("profil_section_${section.id}")
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      // En-tête de section
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(start = 14.dp, end = 14.dp, top = 12.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(
          text = section.title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 14.sp,
          color = AppSecondaryTeal,
          modifier = Modifier.semantics { heading() }
        )

        if (isDimmedOffline) {
          Text(
            text = "Synchronisation requise",
            fontFamily = FontFamily.SansSerif,
            fontSize = 10.5.sp,
            color = AppTextMuted
          )
        } else if (section.id == "preferences") {
          Text(
            text = "Disponible hors ligne",
            fontFamily = FontFamily.SansSerif,
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Medium,
            color = AppPrimaryGreen
          )
        }
      }

      section.items.forEachIndexed { index, item ->
        val hasUnseenSignal = item.signalId != null && item.signalId !in seenSignalIds
        val isSelectedOnDesktop = selectedSubPageId == item.id

        ProfileMenuRowComponent(
          item = item,
          showActionSignal = hasUnseenSignal && item.actionDotLabel != null,
          showNewFeatureBadge = hasUnseenSignal && item.isNewFeature,
          isSelected = isSelectedOnDesktop,
          onClick = { onItemClick(item) }
        )

        if (index < section.items.lastIndex) {
          HorizontalDivider(
            color = AppSubtleDivider,
            thickness = 0.7.dp,
            modifier = Modifier.padding(start = 54.dp, end = 14.dp)
          )
        }
      }
    }
  }
}

/**
 * COMPOSANT 4 : Ligne de menu avec icône, libellé, sous-titre, pastille d'action ou libellé « Nouveau », et flèche.
 * Zones de toucher >= 48.dp, disparition du signal après consultation.
 */
@Composable
fun ProfileMenuRowComponent(
  item: ProfileMenuItemSpec,
  showActionSignal: Boolean,
  showNewFeatureBadge: Boolean,
  isSelected: Boolean = false,
  onClick: () -> Unit
) {
  val accessibleText = buildString {
    append(item.title)
    if (showActionSignal && item.actionDotLabel != null) {
      append(", action requise : ${item.actionDotLabel}")
    }
    if (showNewFeatureBadge) {
      append(", nouveauté")
    }
    if (item.trailingValue != null) {
      append(", valeur actuelle : ${item.trailingValue}")
    }
  }

  Row(
    modifier = Modifier
      .fillMaxWidth()
      .heightIn(min = 54.dp)
      .background(if (isSelected) AppHighlightBubble else Color.Transparent)
      .clickable(onClick = onClick)
      .padding(horizontal = 14.dp, vertical = 10.dp)
      .semantics(mergeDescendants = true) {
        contentDescription = accessibleText
      }
      .testTag("profil_menu_row_${item.id}"),
    verticalAlignment = Alignment.CenterVertically
  ) {
    // Icône avec pastille éventuelle
    BadgedBox(
      badge = {
        if (showActionSignal) {
          Box(
            modifier = Modifier
              .size(9.dp)
              .clip(CircleShape)
              .background(AppBadgeRed)
              .border(1.5.dp, AppWhite, CircleShape)
          )
        }
      }
    ) {
      Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
          .size(36.dp)
          .clip(RoundedCornerShape(10.dp))
          .background(if (isSelected) AppWhite else AppSearchBarBg)
      ) {
        Icon(
          imageVector = item.icon,
          contentDescription = null,
          tint = if (isSelected) AppPrimaryGreen else AppSecondaryTeal,
          modifier = Modifier.size(19.dp)
        )
      }
    }

    Spacer(modifier = Modifier.width(12.dp))

    // Libellé et sous-texte
    Column(
      modifier = Modifier.weight(1f),
      verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        Text(
          text = item.title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.5.sp,
          color = AppTextPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f, fill = false)
        )

        // Libellé « Nouveau » sur les fonctionnalités récentes
        if (showNewFeatureBadge) {
          Surface(
            shape = RoundedCornerShape(50),
            color = AppPrimaryGreen
          ) {
            Text(
              text = "Nouveau",
              fontFamily = FontFamily.SansSerif,
              fontSize = 9.5.sp,
              fontWeight = FontWeight.ExtraBold,
              color = Color.White,
              maxLines = 1,
              softWrap = false,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
            )
          }
        }
      }

      Text(
        text = item.subtitle,
        fontFamily = FontFamily.SansSerif,
        fontSize = 11.5.sp,
        color = AppTextSecondary,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    }

    Spacer(modifier = Modifier.width(8.dp))

    // Pastille d'action explicite ou valeur courante à droite
    if (showActionSignal && item.actionDotLabel != null) {
      Surface(
        shape = RoundedCornerShape(50),
        color = Color(0xFFFEF2F2),
        border = BorderStroke(1.dp, AppBadgeRed.copy(alpha = 0.35f))
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        ) {
          Box(
            modifier = Modifier
              .size(6.dp)
              .clip(CircleShape)
              .background(AppBadgeRed)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = item.actionDotLabel,
            fontFamily = FontFamily.SansSerif,
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Bold,
            color = AppBadgeRed,
            maxLines = 1,
            softWrap = false
          )
        }
      }
      Spacer(modifier = Modifier.width(4.dp))
    } else if (item.trailingValue != null) {
      Text(
        text = item.trailingValue,
        fontFamily = FontFamily.SansSerif,
        fontSize = 11.5.sp,
        fontWeight = FontWeight.SemiBold,
        color = AppSecondaryTeal,
        maxLines = 1,
        softWrap = false,
        modifier = Modifier.padding(end = 4.dp)
      )
    }

    Icon(
      imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
      contentDescription = null,
      tint = AppTextMuted,
      modifier = Modifier.size(20.dp)
    )
  }
}

/**
 * Sous-page interactive lorsqu'on touche une ligne de menu (ou panneau de droite sur Desktop/Tablette).
 */
@Composable
private fun ProfileSubPageDetailPanel(
  item: ProfileMenuItemSpec,
  isDesktopSidePanel: Boolean,
  selectedLanguage: String,
  onSelectLanguage: (String) -> Unit,
  selectedCurrency: String,
  onSelectCurrency: (String) -> Unit,
  selectedCountry: String,
  onSelectCountry: (String) -> Unit,
  pushOrderAlerts: Boolean,
  onToggleOrderAlerts: (Boolean) -> Unit,
  pushPromoAlerts: Boolean,
  onTogglePromoAlerts: (Boolean) -> Unit,
  pushFavoritePriceDrops: Boolean,
  onToggleFavoritePriceDrops: (Boolean) -> Unit,
  pushVendorMessages: Boolean,
  onToggleVendorMessages: (Boolean) -> Unit,
  isDarkTheme: Boolean,
  onToggleDarkMode: () -> Unit,
  onEditProfileClick: () -> Unit,
  onNavigateToOffersCoupons: () -> Unit,
  onBackToProfile: () -> Unit,
  onShowSnackbar: (String) -> Unit
) {
  Card(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    border = BorderStroke(1.dp, AppCardBorder),
    modifier = Modifier
      .fillMaxSize()
      .testTag("profil_subpage_panel_${item.id}")
  ) {
    LazyColumn(
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
      modifier = Modifier.fillMaxSize()
    ) {
      // En-tête de la sous-page
      item {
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
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(AppHighlightBubble)
            ) {
              Icon(
                imageVector = item.icon,
                contentDescription = null,
                tint = AppSecondaryTeal,
                modifier = Modifier.size(22.dp)
              )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = item.title,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp,
                color = AppTextPrimary
              )
              Text(
                text = item.subtitle,
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.sp,
                color = AppTextSecondary
              )
            }
          }

          if (!isDesktopSidePanel) {
            OutlinedButton(
              onClick = onBackToProfile,
              shape = RoundedCornerShape(10.dp),
              contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
              modifier = Modifier
                .heightIn(min = 44.dp)
                .testTag("profil_subpage_back_btn")
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text("Profil", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
          }
        }
      }

      item {
        HorizontalDivider(color = AppSubtleDivider)
      }

      // Contenu spécifique selon la sous-page choisie
      when (item.id) {
        "pref_notifications" -> {
          item {
            Text(
              text = "Choisissez quelles alertes sont poussées par notification :",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 13.5.sp,
              color = AppTextPrimary
            )
          }
          item {
            NotificationPreferenceToggleRow(
              title = "Suivi des commandes et livraisons",
              subtitle = "Changement de statut, livreur en approche à Goma",
              checked = pushOrderAlerts,
              onCheckedChange = onToggleOrderAlerts
            )
          }
          item {
            NotificationPreferenceToggleRow(
              title = "Nouveaux coupons et ventes flash",
              subtitle = "Codes promo exclusifs et offres limitées",
              checked = pushPromoAlerts,
              onCheckedChange = onTogglePromoAlerts
            )
          }
          item {
            NotificationPreferenceToggleRow(
              title = "Baisses de prix sur mes favoris",
              subtitle = "Alerte dès qu'un produit enregistré passe en promo",
              checked = pushFavoritePriceDrops,
              onCheckedChange = onToggleFavoritePriceDrops
            )
          }
          item {
            NotificationPreferenceToggleRow(
              title = "Messages directs des vendeurs et prestataires",
              subtitle = "Devis plomberie, disponibilité stock et réponses",
              checked = pushVendorMessages,
              onCheckedChange = onToggleVendorMessages
            )
          }
          item {
            NotificationPreferenceToggleRow(
              title = "Apparence Mode Sombre",
              subtitle = "Confort visuel nocturne sur tout ServiPlus",
              checked = isDarkTheme,
              onCheckedChange = { onToggleDarkMode() }
            )
          }
        }

        "pref_language" -> {
          val languages = listOf(
            "Français (RDC)",
            "Kiswahili (Est RDC)",
            "English (International)",
            "Lingala"
          )
          items(languages) { lang ->
            SelectableOptionCard(
              title = lang,
              subtitle = if (lang == selectedLanguage) "Langue active de l'application" else "Appuyer pour appliquer",
              selected = lang == selectedLanguage,
              onClick = { onSelectLanguage(lang) }
            )
          }
        }

        "pref_currency" -> {
          val currencies = listOf(
            "USD ($) & CDF (FC)",
            "Dollar américain (USD $)",
            "Franc congolais (CDF FC)"
          )
          items(currencies) { curr ->
            SelectableOptionCard(
              title = curr,
              subtitle = if (curr == selectedCurrency) "Devise active pour le panier et les offres" else "Taux indicatif : 1 $ = 2 850 FC",
              selected = curr == selectedCurrency,
              onClick = { onSelectCurrency(curr) }
            )
          }
        }

        "pref_country" -> {
          val zones = listOf(
            "RD Congo — Goma",
            "RD Congo — Bukavu",
            "RD Congo — Kinshasa",
            "RD Congo — Lubumbashi"
          )
          items(zones) { zone ->
            SelectableOptionCard(
              title = zone,
              subtitle = "Catalogue local et frais de livraison adaptés",
              selected = zone == selectedCountry,
              onClick = { onSelectCountry(zone) }
            )
          }
        }

        "orders_active" -> {
          item {
            SubPageInfoBox(
              badge = "En cours de livraison",
              title = "Commande #SP-8492 • Kit Panneau Solaire 500W",
              description = "Expédié par Kivu Solar Tech • Livreur en route vers Quartier Himbi, Goma (arrivée estimée : 15h30).",
              actionLabel = "Confirmer la réception",
              onActionClick = { onShowSnackbar("Réception confirmée pour la commande #SP-8492") }
            )
          }
          item {
            SubPageInfoBox(
              badge = "Intervention planifiée",
              title = "Service #SP-8479 • Maintenance Groupe Électrogène",
              description = "Rendez-vous confirmé demain à 09h00 avec Kivu Électro Services.",
              actionLabel = "Modifier l'horaire",
              onActionClick = { onShowSnackbar("Demande de modification d'horaire envoyée au technicien") }
            )
          }
        }

        "orders_reviews" -> {
          item {
            SubPageInfoBox(
              badge = "Avis en attente (+50 pts)",
              title = "Smartphone Galaxy A54 5G (256 Go)",
              description = "Livré il y a 3 jours par Goma Digital Store. Votre note aide la communauté de Goma.",
              actionLabel = "Donner 5 étoiles ★",
              onActionClick = { onShowSnackbar("Merci ! Votre avis 5★ a été publié (+50 pts fidélité)") }
            )
          }
          item {
            SubPageInfoBox(
              badge = "Avis en attente (+50 pts)",
              title = "Plomberie Sanitaire Express",
              description = "Intervention réalisée par M. Jean-Luc à Katindo.",
              actionLabel = "Donner 5 étoiles ★",
              onActionClick = { onShowSnackbar("Merci ! Votre avis sur le service a été publié") }
            )
          }
        }

        "account_payments" -> {
          item {
            SubPageInfoBox(
              badge = "Par défaut",
              title = "M-Pesa Vodacom (+243 994 120 850)",
              description = "Paiement instantané validé sans frais supplémentaires.",
              actionLabel = "Vérifié",
              onActionClick = { onShowSnackbar("Compte M-Pesa actif par défaut") }
            )
          }
          item {
            SubPageInfoBox(
              badge = "Carte expirée — Action requise",
              title = "Carte Visa EquityBCDC •••• 4821",
              description = "Expirée le 09/26. Mettez à jour la date d'expiration pour vos achats internationaux.",
              actionLabel = "Mettre à jour la carte",
              onActionClick = { onShowSnackbar("Carte Visa mise à jour avec succès") }
            )
          }
        }

        "perks_giftcards", "perks_loyalty", "perks_referral" -> {
          item {
            SubPageInfoBox(
              badge = "Avantage Membre Gold",
              title = "1 450 Points ServiPlus disponibles (≈ 14,50 $)",
              description = "Cumulez des points à chaque commande à Goma et convertissez-les en coupons de réduction immédiate.",
              actionLabel = "Voir mes coupons dans Offres",
              onActionClick = onNavigateToOffersCoupons
            )
          }
        }

        else -> {
          item {
            SubPageInfoBox(
              badge = "Section ${item.title}",
              title = item.title,
              description = "${item.subtitle}. Toutes vos informations sont synchronisées et protégées sur votre compte ServiPlus.",
              actionLabel = "Modifier mes informations",
              onActionClick = onEditProfileClick
            )
          }
        }
      }
    }
  }
}

@Composable
private fun NotificationPreferenceToggleRow(
  title: String,
  subtitle: String,
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = AppSearchBarBg,
    modifier = Modifier
      .fillMaxWidth()
      .clickable { onCheckedChange(!checked) }
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Column(modifier = Modifier.weight(1f).padding(end = 10.dp)) {
        Text(
          text = title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.sp,
          color = AppTextPrimary
        )
        Text(
          text = subtitle,
          fontFamily = FontFamily.SansSerif,
          fontSize = 11.5.sp,
          color = AppTextSecondary
        )
      }
      Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = SwitchDefaults.colors(
          checkedThumbColor = Color.White,
          checkedTrackColor = AppPrimaryGreen
        )
      )
    }
  }
}

@Composable
private fun SelectableOptionCard(
  title: String,
  subtitle: String,
  selected: Boolean,
  onClick: () -> Unit
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(12.dp),
    color = if (selected) AppHighlightBubble else AppSearchBarBg,
    border = BorderStroke(1.dp, if (selected) AppPrimaryGreen else AppCardBorder),
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.5.sp,
          color = AppTextPrimary
        )
        Text(
          text = subtitle,
          fontFamily = FontFamily.SansSerif,
          fontSize = 11.5.sp,
          color = AppTextSecondary
        )
      }
      if (selected) {
        Icon(
          imageVector = Icons.Filled.CheckCircle,
          contentDescription = "Sélectionné",
          tint = AppPrimaryGreen,
          modifier = Modifier.size(20.dp)
        )
      }
    }
  }
}

@Composable
private fun SubPageInfoBox(
  badge: String,
  title: String,
  description: String,
  actionLabel: String,
  onActionClick: () -> Unit
) {
  Surface(
    shape = RoundedCornerShape(14.dp),
    color = AppSearchBarBg,
    border = BorderStroke(1.dp, AppCardBorder),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Surface(
        shape = RoundedCornerShape(50),
        color = AppHighlightBubble
      ) {
        Text(
          text = badge,
          fontFamily = FontFamily.SansSerif,
          fontSize = 10.5.sp,
          fontWeight = FontWeight.Bold,
          color = AppSecondaryTeal,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
      }
      Text(
        text = title,
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 14.5.sp,
        color = AppTextPrimary
      )
      Text(
        text = description,
        fontFamily = FontFamily.SansSerif,
        fontSize = 12.5.sp,
        color = AppTextSecondary
      )
      Button(
        onClick = onActionClick,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = AppSecondaryTeal),
        modifier = Modifier.heightIn(min = 44.dp)
      ) {
        Text(
          text = actionLabel,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 12.5.sp,
          color = Color.White
        )
      }
    }
  }
}

/**
 * État Non connecté : illustration, texte d’accueil, boutons « Se connecter » et « Créer un compte », puis liens utiles (Aide, Langue, À propos).
 */
@Composable
private fun ProfileUnauthenticatedView(
  selectedLanguage: String,
  onSignInClick: () -> Unit,
  onCreateAccountClick: () -> Unit,
  onOpenUtilityLink: (String) -> Unit
) {
  LazyColumn(
    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 112.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = Modifier
      .fillMaxSize()
      .testTag("profil_unauthenticated_view")
  ) {
    item {
      Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, AppCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
        ) {
          // Illustration d'accueil
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(84.dp)
              .clip(CircleShape)
              .background(
                Brush.linearGradient(
                  listOf(AppHighlightBubble, AppPrimaryGreen.copy(alpha = 0.25f))
                )
              )
          ) {
            Icon(
              imageVector = Icons.Filled.Person,
              contentDescription = null,
              tint = AppSecondaryTeal,
              modifier = Modifier.size(44.dp)
            )
          }

          Text(
            text = "Bienvenue sur votre espace ServiPlus",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 18.sp,
            color = AppTextPrimary,
            textAlign = TextAlign.Center
          )

          Text(
            text = "Connectez-vous pour suivre vos commandes en temps réel à Goma, retrouver vos favoris, appliquer vos coupons et cumuler des points de fidélité.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 13.sp,
            color = AppTextSecondary,
            textAlign = TextAlign.Center
          )

          Spacer(modifier = Modifier.height(4.dp))

          // Bouton « Se connecter »
          Button(
            onClick = onSignInClick,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 48.dp)
              .testTag("profil_signin_button")
          ) {
            Icon(
              imageVector = Icons.Filled.Person,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Se connecter",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 14.5.sp,
              color = Color.White
            )
          }

          // Bouton « Créer un compte »
          OutlinedButton(
            onClick = onCreateAccountClick,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.5.dp, AppSecondaryTeal),
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 48.dp)
              .testTag("profil_create_account_button")
          ) {
            Icon(
              imageVector = Icons.Filled.PersonAdd,
              contentDescription = null,
              tint = AppSecondaryTeal,
              modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Créer un compte",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 14.5.sp,
              color = AppSecondaryTeal
            )
          }
        }
      }
    }

    // Liens utiles accessibles hors connexion : Aide, Langue, À propos
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, AppCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = "Liens utiles",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppSecondaryTeal,
            modifier = Modifier.padding(start = 14.dp, end = 14.dp, top = 12.dp, bottom = 4.dp)
          )

          ProfileMenuRowComponent(
            item = ProfileMenuItemSpec(
              id = "help_center",
              sectionId = "aide",
              title = "Aide et support client",
              subtitle = "Questions fréquentes et assistance à Goma",
              icon = Icons.AutoMirrored.Filled.HelpOutline
            ),
            showActionSignal = false,
            showNewFeatureBadge = false,
            onClick = { onOpenUtilityLink("help_center") }
          )
          HorizontalDivider(color = AppSubtleDivider, modifier = Modifier.padding(horizontal = 14.dp))

          ProfileMenuRowComponent(
            item = ProfileMenuItemSpec(
              id = "pref_language",
              sectionId = "preferences",
              title = "Langue",
              subtitle = "Modifier la langue d'affichage",
              icon = Icons.Filled.Language,
              trailingValue = selectedLanguage
            ),
            showActionSignal = false,
            showNewFeatureBadge = false,
            onClick = { onOpenUtilityLink("pref_language") }
          )
          HorizontalDivider(color = AppSubtleDivider, modifier = Modifier.padding(horizontal = 14.dp))

          ProfileMenuRowComponent(
            item = ProfileMenuItemSpec(
              id = "about_terms",
              sectionId = "a_propos",
              title = "À propos de ServiPlus",
              subtitle = "Conditions d'utilisation, confidentialité et version v2.4.0",
              icon = Icons.Filled.Info
            ),
            showActionSignal = false,
            showNewFeatureBadge = false,
            onClick = { onOpenUtilityLink("about_terms") }
          )
        }
      }
    }
  }
}

/**
 * État Chargement : Squelettes de la carte d'identité, des raccourcis et des lignes de menu.
 */
@Composable
private fun ProfileLoadingSkeletonsView() {
  val shimmer = rememberServiSkeletonBrush()

  LazyColumn(
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 112.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("profil_loading_skeleton_view")
  ) {
    // Squelette de la carte d'identité
    item {
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, AppCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(shimmer)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(
              modifier = Modifier.weight(1f),
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              Box(
                modifier = Modifier
                  .fillMaxWidth(0.65f)
                  .height(16.dp)
                  .clip(RoundedCornerShape(6.dp))
                  .background(shimmer)
              )
              Box(
                modifier = Modifier
                  .fillMaxWidth(0.8f)
                  .height(12.dp)
                  .clip(RoundedCornerShape(6.dp))
                  .background(shimmer)
              )
              Box(
                modifier = Modifier
                  .width(130.dp)
                  .height(22.dp)
                  .clip(RoundedCornerShape(50))
                  .background(shimmer)
              )
            }
          }
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .height(68.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(shimmer)
          )
        }
      }
    }

    // Squelette des 4 raccourcis rapides
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, AppCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          horizontalArrangement = Arrangement.SpaceEvenly
        ) {
          repeat(4) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
              Box(
                modifier = Modifier
                  .size(44.dp)
                  .clip(CircleShape)
                  .background(shimmer)
              )
              Spacer(modifier = Modifier.height(6.dp))
              Box(
                modifier = Modifier
                  .width(56.dp)
                  .height(10.dp)
                  .clip(RoundedCornerShape(4.dp))
                  .background(shimmer)
              )
            }
          }
        }
      }
    }

    // Squelettes des sections de lignes
    items(3) {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, AppCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Box(
            modifier = Modifier
              .width(110.dp)
              .height(14.dp)
              .clip(RoundedCornerShape(4.dp))
              .background(shimmer)
          )
          repeat(3) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier = Modifier
                  .size(36.dp)
                  .clip(RoundedCornerShape(10.dp))
                  .background(shimmer)
              )
              Spacer(modifier = Modifier.width(12.dp))
              Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                Box(
                  modifier = Modifier
                    .fillMaxWidth(0.55f)
                    .height(13.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(shimmer)
                )
                Box(
                  modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(10.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(shimmer)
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
 * Bandeau d'état Erreur / Hors ligne : message avec bouton « Réessayer », les réglages locaux restent accessibles.
 */
@Composable
private fun ProfileOfflineBannerCard(
  onRetryClick: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB)),
    border = BorderStroke(1.dp, Color(0xFFF59E0B)),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("profil_offline_banner")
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
          tint = Color(0xFFD97706),
          modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column {
          Text(
            text = "Mode hors ligne • Synchronisation interrompue",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = Color(0xFF92400E)
          )
          Text(
            text = "Vos réglages locaux (Préférences, Langue, Devise, Aide) restent directement accessibles.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            color = Color(0xFFB45309)
          )
        }
      }

      Button(
        onClick = onRetryClick,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD97706)),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
        modifier = Modifier
          .heightIn(min = 44.dp)
          .testTag("profil_offline_retry_button")
      ) {
        Text(
          text = "Réessayer",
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
}

/**
 * Livrable : Spécifications des 4 composants clés (Carte d'identité, Barre de complétion, Raccourcis à badge, Ligne de menu).
 */
@Composable
private fun ProfileComponentSpecificationsView(
  onBackToDefault: () -> Unit
) {
  val specs = listOf(
    Triple(
      "1. Carte d’identité (ProfileIdentityCardComponent)",
      "Avatar 72.dp cliquable avec badge caméra 26.dp (Appareil photo, Galerie, Supprimer), Nom + badge vérifié, e-mail, téléphone Mobile Money, puce de statut fidélité (Membre Gold • 1 450 pts) et bouton « Modifier le profil » (cible >= 44.dp).",
      " États : Connecté, Profil incomplet (bordure ambrée), Chargement (shimmer)."
    ),
    Triple(
      "2. Barre de complétion (ProfileCompletionBar)",
      "Jauge animée LinearProgressIndicator 8.dp (« Profil complété à 70 % »), pastille d'action sans cloche si incomplet, indication du prochain élément à remplir et bouton d'action « Compléter ».",
      " Passe automatiquement à 100 % et efface le signal une fois complété."
    ),
    Triple(
      "3. Raccourcis à badge (ProfileQuickShortcutsRowComponent)",
      "Grille horizontale de 4 cibles >= 48.dp : Commandes (badge statut), Coupons (badge compteur accessible « 2 nouveaux coupons »), Favoris (pastille promo), Messages (compteur non-lus).",
      " Chaque signal disparaît dès que le raccourci est consulté."
    ),
    Triple(
      "4. Ligne de menu (ProfileMenuRowComponent)",
      "Hauteur minimale 54.dp, icône 36.dp sur fond doux, titre + sous-titre, signaux sans cloche (pastille « Carte expirée », « 2 avis en attente », « Coupon reçu » ou badge « Nouveau ») et chevron droit.",
      " Responsive : ouvre une sous-page plein écran sur Mobile et alimente le panneau latéral droit sur Desktop (>= 700.dp)."
    )
  )

  LazyColumn(
    contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 12.dp, bottom = 112.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("profil_specifications_view")
  ) {
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(
          text = "Spécifications des composants Profil",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.sp,
          color = AppTextPrimary
        )
        TextButton(onClick = onBackToDefault) {
          Text("Voir la maquette", color = AppSecondaryTeal, fontWeight = FontWeight.Bold)
        }
      }
    }

    items(specs) { (title, details, behavior) ->
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, AppCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Text(
            text = title,
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.sp,
            color = AppSecondaryTeal
          )
          Text(
            text = details,
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.5.sp,
            color = AppTextPrimary
          )
          Text(
            text = behavior.trim(),
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Medium,
            color = AppPrimaryGreen
          )
        }
      }
    }
  }
}

@Composable
private fun AvatarSourceOptionRow(
  icon: ImageVector,
  title: String,
  subtitle: String,
  selected: Boolean,
  isDestructive: Boolean = false,
  onClick: () -> Unit
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(12.dp),
    color = if (selected) AppHighlightBubble else AppSearchBarBg,
    border = BorderStroke(
      1.dp,
      when {
        selected -> AppPrimaryGreen
        isDestructive -> AppBadgeRed.copy(alpha = 0.3f)
        else -> AppCardBorder
      }
    ),
    modifier = Modifier
      .fillMaxWidth()
      .heightIn(min = 48.dp)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (isDestructive) AppBadgeRed else AppSecondaryTeal,
        modifier = Modifier.size(20.dp)
      )
      Spacer(modifier = Modifier.width(10.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.sp,
          color = if (isDestructive) AppBadgeRed else AppTextPrimary
        )
        Text(
          text = subtitle,
          fontFamily = FontFamily.SansSerif,
          fontSize = 11.sp,
          color = AppTextSecondary
        )
      }
    }
  }
}
