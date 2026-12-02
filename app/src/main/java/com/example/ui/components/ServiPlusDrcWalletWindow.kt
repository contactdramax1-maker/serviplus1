package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.CurrencyBitcoin
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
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
import java.util.Locale

private val WalletCardBorder: Color
  @Composable get() = AppSubtleDivider

/**
 * Taux de conversion officiel des crédits DRC :
 * 1 DRC = 0.10 USD = 285 CDF = 0.092 EUR
 * (ex: 50 DRC = 5.00 USD = 14 250 CDF = 4.60 EUR)
 */
enum class DrcLocalCurrency(
  val code: String,
  val symbol: String,
  val ratePerDrc: Double,
  val spokenUnit: String
) {
  USD("USD", "$", 0.10, "dollars"),
  CDF("CDF", "FC", 285.0, "francs congolais"),
  EUR("EUR", "€", 0.092, "euros");

  fun formatEquivalent(drcAmount: Int): String {
    val value = drcAmount * ratePerDrc
    return if (this == CDF) {
      String.format(Locale.FRANCE, "%,.0f %s", value, symbol)
    } else {
      String.format(Locale.US, "%.2f %s", value, symbol)
    }
  }

  fun accessibleEquivalent(drcAmount: Int): String {
    val value = drcAmount * ratePerDrc
    val formattedNumber = if (this == CDF) {
      String.format(Locale.FRANCE, "%.0f", value)
    } else {
      String.format(Locale.US, "%.1f", value).removeSuffix(".0")
    }
    return "$drcAmount DRC, soit environ $formattedNumber $spokenUnit"
  }
}

/**
 * Variantes et états de la Fenêtre Portefeuille DRC (Livrables attendus)
 */
enum class DrcWalletViewState(val label: String) {
  DEFAULT("Portefeuille (Défaut)"),
  BUY_5_STEPS("Achat DRC (5 étapes)"),
  CART_SERVICE_PAY("Payer avec DRC"),
  FIRST_ACCESS("Premier accès"),
  LOW_OR_ZERO_BALANCE("Solde faible / 0"),
  PENDING_PAYMENT("Paiement en attente"),
  FAILED_PAYMENT("Échec de paiement"),
  LOADING("Chargement"),
  OFFLINE("Hors ligne"),
  SPECIFICATIONS("Spécifications")
}

/**
 * Filtres de l'historique des transactions DRC
 */
enum class DrcTransactionFilter(val label: String) {
  ALL("Tout"),
  PURCHASES("Achats de DRC"),
  EXPENSES("Dépenses"),
  TRANSFERS("Envois"),
  REFUNDS("Remboursements")
}

/**
 * Statut d'une transaction DRC
 */
enum class DrcTransactionStatus(
  val label: String,
  val badgeBg: Color,
  val badgeTextColor: Color
) {
  SUCCESS("Réussi", Color(0xFFDCFCE7), Color(0xFF15803D)),
  PENDING("En attente", Color(0xFFFEF3C7), Color(0xFFB45309)),
  FAILED("Échoué", Color(0xFFFEE2E2), Color(0xFFB91C1C)),
  REFUNDED("Remboursé", Color(0xFFE0F2FE), Color(0xFF0369A1))
}

/**
 * Modèle d'une ligne d'historique de transaction DRC
 */
data class DrcTransactionEntry(
  val id: String,
  val referenceCode: String,
  val filterCategory: DrcTransactionFilter,
  val typeLabel: String,
  val title: String,
  val subtitle: String,
  val drcAmount: Int, // positif = entrant (+), négatif = sortant (-)
  val dateTimeText: String,
  val status: DrcTransactionStatus,
  val paymentMethodUsed: String,
  val feeText: String,
  val isUnseenSignal: Boolean = false
)

/**
 * Option de moyen de paiement pour l'achat de DRC (Étape 2/5)
 */
data class DrcPaymentMethodOption(
  val id: String,
  val title: String,
  val subtitle: String,
  val feePercent: Double,
  val fixedFeeUsd: Double,
  val processingDelay: String,
  val icon: ImageVector
)

/**
 * Méthode de validation sécurisée (Étape 4/5)
 */
enum class DrcSecurityAuthMethod(val label: String, val icon: ImageVector) {
  PIN("Code PIN (4 chiffres)", Icons.Filled.Lock),
  BIOMETRIC("Biométrie (Empreinte)", Icons.Filled.Fingerprint),
  SMS_OTP("Code reçu par SMS", Icons.Filled.Sms)
}

/**
 * Données initiales de démonstration du Portefeuille DRC
 */
object ServiPlusDrcWalletSampleData {
  val paymentMethods = listOf(
    DrcPaymentMethodOption(
      id = "pm_mobile_money",
      title = "Mobile Money (M-Pesa, Airtel, Orange)",
      subtitle = "Numéro lié : +243 994 120 850 • Goma",
      feePercent = 1.0,
      fixedFeeUsd = 0.0,
      processingDelay = "Instantané (< 10 sec)",
      icon = Icons.Filled.PhoneAndroid
    ),
    DrcPaymentMethodOption(
      id = "pm_bank_card",
      title = "Carte bancaire (Visa / Mastercard)",
      subtitle = "EquityBCDC / Rawbank • 3D Secure",
      feePercent = 2.5,
      fixedFeeUsd = 0.20,
      processingDelay = "Immédiat",
      icon = Icons.Filled.CreditCard
    ),
    DrcPaymentMethodOption(
      id = "pm_bank_transfer",
      title = "Virement bancaire local",
      subtitle = "Compte ServiPlus Nord-Kivu SARL",
      feePercent = 0.0,
      fixedFeeUsd = 0.0,
      processingDelay = "Validation sous 1 à 2h",
      icon = Icons.Filled.AccountBalance
    ),
    DrcPaymentMethodOption(
      id = "pm_crypto",
      title = "Crypto-monnaie (USDT / USDC)",
      subtitle = "Réseau TRC-20 / Polygon rapide",
      feePercent = 0.5,
      fixedFeeUsd = 0.0,
      processingDelay = "~2 minutes",
      icon = Icons.Filled.CurrencyBitcoin
    )
  )

  val initialTransactions = listOf(
    DrcTransactionEntry(
      id = "tx_1",
      referenceCode = "DRC-2026-9084",
      filterCategory = DrcTransactionFilter.REFUNDS,
      typeLabel = "Remboursement",
      title = "Remboursement Commande #1198",
      subtitle = "Article indisponible • Recrédité sur votre solde DRC",
      drcAmount = +40,
      dateTimeText = "Aujourd'hui, 11:20",
      status = DrcTransactionStatus.REFUNDED,
      paymentMethodUsed = "Crédit Portefeuille DRC",
      feeText = "0,00 $ (Aucun frais)",
      isUnseenSignal = true
    ),
    DrcTransactionEntry(
      id = "tx_2",
      referenceCode = "DRC-2026-9071",
      filterCategory = DrcTransactionFilter.PURCHASES,
      typeLabel = "Recharge",
      title = "Recharge +50 DRC (Virement Rawbank)",
      subtitle = "En cours de confirmation bancaire",
      drcAmount = +50,
      dateTimeText = "Aujourd'hui, 10:05",
      status = DrcTransactionStatus.PENDING,
      paymentMethodUsed = "Virement bancaire local",
      feeText = "0,00 $ (Sans frais)",
      isUnseenSignal = true
    ),
    DrcTransactionEntry(
      id = "tx_3",
      referenceCode = "DRC-2026-8992",
      filterCategory = DrcTransactionFilter.EXPENSES,
      typeLabel = "Service : plomberie",
      title = "Service : plomberie (Pro Plomberie Katindo)",
      subtitle = "Réservation intervention sanitaire express",
      drcAmount = -65,
      dateTimeText = "Hier, 16:40",
      status = DrcTransactionStatus.SUCCESS,
      paymentMethodUsed = "Solde Portefeuille DRC",
      feeText = "0,00 $ (Paiement interne gratuit)"
    ),
    DrcTransactionEntry(
      id = "tx_4",
      referenceCode = "DRC-2026-8940",
      filterCategory = DrcTransactionFilter.EXPENSES,
      typeLabel = "Commande #1234",
      title = "Commande #1234 • Panier Fraîcheur Kivu",
      subtitle = "Marché Birere, Goma • Paiement mixte DRC + M-Pesa",
      drcAmount = -85,
      dateTimeText = "15 nov., 14:15",
      status = DrcTransactionStatus.SUCCESS,
      paymentMethodUsed = "85 DRC + 10,00 $ M-Pesa",
      feeText = "0,00 $"
    ),
    DrcTransactionEntry(
      id = "tx_5",
      referenceCode = "DRC-2026-8890",
      filterCategory = DrcTransactionFilter.PURCHASES,
      typeLabel = "Recharge",
      title = "Recharge +200 DRC via M-Pesa",
      subtitle = "Paiement mobile +243 994 120 850",
      drcAmount = +200,
      dateTimeText = "14 nov., 09:30",
      status = DrcTransactionStatus.SUCCESS,
      paymentMethodUsed = "Mobile Money (M-Pesa)",
      feeText = "0,20 $ (1 %)"
    ),
    DrcTransactionEntry(
      id = "tx_6",
      referenceCode = "DRC-2026-8835",
      filterCategory = DrcTransactionFilter.TRANSFERS,
      typeLabel = "Envoi contact",
      title = "Envoi à Amani Kivu Solaire",
      subtitle = "Acompte technicien • Himbi, Goma",
      drcAmount = -30,
      dateTimeText = "12 nov., 18:12",
      status = DrcTransactionStatus.SUCCESS,
      paymentMethodUsed = "Transfert P2P ServiPlus",
      feeText = "0,00 $ (Gratuit entre membres)"
    ),
    DrcTransactionEntry(
      id = "tx_7",
      referenceCode = "DRC-2026-8790",
      filterCategory = DrcTransactionFilter.PURCHASES,
      typeLabel = "Recharge",
      title = "Recharge +100 DRC (Carte Visa •••• 4821)",
      subtitle = "Refusé : date d'expiration de la carte dépassée",
      drcAmount = +100,
      dateTimeText = "10 nov., 20:04",
      status = DrcTransactionStatus.FAILED,
      paymentMethodUsed = "Carte Visa •••• 4821",
      feeText = "Non débité"
    )
  )
}

/**
 * Point d'entrée principal de l'écran « Portefeuille DRC » en Jetpack Compose :
 * - Carte solde avec bouton Masquer / Afficher le solde (toggle visibility)
 * - Rangée de 4 boutons d'action rapide (Acheter des DRC, Payer, Envoyer, Historique)
 * - Placeholder de chargement par squelette (Skeleton loader) pour la liste des transactions
 */
@Composable
fun PortefeuilleDrcScreen(
  drcBalance: Int = 180,
  pendingDrcBalance: Int = 50,
  onUpdateDrcBalance: (Int) -> Unit = {},
  onBackClick: () -> Unit = {},
  onUseDrcInCart: () -> Unit = {},
  modifier: Modifier = Modifier
) {
  ServiPlusDrcWalletFullScreenWindow(
    drcBalance = drcBalance,
    pendingDrcBalance = pendingDrcBalance,
    onUpdateDrcBalance = onUpdateDrcBalance,
    onReturnToProfileOrCart = onBackClick,
    onUseDrcInCart = onUseDrcInCart,
    modifier = modifier
  )
}

/**
 * Fenêtre complète « Portefeuille DRC » (ouverte depuis Profil ou depuis « Recharger » au Panier).
 */
@Composable
fun ServiPlusDrcWalletFullScreenWindow(
  drcBalance: Int,
  pendingDrcBalance: Int,
  onUpdateDrcBalance: (Int) -> Unit,
  returnedFromCart: Boolean = false,
  cartTotalUsd: Double = 36.50,
  onReturnToProfileOrCart: () -> Unit,
  onUseDrcInCart: () -> Unit,
  onMarkWalletSignalSeen: () -> Unit = {},
  onShowSnackbar: (String) -> Unit = {},
  modifier: Modifier = Modifier
) {
  val coroutineScope = rememberCoroutineScope()
  var viewState by rememberSaveable { mutableStateOf(DrcWalletViewState.DEFAULT) }
  var selectedCurrency by rememberSaveable { mutableStateOf(DrcLocalCurrency.USD) }
  var isBalanceHidden by rememberSaveable { mutableStateOf(false) }
  var selectedHistoryFilter by rememberSaveable { mutableStateOf(DrcTransactionFilter.ALL) }
  var isHistorySignalSeen by rememberSaveable { mutableStateOf(false) }
  var isTransactionsSkeletonActive by rememberSaveable { mutableStateOf(false) }

  // États de sécurité & plafonds
  var isIdentityVerifiedKyc by rememberSaveable { mutableStateOf(false) }
  var dailyRechargeLimitDrc by rememberSaveable { mutableIntStateOf(1000) }
  var dailySpendLimitDrc by rememberSaveable { mutableIntStateOf(800) }
  var requirePinForEveryPayment by rememberSaveable { mutableStateOf(true) }
  var unusualActivityAlertEnabled by rememberSaveable { mutableStateOf(true) }

  // Boîtes de dialogue modales (Aide, Sécurité & Plafonds, Envoi à un contact, Payer/Scanner, Détail Transaction)
  var showHelpDialog by rememberSaveable { mutableStateOf(false) }
  var showSecuritySettingsDialog by rememberSaveable { mutableStateOf(false) }
  var showSendToContactDialog by rememberSaveable { mutableStateOf(false) }
  var showQuickPayScannerDialog by rememberSaveable { mutableStateOf(false) }
  var selectedTransactionForDetail by remember { mutableStateOf<DrcTransactionEntry?>(null) }

  // Liste dynamique des transactions
  val transactions = remember {
    mutableStateListOf<DrcTransactionEntry>().apply {
      addAll(ServiPlusDrcWalletSampleData.initialTransactions)
    }
  }

  // États du parcours d'achat en 5 étapes
  var purchaseStep by rememberSaveable { mutableIntStateOf(1) }
  var purchaseDrcAmountInput by rememberSaveable { mutableStateOf("50") }
  var selectedPaymentMethodId by rememberSaveable { mutableStateOf("pm_mobile_money") }
  var acceptedTermsInStep3 by rememberSaveable { mutableStateOf(false) }
  var selectedAuthMethod by rememberSaveable { mutableStateOf(DrcSecurityAuthMethod.PIN) }
  var enteredPinDigits by rememberSaveable { mutableStateOf("") }
  var lastCompletedPurchaseRef by rememberSaveable { mutableStateOf("DRC-2026-9105") }
  var lastCompletedPurchaseAmount by rememberSaveable { mutableIntStateOf(50) }

  // Gestion du bouton Retour matériel Android
  BackHandler {
    if (viewState == DrcWalletViewState.BUY_5_STEPS && purchaseStep > 1 && purchaseStep < 5) {
      purchaseStep -= 1
    } else if (viewState != DrcWalletViewState.DEFAULT) {
      viewState = DrcWalletViewState.DEFAULT
    } else {
      onReturnToProfileOrCart()
    }
  }

  // Solde affiché selon la variante active (pour démontrer Solde faible / 0 facilement)
  val effectiveBalance = when (viewState) {
    DrcWalletViewState.LOW_OR_ZERO_BALANCE -> if (drcBalance > 20) 15 else drcBalance
    DrcWalletViewState.FIRST_ACCESS -> 0
    else -> drcBalance
  }
  val isLowBalance = effectiveBalance in 1..25
  val isZeroBalance = effectiveBalance <= 0

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(AppScreenBackground)
      .testTag("drc_wallet_fullscreen_window")
  ) {
    // 1. EN-TÊTE FIXE : Bouton retour vers Profil (ou Panier), Titre « Portefeuille DRC », Icône d'aide et Icône de sécurité
    DrcWalletHeaderBar(
      returnedFromCart = returnedFromCart,
      onBackClick = {
        if (viewState != DrcWalletViewState.DEFAULT) {
          viewState = DrcWalletViewState.DEFAULT
        } else {
          onReturnToProfileOrCart()
        }
      },
      onHelpClick = { showHelpDialog = true },
      onSecurityClick = { showSecuritySettingsDialog = true }
    )

    // Sélecteur horizontal des livrables et variantes attendus
    DrcWalletVariantSwitcherBar(
      currentViewState = viewState,
      onSelectViewState = { state ->
        viewState = state
        if (state == DrcWalletViewState.BUY_5_STEPS) {
          purchaseStep = 1
          enteredPinDigits = ""
        }
      }
    )

    // Contenu principal adaptatif (Mobile : empilé / plein écran ; Desktop >= 700.dp : Carte solde à gauche, Historique/Parcours à droite)
    BoxWithConstraints(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
    ) {
      val isWideDesktop = maxWidth >= 700.dp

      when (viewState) {
        DrcWalletViewState.LOADING -> {
          DrcWalletLoadingSkeletonsView()
        }

        DrcWalletViewState.FIRST_ACCESS -> {
          DrcWalletFirstAccessIntroView(
            onActivateWallet = {
              onUpdateDrcBalance(drcBalance.coerceAtLeast(50))
              viewState = DrcWalletViewState.DEFAULT
              onShowSnackbar("Portefeuille DRC activé avec succès !")
            }
          )
        }

        DrcWalletViewState.SPECIFICATIONS -> {
          DrcWalletSpecificationsView(
            onBackToWallet = { viewState = DrcWalletViewState.DEFAULT }
          )
        }

        DrcWalletViewState.BUY_5_STEPS -> {
          val parsedAmount = purchaseDrcAmountInput.toIntOrNull()?.coerceIn(1, 50000) ?: 50
          val chosenMethod = ServiPlusDrcWalletSampleData.paymentMethods.find {
            it.id == selectedPaymentMethodId
          } ?: ServiPlusDrcWalletSampleData.paymentMethods.first()

          DrcPurchaseFiveStepFlowView(
            currentStep = purchaseStep,
            drcAmountInput = purchaseDrcAmountInput,
            parsedDrcAmount = parsedAmount,
            selectedCurrency = selectedCurrency,
            onCurrencyChange = { selectedCurrency = it },
            onAmountInputChange = { input ->
              purchaseDrcAmountInput = input.filter { it.isDigit() }.take(5)
            },
            onSelectQuickAmount = { amt ->
              purchaseDrcAmountInput = amt.toString()
            },
            selectedPaymentMethod = chosenMethod,
            onSelectPaymentMethod = { selectedPaymentMethodId = it.id },
            acceptedTerms = acceptedTermsInStep3,
            onToggleAcceptedTerms = { acceptedTermsInStep3 = it },
            selectedAuthMethod = selectedAuthMethod,
            onSelectAuthMethod = {
              selectedAuthMethod = it
              enteredPinDigits = ""
            },
            enteredPinDigits = enteredPinDigits,
            onPinDigitClick = { digit ->
              if (enteredPinDigits.length < 4) {
                enteredPinDigits += digit
              }
            },
            onPinBackspace = {
              if (enteredPinDigits.isNotEmpty()) {
                enteredPinDigits = enteredPinDigits.dropLast(1)
              }
            },
            newUpdatedBalance = drcBalance,
            lastCompletedPurchaseAmount = lastCompletedPurchaseAmount,
            lastCompletedReference = lastCompletedPurchaseRef,
            onPreviousStep = {
              if (purchaseStep > 1) purchaseStep -= 1 else viewState = DrcWalletViewState.DEFAULT
            },
            onNextStep = {
              when (purchaseStep) {
                1 -> purchaseStep = 2
                2 -> purchaseStep = 3
                3 -> if (acceptedTermsInStep3) purchaseStep = 4
                4 -> {
                  // Validation du paiement et crédit du solde DRC
                  val bought = parsedAmount
                  val newBal = drcBalance + bought
                  onUpdateDrcBalance(newBal)
                  onMarkWalletSignalSeen()
                  lastCompletedPurchaseAmount = bought
                  val refNum = (9100..9999).random()
                  lastCompletedPurchaseRef = "DRC-2026-$refNum"
                  transactions.add(
                    0,
                    DrcTransactionEntry(
                      id = "tx_new_$refNum",
                      referenceCode = lastCompletedPurchaseRef,
                      filterCategory = DrcTransactionFilter.PURCHASES,
                      typeLabel = "Recharge",
                      title = "Recharge +$bought DRC (${chosenMethod.title.substringBefore(" ")})",
                      subtitle = "Crédité immédiatement sur votre portefeuille",
                      drcAmount = bought,
                      dateTimeText = "À l'instant",
                      status = DrcTransactionStatus.SUCCESS,
                      paymentMethodUsed = chosenMethod.title,
                      feeText = String.format(
                        Locale.US,
                        "%.2f $",
                        (bought * 0.10 * chosenMethod.feePercent / 100.0) + chosenMethod.fixedFeeUsd
                      ),
                      isUnseenSignal = true
                    )
                  )
                  isHistorySignalSeen = false
                  purchaseStep = 5
                  onShowSnackbar("+$bought DRC ajoutés à votre Portefeuille !")
                }
              }
            },
            onViewReceiptClick = {
              selectedTransactionForDetail = transactions.firstOrNull()
            },
            onUseMyDrcClick = {
              viewState = DrcWalletViewState.DEFAULT
              if (returnedFromCart) {
                onUseDrcInCart()
              } else {
                viewState = DrcWalletViewState.CART_SERVICE_PAY
              }
            }
          )
        }

        DrcWalletViewState.CART_SERVICE_PAY -> {
          DrcPayInCartAndServiceSheetView(
            availableDrcBalance = drcBalance,
            selectedCurrency = selectedCurrency,
            cartOrderTotalUsd = cartTotalUsd,
            onRechargeClick = {
              val neededDrc = (((cartTotalUsd * 10.0).toInt()) - drcBalance).coerceAtLeast(50)
              purchaseDrcAmountInput = neededDrc.toString()
              purchaseStep = 1
              viewState = DrcWalletViewState.BUY_5_STEPS
            },
            onConfirmDrcPayment = { drcUsed, label ->
              val updated = (drcBalance - drcUsed).coerceAtLeast(0)
              onUpdateDrcBalance(updated)
              val ref = "DRC-2026-${(9200..9899).random()}"
              transactions.add(
                0,
                DrcTransactionEntry(
                  id = "tx_pay_$ref",
                  referenceCode = ref,
                  filterCategory = DrcTransactionFilter.EXPENSES,
                  typeLabel = label,
                  title = "$label (-$drcUsed DRC)",
                  subtitle = "Réglé avec votre Portefeuille DRC",
                  drcAmount = -drcUsed,
                  dateTimeText = "À l'instant",
                  status = DrcTransactionStatus.SUCCESS,
                  paymentMethodUsed = "Portefeuille DRC",
                  feeText = "0,00 $ (Sans frais)"
                )
              )
              onShowSnackbar("Paiement de $drcUsed DRC validé avec succès !")
              if (returnedFromCart) {
                onUseDrcInCart()
              } else {
                viewState = DrcWalletViewState.DEFAULT
              }
            },
            onBackToWallet = { viewState = DrcWalletViewState.DEFAULT }
          )
        }

        else -> {
          // Vue principale du Portefeuille (DEFAULT, LOW_OR_ZERO_BALANCE, PENDING_PAYMENT, FAILED_PAYMENT, OFFLINE)
          val isOffline = viewState == DrcWalletViewState.OFFLINE
          val showPendingBanner = viewState == DrcWalletViewState.PENDING_PAYMENT
          val showFailedBanner = viewState == DrcWalletViewState.FAILED_PAYMENT
          val unseenHistoryCount = transactions.count { it.isUnseenSignal }

          if (isWideDesktop) {
            // Desktop / Tablette : Carte solde + Actions rapides + Sécurité à gauche, Historique des transactions à droite
            Row(
              modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
              horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
              LazyColumn(
                contentPadding = PaddingValues(top = 10.dp, bottom = 112.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                  .weight(0.46f)
                  .fillMaxHeight()
              ) {
                item {
                  DrcLeftColumnSummaryContent(
                    effectiveBalance = effectiveBalance,
                    pendingDrcBalance = pendingDrcBalance,
                    selectedCurrency = selectedCurrency,
                    onSelectCurrency = { selectedCurrency = it },
                    isBalanceHidden = isBalanceHidden,
                    onToggleHideBalance = { isBalanceHidden = !isBalanceHidden },
                    isLowBalance = isLowBalance,
                    isZeroBalance = isZeroBalance,
                    isOffline = isOffline,
                    showPendingBanner = showPendingBanner,
                    showFailedBanner = showFailedBanner,
                    isIdentityVerifiedKyc = isIdentityVerifiedKyc,
                    unseenHistorySignal = !isHistorySignalSeen && unseenHistoryCount > 0,
                    onBuyDrcClick = {
                      if (!isOffline) {
                        purchaseStep = 1
                        viewState = DrcWalletViewState.BUY_5_STEPS
                      }
                    },
                    onPayWithDrcClick = {
                      if (!isOffline) {
                        showQuickPayScannerDialog = true
                      }
                    },
                    onSendToContactClick = {
                      if (!isOffline) {
                        showSendToContactDialog = true
                      }
                    },
                    onHistoryShortcutClick = {
                      isHistorySignalSeen = true
                      onMarkWalletSignalSeen()
                    },
                    onVerifyKycClick = {
                      showSecuritySettingsDialog = true
                    },
                    onRetryFailedClick = {
                      purchaseStep = 2
                      viewState = DrcWalletViewState.BUY_5_STEPS
                    }
                  )
                }
              }

              // Colonne droite Desktop : Historique des transactions complet (ou Skeleton Loader Placeholder)
              LazyColumn(
                contentPadding = PaddingValues(top = 10.dp, bottom = 112.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                  .weight(0.54f)
                  .fillMaxHeight()
              ) {
                item {
                  DrcTransactionHistoryHeaderAndFilters(
                    selectedFilter = selectedHistoryFilter,
                    hasUnseenRefundOrCredit = !isHistorySignalSeen && unseenHistoryCount > 0,
                    isSkeletonLoaderActive = isTransactionsSkeletonActive,
                    onToggleSkeletonLoader = {
                      isTransactionsSkeletonActive = !isTransactionsSkeletonActive
                    },
                    onSelectFilter = { filter ->
                      selectedHistoryFilter = filter
                      isHistorySignalSeen = true
                      coroutineScope.launch {
                        isTransactionsSkeletonActive = true
                        delay(420L)
                        isTransactionsSkeletonActive = false
                      }
                    }
                  )
                }

                if (isTransactionsSkeletonActive) {
                  items(5, key = { "desktop_tx_skeleton_$it" }) {
                    DrcTransactionSkeletonRowPlaceholder()
                  }
                } else {
                  val filteredList = transactions.filter {
                    selectedHistoryFilter == DrcTransactionFilter.ALL || it.filterCategory == selectedHistoryFilter
                  }

                  items(filteredList, key = { it.id }) { tx ->
                    DrcTransactionRowComponent(
                      entry = tx,
                      selectedCurrency = selectedCurrency,
                      showUnseenDot = !isHistorySignalSeen && tx.isUnseenSignal,
                      onClick = {
                        isHistorySignalSeen = true
                        selectedTransactionForDetail = tx
                      }
                    )
                  }
                }
              }
            }
          } else {
            // Mobile : Liste verticale complète (Carte solde -> 4 Actions rapides -> Historique / Skeleton Loader Placeholder)
            val filteredList = transactions.filter {
              selectedHistoryFilter == DrcTransactionFilter.ALL || it.filterCategory == selectedHistoryFilter
            }

            LazyColumn(
              contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 112.dp),
              verticalArrangement = Arrangement.spacedBy(12.dp),
              modifier = Modifier
                .fillMaxSize()
                .testTag("drc_wallet_main_lazy_column")
            ) {
              item(key = "wallet_top_content") {
                DrcLeftColumnSummaryContent(
                  effectiveBalance = effectiveBalance,
                  pendingDrcBalance = pendingDrcBalance,
                  selectedCurrency = selectedCurrency,
                  onSelectCurrency = { selectedCurrency = it },
                  isBalanceHidden = isBalanceHidden,
                  onToggleHideBalance = { isBalanceHidden = !isBalanceHidden },
                  isLowBalance = isLowBalance,
                  isZeroBalance = isZeroBalance,
                  isOffline = isOffline,
                  showPendingBanner = showPendingBanner,
                  showFailedBanner = showFailedBanner,
                  isIdentityVerifiedKyc = isIdentityVerifiedKyc,
                  unseenHistorySignal = !isHistorySignalSeen && unseenHistoryCount > 0,
                  onBuyDrcClick = {
                    if (!isOffline) {
                      purchaseStep = 1
                      viewState = DrcWalletViewState.BUY_5_STEPS
                    }
                  },
                  onPayWithDrcClick = {
                    if (!isOffline) {
                      viewState = DrcWalletViewState.CART_SERVICE_PAY
                    }
                  },
                  onSendToContactClick = {
                    if (!isOffline) {
                      showSendToContactDialog = true
                    }
                  },
                  onHistoryShortcutClick = {
                    isHistorySignalSeen = true
                    onMarkWalletSignalSeen()
                    coroutineScope.launch {
                      isTransactionsSkeletonActive = true
                      delay(550L)
                      isTransactionsSkeletonActive = false
                    }
                  },
                  onVerifyKycClick = {
                    showSecuritySettingsDialog = true
                  },
                  onRetryFailedClick = {
                    purchaseStep = 2
                    viewState = DrcWalletViewState.BUY_5_STEPS
                  }
                )
              }

              item(key = "history_header") {
                DrcTransactionHistoryHeaderAndFilters(
                  selectedFilter = selectedHistoryFilter,
                  hasUnseenRefundOrCredit = !isHistorySignalSeen && unseenHistoryCount > 0,
                  isSkeletonLoaderActive = isTransactionsSkeletonActive,
                  onToggleSkeletonLoader = {
                    isTransactionsSkeletonActive = !isTransactionsSkeletonActive
                  },
                  onSelectFilter = { filter ->
                    selectedHistoryFilter = filter
                    isHistorySignalSeen = true
                    coroutineScope.launch {
                      isTransactionsSkeletonActive = true
                      delay(420L)
                      isTransactionsSkeletonActive = false
                    }
                  }
                )
              }

              if (isTransactionsSkeletonActive) {
                items(
                  count = 5,
                  key = { "mobile_tx_skeleton_$it" }
                ) {
                  DrcTransactionSkeletonRowPlaceholder()
                }
              } else {
                items(
                  items = filteredList,
                  key = { it.id }
                ) { tx ->
                  DrcTransactionRowComponent(
                    entry = tx,
                    selectedCurrency = selectedCurrency,
                    showUnseenDot = !isHistorySignalSeen && tx.isUnseenSignal,
                    onClick = {
                      isHistorySignalSeen = true
                      selectedTransactionForDetail = tx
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

  // Boîte de dialogue : Aide (« Comment fonctionnent les DRC ? »)
  if (showHelpDialog) {
    AlertDialog(
      onDismissRequest = { showHelpDialog = false },
      containerColor = AppWhite,
      icon = {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.HelpOutline,
          contentDescription = null,
          tint = AppSecondaryTeal,
          modifier = Modifier.size(28.dp)
        )
      },
      title = {
        Text(
          text = "Comment fonctionnent les crédits DRC ?",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 17.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = "• 1 crédit DRC = 0,10 USD (≈ 285 CDF / 0,092 €).\n" +
              "• Achetez des DRC par Mobile Money (M-Pesa, Airtel, Orange), carte bancaire, virement ou crypto.\n" +
              "• Réglez vos marchandises et réservations de services à Goma sans frais supplémentaires.\n" +
              "• Paiement flexible : payez 100 % en DRC ou combinez vos DRC avec un autre moyen de paiement.\n" +
              "• Remboursement instantané : en cas d'annulation de commande, vos DRC sont recrédités immédiatement.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 13.sp,
            color = AppTextSecondary
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            showHelpDialog = false
            purchaseStep = 1
            viewState = DrcWalletViewState.BUY_5_STEPS
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
        ) {
          Text("Acheter des DRC", color = Color.White, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showHelpDialog = false }) {
          Text("Fermer", color = AppSecondaryTeal, fontWeight = FontWeight.Bold)
        }
      }
    )
  }

  // Boîte de dialogue : Sécurité, Plafonds de recharge/dépense et Vérification d'identité (KYC)
  if (showSecuritySettingsDialog) {
    AlertDialog(
      onDismissRequest = { showSecuritySettingsDialog = false },
      containerColor = AppWhite,
      icon = {
        Icon(
          imageVector = Icons.Filled.Security,
          contentDescription = null,
          tint = AppPrimaryGreen,
          modifier = Modifier.size(28.dp)
        )
      },
      title = {
        Text(
          text = "Sécurité & Plafonds du Portefeuille",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 16.5.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          // Statut KYC
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = if (isIdentityVerifiedKyc) Color(0xFFDCFCE7) else Color(0xFFFEF3C7),
            border = BorderStroke(1.dp, if (isIdentityVerifiedKyc) AppPrimaryGreen else Color(0xFFF59E0B))
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Text(
                  text = if (isIdentityVerifiedKyc) "Niveau 2 : Identité vérifiée" else "Niveau 1 : Compte standard",
                  fontFamily = FontFamily.SansSerif,
                  fontWeight = FontWeight.Bold,
                  fontSize = 12.5.sp,
                  color = AppTextPrimary
                )
                Text(
                  text = if (isIdentityVerifiedKyc) {
                    "Plafonds étendus débloqués jusqu'à 10 000 DRC/jour"
                  } else {
                    "Vérifiez votre pièce d'identité pour tripler vos limites"
                  },
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.sp,
                  color = AppTextSecondary
                )
              }
              if (!isIdentityVerifiedKyc) {
                Button(
                  onClick = {
                    isIdentityVerifiedKyc = true
                    dailyRechargeLimitDrc = 5000
                    dailySpendLimitDrc = 4000
                    onShowSnackbar("Identité vérifiée (Niveau 2) • Plafonds augmentés !")
                  },
                  colors = ButtonDefaults.buttonColors(containerColor = AppSecondaryTeal),
                  contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                  modifier = Modifier.heightIn(min = 38.dp)
                ) {
                  Text("Vérifier", fontSize = 11.sp, color = Color.White, fontWeight = FontWeight.Bold)
                }
              }
            }
          }

          // Plafond de recharge quotidienne
          Text(
            text = "Plafond de recharge journalier : $dailyRechargeLimitDrc DRC (${selectedCurrency.formatEquivalent(dailyRechargeLimitDrc)})",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 12.5.sp,
            color = AppTextPrimary
          )
          Slider(
            value = dailyRechargeLimitDrc.toFloat(),
            onValueChange = { dailyRechargeLimitDrc = (it.toInt() / 50) * 50 },
            valueRange = 100f..(if (isIdentityVerifiedKyc) 10000f else 2000f),
            colors = SliderDefaults.colors(
              thumbColor = AppPrimaryGreen,
              activeTrackColor = AppPrimaryGreen
            )
          )

          // Plafond de dépense quotidienne
          Text(
            text = "Plafond de dépense journalier : $dailySpendLimitDrc DRC (${selectedCurrency.formatEquivalent(dailySpendLimitDrc)})",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.Bold,
            fontSize = 12.5.sp,
            color = AppTextPrimary
          )
          Slider(
            value = dailySpendLimitDrc.toFloat(),
            onValueChange = { dailySpendLimitDrc = (it.toInt() / 50) * 50 },
            valueRange = 100f..(if (isIdentityVerifiedKyc) 8000f else 1500f),
            colors = SliderDefaults.colors(
              thumbColor = AppSecondaryTeal,
              activeTrackColor = AppSecondaryTeal
            )
          )

          // PIN ou biométrie obligatoire
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(
              text = "PIN ou biométrie obligatoire à chaque transaction",
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.sp,
              color = AppTextPrimary,
              modifier = Modifier.weight(1f)
            )
            Switch(
              checked = requirePinForEveryPayment,
              onCheckedChange = { requirePinForEveryPayment = it },
              colors = SwitchDefaults.colors(checkedTrackColor = AppPrimaryGreen)
            )
          }

          // Alerte d'activité inhabituelle
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(
              text = "Alerte immédiate en cas d'activité inhabituelle",
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.sp,
              color = AppTextPrimary,
              modifier = Modifier.weight(1f)
            )
            Switch(
              checked = unusualActivityAlertEnabled,
              onCheckedChange = { unusualActivityAlertEnabled = it },
              colors = SwitchDefaults.colors(checkedTrackColor = AppPrimaryGreen)
            )
          }
        }
      },
      confirmButton = {
        Button(
          onClick = {
            showSecuritySettingsDialog = false
            onShowSnackbar("Paramètres de sécurité et plafonds enregistrés")
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
        ) {
          Text("Enregistrer", color = Color.White, fontWeight = FontWeight.Bold)
        }
      }
    )
  }

  // Boîte de dialogue : Envoyer des DRC à un contact
  if (showSendToContactDialog) {
    var recipientPhoneOrName by remember { mutableStateOf("Amani Kivu Solaire (+243 991 450 210)") }
    var sendAmountStr by remember { mutableStateOf("25") }
    var sendPinStr by remember { mutableStateOf("2480") }

    AlertDialog(
      onDismissRequest = { showSendToContactDialog = false },
      containerColor = AppWhite,
      title = {
        Text(
          text = "Envoyer des DRC à un contact",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 17.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text(
            text = "Transfert instantané et sans frais (0 DRC) entre comptes ServiPlus :",
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.5.sp,
            color = AppTextSecondary
          )
          OutlinedTextField(
            value = recipientPhoneOrName,
            onValueChange = { recipientPhoneOrName = it },
            label = { Text("Contact ou numéro à Goma") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )
          OutlinedTextField(
            value = sendAmountStr,
            onValueChange = { sendAmountStr = it.filter { ch -> ch.isDigit() } },
            label = { Text("Montant en DRC (Solde : $drcBalance DRC)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )
          OutlinedTextField(
            value = sendPinStr,
            onValueChange = { sendPinStr = it.filter { ch -> ch.isDigit() }.take(4) },
            label = { Text("Code PIN de sécurité (4 chiffres)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            val amt = sendAmountStr.toIntOrNull() ?: 0
            if (amt in 1..drcBalance && sendPinStr.length == 4) {
              onUpdateDrcBalance(drcBalance - amt)
              val ref = "DRC-2026-${(9300..9950).random()}"
              transactions.add(
                0,
                DrcTransactionEntry(
                  id = "tx_send_$ref",
                  referenceCode = ref,
                  filterCategory = DrcTransactionFilter.TRANSFERS,
                  typeLabel = "Envoi contact",
                  title = "Envoi à ${recipientPhoneOrName.substringBefore(" (")}",
                  subtitle = "Transfert instantané validé par PIN",
                  drcAmount = -amt,
                  dateTimeText = "À l'instant",
                  status = DrcTransactionStatus.SUCCESS,
                  paymentMethodUsed = "Transfert P2P ServiPlus",
                  feeText = "0,00 $ (Gratuit)"
                )
              )
              showSendToContactDialog = false
              onShowSnackbar("$amt DRC envoyés avec succès à $recipientPhoneOrName")
            } else {
              onShowSnackbar("Vérifiez le montant disponible et votre code PIN à 4 chiffres")
            }
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
        ) {
          Text("Confirmer l'envoi", color = Color.White, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showSendToContactDialog = false }) {
          Text("Annuler", color = AppTextSecondary)
        }
      }
    )
  }

  // Boîte de dialogue : Détail d'une transaction avec référence et reçu téléchargeable
  selectedTransactionForDetail?.let { tx ->
    AlertDialog(
      onDismissRequest = { selectedTransactionForDetail = null },
      containerColor = AppWhite,
      icon = {
        Icon(
          imageVector = Icons.Filled.ReceiptLong,
          contentDescription = null,
          tint = AppSecondaryTeal,
          modifier = Modifier.size(28.dp)
        )
      },
      title = {
        Text(
          text = "Reçu de transaction DRC",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 17.sp,
          color = AppTextPrimary
        )
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = AppSearchBarBg,
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier.padding(12.dp),
              verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              ReceiptDetailRow("Référence", tx.referenceCode)
              ReceiptDetailRow("Type", tx.typeLabel)
              ReceiptDetailRow("Libellé", tx.title)
              ReceiptDetailRow(
                "Montant DRC",
                "${if (tx.drcAmount > 0) "+" else ""}${tx.drcAmount} DRC (${selectedCurrency.formatEquivalent(kotlin.math.abs(tx.drcAmount))})"
              )
              ReceiptDetailRow("Moyen utilisé", tx.paymentMethodUsed)
              ReceiptDetailRow("Frais appliqués", tx.feeText)
              ReceiptDetailRow("Date & heure", tx.dateTimeText)
              ReceiptDetailRow("Statut", tx.status.label)
            }
          }
        }
      },
      confirmButton = {
        Button(
          onClick = {
            val ref = tx.referenceCode
            selectedTransactionForDetail = null
            onShowSnackbar("Reçu officiel $ref.pdf téléchargé sur votre appareil")
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppSecondaryTeal)
        ) {
          Icon(
            imageVector = Icons.Filled.Download,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text("Télécharger le reçu", color = Color.White, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { selectedTransactionForDetail = null }) {
          Text("Fermer", color = AppTextSecondary)
        }
      }
    )
  }

  // Boîte de dialogue rapide : Scanner ou payer en magasin / commande
  if (showQuickPayScannerDialog) {
    AlertDialog(
      onDismissRequest = { showQuickPayScannerDialog = false },
      containerColor = AppWhite,
      title = {
        Text(
          text = "Payer avec mes crédits DRC",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 17.sp
        )
      },
      text = {
        Text(
          text = "Voulez-vous régler une commande du Panier / réserver un service avec vos $drcBalance DRC disponibles, ou scanner le QR code d'un marchand partenaire à Goma ?",
          fontFamily = FontFamily.SansSerif,
          fontSize = 13.sp,
          color = AppTextSecondary
        )
      },
      confirmButton = {
        Button(
          onClick = {
            showQuickPayScannerDialog = false
            viewState = DrcWalletViewState.CART_SERVICE_PAY
          },
          colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen)
        ) {
          Text("Ouvrir Payer avec DRC", color = Color.White, fontWeight = FontWeight.Bold)
        }
      },
      dismissButton = {
        TextButton(onClick = { showQuickPayScannerDialog = false }) {
          Text("Fermer", color = AppTextSecondary)
        }
      }
    )
  }
}

@Composable
private fun ReceiptDetailRow(label: String, value: String) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.Top
  ) {
    Text(
      text = label,
      fontFamily = FontFamily.SansSerif,
      fontSize = 12.sp,
      color = AppTextSecondary,
      modifier = Modifier.weight(0.4f)
    )
    Text(
      text = value,
      fontFamily = FontFamily.SansSerif,
      fontWeight = FontWeight.Bold,
      fontSize = 12.sp,
      color = AppTextPrimary,
      textAlign = TextAlign.End,
      modifier = Modifier.weight(0.6f)
    )
  }
}

/**
 * 1. EN-TÊTE : Bouton retour vers Profil, Titre « Portefeuille DRC », Icône d’aide et Icône de sécurité.
 */
@Composable
private fun DrcWalletHeaderBar(
  returnedFromCart: Boolean,
  onBackClick: () -> Unit,
  onHelpClick: () -> Unit,
  onSecurityClick: () -> Unit
) {
  Surface(
    color = AppWhite,
    shadowElevation = 2.dp,
    modifier = Modifier
      .fillMaxWidth()
      .windowInsetsPadding(WindowInsets.statusBars)
      .testTag("drc_wallet_header")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      // Bouton retour vers Profil (ou vers Panier) >= 48.dp
      Surface(
        onClick = onBackClick,
        shape = CircleShape,
        color = AppSearchBarBg,
        modifier = Modifier
          .size(48.dp)
          .semantics {
            contentDescription = if (returnedFromCart) "Retour au Panier" else "Retour vers Profil"
          }
          .testTag("drc_wallet_back_button")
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

      // Titre : « Portefeuille DRC »
      Column(
        modifier = Modifier
          .weight(1f)
          .semantics { heading() }
      ) {
        Text(
          text = "Portefeuille DRC",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 18.5.sp,
          color = AppTextPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.testTag("drc_wallet_title")
        )
        Text(
          text = "Crédits marchandises & services • 1 DRC = 0,10 $",
          fontFamily = FontFamily.SansSerif,
          fontSize = 11.sp,
          color = AppSecondaryTeal,
          fontWeight = FontWeight.Medium,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }

      // Icône d'aide (comment fonctionnent les DRC) >= 48.dp
      Surface(
        onClick = onHelpClick,
        shape = CircleShape,
        color = AppSearchBarBg,
        modifier = Modifier
          .size(48.dp)
          .semantics {
            contentDescription = "Aide : Comment fonctionnent les crédits DRC"
          }
          .testTag("drc_wallet_help_button")
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.HelpOutline,
            contentDescription = null,
            tint = AppSecondaryTeal,
            modifier = Modifier.size(22.dp)
          )
        }
      }

      Spacer(modifier = Modifier.width(6.dp))

      // Icône de sécurité (PIN, biométrie, plafonds) >= 48.dp
      Surface(
        onClick = onSecurityClick,
        shape = CircleShape,
        color = AppHighlightBubble,
        modifier = Modifier
          .size(48.dp)
          .semantics {
            contentDescription = "Sécurité, code PIN, biométrie et plafonds DRC"
          }
          .testTag("drc_wallet_security_button")
      ) {
        Box(contentAlignment = Alignment.Center) {
          Icon(
            imageVector = Icons.Filled.Security,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(22.dp)
          )
        }
      }
    }
  }
}

/**
 * Barre horizontale de sélection des livrables et variantes du Portefeuille DRC
 */
@Composable
private fun DrcWalletVariantSwitcherBar(
  currentViewState: DrcWalletViewState,
  onSelectViewState: (DrcWalletViewState) -> Unit
) {
  Surface(color = AppWhite, modifier = Modifier.fillMaxWidth()) {
    Column {
      LazyRow(
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("drc_wallet_variant_row")
      ) {
        items(DrcWalletViewState.entries) { state ->
          val selected = state == currentViewState
          Surface(
            onClick = { onSelectViewState(state) },
            shape = RoundedCornerShape(16.dp),
            color = if (selected) AppSecondaryTeal else AppSearchBarBg,
            border = if (selected) null else BorderStroke(1.dp, WalletCardBorder),
            modifier = Modifier.testTag("drc_variant_chip_${state.name.lowercase()}")
          ) {
            Text(
              text = state.label,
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
      }
      HorizontalDivider(color = AppSubtleDivider, thickness = 0.8.dp)
    }
  }
}

/**
 * Contenu de résumé (Carte solde + Actions rapides + Bandeaux d'état/KYC)
 */
@Composable
private fun DrcLeftColumnSummaryContent(
  effectiveBalance: Int,
  pendingDrcBalance: Int,
  selectedCurrency: DrcLocalCurrency,
  onSelectCurrency: (DrcLocalCurrency) -> Unit,
  isBalanceHidden: Boolean,
  onToggleHideBalance: () -> Unit,
  isLowBalance: Boolean,
  isZeroBalance: Boolean,
  isOffline: Boolean,
  showPendingBanner: Boolean,
  showFailedBanner: Boolean,
  isIdentityVerifiedKyc: Boolean,
  unseenHistorySignal: Boolean,
  onBuyDrcClick: () -> Unit,
  onPayWithDrcClick: () -> Unit,
  onSendToContactClick: () -> Unit,
  onHistoryShortcutClick: () -> Unit,
  onVerifyKycClick: () -> Unit,
  onRetryFailedClick: () -> Unit
) {
  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    // Bandeau Hors ligne : solde affiché avec mention « Dernière mise à jour… », achats désactivés
    if (isOffline) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFFFFBEB),
        border = BorderStroke(1.dp, Color(0xFFF59E0B)),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Filled.CloudOff,
            contentDescription = null,
            tint = Color(0xFFD97706),
            modifier = Modifier.size(22.dp)
          )
          Spacer(modifier = Modifier.width(10.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Mode hors ligne • Dernière mise à jour il y a 4 min",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 12.5.sp,
              color = Color(0xFF92400E)
            )
            Text(
              text = "Votre solde DRC reste consultable. Les nouveaux achats et envois sont temporairement désactivés.",
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              color = Color(0xFFB45309)
            )
          }
        }
      }
    }

    // 2. CARTE SOLDE (DrcBalanceCardComponent)
    DrcBalanceCardComponent(
      drcBalance = effectiveBalance,
      pendingDrcBalance = pendingDrcBalance,
      selectedCurrency = selectedCurrency,
      onSelectCurrency = onSelectCurrency,
      isBalanceHidden = isBalanceHidden,
      onToggleHideBalance = onToggleHideBalance,
      isLowBalance = isLowBalance,
      isZeroBalance = isZeroBalance,
      onQuickRechargeClick = onBuyDrcClick
    )

    // 3. ACTIONS RAPIDES (Rangée de 4 boutons avec icône et libellé)
    DrcQuickActionsRowComponent(
      isOffline = isOffline,
      hasUnseenHistoryDot = unseenHistorySignal,
      onBuyClick = onBuyDrcClick,
      onPayClick = onPayWithDrcClick,
      onSendClick = onSendToContactClick,
      onHistoryClick = onHistoryShortcutClick
    )

    // État Paiement en attente : statut visible avec délai estimé
    if (showPendingBanner || pendingDrcBalance > 0) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFFEF3C7),
        border = BorderStroke(1.dp, Color(0xFFF59E0B)),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Filled.Schedule,
            contentDescription = null,
            tint = Color(0xFFB45309),
            modifier = Modifier.size(22.dp)
          )
          Spacer(modifier = Modifier.width(10.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = "Recharge de +$pendingDrcBalance DRC en attente de validation",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 12.5.sp,
              color = Color(0xFF92400E)
            )
            Text(
              text = "Virement Rawbank #DRC-2026-9071 • Délai estimé : ~25 minutes.",
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              color = Color(0xFFB45309)
            )
          }
        }
      }
    }

    // État Échec de paiement : motif clair et bouton « Réessayer »
    if (showFailedBanner) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFFFEF2F2),
        border = BorderStroke(1.dp, AppBadgeRed),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f).padding(end = 8.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.ErrorOutline,
              contentDescription = null,
              tint = AppBadgeRed,
              modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
              Text(
                text = "Échec de la recharge (+100 DRC)",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.5.sp,
                color = AppBadgeRed
              )
              Text(
                text = "Motif : Carte Visa •••• 4821 expirée ou solde Mobile Money insuffisant.",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                color = AppTextSecondary
              )
            }
          }
          Button(
            onClick = onRetryFailedClick,
            colors = ButtonDefaults.buttonColors(containerColor = AppBadgeRed),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
            modifier = Modifier.heightIn(min = 44.dp)
          ) {
            Text("Réessayer", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
          }
        }
      }
    }

    // Bandeau Compte non vérifié : « Vérifiez votre identité pour augmenter vos limites »
    if (!isIdentityVerifiedKyc) {
      Surface(
        onClick = onVerifyKycClick,
        shape = RoundedCornerShape(14.dp),
        color = AppHighlightBubble,
        border = BorderStroke(1.dp, AppPrimaryGreen.copy(alpha = 0.35f)),
        modifier = Modifier
          .fillMaxWidth()
          .testTag("drc_kyc_banner")
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f).padding(end = 8.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.VerifiedUser,
              contentDescription = null,
              tint = AppSecondaryTeal,
              modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = "Vérifiez votre identité pour augmenter vos limites de recharge et dépense",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.SemiBold,
              fontSize = 12.sp,
              color = AppTextPrimary
            )
          }
          Text(
            text = "Vérifier →",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 12.sp,
            color = AppSecondaryTeal,
            maxLines = 1,
            softWrap = false
          )
        }
      }
    }
  }
}

/**
 * COMPOSANT 1 : Carte solde (DrcBalanceCardComponent)
 * - Solde en DRC affiché en grand
 * - Équivalent en monnaie locale (USD, CDF, EUR) selon la devise choisie
 * - Bouton masquer / afficher le solde
 * - Libellé de statut : « Solde disponible » et « En attente » + signal « Solde faible » sans cloche
 */
@Composable
fun DrcBalanceCardComponent(
  drcBalance: Int,
  pendingDrcBalance: Int,
  selectedCurrency: DrcLocalCurrency,
  onSelectCurrency: (DrcLocalCurrency) -> Unit,
  isBalanceHidden: Boolean,
  onToggleHideBalance: () -> Unit,
  isLowBalance: Boolean,
  isZeroBalance: Boolean,
  onQuickRechargeClick: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(20.dp),
    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
    modifier = Modifier
      .fillMaxWidth()
      .semantics {
        contentDescription = if (isBalanceHidden) {
          "Solde DRC masqué"
        } else {
          selectedCurrency.accessibleEquivalent(drcBalance)
        }
      }
      .testTag("drc_balance_card")
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(
          Brush.linearGradient(
            colors = listOf(Color(0xFF075E54), Color(0xFF128C7E), Color(0xFF1BAC61))
          )
        )
        .padding(16.dp)
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        // Ligne supérieure : Statut « Solde disponible » + signal « Solde faible » + Bouton masquer/afficher
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
          ) {
            Surface(
              shape = RoundedCornerShape(50),
              color = Color.White.copy(alpha = 0.2f)
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
              ) {
                Box(
                  modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF4ADE80))
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "Solde disponible",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color.White
                )
              }
            }

            // Signal sans cloche : « Solde faible » directement sur la carte
            if (isLowBalance || isZeroBalance) {
              Surface(
                shape = RoundedCornerShape(50),
                color = Color(0xFFFEF2F2)
              ) {
                Text(
                  text = if (isZeroBalance) "Solde à zéro" else "Solde faible",
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = AppBadgeRed,
                  modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                )
              }
            }
          }

          // Bouton masquer / afficher le solde (cible tactile >= 48.dp avec icône + libellé clair)
          Surface(
            onClick = onToggleHideBalance,
            shape = RoundedCornerShape(50),
            color = Color.White.copy(alpha = 0.20f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.32f)),
            modifier = Modifier
              .heightIn(min = 48.dp)
              .minimumInteractiveComponentSize()
              .semantics {
                contentDescription = if (isBalanceHidden) "Afficher le solde DRC" else "Masquer le solde DRC"
              }
              .testTag("drc_toggle_hide_balance_button")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
              Icon(
                imageVector = if (isBalanceHidden) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = if (isBalanceHidden) "Afficher" else "Masquer",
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

        // Solde en DRC affiché en grand + Équivalent en monnaie locale
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = if (isBalanceHidden) "•••• DRC" else "$drcBalance DRC",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 34.sp,
            color = Color.White,
            modifier = Modifier.testTag("drc_balance_large_text")
          )

          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Text(
              text = if (isBalanceHidden) {
                "Équivalent masqué"
              } else {
                "≈ ${selectedCurrency.formatEquivalent(drcBalance)}"
              },
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 15.sp,
              color = Color.White.copy(alpha = 0.92f)
            )

            // Sélecteur rapide de devise locale (USD, CDF, EUR)
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
              DrcLocalCurrency.entries.forEach { currency ->
                val selected = currency == selectedCurrency
                Surface(
                  onClick = { onSelectCurrency(currency) },
                  shape = RoundedCornerShape(50),
                  color = if (selected) Color.White else Color.White.copy(alpha = 0.18f),
                  modifier = Modifier.testTag("drc_currency_chip_${currency.code.lowercase()}")
                ) {
                  Text(
                    text = currency.code,
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (selected) Color(0xFF075E54) else Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                  )
                }
              }
            }
          }
        }

        // Statut « En attente » pour les achats en cours de validation + Invitation si solde à zéro
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          if (pendingDrcBalance > 0) {
            Surface(
              shape = RoundedCornerShape(10.dp),
              color = Color.Black.copy(alpha = 0.22f)
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
              ) {
                Icon(
                  imageVector = Icons.Filled.Schedule,
                  contentDescription = null,
                  tint = Color(0xFFFDE047),
                  modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (isBalanceHidden) {
                    "En attente : •• DRC"
                  } else {
                    "En attente : +$pendingDrcBalance DRC (${selectedCurrency.formatEquivalent(pendingDrcBalance)})"
                  },
                  fontFamily = FontFamily.SansSerif,
                  fontSize = 11.5.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = Color(0xFFFEF08A)
                )
              }
            }
          }

          if (isZeroBalance || isLowBalance) {
            Button(
              onClick = onQuickRechargeClick,
              colors = ButtonDefaults.buttonColors(containerColor = Color.White),
              contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
              modifier = Modifier.heightIn(min = 40.dp)
            ) {
              Text(
                text = "Recharger",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 12.sp,
                color = Color(0xFF075E54)
              )
            }
          }
        }
      }
    }
  }
}

/**
 * 3. ACTIONS RAPIDES : Rangée de 4 boutons avec icône et libellé
 * - Acheter des DRC
 * - Payer (scanner ou utiliser dans une commande)
 * - Envoyer à un contact
 * - Historique (pastille si remboursement ou crédit reçu)
 */
@Composable
private fun DrcQuickActionsRowComponent(
  isOffline: Boolean,
  hasUnseenHistoryDot: Boolean,
  onBuyClick: () -> Unit,
  onPayClick: () -> Unit,
  onSendClick: () -> Unit,
  onHistoryClick: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp),
    border = BorderStroke(1.dp, WalletCardBorder),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("drc_quick_actions_row")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 6.dp, vertical = 10.dp),
      horizontalArrangement = Arrangement.SpaceEvenly,
      verticalAlignment = Alignment.CenterVertically
    ) {
      DrcActionShortcutButton(
        label = "Acheter des DRC",
        icon = Icons.Filled.AddCircleOutline,
        enabled = !isOffline,
        showDot = false,
        testTag = "drc_action_buy",
        onClick = onBuyClick,
        modifier = Modifier.weight(1f)
      )
      DrcActionShortcutButton(
        label = "Payer",
        icon = Icons.Filled.QrCodeScanner,
        enabled = !isOffline,
        showDot = false,
        testTag = "drc_action_pay",
        onClick = onPayClick,
        modifier = Modifier.weight(1f)
      )
      DrcActionShortcutButton(
        label = "Envoyer",
        icon = Icons.AutoMirrored.Filled.Send,
        enabled = !isOffline,
        showDot = false,
        testTag = "drc_action_send",
        onClick = onSendClick,
        modifier = Modifier.weight(1f)
      )
      DrcActionShortcutButton(
        label = "Historique",
        icon = Icons.Filled.History,
        enabled = true,
        showDot = hasUnseenHistoryDot,
        testTag = "drc_action_history",
        onClick = onHistoryClick,
        modifier = Modifier.weight(1f)
      )
    }
  }
}

@Composable
private fun DrcActionShortcutButton(
  label: String,
  icon: ImageVector,
  enabled: Boolean,
  showDot: Boolean,
  testTag: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
    modifier = modifier
      .heightIn(min = 66.dp)
      .clip(RoundedCornerShape(12.dp))
      .clickable(enabled = enabled, onClick = onClick)
      .padding(vertical = 4.dp, horizontal = 2.dp)
      .testTag(testTag)
  ) {
    BadgedBox(
      badge = {
        if (showDot) {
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
          .background(if (enabled) AppHighlightBubble else AppSearchBarBg)
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = if (enabled) AppSecondaryTeal else AppTextSecondary,
          modifier = Modifier.size(22.dp)
        )
      }
    }
    Spacer(modifier = Modifier.height(6.dp))
    Text(
      text = label,
      fontFamily = FontFamily.SansSerif,
      fontSize = 11.sp,
      fontWeight = FontWeight.Bold,
      color = if (enabled) AppTextPrimary else AppTextSecondary,
      maxLines = 1,
      softWrap = false,
      overflow = TextOverflow.Ellipsis
    )
  }
}

/**
 * 4. PARCOURS D'ACHAT DE DRC EN 5 ÉTAPES (Feuille / Écran complet) :
 * - Étape 1 : Montant (saisie libre ou montants rapides 10, 25, 50, 100 DRC + conversion temps réel + taux)
 * - Étape 2 : Moyen de paiement (Mobile Money, Carte bancaire, Virement, Crypto avec frais et délai)
 * - Étape 3 : Récapitulatif (montant payé, DRC reçus, frais, total, case de confirmation des conditions)
 * - Étape 4 : Validation sécurisée (code PIN à pavé >= 44px, biométrie ou code SMS)
 * - Étape 5 : Confirmation (écran de succès avec nouveau solde et boutons « Voir le reçu » et « Utiliser mes DRC »)
 */
@Composable
private fun DrcPurchaseFiveStepFlowView(
  currentStep: Int,
  drcAmountInput: String,
  parsedDrcAmount: Int,
  selectedCurrency: DrcLocalCurrency,
  onCurrencyChange: (DrcLocalCurrency) -> Unit,
  onAmountInputChange: (String) -> Unit,
  onSelectQuickAmount: (Int) -> Unit,
  selectedPaymentMethod: DrcPaymentMethodOption,
  onSelectPaymentMethod: (DrcPaymentMethodOption) -> Unit,
  acceptedTerms: Boolean,
  onToggleAcceptedTerms: (Boolean) -> Unit,
  selectedAuthMethod: DrcSecurityAuthMethod,
  onSelectAuthMethod: (DrcSecurityAuthMethod) -> Unit,
  enteredPinDigits: String,
  onPinDigitClick: (String) -> Unit,
  onPinBackspace: () -> Unit,
  newUpdatedBalance: Int,
  lastCompletedPurchaseAmount: Int,
  lastCompletedReference: String,
  onPreviousStep: () -> Unit,
  onNextStep: () -> Unit,
  onViewReceiptClick: () -> Unit,
  onUseMyDrcClick: () -> Unit
) {
  val baseCostUsd = parsedDrcAmount * 0.10
  val feeUsd = (baseCostUsd * (selectedPaymentMethod.feePercent / 100.0)) + selectedPaymentMethod.fixedFeeUsd
  val totalUsd = baseCostUsd + feeUsd

  LazyColumn(
    contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 12.dp, bottom = 112.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("drc_purchase_5_steps_view")
  ) {
    // Barre de progression des 5 étapes
    item {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, WalletCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "Achat de crédits DRC • Étape $currentStep sur 5",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 14.sp,
              color = AppSecondaryTeal
            )
            Text(
              text = when (currentStep) {
                1 -> "1. Montant"
                2 -> "2. Paiement"
                3 -> "3. Récapitulatif"
                4 -> "4. Validation PIN"
                else -> "5. Confirmé"
              },
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 12.sp,
              color = AppPrimaryGreen
            )
          }
          LinearProgressIndicator(
            progress = { currentStep / 5f },
            color = AppPrimaryGreen,
            trackColor = AppSearchBarBg,
            modifier = Modifier
              .fillMaxWidth()
              .height(8.dp)
              .clip(RoundedCornerShape(50))
          )
        }
      }
    }

    when (currentStep) {
      // ÉTAPE 1 : Sélecteur de montant (10, 25, 50, 100 DRC + saisie libre + conversion temps réel)
      1 -> {
        item {
          DrcAmountSelectorComponent(
            drcAmountInput = drcAmountInput,
            parsedDrcAmount = parsedDrcAmount,
            selectedCurrency = selectedCurrency,
            onCurrencyChange = onCurrencyChange,
            onAmountInputChange = onAmountInputChange,
            onSelectQuickAmount = onSelectQuickAmount
          )
        }
      }

      // ÉTAPE 2 : Moyen de paiement (Mobile Money, Carte, Virement, Crypto avec frais et délai)
      2 -> {
        item {
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppWhite),
            border = BorderStroke(1.dp, WalletCardBorder),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
              Text(
                text = "Choisissez votre moyen de paiement",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.5.sp,
                color = AppTextPrimary
              )
              Text(
                text = "Les frais et délais sont affichés en toute transparence avant validation :",
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.sp,
                color = AppTextSecondary
              )

              ServiPlusDrcWalletSampleData.paymentMethods.forEach { method ->
                val isSelected = method.id == selectedPaymentMethod.id
                Surface(
                  onClick = { onSelectPaymentMethod(method) },
                  shape = RoundedCornerShape(14.dp),
                  color = if (isSelected) AppHighlightBubble else AppSearchBarBg,
                  border = BorderStroke(1.5.dp, if (isSelected) AppPrimaryGreen else WalletCardBorder),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("drc_payment_method_${method.id}")
                ) {
                  Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                  ) {
                    Box(
                      contentAlignment = Alignment.Center,
                      modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(AppWhite)
                    ) {
                      Icon(
                        imageVector = method.icon,
                        contentDescription = null,
                        tint = AppSecondaryTeal,
                        modifier = Modifier.size(22.dp)
                      )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                      Text(
                        text = method.title,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.5.sp,
                        color = AppTextPrimary
                      )
                      Text(
                        text = method.subtitle,
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 11.5.sp,
                        color = AppTextSecondary
                      )
                      Spacer(modifier = Modifier.height(4.dp))
                      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                          text = "Frais : ${method.feePercent} %",
                          fontFamily = FontFamily.SansSerif,
                          fontWeight = FontWeight.Bold,
                          fontSize = 11.sp,
                          color = AppSecondaryTeal
                        )
                        Text(
                          text = "• Délai : ${method.processingDelay}",
                          fontFamily = FontFamily.SansSerif,
                          fontSize = 11.sp,
                          color = AppPrimaryGreen,
                          fontWeight = FontWeight.SemiBold
                        )
                      }
                    }
                    if (isSelected) {
                      Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Sélectionné",
                        tint = AppPrimaryGreen,
                        modifier = Modifier.size(22.dp)
                      )
                    }
                  }
                }
              }
            }
          }
        }
      }

      // ÉTAPE 3 : Bloc de récapitulatif + case de confirmation des conditions
      3 -> {
        item {
          DrcSummaryBlockComponent(
            drcReceived = parsedDrcAmount,
            selectedCurrency = selectedCurrency,
            paymentMethod = selectedPaymentMethod,
            baseAmountUsd = baseCostUsd,
            feeUsd = feeUsd,
            totalUsd = totalUsd,
            acceptedTerms = acceptedTerms,
            onToggleAcceptedTerms = onToggleAcceptedTerms
          )
        }
      }

      // ÉTAPE 4 : Validation sécurisée (Pavé PIN >= 44px, Biométrie ou Code SMS)
      4 -> {
        item {
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppWhite),
            border = BorderStroke(1.dp, WalletCardBorder),
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Icon(
                imageVector = Icons.Filled.Lock,
                contentDescription = null,
                tint = AppSecondaryTeal,
                modifier = Modifier.size(32.dp)
              )
              Text(
                text = "Validation sécurisée obligatoire",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                color = AppTextPrimary
              )
              Text(
                text = "Autorisez l'achat de +$parsedDrcAmount DRC (${String.format(Locale.US, "%.2f $", totalUsd)}) :",
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.5.sp,
                color = AppTextSecondary,
                textAlign = TextAlign.Center
              )

              // Choix de la méthode d'authentification (PIN, Biométrie, SMS)
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
              ) {
                DrcSecurityAuthMethod.entries.forEach { method ->
                  val selected = method == selectedAuthMethod
                  Surface(
                    onClick = { onSelectAuthMethod(method) },
                    shape = RoundedCornerShape(10.dp),
                    color = if (selected) AppSecondaryTeal else AppSearchBarBg,
                    modifier = Modifier.weight(1f)
                  ) {
                    Text(
                      text = method.label.substringBefore(" ("),
                      fontFamily = FontFamily.SansSerif,
                      fontSize = 11.5.sp,
                      fontWeight = FontWeight.Bold,
                      color = if (selected) Color.White else AppTextPrimary,
                      textAlign = TextAlign.Center,
                      maxLines = 1,
                      modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                    )
                  }
                }
              }

              when (selectedAuthMethod) {
                DrcSecurityAuthMethod.PIN -> {
                  // Affichage des 4 pastilles du PIN
                  Row(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.padding(vertical = 6.dp)
                  ) {
                    repeat(4) { idx ->
                      val filled = idx < enteredPinDigits.length
                      Box(
                        modifier = Modifier
                          .size(18.dp)
                          .clip(CircleShape)
                          .background(if (filled) AppPrimaryGreen else AppSearchBarBg)
                          .border(1.5.dp, AppSecondaryTeal, CircleShape)
                      )
                    }
                  }

                  // Pavé numérique avec cibles tactiles >= 48.dp (44 px minimum requis)
                  val rows = listOf(
                    listOf("1", "2", "3"),
                    listOf("4", "5", "6"),
                    listOf("7", "8", "9"),
                    listOf("00", "0", "DEL")
                  )
                  Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                  ) {
                    rows.forEach { rowDigits ->
                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                      ) {
                        rowDigits.forEach { key ->
                          Surface(
                            onClick = {
                              if (key == "DEL") {
                                onPinBackspace()
                              } else {
                                onPinDigitClick(key.take(1))
                              }
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = AppSearchBarBg,
                            border = BorderStroke(1.dp, WalletCardBorder),
                            modifier = Modifier
                              .weight(1f)
                              .heightIn(min = 52.dp)
                              .testTag("drc_pin_key_$key")
                          ) {
                            Box(contentAlignment = Alignment.Center) {
                              if (key == "DEL") {
                                Icon(
                                  imageVector = Icons.Filled.Backspace,
                                  contentDescription = "Effacer un chiffre du code PIN",
                                  tint = AppTextPrimary,
                                  modifier = Modifier.size(20.dp)
                                )
                              } else {
                                Text(
                                  text = key,
                                  fontFamily = FontFamily.SansSerif,
                                  fontWeight = FontWeight.ExtraBold,
                                  fontSize = 18.sp,
                                  color = AppTextPrimary
                                )
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }

                DrcSecurityAuthMethod.BIOMETRIC -> {
                  Surface(
                    onClick = onNextStep,
                    shape = CircleShape,
                    color = AppHighlightBubble,
                    border = BorderStroke(2.dp, AppPrimaryGreen),
                    modifier = Modifier
                      .size(88.dp)
                      .testTag("drc_biometric_sensor_button")
                  ) {
                    Box(contentAlignment = Alignment.Center) {
                      Icon(
                        imageVector = Icons.Filled.Fingerprint,
                        contentDescription = "Valider par empreinte biométrique",
                        tint = AppPrimaryGreen,
                        modifier = Modifier.size(48.dp)
                      )
                    }
                  }
                  Text(
                    text = "Touchez le capteur d'empreinte pour confirmer instantanément",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 12.sp,
                    color = AppSecondaryTeal,
                    fontWeight = FontWeight.SemiBold
                  )
                }

                DrcSecurityAuthMethod.SMS_OTP -> {
                  Text(
                    text = "Code SMS à 6 chiffres envoyé au +243 994 120 850 (Code pré-rempli : 849201)",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 12.5.sp,
                    color = AppSecondaryTeal,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                  )
                }
              }
            }
          }
        }
      }

      // ÉTAPE 5 : Confirmation de succès avec nouveau solde et boutons « Voir le reçu » et « Utiliser mes DRC »
      5 -> {
        item {
          Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = AppWhite),
            border = BorderStroke(1.5.dp, AppPrimaryGreen),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("drc_purchase_step5_confirmation")
          ) {
            Column(
              modifier = Modifier.padding(20.dp),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
              Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                  .size(72.dp)
                  .clip(CircleShape)
                  .background(Color(0xFFDCFCE7))
              ) {
                Icon(
                  imageVector = Icons.Filled.CheckCircle,
                  contentDescription = null,
                  tint = AppPrimaryGreen,
                  modifier = Modifier.size(44.dp)
                )
              }

              Text(
                text = "Recharge de +$lastCompletedPurchaseAmount DRC réussie !",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 19.sp,
                color = AppTextPrimary,
                textAlign = TextAlign.Center
              )

              Text(
                text = "Référence : $lastCompletedReference • Vos crédits sont immédiatement utilisables pour vos marchandises et services.",
                fontFamily = FontFamily.SansSerif,
                fontSize = 12.5.sp,
                color = AppTextSecondary,
                textAlign = TextAlign.Center
              )

              Surface(
                shape = RoundedCornerShape(14.dp),
                color = AppHighlightBubble,
                modifier = Modifier.fillMaxWidth()
              ) {
                Column(
                  modifier = Modifier.padding(14.dp),
                  horizontalAlignment = Alignment.CenterHorizontally
                ) {
                  Text(
                    text = "Nouveau solde disponible",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 12.sp,
                    color = AppSecondaryTeal,
                    fontWeight = FontWeight.SemiBold
                  )
                  Text(
                    text = "$newUpdatedBalance DRC",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 28.sp,
                    color = AppPrimaryGreen
                  )
                  Text(
                    text = "≈ ${selectedCurrency.formatEquivalent(newUpdatedBalance)}",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 13.sp,
                    color = AppTextPrimary,
                    fontWeight = FontWeight.Bold
                  )
                }
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
              ) {
                OutlinedButton(
                  onClick = onViewReceiptClick,
                  shape = RoundedCornerShape(12.dp),
                  modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("drc_step5_view_receipt_btn")
                ) {
                  Text("Voir le reçu", fontWeight = FontWeight.Bold)
                }

                Button(
                  onClick = onUseMyDrcClick,
                  shape = RoundedCornerShape(12.dp),
                  colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
                  modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("drc_step5_use_drc_btn")
                ) {
                  Text("Utiliser mes DRC", color = Color.White, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
        }
      }
    }

    // Barre d'actions Précédent / Continuer pour les étapes 1 à 4
    if (currentStep in 1..4) {
      item {
        val canProceed = when (currentStep) {
          1 -> parsedDrcAmount >= 5
          2 -> true
          3 -> acceptedTerms
          4 -> selectedAuthMethod != DrcSecurityAuthMethod.PIN || enteredPinDigits.length == 4
          else -> true
        }

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          OutlinedButton(
            onClick = onPreviousStep,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
              .weight(0.4f)
              .heightIn(min = 48.dp)
          ) {
            Text("Retour", fontWeight = FontWeight.Bold)
          }

          Button(
            onClick = onNextStep,
            enabled = canProceed,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
            modifier = Modifier
              .weight(0.6f)
              .heightIn(min = 48.dp)
              .testTag("drc_purchase_next_step_btn")
          ) {
            Text(
              text = when (currentStep) {
                3 -> "Passer à la validation"
                4 -> "Confirmer l'achat (+$parsedDrcAmount DRC)"
                else -> "Continuer"
              },
              color = Color.White,
              fontWeight = FontWeight.Bold
            )
          }
        }
      }
    }
  }
}

/**
 * COMPOSANT 2 : Sélecteur de montant (DrcAmountSelectorComponent)
 * Saisie libre ou montants rapides (10, 25, 50, 100 DRC), conversion en temps réel et taux affiché.
 */
@Composable
fun DrcAmountSelectorComponent(
  drcAmountInput: String,
  parsedDrcAmount: Int,
  selectedCurrency: DrcLocalCurrency,
  onCurrencyChange: (DrcLocalCurrency) -> Unit,
  onAmountInputChange: (String) -> Unit,
  onSelectQuickAmount: (Int) -> Unit
) {
  val quickAmounts = listOf(10, 25, 50, 100)

  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    border = BorderStroke(1.dp, WalletCardBorder),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("drc_amount_selector_component")
  ) {
    Column(
      modifier = Modifier.padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Choisissez le montant en DRC",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 15.5.sp,
          color = AppTextPrimary
        )
        Surface(
          shape = RoundedCornerShape(50),
          color = AppHighlightBubble
        ) {
          Text(
            text = "Taux : 1 DRC = 0,10 $",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = AppSecondaryTeal,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
          )
        }
      }

      // Grille des 4 montants rapides : 10, 25, 50, 100 DRC
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        quickAmounts.forEach { amount ->
          val selected = parsedDrcAmount == amount
          Surface(
            onClick = { onSelectQuickAmount(amount) },
            shape = RoundedCornerShape(12.dp),
            color = if (selected) AppPrimaryGreen else AppSearchBarBg,
            border = BorderStroke(1.dp, if (selected) AppPrimaryGreen else WalletCardBorder),
            modifier = Modifier
              .weight(1f)
              .heightIn(min = 54.dp)
              .semantics {
                contentDescription = selectedCurrency.accessibleEquivalent(amount)
              }
              .testTag("drc_quick_amount_$amount")
          ) {
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.Center,
              modifier = Modifier.padding(vertical = 8.dp)
            ) {
              Text(
                text = "$amount DRC",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 14.sp,
                color = if (selected) Color.White else AppTextPrimary
              )
              Text(
                text = selectedCurrency.formatEquivalent(amount),
                fontFamily = FontFamily.SansSerif,
                fontSize = 10.5.sp,
                color = if (selected) Color.White.copy(alpha = 0.9f) else AppTextSecondary
              )
            }
          }
        }
      }

      // Saisie libre du montant en DRC
      OutlinedTextField(
        value = drcAmountInput,
        onValueChange = onAmountInputChange,
        label = { Text("Saisie libre du montant (en DRC)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        modifier = Modifier
          .fillMaxWidth()
          .testTag("drc_custom_amount_input")
      )

      // Conversion en temps réel dans les 3 devises (USD, CDF, EUR)
      Surface(
        shape = RoundedCornerShape(12.dp),
        color = AppHighlightBubble,
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = "Conversion en temps réel",
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              color = AppSecondaryTeal,
              fontWeight = FontWeight.SemiBold
            )
            Text(
              text = "$parsedDrcAmount DRC = ${DrcLocalCurrency.USD.formatEquivalent(parsedDrcAmount)} • ${DrcLocalCurrency.CDF.formatEquivalent(parsedDrcAmount)} • ${DrcLocalCurrency.EUR.formatEquivalent(parsedDrcAmount)}",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 12.5.sp,
              color = AppTextPrimary
            )
          }
        }
      }
    }
  }
}

/**
 * COMPOSANT 4 : Bloc de récapitulatif d'achat (DrcSummaryBlockComponent)
 * Montant payé, DRC reçus, frais, total, mention claire du taux/frais/règle de remboursement et case de confirmation.
 */
@Composable
fun DrcSummaryBlockComponent(
  drcReceived: Int,
  selectedCurrency: DrcLocalCurrency,
  paymentMethod: DrcPaymentMethodOption,
  baseAmountUsd: Double,
  feeUsd: Double,
  totalUsd: Double,
  acceptedTerms: Boolean,
  onToggleAcceptedTerms: (Boolean) -> Unit
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    border = BorderStroke(1.dp, WalletCardBorder),
    modifier = Modifier
      .fillMaxWidth()
      .testTag("drc_summary_block_component")
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      Text(
        text = "Récapitulatif de votre commande DRC",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 16.sp,
        color = AppTextPrimary
      )

      Surface(
        shape = RoundedCornerShape(12.dp),
        color = AppSearchBarBg,
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          ReceiptDetailRow("Crédits DRC reçus", "+$drcReceived DRC")
          ReceiptDetailRow("Moyen de paiement", paymentMethod.title)
          ReceiptDetailRow("Taux appliqué", "1 DRC = 0,10 USD (285 CDF)")
          ReceiptDetailRow("Montant hors frais", String.format(Locale.US, "%.2f $", baseAmountUsd))
          ReceiptDetailRow(
            "Frais de transaction (${paymentMethod.feePercent} %)",
            String.format(Locale.US, "%.2f $", feeUsd)
          )
          HorizontalDivider(color = AppSubtleDivider)
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "Total à payer",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 15.sp,
              color = AppTextPrimary
            )
            Text(
              text = String.format(Locale.US, "%.2f $", totalUsd),
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 18.sp,
              color = AppPrimaryGreen
            )
          }
        }
      }

      // Mention claire du taux, des frais et de la règle de remboursement avant toute validation
      Surface(
        shape = RoundedCornerShape(10.dp),
        color = AppHighlightBubble
      ) {
        Text(
          text = "Garantie & Règle de remboursement : Les crédits DRC n'expirent pas. Toute commande annulée est remboursée à 100 % en DRC sans frais. Les recharges non utilisées sont remboursables sous 14 jours sur le moyen de paiement d'origine.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 11.5.sp,
          color = AppSecondaryTeal,
          modifier = Modifier.padding(10.dp)
        )
      }

      // Case de confirmation obligatoire des conditions
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .fillMaxWidth()
          .clickable { onToggleAcceptedTerms(!acceptedTerms) }
          .testTag("drc_accept_terms_checkbox")
      ) {
        Checkbox(
          checked = acceptedTerms,
          onCheckedChange = onToggleAcceptedTerms,
          colors = CheckboxDefaults.colors(checkedColor = AppPrimaryGreen)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = "J'accepte le taux de conversion, les frais affichés et les conditions d'utilisation des crédits DRC.",
          fontFamily = FontFamily.SansSerif,
          fontSize = 12.sp,
          color = AppTextPrimary,
          fontWeight = FontWeight.Medium
        )
      }
    }
  }
}

/**
 * 5. ÉCRAN « PAYER AVEC DRC » (Panier marchandises & Réservation de services)
 * - Option « Payer avec DRC » avec solde disponible et reste à payer
 * - Si solde insuffisant : bouton « Recharger » qui amène à l'achat puis revient au panier
 * - Possibilité de payer en partie en DRC et le reste par un autre moyen (Mobile Money / Carte)
 */
@Composable
private fun DrcPayInCartAndServiceSheetView(
  availableDrcBalance: Int,
  selectedCurrency: DrcLocalCurrency,
  cartOrderTotalUsd: Double,
  onRechargeClick: () -> Unit,
  onConfirmDrcPayment: (drcUsed: Int, label: String) -> Unit,
  onBackToWallet: () -> Unit
) {
  var isServiceReservationTab by rememberSaveable { mutableStateOf(false) }
  val targetTotalUsd = if (isServiceReservationTab) 25.00 else cartOrderTotalUsd
  val requiredTotalDrc = (targetTotalUsd * 10.0).toInt().coerceAtLeast(10)
  val isBalanceSufficientForFull = availableDrcBalance >= requiredTotalDrc

  var usePartialDrcMode by rememberSaveable { mutableStateOf(!isBalanceSufficientForFull && availableDrcBalance > 0) }
  var partialDrcToUse by remember(availableDrcBalance, requiredTotalDrc) {
    mutableIntStateOf(availableDrcBalance.coerceAtMost(requiredTotalDrc))
  }

  val drcApplied = if (usePartialDrcMode) {
    partialDrcToUse.coerceIn(0, availableDrcBalance.coerceAtMost(requiredTotalDrc))
  } else {
    requiredTotalDrc.coerceAtMost(availableDrcBalance)
  }
  val remainingUsdToPay = (targetTotalUsd - (drcApplied * 0.10)).coerceAtLeast(0.0)

  LazyColumn(
    contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 12.dp, bottom = 112.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("drc_pay_in_cart_service_view")
  ) {
    // Sélecteur : Paiement Panier Marchandises vs Demande / Réservation de Service
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Surface(
          onClick = { isServiceReservationTab = false },
          shape = RoundedCornerShape(12.dp),
          color = if (!isServiceReservationTab) AppSecondaryTeal else AppWhite,
          border = BorderStroke(1.dp, WalletCardBorder),
          modifier = Modifier.weight(1f).heightIn(min = 46.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(10.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.ShoppingBag,
              contentDescription = null,
              tint = if (!isServiceReservationTab) Color.White else AppSecondaryTeal,
              modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Panier Marchandises",
              fontWeight = FontWeight.Bold,
              fontSize = 12.5.sp,
              color = if (!isServiceReservationTab) Color.White else AppTextPrimary
            )
          }
        }

        Surface(
          onClick = { isServiceReservationTab = true },
          shape = RoundedCornerShape(12.dp),
          color = if (isServiceReservationTab) AppSecondaryTeal else AppWhite,
          border = BorderStroke(1.dp, WalletCardBorder),
          modifier = Modifier.weight(1f).heightIn(min = 46.dp)
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(10.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.Build,
              contentDescription = null,
              tint = if (isServiceReservationTab) Color.White else AppSecondaryTeal,
              modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = "Réservation Service",
              fontWeight = FontWeight.Bold,
              fontSize = 12.5.sp,
              color = if (isServiceReservationTab) Color.White else AppTextPrimary
            )
          }
        }
      }
    }

    item {
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, WalletCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Text(
            text = if (isServiceReservationTab) {
              "Payer un service avec DRC : Dépannage Plomberie & Électricité"
            } else {
              "Payer votre Panier avec DRC"
            },
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp,
            color = AppTextPrimary
          )

          Surface(
            shape = RoundedCornerShape(12.dp),
            color = AppSearchBarBg,
            modifier = Modifier.fillMaxWidth()
          ) {
            Column(
              modifier = Modifier.padding(12.dp),
              verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
              ReceiptDetailRow(
                "Total de la commande",
                String.format(Locale.US, "%.2f $ (%d DRC)", targetTotalUsd, requiredTotalDrc)
              )
              ReceiptDetailRow(
                "Votre solde DRC disponible",
                "$availableDrcBalance DRC (${selectedCurrency.formatEquivalent(availableDrcBalance)})"
              )
              ReceiptDetailRow(
                "Crédits DRC appliqués",
                "-$drcApplied DRC (${String.format(Locale.US, "-%.2f $", drcApplied * 0.10)})"
              )
              HorizontalDivider(color = AppSubtleDivider)
              ReceiptDetailRow(
                "Reste à payer (Mobile Money / Carte)",
                String.format(Locale.US, "%.2f $", remainingUsdToPay)
              )
            }
          }

          // Option de paiement partiel en DRC + reste par un autre moyen
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
              Text(
                text = "Payer en partie en DRC et le reste par M-Pesa / Carte",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = AppTextPrimary
              )
              Text(
                text = "Ajustez librement le nombre de DRC à déduire de cette commande",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                color = AppTextSecondary
              )
            }
            Switch(
              checked = usePartialDrcMode,
              onCheckedChange = { usePartialDrcMode = it },
              colors = SwitchDefaults.colors(checkedTrackColor = AppPrimaryGreen)
            )
          }

          if (usePartialDrcMode && availableDrcBalance > 0) {
            val maxSlider = availableDrcBalance.coerceAtMost(requiredTotalDrc).coerceAtLeast(1)
            Column {
              Text(
                text = "DRC utilisés : $partialDrcToUse DRC • Reste : ${String.format(Locale.US, "%.2f $", remainingUsdToPay)}",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 12.5.sp,
                color = AppSecondaryTeal
              )
              Slider(
                value = partialDrcToUse.toFloat(),
                onValueChange = { partialDrcToUse = it.toInt() },
                valueRange = 0f..maxSlider.toFloat(),
                colors = SliderDefaults.colors(
                  thumbColor = AppPrimaryGreen,
                  activeTrackColor = AppPrimaryGreen
                )
              )
            }
          }

          // Si le solde est insuffisant pour tout couvrir : bandeau + bouton « Recharger »
          if (!isBalanceSufficientForFull) {
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = Color(0xFFFEF3C7),
              border = BorderStroke(1.dp, Color(0xFFF59E0B)),
              modifier = Modifier.fillMaxWidth()
            ) {
              Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                  Text(
                    text = "Solde insuffisant pour couvrir 100 % en DRC",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.5.sp,
                    color = Color(0xFF92400E)
                  )
                  Text(
                    text = "Il vous manque ${requiredTotalDrc - availableDrcBalance} DRC pour payer intégralement en crédits.",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 11.5.sp,
                    color = Color(0xFFB45309)
                  )
                }
                Button(
                  onClick = onRechargeClick,
                  colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD97706)),
                  modifier = Modifier
                    .heightIn(min = 44.dp)
                    .testTag("drc_insufficient_recharge_button")
                ) {
                  Text("Recharger", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
              }
            }
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
          ) {
            OutlinedButton(
              onClick = onBackToWallet,
              shape = RoundedCornerShape(12.dp),
              modifier = Modifier.weight(0.38f).heightIn(min = 48.dp)
            ) {
              Text("Retour", fontWeight = FontWeight.Bold)
            }

            Button(
              onClick = {
                val label = if (isServiceReservationTab) {
                  "Service : plomberie & dépannage"
                } else {
                  "Commande Panier #1248"
                }
                onConfirmDrcPayment(drcApplied, label)
              },
              enabled = drcApplied > 0,
              shape = RoundedCornerShape(12.dp),
              colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
              modifier = Modifier
                .weight(0.62f)
                .heightIn(min = 48.dp)
                .testTag("drc_confirm_cart_payment_btn")
            ) {
              Text(
                text = if (remainingUsdToPay > 0.01) {
                  "Payer $drcApplied DRC + ${String.format(Locale.US, "%.2f $", remainingUsdToPay)}"
                } else {
                  "Payer $drcApplied DRC"
                },
                color = Color.White,
                fontWeight = FontWeight.Bold,
                maxLines = 1
              )
            }
          }
        }
      }
    }
  }
}

/**
 * 6. HISTORIQUE DES TRANSACTIONS : En-tête + Bascule Skeleton Loader + Puces de filtre (Tout, Achats de DRC, Dépenses, Envois, Remboursements)
 */
@Composable
private fun DrcTransactionHistoryHeaderAndFilters(
  selectedFilter: DrcTransactionFilter,
  hasUnseenRefundOrCredit: Boolean,
  isSkeletonLoaderActive: Boolean = false,
  onToggleSkeletonLoader: () -> Unit = {},
  onSelectFilter: (DrcTransactionFilter) -> Unit
) {
  Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.weight(1f)
      ) {
        Text(
          text = "Historique des transactions",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 15.5.sp,
          color = AppTextPrimary
        )
        if (hasUnseenRefundOrCredit) {
          Spacer(modifier = Modifier.width(6.dp))
          Box(
            modifier = Modifier
              .size(8.dp)
              .clip(CircleShape)
              .background(AppBadgeRed)
          )
        }
      }

      // Bouton de prévisualisation du Skeleton Loader de la liste des transactions
      Surface(
        onClick = onToggleSkeletonLoader,
        shape = RoundedCornerShape(50),
        color = if (isSkeletonLoaderActive) AppSecondaryTeal else AppHighlightBubble,
        border = BorderStroke(
          1.dp,
          if (isSkeletonLoaderActive) AppSecondaryTeal else AppPrimaryGreen.copy(alpha = 0.4f)
        ),
        modifier = Modifier
          .heightIn(min = 34.dp)
          .testTag("drc_toggle_transactions_skeleton_button")
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.Refresh,
            contentDescription = null,
            tint = if (isSkeletonLoaderActive) Color.White else AppSecondaryTeal,
            modifier = Modifier.size(13.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = if (isSkeletonLoaderActive) "Squelette actif" else "Aperçu Squelette",
            fontFamily = FontFamily.SansSerif,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSkeletonLoaderActive) Color.White else AppSecondaryTeal,
            maxLines = 1,
            softWrap = false
          )
        }
      }
    }

    LazyRow(
      horizontalArrangement = Arrangement.spacedBy(6.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      items(DrcTransactionFilter.entries) { filter ->
        val selected = filter == selectedFilter
        Surface(
          onClick = { onSelectFilter(filter) },
          shape = RoundedCornerShape(50),
          color = if (selected) AppPrimaryGreen else AppWhite,
          border = BorderStroke(1.dp, if (selected) AppPrimaryGreen else WalletCardBorder),
          modifier = Modifier.testTag("drc_history_filter_${filter.name.lowercase()}")
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
          ) {
            if (filter == DrcTransactionFilter.REFUNDS && hasUnseenRefundOrCredit && !selected) {
              Box(
                modifier = Modifier
                  .size(6.dp)
                  .clip(CircleShape)
                  .background(AppBadgeRed)
              )
              Spacer(modifier = Modifier.width(5.dp))
            }
            Text(
              text = filter.label,
              fontFamily = FontFamily.SansSerif,
              fontSize = 12.sp,
              fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
              color = if (selected) Color.White else AppTextPrimary,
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
 * Placeholder de chargement par squelette (Skeleton Loader Placeholder) pour une ligne de la liste des transactions DRC.
 */
@Composable
fun DrcTransactionSkeletonRowPlaceholder(
  modifier: Modifier = Modifier
) {
  val shimmerBrush = rememberServiSkeletonBrush()
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    border = BorderStroke(1.dp, WalletCardBorder),
    modifier = modifier
      .fillMaxWidth()
      .semantics {
        contentDescription = "Chargement d'une transaction DRC en cours"
      }
      .testTag("drc_transaction_skeleton_row")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Cercle shimmer pour l'icône entrante / sortante
      Box(
        modifier = Modifier
          .size(40.dp)
          .clip(CircleShape)
          .background(shimmerBrush)
      )

      Spacer(modifier = Modifier.width(12.dp))

      // Barres shimmer pour le titre, sous-titre et date/référence
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        Box(
          modifier = Modifier
            .fillMaxWidth(0.72f)
            .height(13.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(shimmerBrush)
        )
        Box(
          modifier = Modifier
            .fillMaxWidth(0.54f)
            .height(10.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(shimmerBrush)
        )
        Box(
          modifier = Modifier
            .fillMaxWidth(0.38f)
            .height(9.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(shimmerBrush)
        )
      }

      Spacer(modifier = Modifier.width(10.dp))

      // Barres shimmer à droite pour le montant DRC et le badge de statut
      Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        Box(
          modifier = Modifier
            .width(64.dp)
            .height(14.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(shimmerBrush)
        )
        Box(
          modifier = Modifier
            .width(52.dp)
            .height(18.dp)
            .clip(RoundedCornerShape(50))
            .background(shimmerBrush)
        )
      }
    }
  }
}

/**
 * COMPOSANT 3 : Ligne de transaction (DrcTransactionRowComponent)
 * Type et libellé, montant en DRC (entrant ou sortant), date et heure, statut (réussi, en attente, échoué, remboursé), tap pour détail/reçu.
 */
@Composable
fun DrcTransactionRowComponent(
  entry: DrcTransactionEntry,
  selectedCurrency: DrcLocalCurrency,
  showUnseenDot: Boolean,
  onClick: () -> Unit
) {
  val isIncoming = entry.drcAmount > 0

  Card(
    onClick = onClick,
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = AppWhite),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    border = BorderStroke(1.dp, WalletCardBorder),
    modifier = Modifier
      .fillMaxWidth()
      .semantics {
        contentDescription = "${entry.title}, ${if (isIncoming) "plus" else "moins"} ${kotlin.math.abs(entry.drcAmount)} DRC, statut ${entry.status.label}, ${entry.dateTimeText}"
      }
      .testTag("drc_tx_row_${entry.id}")
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Icône entrante / sortante avec pastille éventuelle
      BadgedBox(
        badge = {
          if (showUnseenDot) {
            Box(
              modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(AppBadgeRed)
            )
          }
        }
      ) {
        Box(
          contentAlignment = Alignment.Center,
          modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(
              if (isIncoming) Color(0xFFDCFCE7) else Color(0xFFF1F5F9)
            )
        ) {
          Icon(
            imageVector = if (isIncoming) Icons.Filled.ArrowDownward else Icons.Filled.ArrowUpward,
            contentDescription = null,
            tint = if (isIncoming) Color(0xFF15803D) else AppTextPrimary,
            modifier = Modifier.size(20.dp)
          )
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      // Titre, sous-titre et date/heure
      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(2.dp)
      ) {
        Text(
          text = entry.title,
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.Bold,
          fontSize = 13.5.sp,
          color = AppTextPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
        Text(
          text = entry.subtitle,
          fontFamily = FontFamily.SansSerif,
          fontSize = 11.5.sp,
          color = AppTextSecondary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
        Text(
          text = "${entry.dateTimeText} • Réf. ${entry.referenceCode}",
          fontFamily = FontFamily.SansSerif,
          fontSize = 10.5.sp,
          color = AppTextSecondary
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      // Montant en DRC + Badge de statut (Réussi, En attente, Échoué, Remboursé)
      Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(4.dp)
      ) {
        Text(
          text = "${if (isIncoming) "+" else ""}${entry.drcAmount} DRC",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 14.5.sp,
          color = when (entry.status) {
            DrcTransactionStatus.FAILED -> AppBadgeRed
            else -> if (isIncoming) AppPrimaryGreen else AppTextPrimary
          },
          maxLines = 1,
          softWrap = false
        )

        Surface(
          shape = RoundedCornerShape(50),
          color = entry.status.badgeBg
        ) {
          Text(
            text = entry.status.label,
            fontFamily = FontFamily.SansSerif,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = entry.status.badgeTextColor,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
          )
        }
      }
    }
  }
}

/**
 * État Premier accès : écran d’introduction (« Qu’est-ce que le DRC ? »), avantages, bouton « Activer mon portefeuille ».
 */
@Composable
private fun DrcWalletFirstAccessIntroView(
  onActivateWallet: () -> Unit
) {
  LazyColumn(
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = Modifier
      .fillMaxSize()
      .testTag("drc_first_access_view")
  ) {
    item {
      Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, WalletCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(20.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(78.dp)
              .clip(CircleShape)
              .background(AppHighlightBubble)
          ) {
            Icon(
              imageVector = Icons.Filled.AccountBalanceWallet,
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(40.dp)
            )
          }

          Text(
            text = "Qu’est-ce que le crédit DRC ?",
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 19.sp,
            color = AppTextPrimary,
            textAlign = TextAlign.Center
          )

          Text(
            text = "Le Portefeuille DRC est votre réserve de crédits universels sur ServiPlus pour régler vos achats de marchandises et vos demandes de services à Goma en 1 clic.",
            fontFamily = FontFamily.SansSerif,
            fontSize = 13.sp,
            color = AppTextSecondary,
            textAlign = TextAlign.Center
          )

          Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            IntroBenefitRow("Zéro frais de paiement sur vos commandes et réservations de services.")
            IntroBenefitRow("Conversion transparente : 10 DRC = 1,00 USD (≈ 2 850 CDF).")
            IntroBenefitRow("Remboursement instantané en cas d'article indisponible ou d'annulation.")
            IntroBenefitRow("Protection maximale par code PIN à 4 chiffres et biométrie.")
          }

          Spacer(modifier = Modifier.height(4.dp))

          Button(
            onClick = onActivateWallet,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryGreen),
            modifier = Modifier
              .fillMaxWidth()
              .heightIn(min = 50.dp)
              .testTag("drc_activate_wallet_button")
          ) {
            Text(
              text = "Activer mon portefeuille",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.ExtraBold,
              fontSize = 15.sp,
              color = Color.White
            )
          }
        }
      }
    }
  }
}

@Composable
private fun IntroBenefitRow(text: String) {
  Row(verticalAlignment = Alignment.CenterVertically) {
    Icon(
      imageVector = Icons.Filled.CheckCircle,
      contentDescription = null,
      tint = AppPrimaryGreen,
      modifier = Modifier.size(18.dp)
    )
    Spacer(modifier = Modifier.width(8.dp))
    Text(
      text = text,
      fontFamily = FontFamily.SansSerif,
      fontSize = 12.5.sp,
      color = AppTextPrimary,
      fontWeight = FontWeight.Medium
    )
  }
}

/**
 * État Chargement : Squelettes de la carte solde, des 4 actions rapides et de la liste de transactions
 */
@Composable
private fun DrcWalletLoadingSkeletonsView() {
  val shimmer = rememberServiSkeletonBrush()
  LazyColumn(
    contentPadding = PaddingValues(12.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("drc_loading_skeletons_view")
  ) {
    item {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(168.dp)
          .clip(RoundedCornerShape(20.dp))
          .background(shimmer)
      )
    }
    item {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(76.dp)
          .clip(RoundedCornerShape(16.dp))
          .background(shimmer)
      )
    }
    items(5) {
      DrcTransactionSkeletonRowPlaceholder()
    }
  }
}

/**
 * Livrable : Spécifications des 4 composants clés (Carte solde, Sélecteur de montant, Ligne de transaction, Bloc de récapitulatif)
 */
@Composable
private fun DrcWalletSpecificationsView(
  onBackToWallet: () -> Unit
) {
  val specs = listOf(
    Triple(
      "1. Carte solde (DrcBalanceCardComponent)",
      "Solde en DRC 34.sp, équivalent dynamique multi-devises (USD, CDF, EUR), bouton masquer/afficher 44.dp, badges « Solde disponible », « En attente » et signal « Solde faible » sans cloche.",
      "Accessible : annonce « 50 DRC, soit environ 5 dollars » aux lecteurs d'écran."
    ),
    Triple(
      "2. Sélecteur de montant (DrcAmountSelectorComponent)",
      "4 boutons rapides (10, 25, 50, 100 DRC) avec cibles >= 54.dp, champ de saisie libre numérique, affichage du taux (1 DRC = 0,10 $) et conversion temps réel USD / CDF / EUR.",
      "Intégré à l'étape 1/5 du parcours d'achat."
    ),
    Triple(
      "3. Ligne de transaction (DrcTransactionRowComponent)",
      "Icône entrante/sortante avec pastille de signal, type et libellé (« Recharge », « Commande #1234 », « Service : plomberie »), montant DRC coloré, date/heure, statut (Réussi, En attente, Échoué, Remboursé).",
      "Tap ouvre le détail avec référence unique et téléchargement du reçu PDF."
    ),
    Triple(
      "4. Bloc de récapitulatif (DrcSummaryBlockComponent)",
      "Détail complet : DRC reçus, moyen de paiement, taux, montant hors frais, frais, total mis en avant, règle de remboursement et case de confirmation obligatoire.",
      "Suivi par la validation sécurisée (pavé PIN >= 52.dp, biométrie ou SMS)."
    )
  )

  LazyColumn(
    contentPadding = PaddingValues(14.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier
      .fillMaxSize()
      .testTag("drc_specifications_view")
  ) {
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Spécifications des composants Portefeuille DRC",
          fontFamily = FontFamily.SansSerif,
          fontWeight = FontWeight.ExtraBold,
          fontSize = 15.5.sp,
          color = AppTextPrimary
        )
        TextButton(onClick = onBackToWallet) {
          Text("Retour", color = AppSecondaryTeal, fontWeight = FontWeight.Bold)
        }
      }
    }
    items(specs) { (title, desc, note) ->
      Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppWhite),
        border = BorderStroke(1.dp, WalletCardBorder),
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(
          modifier = Modifier.padding(14.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          Text(title, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = AppSecondaryTeal)
          Text(desc, fontSize = 12.5.sp, color = AppTextPrimary)
          Text(note, fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = AppPrimaryGreen)
        }
      }
    }
  }
}
