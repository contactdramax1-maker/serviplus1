package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ChatPreviewEntry
import com.example.model.GomaDistrict
import com.example.model.NotificationEntry
import com.example.model.ServiPlusTab
import com.example.ui.theme.AppTextPrimary
import com.example.ui.theme.AppTextSecondary
import com.example.ui.theme.AppWhite
import com.example.ui.theme.ServiGreenContainer
import com.example.ui.theme.ServiGreenDark
import com.example.ui.theme.ServiGreenDeep
import com.example.ui.theme.ServiGreenPrimary
import com.example.ui.theme.ServiHeroBannerGradientBrush
import com.example.ui.theme.ServiIconGradientBrush
import com.example.ui.theme.ServiIndigoContainer
import com.example.ui.theme.ServiRoyalIndigo

enum class ActiveOverlayDialog {
  NONE,
  LOCATION_PICKER,
  NOTIFICATIONS,
  MESSAGES,
  IMAGE_SEARCH,
  VOICE_SEARCH,
  QR_SCANNER
}

@Composable
fun ServiPlusDrawerContent(
  currentTab: ServiPlusTab,
  selectedLocation: String,
  isSkeletonMode: Boolean,
  onSelectTab: (ServiPlusTab) -> Unit,
  onToggleSkeletonMode: () -> Unit,
  onOpenLocationPicker: () -> Unit,
  isDarkTheme: Boolean = false,
  onToggleDarkMode: () -> Unit = {},
  onCloseDrawer: () -> Unit
) {
  ModalDrawerSheet(
    drawerContainerColor = MaterialTheme.colorScheme.surface,
    modifier = Modifier
      .width(300.dp)
      .fillMaxHeight()
      .testTag("hamburger_drawer_sheet")
  ) {
    // En-tête du menu Hamburger : Ardoise émeraude sombre en mode sombre (avec ServiPlus et logo en Blanc)
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(if (isDarkTheme) Color(0xFF152922) else ServiGreenContainer)
        .padding(20.dp)
    ) {
      Column {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
          modifier = Modifier.fillMaxWidth()
        ) {
          ServiPlusBrandLogo(size = 48.dp)
          IconButton(onClick = onCloseDrawer) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = "Fermer le menu",
              tint = if (isDarkTheme) Color.White else AppTextPrimary
            )
          }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = "ServiPlus",
          fontWeight = FontWeight.ExtraBold,
          fontSize = 22.sp,
          color = if (isDarkTheme) Color.White else ServiGreenPrimary
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Filled.LocationOn,
            contentDescription = null,
            tint = if (isDarkTheme) Color.White else ServiGreenPrimary,
            modifier = Modifier.size(15.dp)
          )
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = selectedLocation,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isDarkTheme) Color.White.copy(alpha = 0.9f) else AppTextSecondary
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    ServiPlusTab.entries.forEach { tab ->
      NavigationDrawerItem(
        label = {
          Text(
            text = tab.label,
            fontWeight = FontWeight.Bold
          )
        },
        icon = {
          Icon(
            imageVector = tab.selectedIcon,
            contentDescription = tab.label
          )
        },
        selected = currentTab == tab,
        onClick = {
          onSelectTab(tab)
          onCloseDrawer()
        },
        colors = NavigationDrawerItemDefaults.colors(
          selectedContainerColor = ServiGreenContainer,
          selectedIconColor = ServiGreenDark,
          selectedTextColor = ServiGreenDeep
        ),
        modifier = Modifier
          .padding(horizontal = 12.dp, vertical = 2.dp)
          .testTag("drawer_item_${tab.route}")
      )
    }

    HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp, horizontal = 16.dp))

    NavigationDrawerItem(
      label = {
        Text(
          text = if (isSkeletonMode) "Désactiver Squelette Pur" else "Activer Squelette Pur",
          fontWeight = FontWeight.SemiBold
        )
      },
      selected = isSkeletonMode,
      onClick = {
        onToggleSkeletonMode()
        onCloseDrawer()
      },
      modifier = Modifier.padding(horizontal = 12.dp)
    )

    NavigationDrawerItem(
      label = {
        Text(
          text = "Changer de quartier (Goma)",
          fontWeight = FontWeight.SemiBold
        )
      },
      icon = {
        Icon(Icons.Filled.LocationOn, contentDescription = null, tint = ServiGreenPrimary)
      },
      selected = false,
      onClick = {
        onCloseDrawer()
        onOpenLocationPicker()
      },
      modifier = Modifier.padding(horizontal = 12.dp)
    )

    NavigationDrawerItem(
      label = {
        Text(
          text = if (isDarkTheme) "Mode Sombre : Activé" else "Mode Sombre : Désactivé",
          fontWeight = FontWeight.SemiBold
        )
      },
      icon = {
        Icon(
          imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
          contentDescription = "Basculer le mode sombre",
          tint = if (isDarkTheme) ServiGreenPrimary else ServiGreenDark
        )
      },
      selected = isDarkTheme,
      onClick = {
        onToggleDarkMode()
      },
      modifier = Modifier
        .padding(horizontal = 12.dp)
        .testTag("drawer_dark_mode_toggle")
    )
  }
}

@Composable
fun ServiPlusOverlayDialogHost(
  activeDialog: ActiveOverlayDialog,
  districts: List<GomaDistrict>,
  selectedLocation: String,
  notifications: List<NotificationEntry>,
  messages: List<ChatPreviewEntry>,
  onSelectLocation: (String) -> Unit,
  onPickGalleryPhoto: () -> Unit,
  onApplySearchKeyword: (String) -> Unit,
  onSendMessage: (String) -> Unit,
  onAddToCart: (com.example.model.MarketplaceItem) -> Unit = {},
  onOpenMessages: () -> Unit = {},
  onDismiss: () -> Unit
) {
  when (activeDialog) {
    ActiveOverlayDialog.NONE -> Unit

    ActiveOverlayDialog.LOCATION_PICKER -> {
      AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = AppWhite,
        titleContentColor = AppTextPrimary,
        textContentColor = AppTextSecondary,
        title = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.LocationOn, contentDescription = null, tint = ServiGreenPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Localisation à Goma, Nord-Kivu", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = AppTextPrimary)
          }
        },
        text = {
          Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            districts.forEach { district ->
              val isCurrent = district.name == selectedLocation
              Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isCurrent) ServiGreenContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                modifier = Modifier
                  .fillMaxWidth()
                  .clickable {
                    onSelectLocation(district.name)
                    onDismiss()
                  }
              ) {
                Row(
                  modifier = Modifier.padding(12.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween
                ) {
                  Column {
                    Text(district.name, fontWeight = FontWeight.Bold, fontSize = 13.5.sp, color = AppTextPrimary)
                    Text("${district.commune} • Livraison ${district.deliveryEta}", fontSize = 11.5.sp, color = AppTextSecondary)
                  }
                  if (isCurrent) {
                    Icon(Icons.Filled.Check, contentDescription = "Sélectionné", tint = ServiGreenPrimary)
                  }
                }
              }
            }
          }
        },
        confirmButton = {
          TextButton(onClick = onDismiss) {
            Text("Fermer", color = ServiGreenDark, fontWeight = FontWeight.Bold)
          }
        }
      )
    }

    ActiveOverlayDialog.NOTIFICATIONS -> {
      ServiPlusFavoritesFullScreenWindow(
        onAddToCart = onAddToCart,
        onContactSupplier = { _ ->
          onOpenMessages()
        },
        onExploreSupplierCatalog = { supplierKeyword ->
          onApplySearchKeyword(supplierKeyword)
          onDismiss()
        },
        onDismiss = onDismiss
      )
    }

    ActiveOverlayDialog.MESSAGES -> {
      ServiPlusMessagesFullScreenWindow(
        messages = messages,
        selectedLocation = selectedLocation,
        onSendMessage = onSendMessage,
        onDismiss = onDismiss
      )
    }

    ActiveOverlayDialog.IMAGE_SEARCH -> {
      AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = AppWhite,
        titleContentColor = AppTextPrimary,
        textContentColor = AppTextSecondary,
        title = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.CameraAlt, contentDescription = null, tint = ServiGreenPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Recherche par Image", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = AppTextPrimary)
          }
        },
        text = {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
              text = "Importez une photo de produit ou d'équipement pour trouver les vendeurs disponibles à Goma, Nord-Kivu.",
              fontSize = 12.5.sp,
              color = AppTextSecondary
            )
            Button(
              onClick = {
                onDismiss()
                onPickGalleryPhoto()
              },
              colors = ButtonDefaults.buttonColors(containerColor = ServiGreenPrimary),
              modifier = Modifier.fillMaxWidth()
            ) {
              Icon(Icons.Filled.PhotoLibrary, contentDescription = null, tint = Color.White)
              Spacer(modifier = Modifier.width(8.dp))
              Text("Choisir une image dans la galerie", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Text("Exemples rapides :", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = ServiGreenDeep)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              Surface(
                onClick = {
                  onApplySearchKeyword("Solaire")
                  onDismiss()
                },
                shape = RoundedCornerShape(50),
                color = ServiGreenContainer
              ) {
                Text("📷 Kit Solaire", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AppTextPrimary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
              }
              Surface(
                onClick = {
                  onApplySearchKeyword("Café")
                  onDismiss()
                },
                shape = RoundedCornerShape(50),
                color = ServiGreenContainer
              ) {
                Text("📷 Café Kivu", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AppTextPrimary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
              }
            }
          }
        },
        confirmButton = {
          TextButton(onClick = onDismiss) {
            Text("Annuler", color = ServiGreenDark)
          }
        }
      )
    }

    ActiveOverlayDialog.VOICE_SEARCH -> {
      AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = AppWhite,
        titleContentColor = AppTextPrimary,
        textContentColor = AppTextSecondary,
        title = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Mic, contentDescription = null, tint = ServiGreenPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Recherche Vocale ServiPlus", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = AppTextPrimary)
          }
        },
        text = {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(ServiIconGradientBrush)
            ) {
              Icon(Icons.Filled.Mic, contentDescription = null, tint = Color.White, modifier = Modifier.size(34.dp))
            }
            Text(
              text = "Dites ce que vous recherchez à Goma (ex. : « Panier fraîcheur », « Kit solaire », « Dépannage »)",
              fontSize = 12.5.sp,
              color = AppTextSecondary
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              Button(
                onClick = {
                  onApplySearchKeyword("Solaire")
                  onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = ServiGreenPrimary)
              ) {
                Text("« Kit Solaire »", color = Color.White, fontSize = 11.5.sp)
              }
              Button(
                onClick = {
                  onApplySearchKeyword("Panier")
                  onDismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = ServiGreenDark)
              ) {
                Text("« Panier Kivu »", color = Color.White, fontSize = 11.5.sp)
              }
            }
          }
        },
        confirmButton = {
          TextButton(onClick = onDismiss) {
            Text("Fermer", color = ServiGreenDark)
          }
        }
      )
    }

    ActiveOverlayDialog.QR_SCANNER -> {
      AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = AppWhite,
        titleContentColor = AppTextPrimary,
        textContentColor = AppTextSecondary,
        title = {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.QrCodeScanner, contentDescription = null, tint = ServiGreenPrimary)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Scanner QR ServiPlus Goma", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = AppTextPrimary)
          }
        },
        text = {
          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Box(
              contentAlignment = Alignment.Center,
              modifier = Modifier
                .size(160.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(ServiGreenContainer.copy(alpha = 0.5f))
                .border(2.dp, ServiGreenPrimary, RoundedCornerShape(20.dp))
            ) {
              Icon(
                imageVector = Icons.Filled.QrCodeScanner,
                contentDescription = "Cadre QR Code",
                tint = ServiGreenDark,
                modifier = Modifier.size(88.dp)
              )
            }
            Text(
              text = "Scannez le code QR d'une boutique partenaire à Goma ou d'un livreur ServiPlus pour payer ou suivre votre colis.",
              fontSize = 12.5.sp,
              color = AppTextSecondary
            )
          }
        },
        confirmButton = {
          Button(
            onClick = {
              onApplySearchKeyword("Birere")
              onDismiss()
            },
            colors = ButtonDefaults.buttonColors(containerColor = ServiGreenPrimary)
          ) {
            Text("Simuler Scan Boutique Goma", color = Color.White, fontWeight = FontWeight.Bold)
          }
        },
        dismissButton = {
          TextButton(onClick = onDismiss) {
            Text("Fermer", color = ServiGreenDark)
          }
        }
      )
    }
  }
}
