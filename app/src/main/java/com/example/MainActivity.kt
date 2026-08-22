package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppScreen
import com.example.ui.components.CompleteExchangeDialog
import com.example.ui.components.CustomKeypadSheet
import com.example.ui.components.ExploreLiveStreamsSheet
import com.example.ui.components.LearnMoreSheet
import com.example.ui.components.WithdrawSheet
import com.example.ui.screens.ExchangeCompletedScreen
import com.example.ui.screens.ExchangeScreen
import com.example.ui.screens.LiveRewardsScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.RewardsViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Surface(
          modifier = Modifier.fillMaxSize(),
          color = Color.White
        ) {
          RewardsApp()
        }
      }
    }
  }
}

@Composable
fun RewardsApp(viewModel: RewardsViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsState()

  // Screen Transitions
  AnimatedContent(
    targetState = uiState.currentScreen,
    transitionSpec = {
      if (targetState.ordinal > initialState.ordinal) {
        (slideInHorizontally { width -> width } + fadeIn()).togetherWith(
          slideOutHorizontally { width -> -width } + fadeOut()
        )
      } else {
        (slideInHorizontally { width -> -width } + fadeIn()).togetherWith(
          slideOutHorizontally { width -> width } + fadeOut()
        )
      }
    },
    label = "screen_transition"
  ) { screen ->
    when (screen) {
      AppScreen.LIVE_REWARDS -> {
        LiveRewardsScreen(
          uiState = uiState,
          onExchangeClick = { viewModel.navigateTo(AppScreen.EXCHANGE) },
          onWithdrawClick = { viewModel.setWithdrawDialogVisible(true) },
          onLearnMoreClick = { viewModel.setLearnMoreDialogVisible(true) },
          onDismissBanner = { viewModel.dismissBanner() }
        )
      }

      AppScreen.EXCHANGE -> {
        ExchangeScreen(
          uiState = uiState,
          onBackClick = { viewModel.navigateTo(AppScreen.LIVE_REWARDS) },
          onHelpClick = { viewModel.setLearnMoreDialogVisible(true) },
          onUsernameChange = { viewModel.updateRecipientUsername(it) },
          onSelectCreator = { viewModel.selectQuickCreator(it) },
          onSelectPackage = { viewModel.selectPackage(it) },
          onOpenCustomKeypad = { viewModel.openCustomKeypad() },
          onTogglePolicy = { viewModel.setPolicyAccepted(it) },
          onExchangeClick = { viewModel.showConfirmDialog() }
        )
      }

      AppScreen.EXCHANGE_COMPLETED -> {
        ExchangeCompletedScreen(
          uiState = uiState,
          onGoBackClick = { viewModel.navigateTo(AppScreen.LIVE_REWARDS) },
          onExploreLiveClick = { viewModel.setExploreDialogVisible(true) },
          onStartGifterClick = { viewModel.setExploreDialogVisible(true) }
        )
      }
    }
  }

  // Custom Keypad Modal BottomSheet (Screen 3)
  if (uiState.showCustomKeypadSheet) {
    CustomKeypadSheet(
      uiState = uiState,
      onDismiss = { viewModel.closeCustomKeypad() },
      onDigitClick = { viewModel.onKeypadDigit(it) },
      onBackspaceClick = { viewModel.onKeypadBackspace() },
      onTogglePolicy = { viewModel.setPolicyAccepted(it) },
      onExchangeClick = { viewModel.showConfirmDialog() }
    )
  }

  // Confirmation Modal Dialog (Screen 4)
  if (uiState.showCompleteDialog) {
    CompleteExchangeDialog(
      uiState = uiState,
      onDismiss = { viewModel.dismissConfirmDialog() },
      onConfirmExchange = { viewModel.executeExchange() }
    )
  }

  // Withdraw Sheet Modal
  if (uiState.showWithdrawDialog) {
    WithdrawSheet(
      uiState = uiState,
      onDismiss = { viewModel.setWithdrawDialogVisible(false) }
    )
  }

  // Learn More Sheet Modal
  if (uiState.showLearnMoreDialog) {
    LearnMoreSheet(
      onDismiss = { viewModel.setLearnMoreDialogVisible(false) }
    )
  }

  // Explore Live Streams Sheet Modal
  if (uiState.showExploreDialog) {
    ExploreLiveStreamsSheet(
      onDismiss = { viewModel.setExploreDialogVisible(false) }
    )
  }
}

