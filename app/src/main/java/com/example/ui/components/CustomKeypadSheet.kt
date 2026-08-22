package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.TikTokCoinGold
import com.example.ui.theme.TikTokFocusBlue
import com.example.ui.theme.TikTokLightGray
import com.example.ui.theme.TikTokRed
import com.example.ui.theme.TikTokTextMuted
import com.example.ui.theme.TikTokTextPrimary
import com.example.ui.theme.TikTokTextSecondary
import com.example.viewmodel.RewardsUiState
import com.example.viewmodel.formatCoins
import com.example.viewmodel.formatUsd

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomKeypadSheet(
  uiState: RewardsUiState,
  onDismiss: () -> Unit,
  onDigitClick: (String) -> Unit,
  onBackspaceClick: () -> Unit,
  onTogglePolicy: (Boolean) -> Unit,
  onExchangeClick: () -> Unit
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = Color.White,
    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
    dragHandle = null,
    modifier = Modifier.testTag("custom_keypad_sheet")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 16.dp)
        .navigationBarsPadding()
    ) {
      // Header: "Custom" with Close [X]
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(bottom = 12.dp)
      ) {
        Text(
          text = "Custom",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary,
          modifier = Modifier.align(Alignment.Center)
        )
        IconButton(
          onClick = onDismiss,
          modifier = Modifier
            .align(Alignment.CenterEnd)
            .size(36.dp)
            .testTag("custom_sheet_close_button")
        ) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Close",
            tint = TikTokTextPrimary,
            modifier = Modifier.size(22.dp)
          )
        }
      }

      // Dropdown selector: "Number of Coins v"
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(bottom = 10.dp)
      ) {
        Text(
          text = "Number of Coins",
          fontSize = 15.sp,
          fontWeight = FontWeight.SemiBold,
          color = TikTokTextPrimary
        )
        Spacer(modifier = Modifier.width(4.dp))
        Icon(
          imageVector = Icons.Default.KeyboardArrowDown,
          contentDescription = null,
          tint = TikTokTextPrimary,
          modifier = Modifier.size(18.dp)
        )
      }

      // Input Display Box with blue focus border
      val rawCoins = uiState.customCoinsInput.toLongOrNull() ?: 0L
      val formattedCoins = if (uiState.customCoinsInput.isEmpty() || uiState.customCoinsInput == "0") "0" else formatCoins(rawCoins)

      Box(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(16.dp))
          .background(Color.White)
          .border(2.dp, TikTokFocusBlue, RoundedCornerShape(16.dp))
          .padding(horizontal = 16.dp, vertical = 14.dp)
          .testTag("custom_coins_input_box")
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.fillMaxWidth()
        ) {
          TikTokCoinIcon(size = 28.dp)
          Spacer(modifier = Modifier.width(12.dp))
          Text(
            text = formattedCoins,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = if (uiState.customCoinsInput.isEmpty() || uiState.customCoinsInput == "0") TikTokTextMuted else TikTokTextPrimary,
            modifier = Modifier.weight(1f)
          )

          // "All" button
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color.Transparent,
            modifier = Modifier.clickable { onDigitClick("ALL") }
          ) {
            Text(
              text = "All",
              fontSize = 15.sp,
              fontWeight = FontWeight.Medium,
              color = TikTokTextSecondary,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
          }
        }
      }

      // Subtext: "€0.00 ≈ $0.00"
      val usdCost = uiState.activeUsdCost
      val eurCost = uiState.activeEurCost
      Text(
        text = String.format(java.util.Locale.US, "€%.2f ≈ $%.2f", eurCost, usdCost),
        fontSize = 13.sp,
        color = TikTokTextSecondary,
        modifier = Modifier.padding(top = 8.dp, bottom = 14.dp)
      )

      // Custom 12-key Keypad
      Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        // Row 1: [1] [2] [3] [Backspace]
        Row(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          KeypadButton(text = "1", modifier = Modifier.weight(1f)) { onDigitClick("1") }
          KeypadButton(text = "2", modifier = Modifier.weight(1f)) { onDigitClick("2") }
          KeypadButton(text = "3", modifier = Modifier.weight(1f)) { onDigitClick("3") }
          KeypadIcon(
            icon = Icons.AutoMirrored.Filled.Backspace,
            modifier = Modifier.weight(1f),
            testTag = "keypad_backspace"
          ) { onBackspaceClick() }
        }

        // Row 2: [4] [5] [6] [000]
        Row(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          KeypadButton(text = "4", modifier = Modifier.weight(1f)) { onDigitClick("4") }
          KeypadButton(text = "5", modifier = Modifier.weight(1f)) { onDigitClick("5") }
          KeypadButton(text = "6", modifier = Modifier.weight(1f)) { onDigitClick("6") }
          KeypadButton(text = "000", modifier = Modifier.weight(1f)) { onDigitClick("000") }
        }

        // Row 3: [7] [8] [9] [0]
        Row(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          KeypadButton(text = "7", modifier = Modifier.weight(1f)) { onDigitClick("7") }
          KeypadButton(text = "8", modifier = Modifier.weight(1f)) { onDigitClick("8") }
          KeypadButton(text = "9", modifier = Modifier.weight(1f)) { onDigitClick("9") }
          KeypadButton(text = "0", modifier = Modifier.weight(1f)) { onDigitClick("0") }
        }
      }

      Spacer(modifier = Modifier.height(18.dp))

      // Total Row: "Total (i)" and "€0.00 ≈ $0.00"
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 8.dp)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = "Total",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TikTokTextPrimary
          )
          Spacer(modifier = Modifier.width(4.dp))
          Icon(
            imageVector = Icons.Default.HelpOutline,
            contentDescription = "Info",
            tint = TikTokTextSecondary,
            modifier = Modifier.size(16.dp)
          )
        }

        Text(
          text = String.format(java.util.Locale.US, "€%.2f ≈ $%.2f", eurCost, usdCost),
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary
        )
      }

      // Policy Agreement Checkbox
      Row(
        verticalAlignment = Alignment.Top,
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 12.dp)
          .clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null
          ) { onTogglePolicy(!uiState.policyAccepted) }
      ) {
        Box(
          modifier = Modifier
            .size(20.dp)
            .clip(CircleShape)
            .background(if (uiState.policyAccepted) TikTokRed else Color.Transparent)
            .border(
              1.5.dp,
              if (uiState.policyAccepted) TikTokRed else Color(0xFFD1D5DB),
              CircleShape
            ),
          contentAlignment = Alignment.Center
        ) {
          if (uiState.policyAccepted) {
            Icon(
              imageVector = Icons.Default.Check,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(14.dp)
            )
          }
        }

        Spacer(modifier = Modifier.width(10.dp))

        val policyText = buildAnnotatedString {
          append("Coins obtained through this exchange are subject to our ")
          withStyle(style = SpanStyle(fontWeight = FontWeight.Bold, color = TikTokTextPrimary)) {
            append("Virtual Items Policy")
          }
          append(". Since you are accepting yo...")
        }

        Text(
          text = policyText,
          fontSize = 12.sp,
          lineHeight = 16.sp,
          color = TikTokTextSecondary,
          modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(6.dp))

        Icon(
          imageVector = Icons.Default.KeyboardArrowUp,
          contentDescription = "Expand policy",
          tint = TikTokTextMuted,
          modifier = Modifier
            .size(18.dp)
            .clip(CircleShape)
            .background(TikTokLightGray)
        )
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Exchange Button
      Button(
        onClick = onExchangeClick,
        enabled = uiState.isExchangeEnabled && !uiState.isProcessingExchange,
        colors = ButtonDefaults.buttonColors(
          containerColor = TikTokRed,
          disabledContainerColor = TikTokRed.copy(alpha = 0.4f),
          contentColor = Color.White,
          disabledContentColor = Color.White.copy(alpha = 0.8f)
        ),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier
          .fillMaxWidth()
          .height(52.dp)
          .testTag("keypad_exchange_button")
      ) {
        if (uiState.isProcessingExchange) {
          androidx.compose.material3.CircularProgressIndicator(
            modifier = Modifier.size(22.dp),
            color = Color.White,
            strokeWidth = 2.5.dp
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Processing...",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
          )
        } else {
          Text(
            text = "Exchange",
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
          )
        }
      }
    }
  }
}

@Composable
private fun KeypadButton(
  text: String,
  modifier: Modifier = Modifier,
  onClick: () -> Unit
) {
  Box(
    modifier = modifier
      .height(54.dp)
      .clip(RoundedCornerShape(10.dp))
      .background(TikTokLightGray)
      .clickable { onClick() }
      .testTag("keypad_btn_$text"),
    contentAlignment = Alignment.Center
  ) {
    Text(
      text = text,
      fontSize = 20.sp,
      fontWeight = FontWeight.Bold,
      color = TikTokTextPrimary,
      textAlign = TextAlign.Center
    )
  }
}

@Composable
private fun KeypadIcon(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  modifier: Modifier = Modifier,
  testTag: String,
  onClick: () -> Unit
) {
  Box(
    modifier = modifier
      .height(54.dp)
      .clip(RoundedCornerShape(10.dp))
      .background(TikTokLightGray)
      .clickable { onClick() }
      .testTag(testTag),
    contentAlignment = Alignment.Center
  ) {
    Icon(
      imageVector = icon,
      contentDescription = "Backspace",
      tint = TikTokTextPrimary,
      modifier = Modifier.size(24.dp)
    )
  }
}
