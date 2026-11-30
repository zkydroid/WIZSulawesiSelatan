package com.msd.wiz.wizsulawesiselatan

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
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
