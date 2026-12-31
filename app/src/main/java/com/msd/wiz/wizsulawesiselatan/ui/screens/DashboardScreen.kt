package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.msd.wiz.wizsulawesiselatan.ui.components.LocalBottomNavHeight
import com.msd.wiz.wizsulawesiselatan.ui.components.WizBottomNav
import com.msd.wiz.wizsulawesiselatan.ui.components.WizTopBar
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.MainTab
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.WizViewModel
import kotlinx.coroutines.launch

@Composable
fun DashboardScreen(viewModel: WizViewModel) {
    val selectedTab by viewModel.selectedTab.collectAsState()
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()
    val isKtaOpen by viewModel.isKtaDialogOpen.collectAsState()
    val isExportReportOpen by viewModel.isExportReportDialogOpen.collectAsState()
    val isThemeOpen by viewModel.isThemeDialogOpen.collectAsState()
    val themeMode by viewModel.themeMode.collectAsState()
    val amilProfile by viewModel.amilProfile.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            scope.launch {
                snackbarHostState.showSnackbar(msg)
                viewModel.clearSnackbar()
            }
        }
    }

    // Measured height of the floating bottom nav, shared with the screens so
    // their content can scroll underneath it without being obscured.
    var bottomNavHeight by remember { mutableStateOf(96.dp) }

    val screenTitle = when (selectedTab) {
        MainTab.DATA_AMIL -> "Data Amil WIZ"
        MainTab.PROGRAM -> "Program Penyaluran"
        MainTab.MARCOM -> "Marketing & Komunikasi"
        MainTab.PROFIL -> "Profil Amil"
    }

    Scaffold(
        // Transparent scaffold so the floating bottom nav overlays the content
        // instead of sitting on a solid strip reserved by the scaffold.
        containerColor = Color.Transparent,
        topBar = {
            WizTopBar(
                title = screenTitle,
                subtitle = "WIZ Sulawesi Selatan",
                onNotificationClick = {
                    viewModel.showSnackbar("3 Notifikasi baru: Penyaluran Bantuan & Kuitansi terverifikasi.")
                }
            )
        },
        bottomBar = {
            DashboardBottomBar(
                viewModel = viewModel,
                selectedTab = selectedTab
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        // Only the top bar reserves space; the content extends behind the
        // floating bottom nav.
        CompositionLocalProvider(LocalBottomNavHeight provides bottomNavHeight) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            AnimatedContent(
                targetState = selectedTab,
                transitionSpec = {
                    val forward = targetState.ordinal > initialState.ordinal
                    val slideDistance = 250
                    if (forward) {
                        (slideInHorizontally(
                            initialOffsetX = { slideDistance },
                            animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
                        ) + fadeIn(animationSpec = tween(300)) + scaleIn(
                            initialScale = 0.96f,
                            animationSpec = tween(300)
                        )) togetherWith (slideOutHorizontally(
                            targetOffsetX = { -slideDistance },
                            animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
                        ) + fadeOut(animationSpec = tween(220)) + scaleOut(
                            targetScale = 0.96f,
                            animationSpec = tween(220)
                        ))
                    } else {
                        (slideInHorizontally(
                            initialOffsetX = { -slideDistance },
                            animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
                        ) + fadeIn(animationSpec = tween(300)) + scaleIn(
                            initialScale = 0.96f,
                            animationSpec = tween(300)
                        )) togetherWith (slideOutHorizontally(
                            targetOffsetX = { slideDistance },
                            animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
                        ) + fadeOut(animationSpec = tween(220)) + scaleOut(
                            targetScale = 0.96f,
                            animationSpec = tween(220)
                        ))
                    }
                },
                label = "MainDashboardTabTransition"
            ) { targetTab ->
                when (targetTab) {
                    MainTab.DATA_AMIL -> DataAmilScreen(viewModel = viewModel)
                    MainTab.PROGRAM -> ProgramScreen(viewModel = viewModel)
                    MainTab.MARCOM -> MarcomScreen(viewModel = viewModel)
                    MainTab.PROFIL -> ProfilScreen(viewModel = viewModel)
                }
            }
        }
        }
    }

    if (isKtaOpen) {
        val currentProfile = amilProfile
        if (currentProfile != null) {
            KtaDigitalDialog(
                session = currentProfile,
                onDismiss = { viewModel.closeKtaDialog() },
                onDownload = {
                    viewModel.showSnackbar("KTA Digital Amil '${currentProfile.pribadi.nama}' berhasil diunduh (PNG).")
                    viewModel.closeKtaDialog()
                }
            )
        } else {
            viewModel.closeKtaDialog()
            viewModel.showSnackbar("Data profil Amil belum tersedia dari server.")
        }
    }

    if (isExportReportOpen) {
        ExportReportDialog(
            onDismiss = { viewModel.closeExportReportDialog() },
            onExport = { format, period ->
                viewModel.exportReport(format, period)
            }
        )
    }

    if (isThemeOpen) {
        ThemeSettingsDialog(
            currentMode = themeMode,
            onDismiss = { viewModel.closeThemeDialog() },
            onSelectMode = { mode ->
                viewModel.setThemeMode(mode)
            }
        )
    }
}

@Composable
private fun DashboardBottomBar(
    viewModel: WizViewModel,
    selectedTab: MainTab
) {
    val isBottomNavVisible by viewModel.isBottomNavVisible.collectAsState()

    AnimatedVisibility(
        visible = isBottomNavVisible,
        enter = slideInVertically(
            initialOffsetY = { it },
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioLowBouncy,
                stiffness = Spring.StiffnessLow
            )
        ) + fadeIn(animationSpec = tween(300)),
        exit = slideOutVertically(
            targetOffsetY = { it },
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        ) + fadeOut(animationSpec = tween(250))
    ) {
        WizBottomNav(
            selectedTab = selectedTab,
            onTabSelected = { viewModel.selectTab(it) }
        )
    }
}
