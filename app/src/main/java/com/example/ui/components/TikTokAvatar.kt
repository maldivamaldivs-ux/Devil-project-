package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokFocusBlue
import com.example.ui.theme.TikTokRed

@Composable
fun TikTokAvatar(
  avatarUrl: String?,
  username: String,
  modifier: Modifier = Modifier,
  size: Dp = 44.dp,
  showVerifiedBadge: Boolean = false,
  showBorderGradient: Boolean = false
) {
  val context = LocalContext.current
  val initial = username.removePrefix("@").take(1).uppercase()

  val borderModifier = if (showBorderGradient) {
    Modifier.border(
      1.5.dp,
      Brush.sweepGradient(listOf(TikTokRed, TikTokCyan, TikTokRed)),
      CircleShape
    )
  } else {
    Modifier.border(1.dp, Color(0xFFE5E7EB), CircleShape)
  }

  Box(
    modifier = modifier.size(size),
    contentAlignment = Alignment.Center
  ) {
    if (!avatarUrl.isNullOrBlank()) {
      SubcomposeAsyncImage(
        model = ImageRequest.Builder(context)
          .data(avatarUrl)
          .crossfade(true)
          .build(),
        contentDescription = "$username avatar",
        contentScale = ContentScale.Crop,
        modifier = Modifier
          .size(size)
          .clip(CircleShape)
          .then(borderModifier),
        loading = {
          AvatarFallback(initial = initial, size = size)
        },
        error = {
          AvatarFallback(initial = initial, size = size)
        }
      )
    } else {
      AvatarFallback(initial = initial, size = size, modifier = borderModifier)
    }

    if (showVerifiedBadge) {
      Box(
        modifier = Modifier
          .align(Alignment.BottomEnd)
          .offset(x = 2.dp, y = 2.dp)
          .size(size * 0.36f)
          .clip(CircleShape)
          .background(TikTokFocusBlue)
          .border(1.dp, Color.White, CircleShape),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = Icons.Default.Check,
          contentDescription = "Verified",
          tint = Color.White,
          modifier = Modifier.size(size * 0.22f)
        )
      }
    }
  }
}

@Composable
private fun AvatarFallback(
  initial: String,
  size: Dp,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .size(size)
      .clip(CircleShape)
      .background(
        Brush.linearGradient(
          colors = listOf(
            Color(0xFF25F4EE).copy(alpha = 0.2f),
            Color(0xFFFE2C55).copy(alpha = 0.2f)
          )
        )
      ),
    contentAlignment = Alignment.Center
  ) {
    if (initial.isNotBlank()) {
      Text(
        text = initial,
        fontWeight = FontWeight.Bold,
        fontSize = (size.value * 0.45f).sp,
        color = Color(0xFF161823)
      )
    } else {
      Icon(
        imageVector = Icons.Default.Person,
        contentDescription = null,
        tint = Color(0xFF8A8B91),
        modifier = Modifier.size(size * 0.5f)
      )
    }
  }
}
