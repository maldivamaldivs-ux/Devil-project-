package com.example.model

/**
 * TikTok user profile information for exchange destination
 */
data class UserProfile(
  val username: String, // e.g. "@Mrbeast"
  val nickname: String, // e.g. "MrBeast"
  val avatarUrl: String,
  val isVerified: Boolean = false,
  val followerCount: String = "",
  val bio: String = ""
)

/**
 * Coin package preset
 */
data class CoinPackage(
  val coins: Long,
  val usdPrice: Double,
  val eurPrice: Double = usdPrice * 0.92,
  val badge: String? = null,
  val isCustom: Boolean = false
)

/**
 * Transaction record in LIVE rewards history
 */
data class RewardTransaction(
  val id: String,
  val coins: Long,
  val recipientHandle: String,
  val recipientNickname: String = "",
  val recipientAvatar: String? = null,
  val usdAmount: Double,
  val timestamp: Long,
  val formattedDate: String,
  val isOutgoing: Boolean = true
)

/**
 * Active navigation screen state
 */
enum class AppScreen {
  LIVE_REWARDS,       // Screen 1: Dashboard
  EXCHANGE,           // Screen 2: Exchange & Username lookup
  EXCHANGE_COMPLETED  // Screen 5: Receipt / Success
}
