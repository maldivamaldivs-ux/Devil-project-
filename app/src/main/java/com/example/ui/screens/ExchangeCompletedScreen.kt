package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.RewardTransaction
import com.example.ui.components.TikTokAvatar
import com.example.ui.components.TikTokCoinIcon
import com.example.ui.theme.TikTokLightGray
import com.example.ui.theme.TikTokRed
import com.example.ui.theme.TikTokSuccessGreen
import com.example.ui.theme.TikTokTextPrimary
import com.example.ui.theme.TikTokTextSecondary
import com.example.viewmodel.RewardsUiState
import com.example.viewmodel.formatCoins
import com.example.viewmodel.formatUsd

@Composable
fun ExchangeCompletedScreen(
  uiState: RewardsUiState,
  onGoBackClick: () -> Unit,
  onExploreLiveClick: () -> Unit,
  onStartGifterClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val tx: RewardTransaction? = uiState.latestCompletedTransaction
  val coinsExchanged = tx?.coins ?: 10_000L
  val deductedUsd = tx?.usdAmount ?: 129.40
  val recipient = tx?.recipientHandle ?: "@Mrbeast"
  val formattedTime = tx?.formattedDate ?: "8/22/2026, 2:01:10 PM"

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(Color.White)
      .statusBarsPadding()
      .testTag("exchange_completed_screen")
  ) {
    LazyColumn(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
        .padding(horizontal = 20.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
      item {
        Spacer(modifier = Modifier.height(24.dp))

        // Big Green Checkmark Badge (Screen 5)
        Box(
          modifier = Modifier
            .size(72.dp)
            .shadow(12.dp, CircleShape, spotColor = TikTokSuccessGreen.copy(alpha = 0.5f))
            .clip(CircleShape)
            .background(TikTokSuccessGreen)
            .testTag("success_checkmark_badge"),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.Check,
            contentDescription = "Success",
            tint = Color.White,
            modifier = Modifier.size(40.dp)
          )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Title: "Exchange completed"
        Text(
          text = "Exchange completed",
          fontSize = 24.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Subtitle: "You exchanged for 🪙 10,000 Coins"
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.Center
        ) {
          Text(
            text = "You exchanged for ",
            fontSize = 14.sp,
            color = TikTokTextSecondary
          )
          TikTokCoinIcon(size = 16.dp)
          Spacer(modifier = Modifier.width(4.dp))
          Text(
            text = "${formatCoins(coinsExchanged)} Coins",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = TikTokTextPrimary
          )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Details Table Card (Screen 5)
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
        ) {
          ReceiptDetailRow(
            label = "Recipient",
            value = recipient,
            avatarUrl = tx?.recipientAvatar,
            showAvatar = true
          )

          HorizontalDivider(color = TikTokLightGray, thickness = 1.dp)

          ReceiptDetailRow(
            label = "Coins Exchanged",
            value = "${formatCoins(coinsExchanged)} Coins"
          )

          HorizontalDivider(color = TikTokLightGray, thickness = 1.dp)

          ReceiptDetailRow(
            label = "Deducted Amount",
            value = formatUsd(deductedUsd)
          )

          HorizontalDivider(color = TikTokLightGray, thickness = 1.dp)

          ReceiptDetailRow(
            label = "Time",
            value = formattedTime
          )
        }
      }

      // Upsell Card 1: "Send a Gift to support your favorite content"
      item {
        Column(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = "Send a Gift to support your favorite content",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = TikTokTextSecondary
          )

          Spacer(modifier = Modifier.height(8.dp))

          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
              .fillMaxWidth()
              .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(16.dp))
              .clickable { onStartGifterClick() }
              .testTag("start_gifter_card")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(16.dp)
            ) {
              Box(
                modifier = Modifier
                  .size(44.dp)
                  .clip(CircleShape)
                  .background(TikTokRed.copy(alpha = 0.08f)),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.CardGiftcard,
                  contentDescription = null,
                  tint = TikTokRed,
                  modifier = Modifier.size(24.dp)
                )
              }

              Spacer(modifier = Modifier.width(14.dp))

              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Start gifter level",
                  fontSize = 15.sp,
                  fontWeight = FontWeight.Bold,
                  color = TikTokTextPrimary
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                  text = "Send your first Gift to begin your gifter journey and unlock more rewards as you level up.",
                  fontSize = 12.sp,
                  lineHeight = 16.sp,
                  color = TikTokTextSecondary
                )
              }
            }
          }
        }
      }

      // Upsell Card 2: "Watch LIVE now" -> "Explore trending LIVE streams"
      item {
        Column(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = "Watch LIVE now",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = TikTokTextSecondary
          )

          Spacer(modifier = Modifier.height(8.dp))

          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
              .fillMaxWidth()
              .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(16.dp))
              .testTag("explore_live_card")
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              modifier = Modifier.padding(16.dp)
            ) {
              Box(
                modifier = Modifier
                  .size(48.dp)
                  .clip(RoundedCornerShape(12.dp))
                  .background(Color(0xFF2C2C2E)),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.Videocam,
                  contentDescription = null,
                  tint = Color.White,
                  modifier = Modifier.size(28.dp)
                )
              }

              Spacer(modifier = Modifier.width(14.dp))

              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Explore trending LIVE streams",
                  fontSize = 14.sp,
                  fontWeight = FontWeight.Bold,
                  color = TikTokTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Button(
                  onClick = onExploreLiveClick,
                  colors = ButtonDefaults.buttonColors(
                    containerColor = TikTokRed,
                    contentColor = Color.White
                  ),
                  shape = RoundedCornerShape(16.dp),
                  modifier = Modifier
                    .height(34.dp)
                    .testTag("explore_button")
                ) {
                  Text(
                    text = "Explore",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                  )
                }
              }
            }
          }
        }
      }

      item {
        Spacer(modifier = Modifier.height(16.dp))
      }
    }

    // Fixed Bottom Action: "Go back" (Screen 5)
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(Color.White)
        .padding(horizontal = 20.dp, vertical = 12.dp)
        .navigationBarsPadding()
    ) {
      Button(
        onClick = onGoBackClick,
        colors = ButtonDefaults.buttonColors(
          containerColor = TikTokRed,
          contentColor = Color.White
        ),
        shape = RoundedCornerShape(26.dp),
        modifier = Modifier
          .fillMaxWidth()
          .height(52.dp)
          .testTag("completed_go_back_button")
      ) {
        Text(
          text = "Go back",
          fontSize = 17.sp,
          fontWeight = FontWeight.SemiBold
        )
      }
    }
  }
}

@Composable
private fun ReceiptDetailRow(
  label: String,
  value: String,
  avatarUrl: String? = null,
  showAvatar: Boolean = false
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 14.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Text(
      text = label,
      fontSize = 14.sp,
      color = TikTokTextSecondary
    )

    Row(verticalAlignment = Alignment.CenterVertically) {
      if (showAvatar) {
        TikTokAvatar(
          avatarUrl = avatarUrl,
          username = value,
          size = 22.dp,
          modifier = Modifier.padding(end = 6.dp)
        )
      } else if (label == "Coins Exchanged") {
        TikTokCoinIcon(
          size = 18.dp,
          modifier = Modifier.padding(end = 6.dp)
        )
      }
      Text(
        text = value,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = TikTokTextPrimary
      )
    }
  }
}
