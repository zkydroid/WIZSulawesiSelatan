package com.msd.wiz.wizsulawesiselatan

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.msd.wiz.wizsulawesiselatan.ui.components.WizLogo
import com.msd.wiz.wizsulawesiselatan.ui.screens.DashboardScreen
import com.msd.wiz.wizsulawesiselatan.ui.screens.LoginScreen
import com.msd.wiz.wizsulawesiselatan.ui.theme.WIZSulawesiSelatanTheme
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.WizViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val mainViewModel: WizViewModel = viewModel(
                factory = androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.getInstance(
                    context.applicationContext as Application
                )
            )
            val themeMode by mainViewModel.themeMode.collectAsState()

            WIZSulawesiSelatanTheme(themeMode = themeMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WizMainApp(viewModel = mainViewModel)
                }
            }
        }
    }
}

@Composable
fun WizMainApp(viewModel: WizViewModel) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()
    val isCheckingSession by viewModel.isCheckingSession.collectAsState()

    if (isCheckingSession) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            WizLogo(
                size = 96.dp,
                showSubtitle = true,
                subtitleColor = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(24.dp))
            CircularProgressIndicator(
                modifier = Modifier.size(32.dp),
                color = MaterialTheme.colorScheme.primary,
                strokeWidth = 3.dp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Memuat sesi Amil dari server...",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    AnimatedContent(
        targetState = isLoggedIn,
        transitionSpec = {
            if (targetState) {
                slideInVertically(
                    initialOffsetY = { fullHeight -> fullHeight },
                    animationSpec = tween(400)
                ) + fadeIn(animationSpec = tween(400)) togetherWith
                        slideOutVertically(
                            targetOffsetY = { fullHeight -> -fullHeight },
                            animationSpec = tween(300)
                        ) + fadeOut(animationSpec = tween(300))
            } else {
                slideInVertically(
                    initialOffsetY = { fullHeight -> -fullHeight },
                    animationSpec = tween(400)
                ) + fadeIn(animationSpec = tween(400)) togetherWith
                        slideOutVertically(
                            targetOffsetY = { fullHeight -> fullHeight },
                            animationSpec = tween(300)
                        ) + fadeOut(animationSpec = tween(300))
            }
        },
        label = "AuthTransition"
    ) { loggedIn ->
        if (loggedIn) {
            DashboardScreen(viewModel = viewModel)
        } else {
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = { }
            )
        }
    }
}
