package com.example.ui.components

import android.app.Activity
import android.os.Build
import android.view.WindowManager
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CallMade
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.MarkChatUnread
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.WifiTethering
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.PeopleOutline
import androidx.compose.material.icons.outlined.WifiTethering
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.model.ChatPreviewEntry
import com.example.model.ServiPlusSampleData
import com.example.model.resolveCategoryVisualStyle
import com.example.ui.theme.AppBadgeRed
import com.example.ui.theme.AppHighlightBubble
import com.example.ui.theme.AppPrimaryGreen
import com.example.ui.theme.AppScreenBackground
import com.example.ui.theme.AppSearchBarBg
import com.example.ui.theme.AppSubtleDivider
import com.example.ui.theme.AppTextPrimary
import com.example.ui.theme.AppTextSecondary
import com.example.ui.theme.AppWhite
import com.example.ui.theme.LocalServiColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Les 4 onglets fixes de la barre de navigation inférieure :
 * Discussions (actif par défaut), Personnes, LIVE (en rouge animé), Menu
 */
enum class MessagesBottomMenuTab(
  val id: String,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector
) {
  DISCUSSIONS(
    id = "discussions",
    label = "Discussions",
    selectedIcon = Icons.AutoMirrored.Filled.Chat,
    unselectedIcon = Icons.Outlined.ChatBubbleOutline
  ),
  PERSONNES(
    id = "personnes",
    label = "Personnes",
    selectedIcon = Icons.Filled.People,
    unselectedIcon = Icons.Outlined.PeopleOutline
  ),
  DIRECT(
    id = "direct",
    label = "LIVE",
    selectedIcon = Icons.Filled.WifiTethering,
    unselectedIcon = Icons.Outlined.WifiTethering
  ),
  MENU(
    id = "menu",
    label = "Menu",
    selectedIcon = Icons.Filled.Menu,
    unselectedIcon = Icons.Outlined.Menu
  )
}

/**
 * Les 4 filtres de tri de l'en-tête :
 * Tout (sélectionné par défaut), Non lus, Sortant, Sans réponses
 */
enum class DiscussionsSortFilter(
  val id: String,
  val label: String
) {
  TOUT("tout", "Tout"),
  NON_LUS("non_lus", "Non lus"),
  SORTANT("sortant", "Sortant"),
  SANS_REPONSES("sans_reponses", "Sans réponses")
}

/**
 * Variantes d'état prévisualisables (Livrables UI : Normal, Chargement, Vide, Hors ligne).
 */
enum class DiscussionsUiPreviewState(val label: String) {
  NORMAL("Normal"),
  LOADING("Chargement"),
  EMPTY("Vide"),
  OFFLINE_ERROR("Hors ligne")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiPlusMessagesFullScreenWindow(
  messages: List<ChatPreviewEntry>,
  selectedLocation: String,
  onSendMessage: (String) -> Unit,
  onDismiss: () -> Unit
) {
  val focusManager = LocalFocusManager.current
  val coroutineScope = rememberCoroutineScope()
  val isDark = LocalServiColors.current.isDark

  // Conservation de l'état de chaque onglet (position de scroll + filtre sélectionné)
  var currentBottomMenu by remember { mutableStateOf(MessagesBottomMenuTab.DISCUSSIONS) }
  var selectedSortFilter by remember { mutableStateOf(DiscussionsSortFilter.TOUT) }
  val discussionsListState = rememberLazyListState()
  val personnesListState = rememberLazyListState()
  val directListState = rememberLazyListState()
  val menuListState = rememberLazyListState()

  // Recherche avec état de focus, bouton « Annuler » et suggestions récentes
  var searchQuery by remember { mutableStateOf("") }
  var isSearchFocused by remember { mutableStateOf(false) }
  val recentSuggestions = remember {
    mutableStateListOf(
      "Kivu Solaire",
      "Goma Express",
      "Virunga Bio",
      "Plomberie Katindo",
      "Tilapia"
    )
  }

  // États de chargement léger au changement de filtre, pull-to-refresh, pagination et variantes UI
  var isFilterLoading by remember { mutableStateOf(false) }
  var filterChangeTrigger by remember { mutableIntStateOf(0) }
  var isPullRefreshing by remember { mutableStateOf(false) }
  var pullRefreshTrigger by remember { mutableIntStateOf(0) }
  val pullToRefreshState = rememberPullToRefreshState()
  var isPaginatingMore by remember { mutableStateOf(false) }
  var hasLoadedOlderChats by remember { mutableStateOf(false) }
  var uiPreviewState by remember { mutableStateOf(DiscussionsUiPreviewState.NORMAL) }
  var showVariantSelector by remember { mutableStateOf(false) }

  // Actions contextuelles sur les lignes : Épingler, Sourdine, Archiver, Supprimer
  var pinnedIds by remember { mutableStateOf(setOf("m1")) }
  var mutedIds by remember { mutableStateOf(setOf<String>()) }
  var archivedIds by remember { mutableStateOf(setOf<String>()) }
  var deletedIds by remember { mutableStateOf(setOf<String>()) }

  // Conversation ouverte (Tap sur une ligne) et dialogue « Nouvelle discussion » (FAB)
  var openedConversation by remember { mutableStateOf<ChatPreviewEntry?>(null) }
  var showComposeDialog by remember { mutableStateOf(false) }

  // État des Statuts / Stories dans la fenêtre Messagerie (déplacés depuis la page d'accueil)
  var seenStoryIds by remember { mutableStateOf(setOf<String>()) }
  var activeStoryIndex by remember { mutableStateOf<Int?>(null) }
  var customOwnStatusText by remember { mutableStateOf("") }

  val olderPaginatedChats = remember {
    listOf(
      ChatPreviewEntry(
        id = "m_old_7",
        senderName = "Menuiserie Bois du Kivu",
        role = "Bricolage & Maison • Mabanga Sud",
        lastMessage = "Devis envoyé pour l'armoire 3 portes en bois massif.",
        timeAgo = "02 nov.",
        unreadCount = 0,
        isOutgoing = false,
        isUnanswered = false,
        initials = "MB",
        outgoingStatus = "read"
      ),
      ChatPreviewEntry(
        id = "m_old_8",
        senderName = "Kivu Spa & Bien-être",
        role = "Beauté & Soins • Himbi",
        lastMessage = "Vous : Votre créneau de 16h30 est-il toujours libre ?",
        timeAgo = "29 oct.",
        unreadCount = 0,
        isOutgoing = true,
        isUnanswered = true,
        initials = "KS",
        outgoingStatus = "delivered"
      )
    )
  }

  // Chargement léger lors d'un changement de filtre
  LaunchedEffect(filterChangeTrigger) {
    if (filterChangeTrigger > 0) {
      isFilterLoading = true
      delay(260L)
      isFilterLoading = false
    }
  }

  // Pull-to-refresh sur mobile
  LaunchedEffect(pullRefreshTrigger) {
    if (pullRefreshTrigger > 0) {
      isPullRefreshing = true
      delay(700L)
      isPullRefreshing = false
    }
  }

  val allAvailableMessages = (if (hasLoadedOlderChats) messages + olderPaginatedChats else messages)
    .filter { it.id !in archivedIds && it.id !in deletedIds }

  val filteredMessages = allAvailableMessages
    .filter { msg ->
      val matchesSearch = searchQuery.isBlank() ||
        msg.senderName.contains(searchQuery, ignoreCase = true) ||
        msg.role.contains(searchQuery, ignoreCase = true) ||
        msg.lastMessage.contains(searchQuery, ignoreCase = true)

      val matchesFilter = when (selectedSortFilter) {
        DiscussionsSortFilter.TOUT -> true
        DiscussionsSortFilter.NON_LUS -> msg.unreadCount > 0
        DiscussionsSortFilter.SORTANT -> msg.isOutgoing || msg.senderName.startsWith("Vous") || msg.lastMessage.startsWith("Vous")
        DiscussionsSortFilter.SANS_REPONSES -> msg.isUnanswered
      }

      matchesSearch && matchesFilter
    }
    .sortedByDescending { it.id in pinnedIds }

  val totalUnreadCount = allAvailableMessages.sumOf { it.unreadCount }

  val view = LocalView.current
  val density = LocalDensity.current
  val isKeyboardOpen = WindowInsets.ime.getBottom(density) > 0

  // État d'expansion du bouton flottant « Nouvelle discussion » :
  // - Quand on fait monter les discussions (doigt vers le haut, dy < 0) -> Réduit pour ne garder que l'icône
  // - Quand on remonte vers le haut (doigt vers le bas, dy > 0) -> Reprend sa forme complète avec le texte
  var isFabExpanded by remember { mutableStateOf(true) }
  val fabScrollConnection = remember {
    var accumulatedDy = 0f
    object : NestedScrollConnection {
      override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
        val dy = available.y
        if ((dy < 0f && accumulatedDy > 0f) || (dy > 0f && accumulatedDy < 0f)) {
          accumulatedDy = 0f
        }
        accumulatedDy += dy
        if (accumulatedDy < -8f && isFabExpanded) {
          isFabExpanded = false
          accumulatedDy = 0f
        } else if (accumulatedDy > 8f && !isFabExpanded) {
          isFabExpanded = true
          accumulatedDy = 0f
        }
        return Offset.Zero
      }
    }
  }

  // La barre d'état supérieure d'Android reste toujours visible sur les menus Discussions
  DisposableEffect(view) {
    val activityWindow = (view.context as? Activity)?.window
    if (activityWindow != null) {
      val controller = WindowCompat.getInsetsController(activityWindow, activityWindow.decorView)
      controller.show(WindowInsetsCompat.Type.statusBars())
    }
    onDispose {}
  }

  BackHandler {
    when {
      activeStoryIndex != null -> activeStoryIndex = null
      openedConversation != null -> openedConversation = null
      isSearchFocused || searchQuery.isNotEmpty() -> {
        searchQuery = ""
        isSearchFocused = false
        focusManager.clearFocus()
      }
      else -> onDismiss()
    }
  }

  if (activeStoryIndex != null) {
    ServiPlusStoryViewerDialog(
      stories = ServiPlusSampleData.stories,
      currentIndex = activeStoryIndex!!,
      customOwnStatusText = customOwnStatusText,
      onNavigateIndex = { nextIdx ->
        val nextStory = ServiPlusSampleData.stories.getOrNull(nextIdx)
        if (nextStory != null && !nextStory.isOwnStory) {
          seenStoryIds = seenStoryIds + nextStory.id
        }
        activeStoryIndex = nextIdx
      },
      onPublishOwnStatus = { newStatus ->
        customOwnStatusText = newStatus
      },
      onExploreStoryOffer = { story ->
        activeStoryIndex = null
        val matchingChat = allAvailableMessages.find {
          it.senderName.contains(story.authorName, ignoreCase = true) ||
            story.authorName.contains(it.senderName.substringBefore(" "), ignoreCase = true)
        }
        if (matchingChat != null) {
          openedConversation = matchingChat
        } else {
          showComposeDialog = true
        }
      },
      onDismiss = { activeStoryIndex = null }
    )
  }

  BoxWithConstraints(
    modifier = Modifier
      .fillMaxSize()
      .nestedScroll(fabScrollConnection)
      .background(AppScreenBackground)
      .testTag("messages_fullscreen_window")
  ) {
    val isDesktopTwoColumn = maxWidth >= 640.dp

    // Sur mobile, si une conversation est ouverte et qu'on n'est pas en 2 colonnes, afficher la conversation
    if (!isDesktopTwoColumn && openedConversation != null) {
      ActiveConversationDetailPane(
        chat = openedConversation!!,
        isDark = isDark,
        showBackButton = true,
        onBack = { openedConversation = null },
        onSendMessageInChat = { text ->
          onSendMessage(text)
        }
      )
    } else {
      Column(
        modifier = Modifier
          .fillMaxSize()
          .imePadding()
      ) {

        // ========================================================
        // 1. EN-TÊTE : Barre d'état supérieure toujours visible, sans espace vide superflu
        // ========================================================
        Surface(
          color = AppWhite,
          shadowElevation = 2.dp,
          modifier = Modifier.fillMaxWidth()
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .statusBarsPadding()
              .padding(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 8.dp)
          ) {
              // Ligne du titre principal « Discussions »
              Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
              ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                  IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                      .size(44.dp)
                      .clip(CircleShape)
                      .background(AppSearchBarBg)
                      .testTag("messages_window_back_button")
                  ) {
                    Icon(
                      imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                      contentDescription = "Quitter la fenêtre et revenir à l'écran précédent",
                      tint = AppTextPrimary,
                      modifier = Modifier.size(20.dp)
                    )
                  }

                  Spacer(modifier = Modifier.width(10.dp))

                  Text(
                    text = "Discussions",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 22.sp,
                    color = AppTextPrimary,
                    modifier = Modifier.testTag("messages_window_title")
                  )

                  if (totalUnreadCount > 0) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                      shape = RoundedCornerShape(50),
                      color = AppPrimaryGreen
                    ) {
                      Text(
                        text = "$totalUnreadCount",
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                      )
                    }
                  }
                }

                // Action d'en-tête : Bouton Nouvelle discussion uniquement (bouton "Normal" supprimé)
                IconButton(
                  onClick = { showComposeDialog = true },
                  modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(AppSearchBarBg)
                    .testTag("header_new_discussion_button")
                ) {
                  Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = "Nouvelle discussion",
                    tint = AppPrimaryGreen,
                    modifier = Modifier.size(19.dp)
                  )
                }
              }

              Spacer(modifier = Modifier.height(10.dp))

              // Barre de recherche sous le titre avec icône loupe, placeholder « Rechercher une discussion » et bouton « Annuler » au focus
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
              ) {
                Surface(
                  shape = RoundedCornerShape(24.dp),
                  color = AppSearchBarBg,
                  border = BorderStroke(
                    width = if (isSearchFocused) 1.2.dp else 0.8.dp,
                    color = if (isSearchFocused) AppPrimaryGreen else AppSubtleDivider
                  ),
                  modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .clickable { isSearchFocused = true }
                    .testTag("messages_search_bar")
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                      .fillMaxSize()
                      .padding(horizontal = 14.dp)
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Search,
                      contentDescription = "Icône de recherche",
                      tint = if (isSearchFocused) AppPrimaryGreen else AppTextSecondary,
                      modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(modifier = Modifier.weight(1f)) {
                      if (searchQuery.isEmpty()) {
                        Text(
                          text = "Rechercher une discussion",
                          fontFamily = FontFamily.SansSerif,
                          fontSize = 13.5.sp,
                          color = AppTextSecondary
                        )
                      }
                      BasicTextField(
                        value = searchQuery,
                        onValueChange = {
                          searchQuery = it
                          isSearchFocused = true
                        },
                        singleLine = true,
                        textStyle = TextStyle(
                          fontFamily = FontFamily.SansSerif,
                          fontSize = 13.5.sp,
                          color = AppTextPrimary
                        ),
                        cursorBrush = SolidColor(AppPrimaryGreen),
                        modifier = Modifier
                          .fillMaxWidth()
                          .onFocusChanged { focusState ->
                            if (focusState.isFocused) {
                              isSearchFocused = true
                            }
                          }
                          .testTag("messages_search_input")
                      )
                    }
                    if (searchQuery.isNotEmpty()) {
                      IconButton(
                        onClick = { searchQuery = "" },
                        modifier = Modifier.size(28.dp)
                      ) {
                        Icon(
                          imageVector = Icons.Filled.Close,
                          contentDescription = "Effacer le texte de recherche",
                          tint = AppTextSecondary,
                          modifier = Modifier.size(16.dp)
                        )
                      }
                    }
                  }
                }

                // Au focus : bouton « Annuler »
                AnimatedVisibility(visible = isSearchFocused || searchQuery.isNotEmpty()) {
                  TextButton(
                    onClick = {
                      searchQuery = ""
                      isSearchFocused = false
                      focusManager.clearFocus()
                    },
                    modifier = Modifier
                      .padding(start = 4.dp)
                      .testTag("messages_search_cancel_button")
                  ) {
                    Text(
                      text = "Annuler",
                      fontFamily = FontFamily.SansSerif,
                      fontWeight = FontWeight.Bold,
                      fontSize = 13.sp,
                      color = AppPrimaryGreen
                    )
                  }
                }
              }

              // Au focus : Suggestions récentes
              AnimatedVisibility(visible = isSearchFocused && recentSuggestions.isNotEmpty()) {
                Column(
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .testTag("messages_recent_suggestions")
                ) {
                  Text(
                    text = "Recherches et suggestions récentes",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = AppTextSecondary,
                    modifier = Modifier.padding(bottom = 6.dp)
                  )
                  LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                  ) {
                    items(recentSuggestions, key = { it }) { suggestion ->
                      Surface(
                        onClick = {
                          searchQuery = suggestion
                          currentBottomMenu = MessagesBottomMenuTab.DISCUSSIONS
                        },
                        shape = RoundedCornerShape(16.dp),
                        color = AppSearchBarBg,
                        border = BorderStroke(0.6.dp, AppSubtleDivider)
                      ) {
                        Row(
                          verticalAlignment = Alignment.CenterVertically,
                          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                          Icon(
                            imageVector = Icons.Filled.History,
                            contentDescription = null,
                            tint = AppTextSecondary,
                            modifier = Modifier.size(13.dp)
                          )
                          Spacer(modifier = Modifier.width(5.dp))
                          Text(
                            text = suggestion,
                            fontFamily = FontFamily.SansSerif,
                            fontSize = 12.sp,
                            color = AppTextPrimary
                          )
                        }
                      }
                    }
                  }
                }
              }

              Spacer(modifier = Modifier.height(10.dp))

              // ========================================================
              // 2. FILTRES DE TRI : Tout (par défaut), Non lus, Sortant, Sans réponses
              // ========================================================
              LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("messages_sort_filters_row")
              ) {
                items(DiscussionsSortFilter.entries) { filter ->
                  val isSelected = selectedSortFilter == filter
                  val filterCount = when (filter) {
                    DiscussionsSortFilter.TOUT -> allAvailableMessages.size
                    DiscussionsSortFilter.NON_LUS -> allAvailableMessages.count { it.unreadCount > 0 }
                    DiscussionsSortFilter.SORTANT -> allAvailableMessages.count {
                      it.isOutgoing || it.senderName.startsWith("Vous") || it.lastMessage.startsWith("Vous")
                    }
                    DiscussionsSortFilter.SANS_REPONSES -> allAvailableMessages.count { it.isUnanswered }
                  }

                  Surface(
                    onClick = {
                      if (selectedSortFilter != filter) {
                        selectedSortFilter = filter
                        filterChangeTrigger++
                      }
                      currentBottomMenu = MessagesBottomMenuTab.DISCUSSIONS
                    },
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) AppPrimaryGreen else AppSearchBarBg,
                    border = if (isSelected) null else BorderStroke(0.8.dp, AppSubtleDivider),
                    modifier = Modifier.testTag("messages_filter_${filter.id}")
                  ) {
                    Row(
                      verticalAlignment = Alignment.CenterVertically,
                      modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp)
                    ) {
                      if (isSelected) {
                        Icon(
                          imageVector = Icons.Filled.Check,
                          contentDescription = null,
                          tint = Color.White,
                          modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                      }
                      Text(
                        text = filter.label,
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 12.5.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) Color.White else AppTextPrimary
                      )
                      Spacer(modifier = Modifier.width(5.dp))
                      Text(
                        text = "($filterCount)",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.White.copy(alpha = 0.92f) else AppTextSecondary
                      )
                    }
                  }
                }
              }
            }
          }

        // Barre des Statuts / Stories (Mon statut + Statuts des prestataires de Goma) affichée juste en dessous de l'en-tête sur le menu Discussions
        if (currentBottomMenu == MessagesBottomMenuTab.DISCUSSIONS) {
          ServiPlusStoriesRow(
            stories = ServiPlusSampleData.stories,
            seenStoryIds = seenStoryIds,
            hasCustomOwnStatus = customOwnStatusText.isNotBlank(),
            onStoryClick = { index ->
              val clickedStory = ServiPlusSampleData.stories.getOrNull(index)
              if (clickedStory != null && !clickedStory.isOwnStory) {
                seenStoryIds = seenStoryIds + clickedStory.id
              }
              activeStoryIndex = index
            }
          )
        }

        // ========================================================
        // 3. ZONE DE CONTENU (Mobile plein écran ou Desktop 2 colonnes)
        // ========================================================
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .weight(1f)
              .background(AppScreenBackground)
          ) {
            // Barre latérale sur Desktop / Tablette
            if (isDesktopTwoColumn) {
              MessagesDesktopSideRail(
                currentTab = currentBottomMenu,
                totalUnreadCount = totalUnreadCount,
                onSelectTab = { currentBottomMenu = it }
              )
              VerticalDivider(color = AppSubtleDivider, thickness = 0.8.dp)
            }

            // Colonne principale : Liste des discussions (ou Personnes / Direct / Menu) + FAB « Nouvelle discussion »
            Box(
              modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
            ) {
              when (currentBottomMenu) {
                MessagesBottomMenuTab.DISCUSSIONS -> {
                  PullToRefreshBox(
                    isRefreshing = isPullRefreshing,
                    onRefresh = { pullRefreshTrigger++ },
                    state = pullToRefreshState,
                    indicator = {
                      PullToRefreshDefaults.Indicator(
                        modifier = Modifier.align(Alignment.TopCenter),
                        isRefreshing = isPullRefreshing,
                        state = pullToRefreshState,
                        containerColor = AppWhite,
                        color = AppPrimaryGreen
                      )
                    },
                    modifier = Modifier.fillMaxSize()
                  ) {
                    when {
                      uiPreviewState == DiscussionsUiPreviewState.LOADING || isFilterLoading -> {
                        DiscussionsShimmerSkeletonList()
                      }

                      uiPreviewState == DiscussionsUiPreviewState.OFFLINE_ERROR -> {
                        DiscussionsErrorOfflineState(
                          onRetry = {
                            uiPreviewState = DiscussionsUiPreviewState.NORMAL
                            filterChangeTrigger++
                          }
                        )
                      }

                      uiPreviewState == DiscussionsUiPreviewState.EMPTY -> {
                        DiscussionsEmptyState(
                          selectedFilter = selectedSortFilter,
                          onStartNewDiscussion = {
                            uiPreviewState = DiscussionsUiPreviewState.NORMAL
                            showComposeDialog = true
                          }
                        )
                      }

                      filteredMessages.isEmpty() && searchQuery.isNotBlank() -> {
                        DiscussionsNoSearchResultsState(
                          searchQuery = searchQuery,
                          onClearSearch = { searchQuery = "" }
                        )
                      }

                      filteredMessages.isEmpty() -> {
                        DiscussionsEmptyState(
                          selectedFilter = selectedSortFilter,
                          onStartNewDiscussion = { showComposeDialog = true }
                        )
                      }

                      else -> {
                        LazyColumn(
                          state = discussionsListState,
                          modifier = Modifier
                            .fillMaxSize()
                            .testTag("discussions_list"),
                          contentPadding = PaddingValues(
                            start = 12.dp,
                            end = 12.dp,
                            top = 6.dp,
                            bottom = 72.dp
                          ),
                          verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                          items(filteredMessages, key = { it.id }) { msg ->
                            DiscussionRowItem(
                              msg = msg,
                              isDark = isDark,
                              isSelected = openedConversation?.id == msg.id,
                              isPinned = msg.id in pinnedIds,
                              isMuted = msg.id in mutedIds,
                              onClick = { openedConversation = msg },
                              onTogglePin = {
                                pinnedIds = if (msg.id in pinnedIds) pinnedIds - msg.id else pinnedIds + msg.id
                              },
                              onToggleMute = {
                                mutedIds = if (msg.id in mutedIds) mutedIds - msg.id else mutedIds + msg.id
                              },
                              onArchive = {
                                archivedIds = archivedIds + msg.id
                              },
                              onDelete = {
                                deletedIds = deletedIds + msg.id
                              }
                            )
                          }

                          // Pagination progressive en bas de liste
                          item(key = "discussions_pagination_footer") {
                            Box(
                              contentAlignment = Alignment.Center,
                              modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                            ) {
                              if (!hasLoadedOlderChats) {
                                Surface(
                                  onClick = {
                                    if (!isPaginatingMore) {
                                      coroutineScope.launch {
                                        isPaginatingMore = true
                                        delay(500L)
                                        hasLoadedOlderChats = true
                                        isPaginatingMore = false
                                      }
                                    }
                                  },
                                  shape = RoundedCornerShape(20.dp),
                                  color = AppWhite,
                                  border = BorderStroke(0.8.dp, AppSubtleDivider),
                                  modifier = Modifier.testTag("discussions_load_more_pagination")
                                ) {
                                  Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                  ) {
                                    if (isPaginatingMore) {
                                      CircularProgressIndicator(
                                        color = AppPrimaryGreen,
                                        strokeWidth = 2.dp,
                                        modifier = Modifier.size(15.dp)
                                      )
                                    } else {
                                      Icon(
                                        imageVector = Icons.Filled.Refresh,
                                        contentDescription = null,
                                        tint = AppPrimaryGreen,
                                        modifier = Modifier.size(15.dp)
                                      )
                                    }
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                      text = if (isPaginatingMore) {
                                        "Chargement des discussions plus anciennes..."
                                      } else {
                                        "Charger plus de discussions"
                                      },
                                      fontFamily = FontFamily.SansSerif,
                                      fontSize = 12.sp,
                                      fontWeight = FontWeight.Bold,
                                      color = AppPrimaryGreen
                                    )
                                  }
                                }
                              } else {
                                Text(
                                  text = "Toutes les discussions ont été chargées (${filteredMessages.size})",
                                  fontFamily = FontFamily.SansSerif,
                                  fontSize = 11.5.sp,
                                  color = AppTextSecondary
                                )
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }

                MessagesBottomMenuTab.PERSONNES -> {
                  PersonnesTabContent(
                    listState = personnesListState,
                    searchQuery = searchQuery,
                    selectedLocation = selectedLocation,
                    isDark = isDark,
                    onStartChatWithPerson = { personName ->
                      onSendMessage("Bonjour $personName ! Êtes-vous disponible à $selectedLocation ?")
                      currentBottomMenu = MessagesBottomMenuTab.DISCUSSIONS
                      selectedSortFilter = DiscussionsSortFilter.SORTANT
                    }
                  )
                }

                MessagesBottomMenuTab.DIRECT -> {
                  DirectTabContent(
                    listState = directListState,
                    selectedLocation = selectedLocation,
                    isDark = isDark,
                    onJoinDirect = { title ->
                      onSendMessage("Intervention Direct : $title")
                      currentBottomMenu = MessagesBottomMenuTab.DISCUSSIONS
                      selectedSortFilter = DiscussionsSortFilter.TOUT
                    }
                  )
                }

                MessagesBottomMenuTab.MENU -> {
                  MessagesMenuTabContent(
                    listState = menuListState,
                    selectedLocation = selectedLocation,
                    totalMessagesCount = allAvailableMessages.size,
                    unreadCount = totalUnreadCount,
                    archivedCount = archivedIds.size,
                    onRestoreArchived = { archivedIds = emptySet() },
                    onFilterShortcut = { filter ->
                      selectedSortFilter = filter
                      currentBottomMenu = MessagesBottomMenuTab.DISCUSSIONS
                    }
                  )
                }
              }

              // Action principale : Bouton flottant (FAB) « Nouvelle discussion »
              // Son icône reste quand on fait monter les discussions (expanded = false) et il reprend sa forme complète quand on remonte (expanded = true)
              ExtendedFloatingActionButton(
                onClick = { showComposeDialog = true },
                expanded = isFabExpanded,
                containerColor = AppPrimaryGreen,
                contentColor = Color.White,
                shape = RoundedCornerShape(28.dp),
                icon = {
                  Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = "Nouvelle discussion",
                    tint = Color.White
                  )
                },
                text = {
                  Text(
                    text = "Nouvelle discussion",
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = Color.White
                  )
                },
                modifier = Modifier
                  .align(Alignment.BottomEnd)
                  .padding(16.dp)
                  .testTag("fab_new_discussion")
              )
            }

            // Deuxième colonne sur Desktop / Tablette : Conversation à droite
            if (isDesktopTwoColumn) {
              VerticalDivider(color = AppSubtleDivider, thickness = 0.8.dp)
              val activeDesktopChat = openedConversation ?: filteredMessages.firstOrNull()
              if (activeDesktopChat != null) {
                ActiveConversationDetailPane(
                  chat = activeDesktopChat,
                  isDark = isDark,
                  showBackButton = false,
                  onBack = {},
                  onSendMessageInChat = { text -> onSendMessage(text) },
                  modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                )
              }
            }
          }

          // ========================================================
          // 4. BARRE DE NAVIGATION INFÉRIEURE (Mobile : 4 onglets fixes collés en bas sans espace vide)
          // ========================================================
          if (!isDesktopTwoColumn && !isKeyboardOpen) {
            HorizontalDivider(color = AppSubtleDivider, thickness = 0.8.dp)
            Surface(
              color = AppWhite,
              shadowElevation = 8.dp,
              modifier = Modifier
                .fillMaxWidth()
                .testTag("messages_bottom_navigation")
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .navigationBarsPadding()
                  .padding(vertical = 4.dp, horizontal = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
              ) {
                MessagesBottomMenuTab.entries.forEach { tab ->
                  val isSelected = currentBottomMenu == tab

                  if (tab == MessagesBottomMenuTab.DIRECT) {
                    // Menu Direct : aligné exactement avec les autres onglets, en rouge (#FF3B30), écrit uniquement "LIVE" avec point clignotant et halo animé
                    Column(
                      horizontalAlignment = Alignment.CenterHorizontally,
                      verticalArrangement = Arrangement.Center,
                      modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) AppBadgeRed.copy(alpha = 0.10f) else Color.Transparent)
                        .clickable { currentBottomMenu = tab }
                        .padding(vertical = 2.dp)
                        .testTag("messages_bottom_tab_${tab.id}")
                    ) {
                      AnimatedRedLiveTabIndicator(isSelected = isSelected)
                      Spacer(modifier = Modifier.height(2.dp))
                      Text(
                        text = "LIVE",
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.5.sp,
                        color = AppBadgeRed,
                        maxLines = 1,
                        softWrap = false
                      )
                    }
                  } else {
                    val tintColor = if (isSelected) AppPrimaryGreen else AppTextSecondary

                    Column(
                      horizontalAlignment = Alignment.CenterHorizontally,
                      verticalArrangement = Arrangement.Center,
                      modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { currentBottomMenu = tab }
                        .padding(vertical = 2.dp)
                        .testTag("messages_bottom_tab_${tab.id}")
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Icon(
                          imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                          contentDescription = tab.label,
                          tint = tintColor,
                          modifier = Modifier.size(22.dp)
                        )

                        // Badge sur Discussions (nombre de non-lus)
                        if (tab == MessagesBottomMenuTab.DISCUSSIONS && totalUnreadCount > 0) {
                          Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                              .align(Alignment.TopEnd)
                              .offset(x = 9.dp, y = (-4).dp)
                              .clip(RoundedCornerShape(50))
                              .background(AppPrimaryGreen)
                              .padding(horizontal = 5.dp, vertical = 1.dp)
                          ) {
                            Text(
                              text = "$totalUnreadCount",
                              fontFamily = FontFamily.SansSerif,
                              fontSize = 9.sp,
                              fontWeight = FontWeight.Bold,
                              color = Color.White
                            )
                          }
                        }
                      }

                      Spacer(modifier = Modifier.height(2.dp))

                      Text(
                        text = tab.label,
                        fontFamily = FontFamily.SansSerif,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = tintColor,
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

      // Boîte de dialogue « Nouvelle discussion »
      if (showComposeDialog) {
        NewDiscussionComposeDialog(
          selectedLocation = selectedLocation,
          onCreateDiscussion = { recipient, message ->
            onSendMessage("$recipient — $message")
            if (recipient !in recentSuggestions) {
              recentSuggestions.add(0, recipient)
            }
            showComposeDialog = false
            currentBottomMenu = MessagesBottomMenuTab.DISCUSSIONS
            selectedSortFilter = DiscussionsSortFilter.TOUT
          },
          onDismiss = { showComposeDialog = false }
        )
      }
    }
}

/**
 * Indicateur lumineux rouge (#FF3B30) de 22.dp aligné avec les icônes de la barre d'onglets :
 * point lumineux clignotant au centre + double halo circulaire animé en continu.
 */
@Composable
private fun AnimatedRedLiveTabIndicator(
  isSelected: Boolean,
  modifier: Modifier = Modifier
) {
  val infiniteTransition = rememberInfiniteTransition(label = "live_tab_indicator_anim")
  val outerHaloScale by infiniteTransition.animateFloat(
    initialValue = 0.72f,
    targetValue = 1.32f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 1100, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "live_outer_halo_scale"
  )
  val outerHaloAlpha by infiniteTransition.animateFloat(
    initialValue = 0.45f,
    targetValue = 0.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 1100, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "live_outer_halo_alpha"
  )
  val innerPulseScale by infiniteTransition.animateFloat(
    initialValue = 0.88f,
    targetValue = 1.12f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 620, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "live_inner_pulse_scale"
  )
  val dotAlpha by infiniteTransition.animateFloat(
    initialValue = 0.40f,
    targetValue = 1.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 520, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "live_dot_alpha"
  )

  Box(
    contentAlignment = Alignment.Center,
    modifier = modifier.size(22.dp)
  ) {
    // Halo externe expansif rouge (#FF3B30)
    Box(
      modifier = Modifier
        .size(20.dp)
        .scale(outerHaloScale)
        .clip(CircleShape)
        .background(AppBadgeRed.copy(alpha = outerHaloAlpha))
    )

    // Anneau intermédiaire pulsant
    Box(
      modifier = Modifier
        .size(14.dp)
        .scale(innerPulseScale)
        .clip(CircleShape)
        .background(AppBadgeRed.copy(alpha = if (isSelected) 0.32f else 0.22f))
    )

    // Point lumineux central clignotant en rouge vif (#FF3B30)
    Box(
      modifier = Modifier
        .size(8.5.dp)
        .scale(innerPulseScale)
        .clip(CircleShape)
        .background(AppBadgeRed.copy(alpha = dotAlpha))
    )
  }
}

/**
 * Badge compact en rouge (#FF3B30) écrivant uniquement "LIVE" avec point lumineux clignotant et halo animé
 * (utilisé sur les cartes de l'onglet Direct sans jamais se déformer ni couper le texte).
 */
@Composable
private fun AnimatedRedLiveMenuBadge(
  isSelected: Boolean,
  modifier: Modifier = Modifier
) {
  val infiniteTransition = rememberInfiniteTransition(label = "live_red_card_badge_anim")
  val haloAlpha by infiniteTransition.animateFloat(
    initialValue = 0.14f,
    targetValue = 0.34f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 650, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "live_card_halo_alpha"
  )
  val dotAlpha by infiniteTransition.animateFloat(
    initialValue = 0.35f,
    targetValue = 1.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 500, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "live_card_dot_alpha"
  )
  val dotScale by infiniteTransition.animateFloat(
    initialValue = 0.85f,
    targetValue = 1.20f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 500, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Reverse
    ),
    label = "live_card_dot_scale"
  )

  Surface(
    shape = RoundedCornerShape(50),
    color = if (isSelected) AppBadgeRed else AppBadgeRed.copy(alpha = 0.12f),
    border = BorderStroke(
      width = 2.dp,
      color = AppBadgeRed.copy(alpha = haloAlpha)
    ),
    modifier = modifier
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center,
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
      Box(contentAlignment = Alignment.Center, modifier = Modifier.size(10.dp)) {
        Box(
          modifier = Modifier
            .size(10.dp)
            .scale(dotScale)
            .clip(CircleShape)
            .background(
              (if (isSelected) Color.White else AppBadgeRed).copy(alpha = haloAlpha)
            )
        )
        Box(
          modifier = Modifier
            .size(6.dp)
            .clip(CircleShape)
            .background(
              (if (isSelected) Color.White else AppBadgeRed).copy(alpha = dotAlpha)
            )
        )
      }
      Spacer(modifier = Modifier.width(5.dp))
      Text(
        text = "LIVE",
        fontFamily = FontFamily.SansSerif,
        fontSize = 10.5.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = 0.5.sp,
        color = if (isSelected) Color.White else AppBadgeRed,
        maxLines = 1,
        softWrap = false
      )
    }
  }
}

@Composable
private fun MessagesDesktopSideRail(
  currentTab: MessagesBottomMenuTab,
  totalUnreadCount: Int,
  onSelectTab: (MessagesBottomMenuTab) -> Unit
) {
  Surface(
    color = AppWhite,
    modifier = Modifier
      .width(84.dp)
      .fillMaxHeight()
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(12.dp),
      modifier = Modifier.padding(vertical = 14.dp)
    ) {
      MessagesBottomMenuTab.entries.forEach { tab ->
        val isSelected = currentTab == tab
        if (tab == MessagesBottomMenuTab.DIRECT) {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
              .defaultMinSize(minWidth = 64.dp, minHeight = 54.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(if (isSelected) AppBadgeRed.copy(alpha = 0.12f) else Color.Transparent)
              .clickable { onSelectTab(tab) }
              .padding(vertical = 8.dp, horizontal = 6.dp)
          ) {
            AnimatedRedLiveTabIndicator(isSelected = isSelected)
            Spacer(modifier = Modifier.height(3.dp))
            Text(
              text = "LIVE",
              fontSize = 10.5.sp,
              fontWeight = FontWeight.ExtraBold,
              letterSpacing = 0.5.sp,
              color = AppBadgeRed,
              maxLines = 1,
              softWrap = false
            )
          }
        } else {
          val tintColor = if (isSelected) AppPrimaryGreen else AppTextSecondary
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
              .defaultMinSize(minWidth = 64.dp, minHeight = 54.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(if (isSelected) AppHighlightBubble else Color.Transparent)
              .clickable { onSelectTab(tab) }
              .padding(vertical = 8.dp, horizontal = 6.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                contentDescription = tab.label,
                tint = tintColor,
                modifier = Modifier.size(22.dp)
              )
              if (tab == MessagesBottomMenuTab.DISCUSSIONS && totalUnreadCount > 0) {
                Box(
                  modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 6.dp, y = (-3).dp)
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(AppPrimaryGreen)
                )
              }
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(
              text = tab.label,
              fontSize = 10.5.sp,
              fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
              color = tintColor,
              maxLines = 1,
              softWrap = false
            )
          }
        }
      }
    }
  }
}

@Composable
private fun PersonnesTabContent(
  listState: LazyListState,
  searchQuery: String,
  selectedLocation: String,
  isDark: Boolean,
  onStartChatWithPerson: (String) -> Unit
) {
  val people = remember {
    listOf(
      Triple("Amani Kivu Solaire", "Ingénieur Solaire • Himbi, Goma", "En ligne maintenant"),
      Triple("Clarisse Virunga Bio", "Coopérative Vivres • Birere, Goma", "En ligne maintenant"),
      Triple("Jean-Luc Goma Express", "Livreur Express • Les Volcans", "Actif il y a 3 min"),
      Triple("Patrick Pro Plomberie", "Technicien Sanitaire • Katindo", "En ligne maintenant"),
      Triple("Chef Moïse Lac Kivu", "Restauration & Grill • Bord du Lac", "Actif il y a 8 min"),
      Triple("Nadine Kivu Spa", "Bien-être & Soins • Himbi", "En ligne maintenant")
    )
  }.filter { (name, role, _) ->
    searchQuery.isBlank() ||
      name.contains(searchQuery, ignoreCase = true) ||
      role.contains(searchQuery, ignoreCase = true)
  }

  LazyColumn(
    state = listState,
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 88.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp)
  ) {
    item {
      Text(
        text = "Personnes et prestataires actifs • $selectedLocation (${people.size})",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp,
        color = AppTextSecondary,
        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
      )
    }

    items(people, key = { it.first }) { (name, role, status) ->
      val style = resolveCategoryVisualStyle("$name $role", isDark)
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AppWhite,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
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
            Box(modifier = Modifier.size(46.dp)) {
              Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                  .size(44.dp)
                  .clip(CircleShape)
                  .background(style.containerBg)
              ) {
                Icon(
                  imageVector = style.icon,
                  contentDescription = name,
                  tint = style.iconTint,
                  modifier = Modifier.size(22.dp)
                )
              }
              Box(
                modifier = Modifier
                  .align(Alignment.BottomEnd)
                  .size(12.dp)
                  .clip(CircleShape)
                  .background(AppPrimaryGreen)
                  .border(2.dp, AppWhite, CircleShape)
              )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column {
              Text(
                text = name,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 13.5.sp,
                color = AppTextPrimary
              )
              Text(
                text = role,
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                color = AppTextSecondary
              )
              Text(
                text = "● $status",
                fontFamily = FontFamily.SansSerif,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppPrimaryGreen
              )
            }
          }

          Surface(
            onClick = { onStartChatWithPerson(name) },
            shape = RoundedCornerShape(20.dp),
            color = AppPrimaryGreen
          ) {
            Text(
              text = "Discuter",
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )
          }
        }
      }
    }
  }
}

@Composable
private fun DirectTabContent(
  listState: LazyListState,
  selectedLocation: String,
  isDark: Boolean,
  onJoinDirect: (String) -> Unit
) {
  val liveChannels = remember {
    listOf(
      Triple(
        "Direct Kivu Solaire • Installation Himbi",
        "Démonstration en direct des kits hybrides 500W anti-délestage et réponses aux questions.",
        "42 spectateurs • En direct"
      ),
      Triple(
        "Direct Marché Virunga Bio • Arrivage Matinal",
        "Présentation en direct des paniers fraîcheur, légumes bio et café Arabica du Kivu.",
        "29 spectateurs • En direct"
      ),
      Triple(
        "Direct Goma Express • Trafic & Livraisons",
        "Suivi en temps réel des livreurs disponibles au Centre-Ville, Katindo et Les Volcans.",
        "18 participants • En direct"
      )
    )
  }

  LazyColumn(
    state = listState,
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 88.dp),
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    item {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AppHighlightBubble,
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.padding(14.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(
            imageVector = Icons.Filled.Bolt,
            contentDescription = null,
            tint = AppPrimaryGreen,
            modifier = Modifier.size(26.dp)
          )
          Spacer(modifier = Modifier.width(10.dp))
          Column {
            Text(
              text = "Canaux & Interventions en Direct à $selectedLocation",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 13.5.sp,
              color = AppTextPrimary
            )
            Text(
              text = "Échangez instantanément en direct avec les équipes sur le terrain.",
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              color = AppTextSecondary
            )
          }
        }
      }
    }

    items(liveChannels, key = { it.first }) { (title, desc, badge) ->
      val style = resolveCategoryVisualStyle(title, isDark)
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AppWhite,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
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
                  .size(38.dp)
                  .clip(CircleShape)
                  .background(style.containerBg)
              ) {
                Icon(
                  imageVector = style.icon,
                  contentDescription = null,
                  tint = style.iconTint,
                  modifier = Modifier.size(20.dp)
                )
              }
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = title,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                fontSize = 13.5.sp,
                color = AppTextPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
              )
            }

            AnimatedRedLiveMenuBadge(isSelected = true)
          }

          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = desc,
            fontFamily = FontFamily.SansSerif,
            fontSize = 12.sp,
            color = AppTextSecondary
          )
          Spacer(modifier = Modifier.height(8.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = badge,
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.sp,
              fontWeight = FontWeight.SemiBold,
              color = AppPrimaryGreen
            )

            Surface(
              onClick = { onJoinDirect(title) },
              shape = RoundedCornerShape(20.dp),
              color = AppPrimaryGreen
            ) {
              Text(
                text = "Rejoindre le direct",
                fontFamily = FontFamily.SansSerif,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun MessagesMenuTabContent(
  listState: LazyListState,
  selectedLocation: String,
  totalMessagesCount: Int,
  unreadCount: Int,
  archivedCount: Int,
  onRestoreArchived: () -> Unit,
  onFilterShortcut: (DiscussionsSortFilter) -> Unit
) {
  val menuItems = listOf(
    Triple(
      "Toutes les discussions ($totalMessagesCount)",
      "Afficher l'ensemble de vos échanges à $selectedLocation",
      DiscussionsSortFilter.TOUT
    ),
    Triple(
      "Messages non lus ($unreadCount)",
      "Voir uniquement les messages en attente de lecture",
      DiscussionsSortFilter.NON_LUS
    ),
    Triple(
      "Messages sortants",
      "Historique des demandes que vous avez envoyées aux vendeurs",
      DiscussionsSortFilter.SORTANT
    ),
    Triple(
      "Discussions sans réponses",
      "Relancer rapidement les prestataires qui n'ont pas encore répondu",
      DiscussionsSortFilter.SANS_REPONSES
    )
  )

  LazyColumn(
    state = listState,
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 88.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp)
  ) {
    item {
      Text(
        text = "Menu & Paramètres de Messagerie ServiPlus",
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 13.5.sp,
        color = AppTextSecondary,
        modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
      )
    }

    items(menuItems, key = { it.first }) { (title, subtitle, filter) ->
      Surface(
        onClick = { onFilterShortcut(filter) },
        shape = RoundedCornerShape(14.dp),
        color = AppWhite,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(40.dp)
              .clip(CircleShape)
              .background(AppHighlightBubble)
          ) {
            Icon(
              imageVector = when (filter) {
                DiscussionsSortFilter.TOUT -> Icons.Filled.CheckCircle
                DiscussionsSortFilter.NON_LUS -> Icons.Filled.MarkChatUnread
                DiscussionsSortFilter.SORTANT -> Icons.Filled.CallMade
                DiscussionsSortFilter.SANS_REPONSES -> Icons.Filled.Schedule
              },
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(20.dp)
            )
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column {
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
        }
      }
    }

    if (archivedCount > 0) {
      item {
        Surface(
          onClick = onRestoreArchived,
          shape = RoundedCornerShape(14.dp),
          color = AppHighlightBubble,
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(
              text = "Discussions archivées ($archivedCount) • Appuyez pour restaurer",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 13.sp,
              color = AppPrimaryGreen
            )
          }
        }
      }
    }

    item {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = AppWhite,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
              .size(40.dp)
              .clip(CircleShape)
              .background(AppHighlightBubble)
          ) {
            Icon(
              imageVector = Icons.Filled.NotificationsActive,
              contentDescription = null,
              tint = AppPrimaryGreen,
              modifier = Modifier.size(20.dp)
            )
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column {
            Text(
              text = "Notifications & Réponses rapides Goma",
              fontFamily = FontFamily.SansSerif,
              fontWeight = FontWeight.Bold,
              fontSize = 13.5.sp,
              color = AppTextPrimary
            )
            Text(
              text = "Alertes sonores activées pour $selectedLocation",
              fontFamily = FontFamily.SansSerif,
              fontSize = 11.5.sp,
              color = AppTextSecondary
            )
          }
        }
      }
    }
  }
}
