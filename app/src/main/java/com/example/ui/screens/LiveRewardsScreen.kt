package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.TikTokCoinIcon
import com.example.ui.theme.TikTokLightGray
import com.example.ui.theme.TikTokRed
import com.example.ui.theme.TikTokTextMuted
import com.example.ui.theme.TikTokTextPrimary
import com.example.ui.theme.TikTokTextSecondary
import com.example.viewmodel.RewardsUiState
import com.example.viewmodel.formatCoins
import com.example.viewmodel.formatUsd

@Composable
fun LiveRewardsScreen(
  uiState: RewardsUiState,
  onExchangeClick: () -> Unit,
  onWithdrawClick: () -> Unit,
  onLearnMoreClick: () -> Unit,
  onDismissBanner: () -> Unit,
  modifier: Modifier = Modifier
) {
  val formattedBalance = formatUsd(uiState.availableRewardsUsd, withPrefix = false)
  val formattedUpcoming = formatUsd(uiState.upcomingRewardsUsd, withPrefix = true)

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(Color.White)
      .statusBarsPadding()
      .testTag("live_rewards_screen")
  ) {
    // Top Bar: Back arrow and "LIVE rewards"
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp)
        .padding(horizontal = 8.dp)
    ) {
      IconButton(
        onClick = { /* Stay or refresh in demo */ },
        modifier = Modifier
          .align(Alignment.CenterStart)
          .size(40.dp)
          .testTag("top_bar_back_button")
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
          contentDescription = "Back",
          tint = TikTokTextPrimary,
          modifier = Modifier.size(20.dp)
        )
      }

      Text(
        text = "LIVE rewards",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = TikTokTextPrimary,
        modifier = Modifier.align(Alignment.Center)
      )
    }

    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      // Scaled LIVE Rewards Banner (Screen 1)
      if (uiState.showBanner) {
        item {
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = TikTokLightGray),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("scaled_rewards_banner")
          ) {
            Column(
              modifier = Modifier.padding(16.dp)
            ) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
              ) {
                Text(
                  text = "Say hi to Scaled LIVE Rewards",
                  fontSize = 15.sp,
                  fontWeight = FontWeight.Bold,
                  color = TikTokTextPrimary,
                  modifier = Modifier.weight(1f)
                )
                IconButton(
                  onClick = onDismissBanner,
                  modifier = Modifier
                    .size(24.dp)
                    .offset(x = 4.dp, y = (-4).dp)
                    .testTag("banner_dismiss_button")
                ) {
                  Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Dismiss",
                    tint = TikTokTextMuted,
                    modifier = Modifier.size(16.dp)
                  )
                }
              }

              Spacer(modifier = Modifier.height(4.dp))

              Text(
                text = "Your dedication to quality content could get you a rewards percentage of up to 53%.",
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = TikTokTextSecondary
              )

              Spacer(modifier = Modifier.height(10.dp))

              Text(
                text = "Learn more",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = TikTokRed,
                modifier = Modifier
                  .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                  ) { onLearnMoreClick() }
                  .testTag("learn_more_link")
              )
            }
          }
        }
      }

      // Stats Dual Tabs: Available rewards & Upcoming rewards
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          // Available Rewards Card (selected/active)
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = TikTokLightGray),
            modifier = Modifier
              .weight(1f)
              .testTag("stat_card_available")
          ) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 14.dp),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Text(
                text = "Available rewards",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = TikTokTextPrimary
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = "$$formattedBalance",
                fontSize = 13.sp,
                color = TikTokTextSecondary
              )
            }
          }

          // Upcoming Rewards Card
          Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = TikTokLightGray),
            modifier = Modifier
              .weight(1f)
              .testTag("stat_card_upcoming")
          ) {
            Column(
              modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 14.dp),
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = "Upcoming rewards",
                  fontSize = 13.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = TikTokTextPrimary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                  modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(TikTokRed)
                )
              }
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = formattedUpcoming,
                fontSize = 13.sp,
                color = TikTokTextSecondary
              )
            }
          }
        }
      }

      // Main Big Balance Card (Screen 1)
      item {
        Card(
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = TikTokLightGray),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("main_balance_card")
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 20.dp, horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            Text(
              text = "Available rewards",
              fontSize = 14.sp,
              fontWeight = FontWeight.Normal,
              color = TikTokTextPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Big Bold Amount: "USD 10,000,000.00"
            Row(
              verticalAlignment = Alignment.Bottom,
              horizontalArrangement = Arrangement.Center
            ) {
              Text(
                text = "USD ",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = TikTokTextPrimary,
                modifier = Modifier.padding(bottom = 3.dp)
              )
              Text(
                text = formattedBalance,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TikTokTextPrimary
              )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Rate info: "≈ $10,000,000.00 (i)"
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.Center
            ) {
              Text(
                text = "≈ $$formattedBalance",
                fontSize = 13.sp,
                color = TikTokTextSecondary
              )
              Spacer(modifier = Modifier.width(4.dp))
              Icon(
                imageVector = Icons.Default.HelpOutline,
                contentDescription = "Info",
                tint = TikTokTextMuted,
                modifier = Modifier.size(14.dp)
              )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Exchange Primary Button
            Button(
              onClick = onExchangeClick,
              colors = ButtonDefaults.buttonColors(
                containerColor = TikTokRed,
                contentColor = Color.White
              ),
              shape = RoundedCornerShape(26.dp),
              modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("home_exchange_button")
            ) {
              Text(
                text = "Exchange",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
              )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Withdraw Secondary Button
            Button(
              onClick = onWithdrawClick,
              colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE5E7EB),
                contentColor = TikTokTextPrimary
              ),
              shape = RoundedCornerShape(26.dp),
              modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("home_withdraw_button")
            ) {
              Text(
                text = "Withdraw",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
              )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Daily withdrawal limit
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Text(
                text = "Daily withdrawal limit (Remain/Total)",
                fontSize = 12.sp,
                color = TikTokTextSecondary
              )
              Text(
                text = "$${uiState.dailyLimitRemain.toInt()}/$${uiState.dailyLimitTotal.toInt()}",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = TikTokTextPrimary
              )
            }
          }
        }
      }

      // Transactions Section (Screen 1)
      item {
        Card(
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = TikTokLightGray),
          modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp)
            .testTag("transactions_container")
        ) {
          Column(
            modifier = Modifier.padding(16.dp)
          ) {
            // Header
            Text(
              text = "Transactions",
              fontSize = 17.sp,
              fontWeight = FontWeight.Bold,
              color = TikTokTextPrimary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Filter row: "Jun 2026 v" | "In: USD0.46" | "Out: USD12941811014.18"
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                  .clip(RoundedCornerShape(6.dp))
                  .background(Color.White)
                  .padding(horizontal = 8.dp, vertical = 4.dp)
              ) {
                Text(
                  text = "Jun 2026",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Medium,
                  color = TikTokTextPrimary
                )
                Icon(
                  imageVector = Icons.Default.KeyboardArrowDown,
                  contentDescription = null,
                  tint = TikTokTextPrimary,
                  modifier = Modifier.size(16.dp)
                )
              }

              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = "In: USD0.46",
                  fontSize = 12.sp,
                  color = TikTokTextSecondary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "Out: USD12941811014.18",
                  fontSize = 12.sp,
                  color = TikTokTextSecondary
                )
              }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Transaction items list
            uiState.transactions.forEachIndexed { index, tx ->
              TransactionRowItem(tx = tx)
              if (index < uiState.transactions.lastIndex) {
                HorizontalDivider(
                  color = Color.White.copy(alpha = 0.8f),
                  thickness = 1.dp,
                  modifier = Modifier.padding(vertical = 10.dp)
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
private fun TransactionRowItem(
  tx: com.example.model.RewardTransaction
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 4.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Column(modifier = Modifier.weight(1f)) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = "Sent ",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary
        )
        TikTokCoinIcon(size = 15.dp)
        Spacer(modifier = Modifier.width(3.dp))
        Text(
          text = "${formatCoins(tx.coins)} Coins to ${tx.recipientHandle}",
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = tx.formattedDate,
        fontSize = 12.sp,
        color = TikTokTextSecondary
      )
    }

    Text(
      text = "-USD" + formatUsd(tx.usdAmount, withPrefix = false),
      fontSize = 13.sp,
      fontWeight = FontWeight.Bold,
      color = TikTokRed,
      textAlign = TextAlign.End,
      modifier = Modifier.padding(start = 8.dp)
    )
  }
}
