package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.TrendingUp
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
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
import com.example.viewmodel.formatUsd

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WithdrawSheet(
  uiState: RewardsUiState,
  onDismiss: () -> Unit
) {
  val sheetState = rememberModalBottomSheetState()

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = Color.White,
    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
    dragHandle = null
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 16.dp)
        .navigationBarsPadding()
    ) {
      Box(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "Withdraw Funds",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary,
          modifier = Modifier.align(Alignment.Center)
        )
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.align(Alignment.CenterEnd)
        ) {
          Icon(Icons.Default.Close, contentDescription = "Close")
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      Text(
        text = "Available to Withdraw",
        fontSize = 13.sp,
        color = TikTokTextSecondary
      )
      Text(
        text = formatUsd(uiState.availableRewardsUsd),
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        color = TikTokTextPrimary
      )

      Spacer(modifier = Modifier.height(20.dp))

      Text(
        text = "Payout Method",
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = TikTokTextPrimary
      )

      Spacer(modifier = Modifier.height(8.dp))

      // Bank account row
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(12.dp))
          .background(TikTokLightGray)
          .padding(14.dp)
      ) {
        Icon(
          imageVector = Icons.Default.AccountBalance,
          contentDescription = null,
          tint = TikTokFocusBlue,
          modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "Bank Account (•••• 4892)",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = TikTokTextPrimary
          )
          Text(
            text = "Estimated delivery: 1-3 business days",
            fontSize = 12.sp,
            color = TikTokTextSecondary
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // PayPal row
      Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(12.dp))
          .background(TikTokLightGray)
          .padding(14.dp)
      ) {
        Icon(
          imageVector = Icons.Default.Payment,
          contentDescription = null,
          tint = Color(0xFF003087),
          modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = "PayPal (user@gmail.com)",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = TikTokTextPrimary
          )
          Text(
            text = "Instant transfer",
            fontSize = 12.sp,
            color = TikTokTextSecondary
          )
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      Text(
        text = "Daily limit remaining: ${formatUsd(uiState.dailyLimitRemain)} / ${formatUsd(uiState.dailyLimitTotal)}",
        fontSize = 12.sp,
        color = TikTokTextSecondary
      )

      Spacer(modifier = Modifier.height(20.dp))

      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = TikTokRed),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier
          .fillMaxWidth()
          .height(50.dp)
      ) {
        Text("Withdraw to Account", fontWeight = FontWeight.SemiBold)
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnMoreSheet(
  onDismiss: () -> Unit
) {
  val sheetState = rememberModalBottomSheetState()

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = Color.White,
    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
    dragHandle = null
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 16.dp)
        .navigationBarsPadding()
    ) {
      Box(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "Scaled LIVE Rewards",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary,
          modifier = Modifier.align(Alignment.Center)
        )
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.align(Alignment.CenterEnd)
        ) {
          Icon(Icons.Default.Close, contentDescription = "Close")
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          imageVector = Icons.Default.TrendingUp,
          contentDescription = null,
          tint = TikTokRed,
          modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
          text = "Boosted Reward Percentage up to 53%",
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary
        )
      }

      Spacer(modifier = Modifier.height(12.dp))

      Text(
        text = "Your dedication to quality streaming content unlocks tiered rewards. Coins received during LIVE events are convertible into USD or can be exchanged directly for Coins to support other creators on TikTok.",
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = TikTokTextSecondary
      )

      Spacer(modifier = Modifier.height(24.dp))

      Button(
        onClick = onDismiss,
        colors = ButtonDefaults.buttonColors(containerColor = TikTokRed),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier
          .fillMaxWidth()
          .height(50.dp)
      ) {
        Text("Got it", fontWeight = FontWeight.SemiBold)
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreLiveStreamsSheet(
  onDismiss: () -> Unit
) {
  val sheetState = rememberModalBottomSheetState()

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = Color.White,
    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
    dragHandle = null
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 16.dp)
        .navigationBarsPadding()
    ) {
      Box(modifier = Modifier.fillMaxWidth()) {
        Text(
          text = "Trending LIVE Streams",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary,
          modifier = Modifier.align(Alignment.Center)
        )
        IconButton(
          onClick = onDismiss,
          modifier = Modifier.align(Alignment.CenterEnd)
        ) {
          Icon(Icons.Default.Close, contentDescription = "Close")
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      // Live streams cards
      val streams = listOf(
        Pair("@Mrbeast", "100,000 Coins challenge livestream! 🎁"),
        Pair("@khaby.lame", "Cooking & life hacks live Q&A 🍕"),
        Pair("@Hejs", "Ranked gaming grind & gift rewards 🎮")
      )

      streams.forEach { (handle, desc) ->
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(TikTokLightGray)
            .padding(12.dp)
        ) {
          Box(
            modifier = Modifier
              .size(40.dp)
              .clip(CircleShape)
              .background(TikTokRed.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Default.LiveTv,
              contentDescription = null,
              tint = TikTokRed,
              modifier = Modifier.size(20.dp)
            )
          }

          Spacer(modifier = Modifier.width(12.dp))

          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = handle,
              fontWeight = FontWeight.Bold,
              fontSize = 14.sp,
              color = TikTokTextPrimary
            )
            Text(
              text = desc,
              fontSize = 12.sp,
              color = TikTokTextSecondary
            )
          }

          Button(
            onClick = onDismiss,
            colors = ButtonDefaults.buttonColors(containerColor = TikTokRed),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.height(34.dp)
          ) {
            Text("Watch", fontSize = 12.sp)
          }
        }
      }

      Spacer(modifier = Modifier.height(20.dp))
    }
  }
}
