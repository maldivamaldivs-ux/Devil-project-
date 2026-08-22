package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme =
  darkColorScheme(
    primary = TikTokRed,
    secondary = TikTokCyan,
    tertiary = TikTokCoinGold,
    background = TikTokDarkBg,
    surface = TikTokSurfaceDark,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color(0xFFE1E1E2),
    onSurface = Color(0xFFE1E1E2),
    surfaceVariant = Color(0xFF2C2C2E),
    onSurfaceVariant = TikTokTextMuted,
  )

private val LightColorScheme =
  lightColorScheme(
    primary = TikTokRed,
    secondary = TikTokCyan,
    tertiary = TikTokCoinGold,
    background = Color.White,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.Black,
    onBackground = TikTokTextPrimary,
    onSurface = TikTokTextPrimary,
    surfaceVariant = TikTokLightGray,
    onSurfaceVariant = TikTokTextSecondary,
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false, // Default to TikTok's clean white theme as in the screenshots
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
