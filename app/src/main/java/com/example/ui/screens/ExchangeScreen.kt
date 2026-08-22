package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CoinPackage
import com.example.model.UserProfile
import com.example.ui.components.TikTokAvatar
import com.example.ui.components.TikTokCoinIcon
import com.example.ui.theme.TikTokFocusBlue
import com.example.ui.theme.TikTokLightBlueBg
import com.example.ui.theme.TikTokLightGray
import com.example.ui.theme.TikTokRed
import com.example.ui.theme.TikTokTextMuted
import com.example.ui.theme.TikTokTextPrimary
import com.example.ui.theme.TikTokTextSecondary
import com.example.viewmodel.RewardsUiState
import com.example.viewmodel.formatCoins
import com.example.viewmodel.formatUsd

@Composable
fun ExchangeScreen(
  uiState: RewardsUiState,
  onBackClick: () -> Unit,
  onHelpClick: () -> Unit,
  onUsernameChange: (String) -> Unit,
  onSelectCreator: (UserProfile) -> Unit,
  onSelectPackage: (CoinPackage) -> Unit,
  onOpenCustomKeypad: () -> Unit,
  onTogglePolicy: (Boolean) -> Unit,
  onExchangeClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val focusManager = LocalFocusManager.current
  val formattedBalance = formatUsd(uiState.availableRewardsUsd, withPrefix = true)
  val formattedCoins = formatCoins(uiState.availableCoinsTotal)

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(Color.White)
      .statusBarsPadding()
      .testTag("exchange_screen")
  ) {
    // Top Bar: Back, "Exchange", Help (?)
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(52.dp)
        .padding(horizontal = 8.dp)
    ) {
      IconButton(
        onClick = onBackClick,
        modifier = Modifier
          .align(Alignment.CenterStart)
          .size(40.dp)
          .testTag("exchange_back_button")
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
          contentDescription = "Back",
          tint = TikTokTextPrimary,
          modifier = Modifier.size(20.dp)
        )
      }

      Text(
        text = "Exchange",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = TikTokTextPrimary,
        modifier = Modifier.align(Alignment.Center)
      )

      IconButton(
        onClick = onHelpClick,
        modifier = Modifier
          .align(Alignment.CenterEnd)
          .size(40.dp)
          .testTag("exchange_help_button")
      ) {
        Icon(
          imageVector = Icons.Default.HelpOutline,
          contentDescription = "Help",
          tint = TikTokTextPrimary,
          modifier = Modifier.size(22.dp)
        )
      }
    }

    LazyColumn(
      modifier = Modifier
        .weight(1f)
        .fillMaxWidth()
        .padding(horizontal = 20.dp),
      verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
      // Big Balance Header (Screen 2)
      item {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp, bottom = 4.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Text(
            text = formattedBalance,
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = TikTokTextPrimary
          )

          Spacer(modifier = Modifier.height(6.dp))

          // Rate line: "≈ $10,000,000.00 (🪙 824,000,000)"
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "≈ $formattedBalance (",
              fontSize = 14.sp,
              color = TikTokTextSecondary
            )
            TikTokCoinIcon(size = 18.dp)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "$formattedCoins)",
              fontSize = 14.sp,
              fontWeight = FontWeight.SemiBold,
              color = TikTokTextPrimary
            )
          }

          Spacer(modifier = Modifier.height(6.dp))

          Text(
            text = "Available balance to exchange for Coins",
            fontSize = 13.sp,
            color = TikTokTextSecondary
          )
        }
      }

      // Section: TikTok username
      item {
        Column(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = "TikTok username",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = TikTokTextPrimary
          )

          Spacer(modifier = Modifier.height(8.dp))

          // Username input box (clean fill in the blank with progress indicator)
          OutlinedTextField(
            value = uiState.recipientQuery,
            onValueChange = onUsernameChange,
            placeholder = {
              Text(
                text = "Enter TikTok username",
                color = TikTokTextMuted,
                fontSize = 15.sp
              )
            },
            leadingIcon = {
              Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = TikTokFocusBlue,
                modifier = Modifier.size(20.dp)
              )
            },
            trailingIcon = {
              if (uiState.isSearchingProfile) {
                CircularProgressIndicator(
                  modifier = Modifier.size(18.dp),
                  color = TikTokRed,
                  strokeWidth = 2.dp
                )
              }
            },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
              focusedBorderColor = TikTokFocusBlue,
              unfocusedBorderColor = Color(0xFFD1D5DB),
              focusedContainerColor = Color.White,
              unfocusedContainerColor = Color.White,
              focusedTextColor = TikTokTextPrimary,
              unfocusedTextColor = TikTokTextPrimary
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
            singleLine = true,
            modifier = Modifier
              .fillMaxWidth()
              .testTag("tiktok_username_input")
          )

          Spacer(modifier = Modifier.height(10.dp))

          // Real TikTok Profile Card Preview with Shimmer / Empty State
          when {
            uiState.isSearchingProfile -> {
              ShimmerProfilePreviewCard()
            }
            uiState.recipientQuery.isBlank() -> {
              EmptyProfilePromptCard()
            }
            uiState.recipientProfile.username.isNotBlank() -> {
              val profile = uiState.recipientProfile
              Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = TikTokLightBlueBg),
                modifier = Modifier
                  .fillMaxWidth()
                  .testTag("tiktok_profile_preview_card")
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp)
                ) {
                  TikTokAvatar(
                    avatarUrl = profile.avatarUrl,
                    username = profile.username,
                    size = 46.dp,
                    showVerifiedBadge = profile.isVerified,
                    showBorderGradient = true
                  )

                  Spacer(modifier = Modifier.width(12.dp))

                  Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                      Text(
                        text = profile.nickname,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = TikTokTextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                      )
                      if (profile.isVerified) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Box(
                          modifier = Modifier
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(TikTokFocusBlue),
                          contentAlignment = Alignment.Center
                        ) {
                          Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Verified",
                            tint = Color.White,
                            modifier = Modifier.size(10.dp)
                          )
                        }
                      }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                      text = "${profile.username} • ${profile.followerCount} followers",
                      fontSize = 12.sp,
                      color = TikTokTextSecondary
                    )
                  }
                }
              }
            }
          }
        }
      }

      // Section: Exchange earnings for Coins
      item {
        Column(modifier = Modifier.fillMaxWidth()) {
          Text(
            text = "Exchange earnings for Coins",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = TikTokTextPrimary
          )

          Spacer(modifier = Modifier.height(8.dp))

          // Custom amount box (clickable -> opens Screen 3 keypad)
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(16.dp))
              .background(Color.White)
              .border(
                width = if (uiState.isCustomCoinsActive) 1.5.dp else 1.dp,
                color = if (uiState.isCustomCoinsActive) TikTokFocusBlue else Color(0xFFD1D5DB),
                shape = RoundedCornerShape(16.dp)
              )
              .clickable { onOpenCustomKeypad() }
              .padding(horizontal = 16.dp, vertical = 14.dp)
              .testTag("custom_amount_clickable_field")
          ) {
            if (uiState.isCustomCoinsActive && uiState.activeCoinsAmount > 0) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                TikTokCoinIcon(size = 24.dp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = formatCoins(uiState.activeCoinsAmount) + " Coins",
                  fontSize = 15.sp,
                  fontWeight = FontWeight.Bold,
                  color = TikTokTextPrimary
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                  text = formatUsd(uiState.activeUsdCost),
                  fontSize = 14.sp,
                  color = TikTokTextSecondary
                )
              }
            } else {
              Row(verticalAlignment = Alignment.CenterVertically) {
                TikTokCoinIcon(size = 20.dp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "Enter a custom number or amount",
                  fontSize = 15.sp,
                  color = TikTokTextMuted
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          // Available rate line (Screen 2)
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "Available: $formattedBalance ≈ $formattedBalance (",
              fontSize = 12.sp,
              color = TikTokTextSecondary
            )
            TikTokCoinIcon(size = 14.dp)
            Spacer(modifier = Modifier.width(2.dp))
            Text(
              text = "$formattedCoins)",
              fontSize = 12.sp,
              color = TikTokTextSecondary
            )
          }
        }
      }

      // Preset Coin Package Cards (Screen 2: 250, 500, 15000...)
      item {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          uiState.presetPackages.take(3).forEach { pkg ->
            val isSelected = !uiState.isCustomCoinsActive && uiState.selectedPackage?.coins == pkg.coins
            PackageCardItem(
              pkg = pkg,
              isSelected = isSelected,
              modifier = Modifier.weight(1f),
              onClick = { onSelectPackage(pkg) }
            )
          }
        }
      }

      // Virtual Items Policy Checkbox & Accordion (Screen 2)
      item {
        Row(
          verticalAlignment = Alignment.Top,
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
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
            append(". Since you are accepting your exchange...")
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
      }

      // Bottom padding for scroll
      item {
        Spacer(modifier = Modifier.height(20.dp))
      }
    }

    // Fixed Bottom Action: Exchange Button (Screen 2)
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .background(Color.White)
        .padding(horizontal = 20.dp, vertical = 12.dp)
        .navigationBarsPadding()
    ) {
      Button(
        onClick = onExchangeClick,
        enabled = uiState.isExchangeEnabled && !uiState.isProcessingExchange,
        colors = ButtonDefaults.buttonColors(
          containerColor = TikTokRed,
          disabledContainerColor = TikTokRed.copy(alpha = 0.4f),
          contentColor = Color.White,
          disabledContentColor = Color.White.copy(alpha = 0.8f)
        ),
        shape = RoundedCornerShape(26.dp),
        modifier = Modifier
          .fillMaxWidth()
          .height(52.dp)
          .testTag("exchange_submit_button")
      ) {
        if (uiState.isProcessingExchange) {
          CircularProgressIndicator(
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

/**
 * Animated Shimmer Gradient Brush
 */
@Composable
fun rememberShimmerBrush(): Brush {
  val transition = rememberInfiniteTransition(label = "shimmer_transition")
  val translateAnim = transition.animateFloat(
    initialValue = 0f,
    targetValue = 1200f,
    animationSpec = infiniteRepeatable(
      animation = tween(durationMillis = 1000, easing = LinearEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "shimmer_translate"
  )
  return Brush.linearGradient(
    colors = listOf(
      Color(0xFFE2E8F0),
      Color(0xFFF8FAFC),
      Color(0xFFE2E8F0)
    ),
    start = Offset(translateAnim.value - 600f, translateAnim.value - 600f),
    end = Offset(translateAnim.value, translateAnim.value)
  )
}

/**
 * Shimmer Profile Placeholder Card
 */
@Composable
private fun ShimmerProfilePreviewCard(modifier: Modifier = Modifier) {
  val shimmer = rememberShimmerBrush()
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = TikTokLightBlueBg.copy(alpha = 0.5f)),
    modifier = modifier
      .fillMaxWidth()
      .testTag("tiktok_profile_shimmer_card")
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
      // Circular avatar shimmer placeholder
      Box(
        modifier = Modifier
          .size(46.dp)
          .clip(CircleShape)
          .background(shimmer)
      )

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        // Name placeholder shimmer bar
        Box(
          modifier = Modifier
            .fillMaxWidth(0.55f)
            .height(16.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(shimmer)
        )

        Spacer(modifier = Modifier.height(6.dp))

        // Username & follower count placeholder shimmer bar
        Box(
          modifier = Modifier
            .fillMaxWidth(0.8f)
            .height(12.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(shimmer)
        )
      }

      Spacer(modifier = Modifier.width(8.dp))

      CircularProgressIndicator(
        modifier = Modifier.size(20.dp),
        color = TikTokRed,
        strokeWidth = 2.dp
      )
    }
  }
}

/**
 * Empty Profile Prompt Card
 */
@Composable
private fun EmptyProfilePromptCard(modifier: Modifier = Modifier) {
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = TikTokLightGray.copy(alpha = 0.6f)),
    modifier = modifier.fillMaxWidth()
  ) {
    Row(
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
      Box(
        modifier = Modifier
          .size(40.dp)
          .clip(CircleShape)
          .background(Color(0xFFE5E7EB)),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = Icons.Default.Search,
          contentDescription = null,
          tint = TikTokTextSecondary,
          modifier = Modifier.size(20.dp)
        )
      }
      Spacer(modifier = Modifier.width(12.dp))
      Text(
        text = "Enter a TikTok username above to verify recipient account",
        fontSize = 13.sp,
        color = TikTokTextSecondary
      )
    }
  }
}

@Composable
private fun PackageCardItem(
  pkg: CoinPackage,
  isSelected: Boolean,
  modifier: Modifier = Modifier,
  onClick: () -> Unit
) {
  val borderModifier = if (isSelected) {
    Modifier.border(1.5.dp, TikTokRed, RoundedCornerShape(12.dp))
  } else {
    Modifier.border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(12.dp))
  }

  Card(
    shape = RoundedCornerShape(12.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isSelected) TikTokRed.copy(alpha = 0.04f) else Color.White
    ),
    modifier = modifier
      .then(borderModifier)
      .clickable { onClick() }
      .testTag("package_card_${pkg.coins}")
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 14.dp, horizontal = 8.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
      ) {
        TikTokCoinIcon(size = 20.dp)
        Spacer(modifier = Modifier.width(6.dp))
        Text(
          text = formatCoins(pkg.coins),
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold,
          color = TikTokTextPrimary
        )
      }

      Spacer(modifier = Modifier.height(6.dp))

      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = formatUsd(pkg.usdPrice),
          fontSize = 13.sp,
          color = TikTokTextSecondary
        )
        if (pkg.badge != null) {
          Spacer(modifier = Modifier.width(3.dp))
          Text(
            text = pkg.badge,
            fontSize = 12.sp
          )
        }
      }
    }
  }
}
