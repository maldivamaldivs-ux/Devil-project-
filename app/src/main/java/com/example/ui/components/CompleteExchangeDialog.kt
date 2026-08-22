package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.TikTokLightGray
import com.example.ui.theme.TikTokTextPrimary
import com.example.ui.theme.TikTokTextSecondary
import com.example.viewmodel.RewardsUiState
import com.example.viewmodel.formatUsd

@Composable
fun CompleteExchangeDialog(
  uiState: RewardsUiState,
  onDismiss: () -> Unit,
  onConfirmExchange: () -> Unit
) {
  val usdFormatted = formatUsd(uiState.activeUsdCost)
  val recipientHandle = uiState.recipientProfile.username.ifBlank { uiState.recipientQuery }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Surface(
      modifier = Modifier
        .fillMaxWidth(0.88f)
        .clip(RoundedCornerShape(20.dp))
        .testTag("complete_exchange_dialog"),
      color = Color.White,
      shadowElevation = 8.dp
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(top = 28.dp, bottom = 12.dp, start = 20.dp, end = 20.dp)
      ) {
        // Swirling Graphic
        SwirlingExchangeGraphic(size = 72.dp)

        Spacer(modifier = Modifier.height(18.dp))

        // Title: "Complete exchange?"
        Text(
          text = "Complete exchange?",
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Description: "$129.40 will be deducted from LIVE rewards balance and sent to @Mrbeast"
        Text(
          text = "$usdFormatted will be deducted from LIVE rewards balance and sent to $recipientHandle",
          fontSize = 14.sp,
          lineHeight = 20.sp,
          color = TikTokTextSecondary,
          textAlign = TextAlign.Center,
          modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Divider
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(TikTokLightGray)
        )

        // Buttons: "Go back" | "Exchange"
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceEvenly
        ) {
          TextButton(
            onClick = onDismiss,
            modifier = Modifier
              .weight(1f)
              .height(52.dp)
              .testTag("dialog_go_back_button")
          ) {
            Text(
              text = "Go back",
              fontSize = 16.sp,
              fontWeight = FontWeight.SemiBold,
              color = TikTokTextSecondary
            )
          }

          Box(
            modifier = Modifier
              .width(1.dp)
              .height(52.dp)
              .background(TikTokLightGray)
          )

          TextButton(
            onClick = onConfirmExchange,
            enabled = !uiState.isProcessingExchange,
            modifier = Modifier
              .weight(1f)
              .height(52.dp)
              .testTag("dialog_confirm_exchange_button")
          ) {
            if (uiState.isProcessingExchange) {
              androidx.compose.material3.CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                color = com.example.ui.theme.TikTokRed,
                strokeWidth = 2.dp
              )
            } else {
              Text(
                text = "Exchange",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TikTokTextPrimary
              )
            }
          }
        }
      }
    }
  }
}
