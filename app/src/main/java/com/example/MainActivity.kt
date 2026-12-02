package com.example

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.app.Activity
import android.graphics.Color as AndroidColor
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.view.animation.DecelerateInterpolator
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.animation.doOnEnd
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.model.ChatPreviewEntry
import com.example.model.MarketplaceItem
import com.example.model.ServiPlusSampleData
import com.example.model.ServiPlusTab
import com.example.ui.components.ActiveOverlayDialog
import com.example.ui.components.ServiPlusBottomNavigation
import com.example.ui.components.ServiPlusDrawerContent
import com.example.ui.components.ServiPlusOverlayDialogHost
import com.example.ui.components.ServiPlusPageContainer
import com.example.ui.components.ServiPlusQuickMessageFab
import com.example.ui.components.ServiPlusSearchAndQrRow
import com.example.ui.components.ServiPlusTopBar
import com.example.ui.theme.AppScreenBackground
import com.example.ui.theme.AppWhite
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  @Volatile
  private var isInitialFrameReady = false

  override fun onCreate(savedInstanceState: Bundle?) {
    // 1. Initialisation immédiate de l'API officielle AndroidX SplashScreen avant super.onCreate()
    val splashScreen = installSplashScreen()
    splashScreen.setKeepOnScreenCondition { !isInitialFrameReady }
    splashScreen.setOnExitAnimationListener { splashScreenViewProvider ->
      val splashView = splashScreenViewProvider.view
      val iconView = splashScreenViewProvider.iconView

      val fadeOut = ObjectAnimator.ofFloat(splashView, View.ALPHA, 1f, 0f)
      val scaleX = ObjectAnimator.ofFloat(iconView, View.SCALE_X, 1f, 1.14f)
      val scaleY = ObjectAnimator.ofFloat(iconView, View.SCALE_Y, 1f, 1.14f)

      AnimatorSet().apply {
        interpolator = DecelerateInterpolator()
        duration = 160L
        playTogether(fadeOut, scaleX, scaleY)
        doOnEnd { splashScreenViewProvider.remove() }
        start()
      }
    }

    // 2. Configuration immédiate Edge-to-Edge avant setContent pour éviter une double passe de layout au démarrage
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT),
      navigationBarStyle = SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
    )
    super.onCreate(savedInstanceState)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
      window.attributes = window.attributes.apply {
        layoutInDisplayCutoutMode =
          WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
      }
    }

    // Indique que l'activité est prête dès la création du graphe Compose
    isInitialFrameReady = true

    setContent {
      var isDarkThemeUserSetting by rememberSaveable { mutableStateOf<Boolean?>(null) }
      val isDark = isDarkThemeUserSetting ?: isSystemInDarkTheme()

      // Libère le drawable de fond système dès que le premier frame Compose est affiché (zéro overdraw GPU)
      LaunchedEffect(Unit) {
        window.setBackgroundDrawable(null)
      }

      DisposableEffect(isDark) {
        enableEdgeToEdge(
          statusBarStyle = if (isDark) {
            SystemBarStyle.dark(AndroidColor.TRANSPARENT)
          } else {
            SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
          },
          navigationBarStyle = if (isDark) {
            SystemBarStyle.dark(AndroidColor.TRANSPARENT)
          } else {
            SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
          }
        )
        window.statusBarColor = AndroidColor.TRANSPARENT
        window.navigationBarColor = AndroidColor.TRANSPARENT
        onDispose {}
      }

      MyApplicationTheme(darkTheme = isDark) {
        var showLaunchLogoScreen by remember { mutableStateOf(true) }

        LaunchedEffect(Unit) {
          kotlinx.coroutines.delay(520L)
          showLaunchLogoScreen = false
        }

        Box(modifier = Modifier.fillMaxSize()) {
          ServiPlusMainScreen(
            isDarkTheme = isDark,
            onToggleDarkMode = {
              isDarkThemeUserSetting = !isDark
            }
          )

          // Écran de démarrage rapide affichant systématiquement le vrai logo officiel ServiPlus à chaque lancement
          AnimatedVisibility(
            visible = showLaunchLogoScreen,
            enter = fadeIn(animationSpec = tween(durationMillis = 120)),
            exit = fadeOut(animationSpec = tween(durationMillis = 220))
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .fillMaxSize()
                .background(if (isDark) Color(0xFF0B141A) else Color.White)
                .testTag("serviplus_startup_splash_screen")
            ) {
              Column(
                horizontalAlignment = Alignment.CenterHorizontally
              ) {
                com.example.ui.components.ServiPlusBrandLogo(
                  size = 128.dp,
                  modifier = Modifier.padding(bottom = 14.dp)
                )
                androidx.compose.material3.Text(
                  text = "ServiPlus",
                  fontFamily = androidx.compose.ui.text.font.FontFamily.SansSerif,
                  fontWeight = androidx.compose.ui.text.font.FontWeight.ExtraBold,
                  fontSize = androidx.compose.ui.unit.TextUnit(26f, androidx.compose.ui.unit.TextUnitType.Sp),
                  color = if (isDark) Color.White else com.example.ui.theme.AppPrimaryGreen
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
fun ServiPlusMainScreen(
  isDarkTheme: Boolean = false,
  onToggleDarkMode: () -> Unit = {}
) {
  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
  val scope = rememberCoroutineScope()
  val snackbarHostState = remember { SnackbarHostState() }
  val view = LocalView.current

  var currentTab by rememberSaveable { mutableStateOf(ServiPlusTab.ACCUEIL) }
  var selectedLocation by rememberSaveable { mutableStateOf("Goma") }
  var searchQuery by rememberSaveable { mutableStateOf("") }
  var selectedCategoryId by rememberSaveable { mutableStateOf<String?>(null) }
  var isSkeletonPreviewMode by rememberSaveable { mutableStateOf(false) }
  var isQuickFabExpanded by rememberSaveable { mutableStateOf(false) }
  var activeDialog by rememberSaveable { mutableStateOf(ActiveOverlayDialog.NONE) }

  // État de visibilité de la barre d'état système (heure, date, batterie, réseau), de l'en-tête et des menus du bas
  var areBarsVisible by rememberSaveable { mutableStateOf(true) }

  // Sur les menus Catégories, Panier, Offres et Profil : l'en-tête dédié, les menus du bas et la barre système de l'heure restent toujours immobiles
  val isFixedBarsTab = currentTab == ServiPlusTab.CATEGORIE ||
    currentTab == ServiPlusTab.PANIER ||
    currentTab == ServiPlusTab.OFFRES ||
    currentTab == ServiPlusTab.PROFIL
  val effectiveBarsVisible = areBarsVisible || isFixedBarsTab

  LaunchedEffect(currentTab) {
    if (isFixedBarsTab) {
      areBarsVisible = true
    }
  }

  // Masquer / Afficher la barre supérieure système uniquement sur le fil d'accueil lors du défilement.
  // Dans la fenêtre Discussions et sur les menus Catégories, Panier et Offres, la barre système (heure, date, batterie, réseau) reste toujours immobile.
  LaunchedEffect(view, effectiveBarsVisible, activeDialog, currentTab) {
    val activityWindow = (view.context as? Activity)?.window ?: return@LaunchedEffect
    val insetsController = WindowCompat.getInsetsController(activityWindow, activityWindow.decorView)
    insetsController.systemBarsBehavior =
      WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    if (
      activeDialog == ActiveOverlayDialog.MESSAGES ||
      activeDialog == ActiveOverlayDialog.NOTIFICATIONS ||
      effectiveBarsVisible
    ) {
      insetsController.show(WindowInsetsCompat.Type.statusBars())
    } else {
      insetsController.hide(WindowInsetsCompat.Type.statusBars())
    }
  }

  // Détection fluide du sens de défilement (active uniquement hors menus à barres fixes Catégories, Panier et Offres) :
  // - Défilement en montant (doigt vers le haut, dy < 0) -> Cacher la barre système (heure, date, batterie, réseau), l'en-tête et le menu du bas
  // - Défilement en descendant (doigt vers le bas, dy > 0) -> Afficher la barre système, l'en-tête et le menu du bas
  val scrollBarsConnection = remember(isFixedBarsTab) {
    var accumulatedDy = 0f
    object : NestedScrollConnection {
      override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
        if (isFixedBarsTab) {
          if (!areBarsVisible) {
            areBarsVisible = true
          }
          return Offset.Zero
        }
        val dy = available.y
        if ((dy < 0f && accumulatedDy > 0f) || (dy > 0f && accumulatedDy < 0f)) {
          accumulatedDy = 0f
        }
        accumulatedDy += dy
        if (accumulatedDy < -10f && areBarsVisible) {
          areBarsVisible = false
          isQuickFabExpanded = false
          accumulatedDy = 0f
        } else if (accumulatedDy > 10f && !areBarsVisible) {
          areBarsVisible = true
          accumulatedDy = 0f
        }
        return Offset.Zero
      }
    }
  }

  val cartItems = remember {
    mutableStateMapOf<MarketplaceItem, Int>().apply {
      put(ServiPlusSampleData.marketplaceItems[0], 1)
      put(ServiPlusSampleData.marketplaceItems[1], 2)
    }
  }

  val messages = remember {
    mutableStateListOf<ChatPreviewEntry>().apply {
      addAll(ServiPlusSampleData.messages)
    }
  }

  // Suivi des offres, coupons et signaux de profil consultés (calculs mémorisés pour un démarrage et un scroll ultra-fluides)
  var seenOfferIds by rememberSaveable { mutableStateOf(emptySet<String>()) }
  var seenCouponIds by rememberSaveable { mutableStateOf(emptySet<String>()) }
  var seenProfileSignalIds by rememberSaveable { mutableStateOf(emptySet<String>()) }
  var openDrcWalletFromHomeTrigger by remember { mutableIntStateOf(0) }
  val unseenOffersCount = remember(seenOfferIds) {
    com.example.ui.components.ServiPlusOffresSampleData.initialOffers.count {
      it.isNewOffer && !it.isExpired && it.id !in seenOfferIds
    }
  }
  val unseenProfileSignalsCount = remember(seenProfileSignalIds) {
    com.example.ui.components.ProfileSignalIds.allInitialSignalIds.count {
      it !in seenProfileSignalIds
    }
  }

  // Sélecteur photo Android sans permission pour le bouton "Image" de la barre de recherche
  val photoPickerLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.PickVisualMedia()
  ) { uri ->
    if (uri != null) {
      searchQuery = "Photo sélectionnée (Goma)"
      areBarsVisible = true
      scope.launch {
        snackbarHostState.showSnackbar("Recherche visuelle lancée à $selectedLocation")
      }
    }
  }

  // Gestion du bouton Retour système pour les sous-écrans et tiroirs
  BackHandler(
    enabled = drawerState.isOpen ||
      activeDialog != ActiveOverlayDialog.NONE ||
      isQuickFabExpanded ||
      currentTab != ServiPlusTab.ACCUEIL
  ) {
    when {
      drawerState.isOpen -> scope.launch { drawerState.close() }
      activeDialog != ActiveOverlayDialog.NONE -> activeDialog = ActiveOverlayDialog.NONE
      isQuickFabExpanded -> isQuickFabExpanded = false
      currentTab != ServiPlusTab.ACCUEIL -> {
        currentTab = ServiPlusTab.ACCUEIL
        areBarsVisible = true
      }
    }
  }

  val totalCartCount = cartItems.values.sum()

  ModalNavigationDrawer(
    drawerState = drawerState,
    drawerContent = {
      ServiPlusDrawerContent(
        currentTab = currentTab,
        selectedLocation = selectedLocation,
        isSkeletonMode = isSkeletonPreviewMode,
        onSelectTab = {
          currentTab = it
          areBarsVisible = true
        },
        onToggleSkeletonMode = {
          isSkeletonPreviewMode = !isSkeletonPreviewMode
          areBarsVisible = true
        },
        onOpenLocationPicker = { activeDialog = ActiveOverlayDialog.LOCATION_PICKER },
        isDarkTheme = isDarkTheme,
        onToggleDarkMode = onToggleDarkMode,
        onCloseDrawer = { scope.launch { drawerState.close() } }
      )
    }
  ) {
    Scaffold(
      modifier = Modifier
        .fillMaxSize()
        .nestedScroll(scrollBarsConnection),
      containerColor = AppScreenBackground,
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      topBar = {
        // Sur les onglets Catégorie, Offres, Panier et Profil, l'en-tête dédié est affiché directement dans la fenêtre
        AnimatedVisibility(
          visible = effectiveBarsVisible &&
            currentTab != ServiPlusTab.CATEGORIE &&
            currentTab != ServiPlusTab.OFFRES &&
            currentTab != ServiPlusTab.PANIER &&
            currentTab != ServiPlusTab.PROFIL,
          enter = slideInVertically(
            animationSpec = tween(durationMillis = 240),
            initialOffsetY = { -it }
          ) + expandVertically(animationSpec = tween(durationMillis = 240)) + fadeIn(tween(200)),
          exit = slideOutVertically(
            animationSpec = tween(durationMillis = 240),
            targetOffsetY = { -it }
          ) + shrinkVertically(animationSpec = tween(durationMillis = 240)) + fadeOut(tween(180))
        ) {
          Column(modifier = Modifier.background(AppWhite)) {
            // 1. Barre supérieure : Menu hamburger, Nom ServiPlus (sans logo), Goma, Notifications (+9), Messagerie (+9), Mode Sombre
            ServiPlusTopBar(
              selectedLocation = selectedLocation,
              notificationBadgeText = "+9",
              messageBadgeText = "+9",
              onHamburgerClick = { scope.launch { drawerState.open() } },
              onLocationClick = { activeDialog = ActiveOverlayDialog.LOCATION_PICKER },
              onNotificationsClick = { activeDialog = ActiveOverlayDialog.NOTIFICATIONS },
              onMessagesClick = { activeDialog = ActiveOverlayDialog.MESSAGES },
              isDarkTheme = isDarkTheme,
              onToggleDarkMode = onToggleDarkMode
            )

            // 2. Barre de recherche avec suggestions dynamiques des services tendances à Goma + bouton QR Code
            ServiPlusSearchAndQrRow(
              searchQuery = searchQuery,
              onSearchQueryChange = {
                searchQuery = it
                areBarsVisible = true
              },
              onImageSearchClick = { activeDialog = ActiveOverlayDialog.IMAGE_SEARCH },
              onMicSearchClick = { activeDialog = ActiveOverlayDialog.VOICE_SEARCH },
              onSearchSubmit = {
                selectedCategoryId = null
                currentTab = ServiPlusTab.ACCUEIL
                areBarsVisible = true
                scope.launch {
                  val msg = if (searchQuery.isBlank()) {
                    "Affichage de tous les services à $selectedLocation"
                  } else {
                    "Recherche de « $searchQuery » à $selectedLocation"
                  }
                  snackbarHostState.showSnackbar(msg)
                }
              },
              onQrScannerClick = { activeDialog = ActiveOverlayDialog.QR_SCANNER },
              selectedLocation = selectedLocation,
              onSelectSuggestion = { suggestion ->
                searchQuery = suggestion.searchKeyword
                selectedCategoryId = null
                currentTab = ServiPlusTab.ACCUEIL
                areBarsVisible = true
                scope.launch {
                  snackbarHostState.showSnackbar(
                    "Service tendance à Goma : ${suggestion.title} (${suggestion.neighborhood})"
                  )
                }
              },
              onSelectTrendingKeyword = { keyword ->
                searchQuery = keyword
                selectedCategoryId = null
                currentTab = ServiPlusTab.ACCUEIL
                areBarsVisible = true
                scope.launch {
                  snackbarHostState.showSnackbar("Tendance Goma : « $keyword »")
                }
              },
              onOrderSuggestedItem = { suggestion ->
                val matchedItem = ServiPlusSampleData.allMarketplaceItems.find {
                  it.id == suggestion.marketplaceItemId
                } ?: MarketplaceItem(
                  id = suggestion.marketplaceItemId ?: suggestion.id,
                  title = suggestion.title,
                  category = suggestion.category,
                  neighborhood = suggestion.neighborhood,
                  priceUsd = suggestion.priceUsd,
                  oldPriceUsd = null,
                  rating = suggestion.rating,
                  badge = "Tendance"
                )
                cartItems[matchedItem] = (cartItems[matchedItem] ?: 0) + 1
                scope.launch {
                  snackbarHostState.showSnackbar("${matchedItem.title} ajouté au panier")
                }
              }
            )
          }
        }
      }
    ) { innerPadding ->
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(AppScreenBackground)
          .padding(innerPadding)
      ) {
        // 3. Au milieu : Squelette de changement de page + Contenu par onglet
        ServiPlusPageContainer(
          currentTab = currentTab,
          isSkeletonPreviewMode = isSkeletonPreviewMode,
          onToggleSkeletonMode = { isSkeletonPreviewMode = !isSkeletonPreviewMode },
          selectedLocation = selectedLocation,
          searchQuery = searchQuery,
          selectedCategoryId = selectedCategoryId,
          onSelectCategory = { selectedCategoryId = it },
          cartItems = cartItems,
          onAddToCart = { item ->
            cartItems[item] = (cartItems[item] ?: 0) + 1
            scope.launch {
              snackbarHostState.showSnackbar("${item.title} ajouté au panier")
            }
          },
          onRemoveFromCart = { item ->
            val current = cartItems[item] ?: 0
            if (current <= 1) {
              cartItems.remove(item)
            } else {
              cartItems[item] = current - 1
            }
          },
          onTabChange = {
            currentTab = it
            areBarsVisible = true
          },
          onOpenChatWithVendor = { vendorName ->
            activeDialog = ActiveOverlayDialog.MESSAGES
          },
          isDarkTheme = isDarkTheme,
          onToggleDarkMode = onToggleDarkMode,
          onUpdateSearchQuery = { newQuery ->
            searchQuery = newQuery
            selectedCategoryId = null
          },
          seenOfferIds = seenOfferIds,
          onMarkOfferSeen = { offerId ->
            seenOfferIds = seenOfferIds + offerId
          },
          seenCouponIds = seenCouponIds,
          onMarkAllCouponsSeen = {
            seenCouponIds = com.example.ui.components.ServiPlusOffresSampleData.availableCoupons.map { it.id }.toSet()
          },
          onApplyCouponSnackbar = { code ->
            scope.launch {
              snackbarHostState.showSnackbar("Coupon « $code » activé pour votre panier à $selectedLocation")
            }
          },
          onDeleteItemCompletely = { item ->
            cartItems.remove(item)
          },
          onClearAllCart = {
            cartItems.clear()
          },
          onRestoreDefaultCart = {
            cartItems.clear()
            cartItems[ServiPlusSampleData.marketplaceItems[0]] = 1
            cartItems[ServiPlusSampleData.marketplaceItems[1]] = 2
          },
          onOpenFavorites = {
            activeDialog = ActiveOverlayDialog.NOTIFICATIONS
          },
          onOpenMessages = {
            activeDialog = ActiveOverlayDialog.MESSAGES
          },
          onOrderSuccess = { msg ->
            scope.launch {
              snackbarHostState.showSnackbar(msg)
            }
          },
          seenProfileSignalIds = seenProfileSignalIds,
          onMarkProfileSignalSeen = { signalId ->
            seenProfileSignalIds = seenProfileSignalIds + signalId
          },
          onResetProfileSignals = {
            seenProfileSignalIds = emptySet()
          },
          externalOpenDrcWalletFromHomeTrigger = openDrcWalletFromHomeTrigger
        )

        // 4. Menu en bas avec bouton Panier surélevé et encoche incurvée (glissement fluide sans jamais couper le bouton Panier)
        AnimatedVisibility(
          visible = effectiveBarsVisible,
          enter = slideInVertically(
            animationSpec = tween(durationMillis = 240),
            initialOffsetY = { it }
          ) + fadeIn(tween(180)),
          exit = slideOutVertically(
            animationSpec = tween(durationMillis = 240),
            targetOffsetY = { it }
          ) + fadeOut(tween(180)),
          modifier = Modifier.align(Alignment.BottomCenter)
        ) {
          ServiPlusBottomNavigation(
            currentTab = currentTab,
            cartCount = totalCartCount,
            unseenOffersCount = unseenOffersCount,
            unseenProfileSignalsCount = unseenProfileSignalsCount,
            onTabSelected = { tab ->
              currentTab = tab
              isQuickFabExpanded = false
              areBarsVisible = true
            }
          )
        }

        // 5. Deux boutons flottants empilés verticalement dans le coin inférieur droit :
        //    - Icône Portefeuille (en haut, sur la page d'accueil, sans texte ni solde, avec pastille discrète)
        //    - Bouton Message (en bas, inchangé)
        //    Restent fixes pendant le scroll et se réduisent/s'effacent légèrement lors d'un défilement rapide vers le bas
        val fabBottomPadding by animateDpAsState(
          targetValue = if (effectiveBarsVisible) 84.dp else 20.dp,
          animationSpec = tween(durationMillis = 220),
          label = "stacked_fabs_bottom_padding"
        )
        AnimatedVisibility(
          visible = currentTab == ServiPlusTab.ACCUEIL || (effectiveBarsVisible && currentTab != ServiPlusTab.CATEGORIE),
          enter = slideInVertically(initialOffsetY = { it * 2 }) + fadeIn(),
          exit = slideOutVertically(targetOffsetY = { it * 2 }) + fadeOut(),
          modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(end = 14.dp, bottom = fabBottomPadding)
        ) {
          ServiPlusQuickMessageFab(
            expanded = isQuickFabExpanded,
            onToggleExpand = { isQuickFabExpanded = !isQuickFabExpanded },
            onQuickMessageVendor = {
              isQuickFabExpanded = false
              activeDialog = ActiveOverlayDialog.MESSAGES
            },
            onQuickExpressService = {
              isQuickFabExpanded = false
              currentTab = ServiPlusTab.CATEGORIE
              scope.launch {
                snackbarHostState.showSnackbar("Demande d'intervention rapide à $selectedLocation")
              }
            },
            onQuickSupportGoma = {
              isQuickFabExpanded = false
              activeDialog = ActiveOverlayDialog.MESSAGES
            },
            showWalletFab = currentTab == ServiPlusTab.ACCUEIL,
            showWalletSignalDot = com.example.ui.components.ProfileSignalIds.SIGNAL_MENU_DRC_WALLET !in seenProfileSignalIds,
            onWalletFabClick = {
              isQuickFabExpanded = false
              seenProfileSignalIds = seenProfileSignalIds + com.example.ui.components.ProfileSignalIds.SIGNAL_MENU_DRC_WALLET
              openDrcWalletFromHomeTrigger++
              currentTab = ServiPlusTab.PROFIL
              areBarsVisible = true
            },
            isCompactOnScroll = !effectiveBarsVisible
          )
        }
      }
    }
  }

  // Fenêtres modales interactives (Localisation Goma, Notifications +9, Messagerie +9, Image, Micro, QR Code)
  ServiPlusOverlayDialogHost(
    activeDialog = activeDialog,
    districts = ServiPlusSampleData.gomaDistricts,
    selectedLocation = selectedLocation,
    notifications = ServiPlusSampleData.notifications,
    messages = messages,
    onSelectLocation = { newLoc ->
      selectedLocation = newLoc
      scope.launch {
        snackbarHostState.showSnackbar("Localisation mise à jour : $newLoc")
      }
    },
    onPickGalleryPhoto = {
      photoPickerLauncher.launch(
        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
      )
    },
    onApplySearchKeyword = { keyword ->
      searchQuery = keyword
      currentTab = ServiPlusTab.ACCUEIL
      areBarsVisible = true
    },
    onSendMessage = { text ->
      messages.add(
        0,
        ChatPreviewEntry(
          id = "m_${messages.size + 1}",
          senderName = "Vous → Support Goma",
          role = selectedLocation,
          lastMessage = "Vous : $text",
          timeAgo = "À l'instant",
          unreadCount = 0,
          isOutgoing = true,
          isUnanswered = true
        )
      )
      scope.launch {
        snackbarHostState.showSnackbar("Message envoyé au vendeur ServiPlus")
      }
    },
    onAddToCart = { item ->
      val currentQty = cartItems[item] ?: 0
      cartItems[item] = currentQty + 1
      scope.launch {
        snackbarHostState.showSnackbar("Ajouté au panier : ${item.title}")
      }
    },
    onOpenMessages = {
      activeDialog = ActiveOverlayDialog.MESSAGES
    },
    onDismiss = { activeDialog = ActiveOverlayDialog.NONE }
  )
}

@Preview(showBackground = true)
@Composable
fun ServiPlusMainScreenPreview() {
  MyApplicationTheme {
    ServiPlusMainScreen()
  }
}
