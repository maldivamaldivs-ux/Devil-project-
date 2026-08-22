package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.AppScreen
import com.example.model.CoinPackage
import com.example.model.RewardTransaction
import com.example.model.UserProfile
import com.example.service.TikTokProfileService
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class RewardsUiState(
  val availableRewardsUsd: Double = 10_000_000.00,
  val upcomingRewardsUsd: Double = 167_290.62,
  val dailyLimitRemain: Double = 1000.00,
  val dailyLimitTotal: Double = 1000.00,
  val showBanner: Boolean = true,
  val currentScreen: AppScreen = AppScreen.LIVE_REWARDS,
  val recipientQuery: String = "",
  val recipientProfile: UserProfile = UserProfile(
    username = "",
    nickname = "",
    avatarUrl = "",
    isVerified = false,
    followerCount = "",
    bio = ""
  ),
  val isSearchingProfile: Boolean = false,
  val selectedPackage: CoinPackage? = null,
  val customCoinsInput: String = "",
  val isCustomCoinsActive: Boolean = false,
  val showCustomKeypadSheet: Boolean = false,
  val showCompleteDialog: Boolean = false,
  val showWithdrawDialog: Boolean = false,
  val showLearnMoreDialog: Boolean = false,
  val showExploreDialog: Boolean = false,
  val policyAccepted: Boolean = true,
  val isProcessingExchange: Boolean = false,
  val latestCompletedTransaction: RewardTransaction? = null,
  val transactions: List<RewardTransaction> = listOf(
    RewardTransaction(
      id = "tx-1",
      coins = 999_999_999_999L,
      recipientHandle = "@Hejs",
      recipientNickname = "Hejs LIVE",
      recipientAvatar = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&w=400&q=80",
      usdAmount = 12940476190.46,
      timestamp = 1787388019000L,
      formattedDate = "8/22/2026 14:00:19"
    ),
    RewardTransaction(
      id = "tx-2",
      coins = 10_000L,
      recipientHandle = "@Lina",
      recipientNickname = "Lina Music",
      recipientAvatar = "https://images.unsplash.com/photo-1517841905240-472988babdf9?auto=format&fit=crop&w=400&q=80",
      usdAmount = 129.40,
      timestamp = 1787300176000L,
      formattedDate = "8/21/2026 13:36:16"
    ),
    RewardTransaction(
      id = "tx-3",
      coins = 100_000_000L,
      recipientHandle = "@Bella",
      recipientNickname = "Bella Poarch",
      recipientAvatar = "https://images.unsplash.com/photo-1524504388940-b1c1722653e1?auto=format&fit=crop&w=400&q=80",
      usdAmount = 1294047.62,
      timestamp = 1787205302000L,
      formattedDate = "8/20/2026 11:15:02"
    )
  ),
  val presetPackages: List<CoinPackage> = listOf(
    CoinPackage(coins = 250, usdPrice = 3.03),
    CoinPackage(coins = 500, usdPrice = 6.07, badge = "👍"),
    CoinPackage(coins = 15_000, usdPrice = 182.04),
    CoinPackage(coins = 10_000, usdPrice = 129.40),
    CoinPackage(coins = 70, usdPrice = 0.85),
    CoinPackage(coins = 350, usdPrice = 4.24),
    CoinPackage(coins = 700, usdPrice = 8.49),
    CoinPackage(coins = 1_400, usdPrice = 16.99)
  )
) {
  // Calculate total coins available at exchange rate ($10M ≈ 824,000,000 coins)
  val availableCoinsTotal: Long get() = (availableRewardsUsd * 82.4).toLong()

  // Currently active coins amount to exchange
  val activeCoinsAmount: Long
    get() {
      return if (isCustomCoinsActive) {
        customCoinsInput.toLongOrNull() ?: 0L
      } else {
        selectedPackage?.coins ?: 0L
      }
    }

  // Currently active USD cost
  val activeUsdCost: Double
    get() {
      return if (isCustomCoinsActive) {
        val coins = customCoinsInput.toDoubleOrNull() ?: 0.0
        // Price per coin is approx $0.01294
        coins * 0.01294
      } else {
        selectedPackage?.usdPrice ?: 0.0
      }
    }

  // EUR equivalent cost
  val activeEurCost: Double
    get() = activeUsdCost * 0.92

  val isExchangeEnabled: Boolean
    get() = activeCoinsAmount > 0 && activeUsdCost <= availableRewardsUsd && policyAccepted && recipientQuery.isNotBlank()
}

class RewardsViewModel : ViewModel() {

  private val _uiState = MutableStateFlow(RewardsUiState())
  val uiState: StateFlow<RewardsUiState> = _uiState.asStateFlow()

  private var searchJob: Job? = null

  fun navigateTo(screen: AppScreen) {
    _uiState.update { it.copy(currentScreen = screen) }
  }

  fun dismissBanner() {
    _uiState.update { it.copy(showBanner = false) }
  }

  fun selectPackage(pkg: CoinPackage) {
    _uiState.update {
      it.copy(
        selectedPackage = pkg,
        isCustomCoinsActive = false
      )
    }
  }

  fun openCustomKeypad() {
    _uiState.update {
      it.copy(
        showCustomKeypadSheet = true,
        isCustomCoinsActive = true,
        customCoinsInput = if (it.selectedPackage != null && !it.isCustomCoinsActive) {
          it.selectedPackage.coins.toString()
        } else {
          it.customCoinsInput
        }
      )
    }
  }

  fun closeCustomKeypad() {
    _uiState.update { it.copy(showCustomKeypadSheet = false) }
  }

  fun onKeypadDigit(digit: String) {
    _uiState.update { current ->
      val currentText = current.customCoinsInput
      val newText = when {
        digit == "ALL" -> {
          // Max available coins
          current.availableCoinsTotal.toString()
        }
        digit == "000" -> {
          if (currentText.isEmpty() || currentText == "0") ""
          else if (currentText.length < 12) currentText + "000"
          else currentText
        }
        currentText == "0" || currentText.isEmpty() -> digit
        currentText.length < 13 -> currentText + digit
        else -> currentText
      }
      current.copy(
        customCoinsInput = newText,
        isCustomCoinsActive = true,
        selectedPackage = null
      )
    }
  }

  fun onKeypadBackspace() {
    _uiState.update { current ->
      val currentText = current.customCoinsInput
      val newText = if (currentText.length <= 1) "" else currentText.dropLast(1)
      current.copy(
        customCoinsInput = newText,
        isCustomCoinsActive = true,
        selectedPackage = null
      )
    }
  }

  fun setPolicyAccepted(accepted: Boolean) {
    _uiState.update { it.copy(policyAccepted = accepted) }
  }

  fun updateRecipientUsername(input: String) {
    val clean = input.trim()
    if (clean.isBlank()) {
      searchJob?.cancel()
      _uiState.update {
        it.copy(
          recipientQuery = "",
          recipientProfile = UserProfile(
            username = "",
            nickname = "",
            avatarUrl = "",
            isVerified = false,
            followerCount = "",
            bio = ""
          ),
          isSearchingProfile = false
        )
      }
      return
    }

    val formatted = if (clean.startsWith("@")) clean else "@$clean"
    _uiState.update { it.copy(recipientQuery = formatted, isSearchingProfile = true) }

    searchJob?.cancel()
    searchJob = viewModelScope.launch {
      delay(300) // debounce typing
      val profile = TikTokProfileService.lookupUserProfile(formatted)
      _uiState.update {
        it.copy(
          recipientProfile = profile,
          isSearchingProfile = false
        )
      }
    }
  }

  fun selectQuickCreator(creator: UserProfile) {
    _uiState.update {
      it.copy(
        recipientQuery = creator.username,
        recipientProfile = creator,
        isSearchingProfile = false
      )
    }
  }

  fun showConfirmDialog() {
    _uiState.update { it.copy(showCompleteDialog = true) }
  }

  fun dismissConfirmDialog() {
    _uiState.update { it.copy(showCompleteDialog = false) }
  }

  fun setWithdrawDialogVisible(visible: Boolean) {
    _uiState.update { it.copy(showWithdrawDialog = visible) }
  }

  fun setLearnMoreDialogVisible(visible: Boolean) {
    _uiState.update { it.copy(showLearnMoreDialog = visible) }
  }

  fun setExploreDialogVisible(visible: Boolean) {
    _uiState.update { it.copy(showExploreDialog = visible) }
  }

  fun executeExchange() {
    val state = _uiState.value
    val coins = state.activeCoinsAmount
    val usdAmount = state.activeUsdCost

    if (coins <= 0 || usdAmount > state.availableRewardsUsd) {
      _uiState.update { it.copy(showCompleteDialog = false) }
      return
    }

    viewModelScope.launch {
      // 0.2 second (200ms) loading state for processing visual feedback
      _uiState.update { it.copy(isProcessingExchange = true) }
      delay(200)

      val now = Date()
      val sdf = SimpleDateFormat("M/d/yyyy, h:mm:ss a", Locale.US)
      val formattedTime = sdf.format(now)

      val recipientName = if (state.recipientProfile.username.isNotBlank()) {
        state.recipientProfile.username
      } else if (state.recipientQuery.isNotBlank()) {
        state.recipientQuery
      } else {
        "@tiktok_user"
      }

      val tx = RewardTransaction(
        id = "tx-" + UUID.randomUUID().toString().take(8),
        coins = coins,
        recipientHandle = recipientName,
        recipientNickname = state.recipientProfile.nickname.ifBlank { "TikTok User" },
        recipientAvatar = state.recipientProfile.avatarUrl,
        usdAmount = usdAmount,
        timestamp = now.time,
        formattedDate = formattedTime,
        isOutgoing = true
      )

      val newBalance = (state.availableRewardsUsd - usdAmount).coerceAtLeast(0.0)

      _uiState.update {
        it.copy(
          isProcessingExchange = false,
          availableRewardsUsd = newBalance,
          transactions = listOf(tx) + it.transactions,
          latestCompletedTransaction = tx,
          showCompleteDialog = false,
          showCustomKeypadSheet = false,
          currentScreen = AppScreen.EXCHANGE_COMPLETED
        )
      }
    }
  }

  fun resetToInitialDemo() {
    _uiState.update {
      it.copy(
        availableRewardsUsd = 10_000_000.00,
        upcomingRewardsUsd = 167_290.62,
        currentScreen = AppScreen.LIVE_REWARDS
      )
    }
  }
}

/**
 * Format currency with commas & decimals
 */
fun formatUsd(amount: Double, withPrefix: Boolean = true): String {
  val formatter = NumberFormat.getNumberInstance(Locale.US)
  formatter.minimumFractionDigits = 2
  formatter.maximumFractionDigits = 2
  val num = formatter.format(amount)
  return if (withPrefix) "$$num" else num
}

fun formatCoins(coins: Long): String {
  val formatter = NumberFormat.getNumberInstance(Locale.US)
  return formatter.format(coins)
}
