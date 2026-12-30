package com.msd.wiz.wizsulawesiselatan.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.VolunteerActivism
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
import com.msd.wiz.wizsulawesiselatan.data.model.MarcomCampaign
import com.msd.wiz.wizsulawesiselatan.data.model.MarcomContentAsset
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
    val assets by viewModel.assetList.collectAsState()

    val ziscoProfile = viewModel.ziscoProfile
    val ziscoDonaturBinaan by viewModel.ziscoDonaturBinaanList.collectAsState()
    val ziscoEdukasiList by viewModel.ziscoEdukasiList.collectAsState()
    val ziscoContainers by viewModel.ziscoContainerList.collectAsState()

    var activeTab by remember { mutableStateOf(0) } // 0: ZISCO Hub, 1: Kampanye, 2: Materi Promo, 3: WA Broadcast
    var broadcastText by remember { mutableStateOf("Assalamu'alaikum Warahmatullahi Wabarakatuh.\nBapak/Ibu Donatur WIZ yang dirahmati Allah, berikut laporan penyaluran Zakat & Infak WIZ Sulawesi Selatan bulan ini...") }

    val lazyListState0 = rememberLazyListState()
    val lazyListState1 = rememberLazyListState()
    val lazyListState2 = rememberLazyListState()
    val scrollState3 = rememberScrollState()

    LaunchedEffect(Unit) {
        viewModel.fetchZiscoContainers()
    }

    LaunchedEffect(lazyListState0) {
        var prevIndex = 0
        var prevOffset = 0
        snapshotFlow { Pair(lazyListState0.firstVisibleItemIndex, lazyListState0.firstVisibleItemScrollOffset) }
            .collect { statePair ->
                val index = statePair.first
                val offset = statePair.second
                if (index > prevIndex || (index == prevIndex && offset > prevOffset + 30)) {
                    viewModel.setBottomNavVisible(false)
                } else if (index < prevIndex || (index == prevIndex && offset < prevOffset - 30) || index == 0) {
                    viewModel.setBottomNavVisible(true)
                }
                prevIndex = index
                prevOffset = offset
            }
    }

    LaunchedEffect(lazyListState1) {
        var prevIndex = 0
        var prevOffset = 0
        snapshotFlow { Pair(lazyListState1.firstVisibleItemIndex, lazyListState1.firstVisibleItemScrollOffset) }
            .collect { statePair ->
                val index = statePair.first
                val offset = statePair.second
                if (index > prevIndex || (index == prevIndex && offset > prevOffset + 30)) {
                    viewModel.setBottomNavVisible(false)
                } else if (index < prevIndex || (index == prevIndex && offset < prevOffset - 30) || index == 0) {
                    viewModel.setBottomNavVisible(true)
                }
                prevIndex = index
                prevOffset = offset
            }
    }

    LaunchedEffect(lazyListState2) {
        var prevIndex = 0
        var prevOffset = 0
        snapshotFlow { Pair(lazyListState2.firstVisibleItemIndex, lazyListState2.firstVisibleItemScrollOffset) }
            .collect { statePair ->
                val index = statePair.first
                val offset = statePair.second
                if (index > prevIndex || (index == prevIndex && offset > prevOffset + 30)) {
                    viewModel.setBottomNavVisible(false)
                } else if (index < prevIndex || (index == prevIndex && offset < prevOffset - 30) || index == 0) {
                    viewModel.setBottomNavVisible(true)
                }
                prevIndex = index
                prevOffset = offset
            }
    }

    LaunchedEffect(scrollState3) {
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

    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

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
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.primary,
            shadowElevation = 6.dp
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
                    currencyFormat = currencyFormat,
                    listState = lazyListState0,
                    onShowSnackbar = { viewModel.showSnackbar(it) }
                )
                1 -> CampaignListContent(
                    campaigns = campaigns,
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
    currencyFormat: NumberFormat,
    listState: LazyListState,
    onShowSnackbar: (String) -> Unit
) {
    val context = LocalContext.current
    val bottomNavHeight = LocalBottomNavHeight.current
    var activeZiscoSubTab by remember { mutableStateOf(0) } // 0: Penghimpunan, 1: Edukasi, 2: Pendampingan
    var selectedContainerCategory by remember { mutableStateOf("Semua") }

    val fundraisingProgress = (profile.terkumpulFundraising / profile.targetFundraising).coerceIn(0.0, 1.0).toFloat()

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
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 4.dp,
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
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
            // ROLE 1: Penghimpunan Zakat/Infak & QRIS ZISCO & ZISCO Containers API
            item {
                Text("Peran 1: Penghimpunan Zakat, Infak & Sedekah", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
            }

            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 3.dp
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

            // ZISCO Containers List Header & Filter Chips
            item {
                Column(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Kontainer ZISCO (${ziscoContainers.size} Unit)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        val overdueCount = ziscoContainers.count { it.isNextPickupOverdue }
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

                    Spacer(modifier = Modifier.height(8.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val categories = listOf("Semua", "Kotak Amal", "Pundi Sedekah", "Jatuh Tempo")
                        items(categories) { cat ->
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

            val filteredContainers = ziscoContainers.filter { item ->
                when (selectedContainerCategory) {
                    "Kotak Amal" -> item.containerTypeRaw.equals("kotak_amal", ignoreCase = true)
                    "Pundi Sedekah" -> item.containerTypeRaw.equals("pundi", ignoreCase = true)
                    "Jatuh Tempo" -> item.isNextPickupOverdue
                    else -> true
                }
            }

            if (filteredContainers.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                        Text("Belum ada data kontainer ZISCO untuk kategori ini.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                    }
                }
            }

            items(filteredContainers, key = { it.id }) { container ->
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

            items(edukasiList, key = { it.id }) { edu ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 3.dp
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

            items(donaturBinaan, key = { it.id }) { donatur ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 3.dp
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
private fun ZiscoContainerCard(
    container: ZiscoContainerItem,
    currencyFormat: NumberFormat,
    onContactDonatur: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 3.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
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
            Text(
                text = "📍 Lokasi Penempatan: ${container.locationNote}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "🏢 Gerai Penugasan: ${container.geraiName}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "👤 Amil Penanggung Jawab: ${container.preferredAmilName}",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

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
                    Text(
                        text = "⚠️ PERHATIAN: Penjemputan ZISCO Sudah Jatuh Tempo!",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun CampaignListContent(
    campaigns: List<MarcomCampaign>,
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
        if (campaigns.isEmpty()) {
            item {
                Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                    Text("Belum ada kampanye aktif.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                }
            }
        }

        items(campaigns, key = { it.id }) { cmp ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                shadowElevation = 3.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = cmp.judul, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurface)
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(text = cmp.status, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Kanal: ${cmp.targetPlatform}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Group, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "${cmp.estimasiJangkauan} Jangkauan", fontSize = 11.sp, fontWeight = FontWeight.Medium)
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.TrendingUp, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = currencyFormat.format(cmp.konversiDonasi), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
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

        items(assets, key = { it.id }) { asset ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                shadowElevation = 3.dp,
                color = MaterialTheme.colorScheme.surface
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
