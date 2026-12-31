package com.msd.wiz.wizsulawesiselatan.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.packInts
import androidx.compose.ui.util.unpackInt1
import androidx.compose.ui.util.unpackInt2
import com.msd.wiz.wizsulawesiselatan.data.model.MarcomCampaign
import com.msd.wiz.wizsulawesiselatan.data.model.MarcomContentAsset
import com.msd.wiz.wizsulawesiselatan.data.model.PickupScheduleItem
import com.msd.wiz.wizsulawesiselatan.data.model.ZiscoConsultantProfile
import com.msd.wiz.wizsulawesiselatan.data.model.ZiscoContainerItem
import com.msd.wiz.wizsulawesiselatan.data.model.ZiscoDonaturBinaan
import com.msd.wiz.wizsulawesiselatan.data.model.ZiscoEdukasiAsset
import com.msd.wiz.wizsulawesiselatan.ui.components.LocalBottomNavHeight
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizOrangeAccent
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreen
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.WizViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun MarcomScreen(viewModel: WizViewModel) {
    val campaigns by viewModel.campaignList.collectAsState()
    val isLoadingCampaigns by viewModel.isLoadingCampaigns.collectAsState()
    val assets by viewModel.assetList.collectAsState()

    val ziscoProfile = viewModel.ziscoProfile
    val ziscoDonaturBinaan by viewModel.ziscoDonaturBinaanList.collectAsState()
    val ziscoEdukasiList by viewModel.ziscoEdukasiList.collectAsState()
    val ziscoContainers by viewModel.ziscoContainerList.collectAsState()
    val pickupSchedules by viewModel.pickupScheduleList.collectAsState()
    val isLoadingPickupSchedules by viewModel.isLoadingPickupSchedules.collectAsState()

    var activeTab by remember { mutableStateOf(0) } // 0: ZISCO Hub, 1: Kampanye, 2: Materi Promo, 3: WA Broadcast
    var broadcastText by remember { mutableStateOf("Assalamu'alaikum Warahmatullahi Wabarakatuh.\nBapak/Ibu Donatur WIZ yang dirahmati Allah, berikut laporan penyaluran Zakat & Infak WIZ Sulawesi Selatan bulan ini...") }

    val lazyListState0 = rememberLazyListState()
    val lazyListState1 = rememberLazyListState()
    val lazyListState2 = rememberLazyListState()
    val scrollState3 = rememberScrollState()

    LaunchedEffect(Unit) {
        viewModel.fetchZiscoContainers()
        viewModel.fetchPickupSchedules()
        viewModel.fetchProgramCampaigns()
    }

    LaunchedEffect(activeTab) {
        when (activeTab) {
            0, 1, 2 -> {
                val activeListState = when (activeTab) {
                    0 -> lazyListState0
                    1 -> lazyListState1
                    else -> lazyListState2
                }
                var prevIndex = 0
                var prevOffset = 0
                snapshotFlow {
                    packInts(activeListState.firstVisibleItemIndex, activeListState.firstVisibleItemScrollOffset)
                }.collect { packed ->
                    val index = unpackInt1(packed)
                    val offset = unpackInt2(packed)
                    if (index > prevIndex || (index == prevIndex && offset > prevOffset + 30)) {
                        viewModel.setBottomNavVisible(false)
                    } else if (index < prevIndex || (index == prevIndex && offset < prevOffset - 30) || index == 0) {
                        viewModel.setBottomNavVisible(true)
                    }
                    prevIndex = index
                    prevOffset = offset
                }
            }
            3 -> {
                var prevVal = 0
                snapshotFlow { scrollState3.value }.collect { currentVal ->
                    if (currentVal > prevVal + 24) {
                        viewModel.setBottomNavVisible(false)
                    } else if (currentVal < prevVal - 24 || currentVal <= 10) {
                        viewModel.setBottomNavVisible(true)
                    }
                    prevVal = currentVal
                }
            }
        }
    }

    val currencyFormat = remember { NumberFormat.getCurrencyInstance(Locale("id", "ID")) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Marcom Header Card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(26.dp),
            color = MaterialTheme.colorScheme.primary,
            shadowElevation = 2.dp
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Campaign, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Marketing & Komunikasi Hub", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary, fontSize = 15.sp)
                    }
                    Text("WIZ Sulsel", fontSize = 12.sp, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Estimasi Jangkauan", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f))
                        Text("88.000+ Orang", fontWeight = FontWeight.Black, fontSize = 15.sp, color = MaterialTheme.colorScheme.onPrimary)
                    }

                    Column {
                        Text("Konversi Donasi", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f))
                        Text(currencyFormat.format(352000000.0), fontWeight = FontWeight.Black, fontSize = 15.sp, color = MaterialTheme.colorScheme.secondary)
                    }

                    Column {
                        Text("Muzakki ZISCO", fontSize = 11.sp, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f))
                        Text("${ziscoProfile.jumlahDonaturBinaan} Binaan", fontWeight = FontWeight.Black, fontSize = 15.sp, color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            }
        }

        // Marcom Sub-Tabs with Material Icons inside ScrollableTabRow
        ScrollableTabRow(
            selectedTabIndex = activeTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            edgePadding = 16.dp
        ) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.SupportAgent, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("ZISCO Hub", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Campaign, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("Kampanye", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            )
            Tab(
                selected = activeTab == 2,
                onClick = { activeTab = 2 },
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.FolderOpen, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("Materi Promo", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            )
            Tab(
                selected = activeTab == 3,
                onClick = { activeTab = 3 },
                text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(5.dp))
                        Text("WA Broadcast", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            )
        }

        AnimatedContent(
            targetState = activeTab,
            transitionSpec = {
                fadeIn(animationSpec = tween(220)) + slideInHorizontally(initialOffsetX = { 100 }) togetherWith
                        fadeOut(animationSpec = tween(180)) + slideOutHorizontally(targetOffsetX = { -100 })
            },
            label = "MarcomTabTransition"
        ) { targetTab ->
            when (targetTab) {
                0 -> ZiscoHubContent(
                    profile = ziscoProfile,
                    donaturBinaan = ziscoDonaturBinaan,
                    edukasiList = ziscoEdukasiList,
                    ziscoContainers = ziscoContainers,
                    pickupSchedules = pickupSchedules,
                    isLoadingPickupSchedules = isLoadingPickupSchedules,
                    currencyFormat = currencyFormat,
                    listState = lazyListState0,
                    onShowSnackbar = { viewModel.showSnackbar(it) }
                )
                1 -> CampaignListContent(
                    campaigns = campaigns,
                    isLoading = isLoadingCampaigns,
                    currencyFormat = currencyFormat,
                    listState = lazyListState1
                )
                2 -> AssetListContent(
                    assets = assets,
                    listState = lazyListState2,
                    onDownload = { viewModel.showSnackbar("Mengunduh asset promo '${it.judul}'...") }
                )
                3 -> WaBroadcastContent(
                    messageText = broadcastText,
                    onMessageChange = { broadcastText = it },
                    scrollState = scrollState3,
                    onSendBroadcast = { viewModel.showSnackbar("Broadcast pesan disebar ke 120 Donatur & Muzakki!") }
                )
            }
        }
    }
}

@Composable
private fun ZiscoHubContent(
    profile: ZiscoConsultantProfile,
    donaturBinaan: List<ZiscoDonaturBinaan>,
    edukasiList: List<ZiscoEdukasiAsset>,
    ziscoContainers: List<ZiscoContainerItem>,
    pickupSchedules: List<PickupScheduleItem>,
    isLoadingPickupSchedules: Boolean = false,
    currencyFormat: NumberFormat,
    listState: LazyListState,
    onShowSnackbar: (String) -> Unit
) {
    val context = LocalContext.current
    val bottomNavHeight = LocalBottomNavHeight.current
    var activeZiscoSubTab by remember { mutableStateOf(0) } // 0: Penghimpunan, 1: Edukasi, 2: Pendampingan
    var selectedContainerCategory by remember { mutableStateOf("Semua") }
    var selectedScheduleCategory by remember { mutableStateOf("Semua") }
    var ziscoPenghimpunanViewMode by remember { mutableStateOf(0) } // 0: Kontainer ZISCO, 1: Jadwal Penjemputan

    val fundraisingProgress = (profile.terkumpulFundraising / profile.targetFundraising).coerceIn(0.0, 1.0).toFloat()
    val containerCategories = remember { listOf("Semua", "Kotak Amal", "Pundi Sedekah", "Jatuh Tempo") }
    val scheduleCategories = remember { listOf("Semua", "Jatuh Tempo", "Selesai", "Terjadwal", "Diundur") }
    val overdueCount = remember(ziscoContainers) { ziscoContainers.count { it.isNextPickupOverdue } }
    val overduePickups = remember(pickupSchedules) { pickupSchedules.count { it.displayStatus == "overdue" || it.isOverdue } }
    val filteredContainers = remember(ziscoContainers, selectedContainerCategory) {
        ziscoContainers.filter { item ->
            when (selectedContainerCategory) {
                "Kotak Amal" -> item.containerTypeRaw.equals("kotak_amal", ignoreCase = true)
                "Pundi Sedekah" -> item.containerTypeRaw.equals("pundi", ignoreCase = true)
                "Jatuh Tempo" -> item.isNextPickupOverdue
                else -> true
            }
        }
    }
    val filteredSchedules = remember(pickupSchedules, selectedScheduleCategory) {
        pickupSchedules.filter { item ->
            when (selectedScheduleCategory) {
                "Jatuh Tempo" -> item.displayStatus.equals("overdue", ignoreCase = true) || item.isOverdue
                "Selesai" -> item.status.equals("completed", ignoreCase = true)
                "Terjadwal" -> item.status.equals("scheduled", ignoreCase = true) && !item.isOverdue
                "Diundur" -> item.status.equals("postponed", ignoreCase = true)
                else -> true
            }
        }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = bottomNavHeight + 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // ZISCO Identity & Fundraising Progress Banner
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 0.dp,
                border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondary, modifier = Modifier.size(20.dp))
                                }
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(text = profile.nama, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                                Text(text = "Konsultan ZISCO • ${profile.geraiPenugasan}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = profile.kodeReferral,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(text = "Target Penghimpunan ZISCO Bulan Ini", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(4.dp))

                    LinearProgressIndicator(
                        progress = { fundraisingProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(CircleShape),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Terkumpul: ${currencyFormat.format(profile.terkumpulFundraising)}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(text = "Target: ${currencyFormat.format(profile.targetFundraising)}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        // ZISCO 3 Key Roles Sub-Tab Switcher
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainer, shape = RoundedCornerShape(14.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    onClick = { activeZiscoSubTab = 0 },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    color = if (activeZiscoSubTab == 0) MaterialTheme.colorScheme.primary else Color.Transparent
                ) {
                    Text(
                        text = "1. Penghimpunan",
                        modifier = Modifier.padding(vertical = 8.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (activeZiscoSubTab == 0) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Surface(
                    onClick = { activeZiscoSubTab = 1 },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    color = if (activeZiscoSubTab == 1) MaterialTheme.colorScheme.primary else Color.Transparent
                ) {
                    Text(
                        text = "2. Edukasi ZIS",
                        modifier = Modifier.padding(vertical = 8.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (activeZiscoSubTab == 1) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Surface(
                    onClick = { activeZiscoSubTab = 2 },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    color = if (activeZiscoSubTab == 2) MaterialTheme.colorScheme.primary else Color.Transparent
                ) {
                    Text(
                        text = "3. Pendampingan",
                        modifier = Modifier.padding(vertical = 8.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (activeZiscoSubTab == 2) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Sub-Tab Contents
        if (activeZiscoSubTab == 0) {
            // ROLE 1: Penghimpunan Zakat/Infak & QRIS ZISCO & ZISCO Containers API & Pickup Schedules API
            item {
                Text("Peran 1: Penghimpunan Zakat, Infak & Sedekah", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
            }

            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 0.dp,
                    border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("QRIS Barcode ZISCO Resmi", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                            Icon(Icons.Default.QrCode2, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            modifier = Modifier.size(160.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.QrCode2, contentDescription = "QRIS ZISCO", tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(120.dp))
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Kode Konsultan: ${profile.kodeReferral}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onShowSnackbar("Link Referral '${profile.kodeReferral}' disalin!") },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Salin Link", fontSize = 11.sp)
                            }

                            Button(
                                onClick = { onShowSnackbar("Membagikan QRIS ZISCO '${profile.nama}'...") },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Bagikan QRIS", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // Mode Selector: Kontainer ZISCO vs Jadwal Penjemputan
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerLow, shape = RoundedCornerShape(12.dp))
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        onClick = { ziscoPenghimpunanViewMode = 0 },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        color = if (ziscoPenghimpunanViewMode == 0) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
                    ) {
                        Text(
                            text = "Kontainer ZISCO (${ziscoContainers.size})",
                            modifier = Modifier.padding(vertical = 7.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (ziscoPenghimpunanViewMode == 0) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Surface(
                        onClick = { ziscoPenghimpunanViewMode = 1 },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        color = if (ziscoPenghimpunanViewMode == 1) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
                    ) {
                        Text(
                            text = "Jadwal Penjemputan (${pickupSchedules.size})",
                            modifier = Modifier.padding(vertical = 7.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (ziscoPenghimpunanViewMode == 1) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            if (ziscoPenghimpunanViewMode == 0) {
                // VIEW MODE 0: KONTAINER ZISCO (KOTAK AMAL & PUNDI SEDEKAH)
                item {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Daftar Kontainer ZISCO",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            if (overdueCount > 0) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.errorContainer
                                ) {
                                    Text(
                                        text = "$overdueCount Jatuh Tempo",
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            containerCategories.forEach { cat ->
                                FilterChip(
                                    selected = selectedContainerCategory == cat,
                                    onClick = { selectedContainerCategory = cat },
                                    label = { Text(cat, fontSize = 11.sp, fontWeight = if (selectedContainerCategory == cat) FontWeight.Bold else FontWeight.Medium) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    )
                                )
                            }
                        }
                    }
                }

                if (filteredContainers.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                            Text("Belum ada data kontainer ZISCO untuk kategori ini.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                        }
                    }
                }

                items(
                    items = filteredContainers,
                    key = { it.id },
                    contentType = { "zisco_container" }
                ) { container ->
                    ZiscoContainerCard(
                        container = container,
                        currencyFormat = currencyFormat,
                        onContactDonatur = {
                            val waUri = Uri.parse("https://api.whatsapp.com/send?phone=&text=Assalamu'alaikum%20${Uri.encode(container.donaturName)},%20berikut%20informasi%20penjemputan%20${Uri.encode(container.containerType)}%20(${container.code})%20WIZ...")
                            try {
                                context.startActivity(Intent(Intent.ACTION_VIEW, waUri))
                            } catch (e: Exception) {
                                onShowSnackbar("Menghubungi Donatur '${container.donaturName}' via WhatsApp...")
                            }
                        }
                    )
                }
            } else {
                // VIEW MODE 1: JADWAL PENJEMPUTAN ZISCO API (12 SCHEDULES)
                item {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Daftar Jadwal Penjemputan ZISCO",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            if (overduePickups > 0) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.errorContainer
                                ) {
                                    Text(
                                        text = "$overduePickups Overdue",
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        AnimatedVisibility(
                            visible = isLoadingPickupSchedules,
                            enter = fadeIn(tween(200)) + expandVertically(),
                            exit = fadeOut(tween(200)) + shrinkVertically()
                        ) {
                            LinearProgressIndicator(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            scheduleCategories.forEach { cat ->
                                FilterChip(
                                    selected = selectedScheduleCategory == cat,
                                    onClick = { selectedScheduleCategory = cat },
                                    label = { Text(cat, fontSize = 11.sp, fontWeight = if (selectedScheduleCategory == cat) FontWeight.Bold else FontWeight.Medium) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    )
                                )
                            }
                        }
                    }
                }

                if (filteredSchedules.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                            Text("Belum ada jadwal penjemputan untuk kategori ini.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                        }
                    }
                }

                items(
                    items = filteredSchedules,
                    key = { it.id },
                    contentType = { "pickup_schedule" }
                ) { schedule ->
                    Box(modifier = Modifier.animateItem()) {
                        PickupScheduleCardItem(
                            schedule = schedule,
                            currencyFormat = currencyFormat,
                            onContactDonatur = {
                                val waUri = Uri.parse("https://api.whatsapp.com/send?phone=&text=Assalamu'alaikum%20${Uri.encode(schedule.donaturName)},%20konfirmasi%20jadwal%20penjemputan%20${Uri.encode(schedule.containerType)}%20(${schedule.containerCode})%20pada%20${Uri.encode(schedule.scheduledDateFormatted)}...")
                                try {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, waUri))
                                } catch (e: Exception) {
                                    onShowSnackbar("Menghubungi Donatur '${schedule.donaturName}' via WhatsApp...")
                                }
                            }
                        )
                    }
                }
            }
        } else if (activeZiscoSubTab == 1) {
            // ROLE 2: Edukasi & Penyadaran ZIS
            item {
                Text("Peran 2: Edukasi & Penyadaran Masyarakat", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
            }

            if (edukasiList.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("Belum ada materi edukasi ZIS.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                    }
                }
            }

            items(
                items = edukasiList,
                key = { it.id },
                contentType = { "zisco_edukasi" }
            ) { edu ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 0.dp,
                    border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(edu.kualifikasiTarget, modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            }

                            Text(edu.tipeMedia, fontSize = 10.sp, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(edu.judul, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)
                        Text(edu.ringkasanNaskah, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = {
                                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                    putExtra(Intent.EXTRA_TEXT, "${edu.ringkasanNaskah}\n\nSelengkapnya: ${edu.fileUrl}")
                                    type = "text/plain"
                                }
                                try {
                                    context.startActivity(Intent.createChooser(sendIntent, "Bagikan Materi Edukasi ZISCO"))
                                } catch (e: Exception) {
                                    onShowSnackbar("Materi Edukasi ZISCO disalin!")
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Bagikan Edukasi Ke Donatur / Instansi", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        } else if (activeZiscoSubTab == 2) {
            // ROLE 3: Pendampingan Donatur & CRM
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Peran 3: Pendampingan Donatur Binaan", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                    Text("Total: ${donaturBinaan.size} Donatur", fontSize = 11.sp, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                }
            }

            items(
                items = donaturBinaan,
                key = { it.id },
                contentType = { "zisco_donatur_binaan" }
            ) { donatur ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 0.dp,
                    border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(donatur.namaDonatur, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                                Text("Kategori: ${donatur.kategori} • ${donatur.lokasi}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (donatur.statusDonasiBulanIni == "Sudah Menunaikan") MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (donatur.statusDonasiBulanIni == "Sudah Menunaikan") Icons.Default.CheckCircle else Icons.Default.HourglassTop,
                                        contentDescription = null,
                                        tint = if (donatur.statusDonasiBulanIni == "Sudah Menunaikan") MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(
                                        text = donatur.statusDonasiBulanIni,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (donatur.statusDonasiBulanIni == "Sudah Menunaikan") MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "Rutin: ${currencyFormat.format(donatur.nominalRutin)}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)

                            Button(
                                onClick = {
                                    val waUri = Uri.parse("https://api.whatsapp.com/send?phone=${donatur.nomorHp}&text=Assalamu'alaikum%20${donatur.namaDonatur},%20semoga%20sehat%20selalu.%20Berikut%20laporan%20penyaluran%20program%20WIZ...")
                                    val intent = Intent(Intent.ACTION_VIEW, waUri)
                                    try {
                                        context.startActivity(intent)
                                    } catch (e: Exception) {
                                        onShowSnackbar("Menghubungi Donatur Binaan ${donatur.namaDonatur}...")
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Icon(Icons.Default.Message, contentDescription = null, modifier = Modifier.size(12.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Sapa & Kirim Laporan WA", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PickupScheduleCardItem(
    schedule: PickupScheduleItem,
    currencyFormat: NumberFormat,
    onContactDonatur: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Top Row: Display Status Badge + Scheduled Date + Origin Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val isOverdue = schedule.displayStatus.equals("overdue", ignoreCase = true) || schedule.isOverdue
                    val statusText = when {
                        schedule.status.equals("completed", ignoreCase = true) -> "SELESAI"
                        isOverdue -> "JATUH TEMPO"
                        schedule.status.equals("postponed", ignoreCase = true) -> "DIUNDUR"
                        else -> "TERJADWAL"
                    }

                    val statusBg: Color
                    val statusFg: Color
                    when {
                        schedule.status.equals("completed", ignoreCase = true) -> {
                            statusBg = WizPrimaryGreen.copy(alpha = 0.12f)
                            statusFg = WizPrimaryGreen
                        }
                        isOverdue -> {
                            statusBg = MaterialTheme.colorScheme.errorContainer
                            statusFg = MaterialTheme.colorScheme.onErrorContainer
                        }
                        schedule.status.equals("postponed", ignoreCase = true) -> {
                            statusBg = MaterialTheme.colorScheme.secondaryContainer
                            statusFg = MaterialTheme.colorScheme.onSecondaryContainer
                        }
                        else -> {
                            statusBg = MaterialTheme.colorScheme.primaryContainer
                            statusFg = MaterialTheme.colorScheme.onPrimaryContainer
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = statusBg
                    ) {
                        Text(
                            text = statusText,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusFg
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        modifier = Modifier.size(12.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = schedule.scheduledDateFormatted,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                ) {
                    Text(
                        text = if (schedule.origin == "auto") "Otomatis" else "Manual",
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Donatur Name & Container Code
            Text(
                text = schedule.donaturName,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "${schedule.containerType} (${schedule.containerCode})",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = WizOrangeAccent
                )
                if (schedule.donaturCode.isNotBlank()) {
                    Text(
                        text = " • ${schedule.donaturCode}",
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Gerai & Amil
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Business,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Gerai WIZ: ${schedule.geraiName}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Amil Penugas: ${schedule.amilFullName}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Postponed Reason / Completed Info
            if (schedule.status.equals("postponed", ignoreCase = true) && !schedule.postponedReason.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Alasan Diundur: ${schedule.postponedReason}",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            if (schedule.status.equals("completed", ignoreCase = true)) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Selesai: ${schedule.completedAtFormatted ?: "-"}",
                        fontSize = 10.sp,
                        color = WizPrimaryGreen,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Terkumpul: ${schedule.collectedAmountFormatted ?: "Rp. 0,-"}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))

            Spacer(modifier = Modifier.height(8.dp))

            // Bottom Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Dibuat: ${schedule.createdAtFormatted}",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Button(
                    onClick = onContactDonatur,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Icon(Icons.Default.Message, contentDescription = null, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (schedule.status.equals("completed", ignoreCase = true)) "Laporan WA" else "Konfirmasi WA", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            if (schedule.displayStatus.equals("overdue", ignoreCase = true) || schedule.isOverdue) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "OVERDUE: Jadwal Penjemputan Melewati Tanggal Terjadwal!",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ZiscoContainerCard(
    container: ZiscoContainerItem,
    currencyFormat: NumberFormat,
    onContactDonatur: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Top Row: Code, Type Badge, Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (container.containerTypeRaw.contains("kotak")) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = container.containerType,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (container.containerTypeRaw.contains("kotak")) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = container.code,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (container.status.equals("active", ignoreCase = true)) WizPrimaryGreen.copy(alpha = 0.12f) else MaterialTheme.colorScheme.errorContainer
                ) {
                    Text(
                        text = if (container.status.equals("active", ignoreCase = true)) "AKTIF" else "DITARIK",
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (container.status.equals("active", ignoreCase = true)) WizPrimaryGreen else MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Donatur Name & Code
            Text(
                text = container.donaturName,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (container.donaturCode.isNotBlank()) {
                Text(
                    text = "Kode Donatur: ${container.donaturCode}",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Location & Gerai Details
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Lokasi Penempatan: ${container.locationNote}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Business,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Gerai Penugasan: ${container.geraiName}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(13.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Amil Penanggung Jawab: ${container.preferredAmilName}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (container.statusNote != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Catatan Status: ${container.statusNote}",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))

            Spacer(modifier = Modifier.height(8.dp))

            // Bottom Info & Action
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Total Terkumpul: ${container.totalCollectedFormatted}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Jadwal Penjemputan: ${container.nextPickupDateFormatted}",
                        fontSize = 10.sp,
                        color = if (container.isNextPickupOverdue) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = if (container.isNextPickupOverdue) FontWeight.Bold else FontWeight.Normal
                    )
                }

                Button(
                    onClick = onContactDonatur,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Icon(Icons.Default.Message, contentDescription = null, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Jemput ZISCO WA", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                }
            }

            if (container.isNextPickupOverdue) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "PERHATIAN: Penjemputan ZISCO Sudah Jatuh Tempo!",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CampaignListContent(
    campaigns: List<MarcomCampaign>,
    isLoading: Boolean = false,
    currencyFormat: NumberFormat,
    listState: LazyListState
) {
    val bottomNavHeight = LocalBottomNavHeight.current
    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = bottomNavHeight + 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AnimatedVisibility(
                visible = isLoading,
                enter = fadeIn(tween(200)) + expandVertically(),
                exit = fadeOut(tween(200)) + shrinkVertically()
            ) {
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            }
        }

        if (campaigns.isEmpty() && !isLoading) {
            item {
                Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                    Text("Belum ada kampanye aktif.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                }
            }
        }

        items(
            items = campaigns,
            key = { it.id },
            contentType = { "campaign" }
        ) { cmp ->
            Surface(
                modifier = Modifier.fillMaxWidth().animateItem(),
                shape = RoundedCornerShape(24.dp),
                shadowElevation = 0.dp,
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = cmp.judul,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f).padding(end = 8.dp)
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = cmp.status,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = cmp.description ?: "Kanal: ${cmp.targetPlatform}",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CalendarToday, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            val periode = if (!cmp.tanggalSelesai.isNullOrBlank()) {
                                "${cmp.tanggalMulai} – ${cmp.tanggalSelesai}"
                            } else {
                                cmp.tanggalMulai
                            }
                            Text(text = periode, fontSize = 11.sp, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.TrendingUp, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = cmp.targetAmountFormatted ?: currencyFormat.format(cmp.konversiDonasi),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AssetListContent(
    assets: List<MarcomContentAsset>,
    listState: LazyListState,
    onDownload: (MarcomContentAsset) -> Unit
) {
    val bottomNavHeight = LocalBottomNavHeight.current
    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = bottomNavHeight + 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (assets.isEmpty()) {
            item {
                Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                    Text("Belum ada asset media promo.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                }
            }
        }

        items(
            items = assets,
            key = { it.id },
            contentType = { "asset" }
        ) { asset ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                shadowElevation = 0.dp,
                color = MaterialTheme.colorScheme.surface,
                border = androidx.compose.foundation.BorderStroke(0.6.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = asset.judul, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                        Text(text = "${asset.tipe} • ${asset.fileFormat} (${asset.ukuranFile})", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }

                    IconButton(onClick = { onDownload(asset) }) {
                        Icon(Icons.Default.Download, contentDescription = "Download", tint = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}

@Composable
private fun WaBroadcastContent(
    messageText: String,
    onMessageChange: (String) -> Unit,
    scrollState: androidx.compose.foundation.ScrollState,
    onSendBroadcast: () -> Unit
) {
    val bottomNavHeight = LocalBottomNavHeight.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = bottomNavHeight + 16.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Message, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = "Fitur Simulasi WhatsApp Broadcast Donatur & Muzakki WIZ Sulsel", fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = messageText,
            onValueChange = onMessageChange,
            label = { Text("Pesan Broadcast Amil") },
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                focusedLabelColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onSendBroadcast,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Kirim Broadcast WA Ke All Donatur", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}
