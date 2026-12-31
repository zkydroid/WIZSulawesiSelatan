package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.msd.wiz.wizsulawesiselatan.ui.components.LocalBottomNavHeight
import com.msd.wiz.wizsulawesiselatan.ui.components.WizBottomNav
import com.msd.wiz.wizsulawesiselatan.ui.components.WizTopBar
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.MainTab
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.WizViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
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
    val density = LocalDensity.current

    // One UI collapsible large header scroll behavior
    val topAppBarState = rememberTopAppBarState()
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior(topAppBarState)

    // Smoothly re-expand header when switching main tabs so each tab greets cleanly
    LaunchedEffect(selectedTab) {
        val startOffset = topAppBarState.heightOffset
        if (startOffset != 0f) {
            animate(
                initialValue = startOffset,
                targetValue = 0f,
                animationSpec = tween(durationMillis = 260, easing = FastOutSlowInEasing)
            ) { value, _ ->
                topAppBarState.heightOffset = value
            }
        }
        topAppBarState.contentOffset = 0f
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            scope.launch {
                snackbarHostState.showSnackbar(msg)
                viewModel.clearSnackbar()
            }
        }
    }

    // Dynamically measured height of the floating bottom nav
    var bottomNavHeight by remember { mutableStateOf(96.dp) }

    val screenTitle = when (selectedTab) {
        MainTab.DATA_AMIL -> "Data Amil WIZ"
        MainTab.PROGRAM -> "Program Penyaluran"
        MainTab.MARCOM -> "Marketing & Komunikasi"
        MainTab.PROFIL -> "Profil Amil"
    }

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            WizTopBar(
                title = screenTitle,
                subtitle = "WIZ Sulawesi Selatan",
                scrollBehavior = scrollBehavior,
                onNotificationClick = {
                    viewModel.showSnackbar("3 Notifikasi baru: Penyaluran Bantuan & Kuitansi terverifikasi.")
                }
            )
        },
        bottomBar = {
            DashboardBottomBar(
                viewModel = viewModel,
                selectedTab = selectedTab,
                modifier = Modifier.onSizeChanged { size ->
                    if (size.height > 0) {
                        bottomNavHeight = with(density) { size.height.toDp() }
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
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
                        val slideOffset = 90
                        if (forward) {
                            (slideInHorizontally(
                                initialOffsetX = { slideOffset },
                                animationSpec = tween(260, easing = FastOutSlowInEasing)
                            ) + fadeIn(animationSpec = tween(260))) togetherWith
                                    (slideOutHorizontally(
                                        targetOffsetX = { -slideOffset },
                                        animationSpec = tween(180, easing = FastOutSlowInEasing)
                                    ) + fadeOut(animationSpec = tween(180)))
                        } else {
                            (slideInHorizontally(
                                initialOffsetX = { -slideOffset },
                                animationSpec = tween(260, easing = FastOutSlowInEasing)
                            ) + fadeIn(animationSpec = tween(260))) togetherWith
                                    (slideOutHorizontally(
                                        targetOffsetX = { slideOffset },
                                        animationSpec = tween(180, easing = FastOutSlowInEasing)
                                    ) + fadeOut(animationSpec = tween(180)))
                        }
                    },
                    label = "OneUiMainDashboardTabTransition"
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
    selectedTab: MainTab,
    modifier: Modifier = Modifier
) {
    val isBottomNavVisible by viewModel.isBottomNavVisible.collectAsState()

    AnimatedVisibility(
        visible = isBottomNavVisible,
        modifier = modifier,
        enter = slideInVertically(
            initialOffsetY = { it },
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        ) + fadeIn(animationSpec = tween(220)),
        exit = slideOutVertically(
            targetOffsetY = { it },
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        ) + fadeOut(animationSpec = tween(180))
    ) {
        WizBottomNav(
            selectedTab = selectedTab,
            onTabSelected = { viewModel.selectTab(it) }
        )
    }
}
