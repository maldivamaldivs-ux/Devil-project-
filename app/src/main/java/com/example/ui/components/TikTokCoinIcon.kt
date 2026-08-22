package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokRed

/**
 * Authentic Official TikTok 3D Golden Coin Icon
 */
@Composable
fun TikTokCoinIcon(
  modifier: Modifier = Modifier,
  size: Dp = 20.dp
) {
  Box(
    modifier = modifier
      .size(size)
      .shadow(1.dp, CircleShape)
      .clip(CircleShape)
      .border(0.5.dp, Color(0xFFE5A600), CircleShape),
    contentAlignment = Alignment.Center
  ) {
    Image(
      painter = painterResource(id = R.drawable.tiktok_gold_coin_1787387923712),
      contentDescription = "TikTok Coins",
      contentScale = ContentScale.Crop,
      modifier = Modifier
        .fillMaxSize()
        .clip(CircleShape)
    )
  }
}

/**
 * Animated/Illustrated Swirling Exchange Token Graphic for Screen 4
 */
@Composable
fun SwirlingExchangeGraphic(
  modifier: Modifier = Modifier,
  size: Dp = 80.dp
) {
  Box(
    modifier = modifier.size(size),
    contentAlignment = Alignment.Center
  ) {
    // Custom swirling curved arrows canvas (Cyan and Pink)
    Canvas(modifier = Modifier.size(size)) {
      val w = this.size.width
      val h = this.size.height
      val strokeWidth = w * 0.08f

      // Top-Right Pink Swirl Arrow
      drawArc(
        color = TikTokRed,
        startAngle = 290f,
        sweepAngle = 100f,
        useCenter = false,
        topLeft = Offset(w * 0.1f, h * 0.1f),
        size = androidx.compose.ui.geometry.Size(w * 0.8f, h * 0.8f),
        style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
      )

      // Bottom-Left Cyan Swirl Arrow
      drawArc(
        color = TikTokCyan,
        startAngle = 110f,
        sweepAngle = 100f,
        useCenter = false,
        topLeft = Offset(w * 0.1f, h * 0.1f),
        size = androidx.compose.ui.geometry.Size(w * 0.8f, h * 0.8f),
        style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
      )
    }

    // Center Real TikTok Gold Coin
    TikTokCoinIcon(
      size = size * 0.62f
    )
  }
}

