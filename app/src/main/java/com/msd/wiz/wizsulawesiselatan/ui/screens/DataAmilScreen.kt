package com.msd.wiz.wizsulawesiselatan.ui.screens

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.*
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.packInts
import androidx.compose.ui.util.unpackInt1
import androidx.compose.ui.util.unpackInt2
import androidx.compose.ui.window.DialogProperties
import com.msd.wiz.wizsulawesiselatan.data.model.DAFTAR_GERAI_SULSEL
import com.msd.wiz.wizsulawesiselatan.data.model.Donatur
import com.msd.wiz.wizsulawesiselatan.data.model.Mustahik
import com.msd.wiz.wizsulawesiselatan.data.model.Muzakki
import androidx.compose.foundation.lazy.itemsIndexed
import com.msd.wiz.wizsulawesiselatan.ui.components.LocalBottomNavHeight
import com.msd.wiz.wizsulawesiselatan.ui.components.wizSmoothItemEntrance
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.AmilSubTab
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.WizViewModel
import java.text.NumberFormat
import com.msd.wiz.wizsulawesiselatan.data.model.UserRole
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DataAmilScreen(viewModel: WizViewModel) {
    val selectedSubTab by viewModel.selectedAmilSubTab.collectAsState()
    val selectedGeraiFilter by viewModel.selectedGeraiFilter.collectAsState()

    val donaturList by viewModel.filteredDonaturList.collectAsState()
    val donaturSearch by viewModel.donaturSearchQuery.collectAsState()
    val donaturCategory by viewModel.donaturCategoryFilter.collectAsState()
    val donaturTypes by viewModel.donaturTypeList.collectAsState()

    val muzakkiList by viewModel.filteredMuzakkiList.collectAsState()
    val muzakkiSearch by viewModel.muzakkiSearchQuery.collectAsState()
    val muzakkiType by viewModel.muzakkiTypeFilter.collectAsState()

    val mustahikList by viewModel.filteredMustahikList.collectAsState()
    val mustahikSearch by viewModel.mustahikSearchQuery.collectAsState()
    val mustahikAsnaf by viewModel.mustahikAsnafFilter.collectAsState()
    val asnafCategories by viewModel.asnafCategoryList.collectAsState()

    val isAddEditDonaturOpen by viewModel.isAddEditDonaturDialogOpen.collectAsState()
    val isAddMuzakkiOpen by viewModel.isAddMuzakkiDialogOpen.collectAsState()
    val isAddMustahikOpen by viewModel.isAddMustahikDialogOpen.collectAsState()
    val isZakatCalcOpen by viewModel.isZakatCalculatorOpen.collectAsState()
    val editingDonatur by viewModel.editingDonatur.collectAsState()
    val deletingDonaturId by viewModel.deletingDonaturId.collectAsState()

    val selectedMuzakkiDetail by viewModel.selectedMuzakkiDetail.collectAsState()
    val selectedMustahikDetail by viewModel.selectedMustahikDetail.collectAsState()

    var isGeraiDropdownExpanded by remember { mutableStateOf(false) }
    val bottomNavHeight = LocalBottomNavHeight.current

    val context = LocalContext.current
    val currencyFormat = remember { NumberFormat.getCurrencyInstance(Locale("id", "ID")) }
    val allGeraiOptions = remember { listOf("Semua 21 Gerai Sulsel") + DAFTAR_GERAI_SULSEL }

    val amilProfile by viewModel.amilProfile.collectAsState()
    val isPusatExecutive = amilProfile?.role == UserRole.KETUA_PUSAT

    val lazyListState = rememberLazyListState()

    LaunchedEffect(lazyListState) {
        var prevIndex = 0
        var prevOffset = 0
        snapshotFlow {
            packInts(lazyListState.firstVisibleItemIndex, lazyListState.firstVisibleItemScrollOffset)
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

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            state = lazyListState,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(bottom = 92.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header Bar Filter Gerai WIZ (21 Gerai di Sulsel)
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.HomeWork, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Wilayah Gerai:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        if (isPusatExecutive) {
                            Box {
                                FilterChip(
                                    selected = true,
                                    onClick = { isGeraiDropdownExpanded = true },
                                    label = { Text(selectedGeraiFilter, fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                    leadingIcon = { Icon(Icons.Default.FilterList, contentDescription = null, modifier = Modifier.size(14.dp)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                                    )
                                )

                                DropdownMenu(
                                    expanded = isGeraiDropdownExpanded,
                                    onDismissRequest = { isGeraiDropdownExpanded = false }
                                ) {
                                    allGeraiOptions.forEach { gerai ->
                                        DropdownMenuItem(
                                            text = { Text(gerai, fontSize = 12.sp, fontWeight = if (gerai == selectedGeraiFilter) FontWeight.Bold else FontWeight.Normal) },
                                            onClick = {
                                                viewModel.setSelectedGeraiFilter(gerai)
                                                isGeraiDropdownExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        } else {
                            // Fixed Static Label for Non-Executive Amil (Locked to Gerai)
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.secondary
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Lock,
                                        contentDescription = "Terkunci",
                                        tint = MaterialTheme.colorScheme.onSecondary,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = amilProfile?.geraiWiz ?: "WIZ Sulawesi Selatan",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Stats Header
            item {
                DataAmilStatsHeader(
                    totalDonatur = donaturList.size,
                    totalMuzakki = muzakkiList.size,
                    totalMustahik = mustahikList.size,
                    onOpenCalculator = { viewModel.openZakatCalculator() }
                )
            }

            // Sub-Tab Switcher (Donatur, Muzakki, Mustahik) - NON-SCROLLABLE SIDE-BY-SIDE EQUAL LAYOUT
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 2.dp)
                        .background(
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            shape = RoundedCornerShape(14.dp)
                        )
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    AmilSubTabItem(
                        title = "Donatur",
                        icon = Icons.Default.Group,
                        isSelected = selectedSubTab == AmilSubTab.DONATUR,
                        modifier = Modifier.weight(1f),
                        onClick = { viewModel.selectAmilSubTab(AmilSubTab.DONATUR) }
                    )

                    AmilSubTabItem(
                        title = "Muzakki",
                        icon = Icons.Default.ReceiptLong,
                        isSelected = selectedSubTab == AmilSubTab.MUZAKKI,
                        modifier = Modifier.weight(1f),
                        onClick = { viewModel.selectAmilSubTab(AmilSubTab.MUZAKKI) }
                    )

                    AmilSubTabItem(
                        title = "Mustahik",
                        icon = Icons.Default.VolunteerActivism,
                        isSelected = selectedSubTab == AmilSubTab.MUSTAHIK,
                        modifier = Modifier.weight(1f),
                        onClick = { viewModel.selectAmilSubTab(AmilSubTab.MUSTAHIK) }
                    )
                }
            }

            // Search and Category Filter Section
            item {
                when (selectedSubTab) {
                    AmilSubTab.DONATUR -> SearchAndFilterBar(
                        query = donaturSearch,
                        placeholder = "Cari Donatur / Telepon / Email...",
                        categories = donaturTypes,
                        selectedCategory = donaturCategory,
                        onQueryChange = { viewModel.setDonaturSearchQuery(it) },
                        onCategorySelect = { viewModel.setDonaturCategoryFilter(it) }
                    )

                    AmilSubTab.MUZAKKI -> SearchAndFilterBar(
                        query = muzakkiSearch,
                        placeholder = "Cari Muzakki / Kuitansi / NIK...",
                        categories = listOf("Semua", "Zakat Maal", "Zakat Profesi", "Infak/Sedekah"),
                        selectedCategory = muzakkiType,
                        onQueryChange = { viewModel.setMuzakkiSearchQuery(it) },
                        onCategorySelect = { viewModel.setMuzakkiTypeFilter(it) }
                    )

                    AmilSubTab.MUSTAHIK -> SearchAndFilterBar(
                        query = mustahikSearch,
                        placeholder = "Cari Mustahik / Kota / Alamat...",
                        categories = asnafCategories,
                        selectedCategory = mustahikAsnaf,
                        onQueryChange = { viewModel.setMustahikSearchQuery(it) },
                        onCategorySelect = { viewModel.setMustahikAsnafFilter(it) }
                    )
                }
            }

            // Card Items Listing
            when (selectedSubTab) {
                AmilSubTab.DONATUR -> {
                    if (donaturList.isEmpty()) {
                        item {
                            Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                                Text("Belum ada data donatur untuk wilayah/filter ini.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                            }
                        }
                    }
                    itemsIndexed(
                        items = donaturList,
                        key = { _, it -> it.id },
                        contentType = { _, _ -> "donatur" }
                    ) { index, donatur ->
                        Box(
                            modifier = Modifier
                                .animateItem()
                                .wizSmoothItemEntrance(index = index)
                        ) {
                            DonaturCard(
                                context = context,
                                donatur = donatur,
                                currencyFormat = currencyFormat,
                                onEdit = { viewModel.openEditDonaturDialog(donatur) },
                                onDelete = { viewModel.confirmDeleteDonatur(donatur.id) },
                                onContact = { viewModel.showSnackbar("Menghubungi Donatur ${donatur.nama} via WhatsApp...") }
                            )
                        }
                    }
                }

                AmilSubTab.MUZAKKI -> {
                    if (muzakkiList.isEmpty()) {
                        item {
                            Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                                Text("Belum ada data muzakki untuk wilayah/filter ini.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                            }
                        }
                    }
                    itemsIndexed(
                        items = muzakkiList,
                        key = { _, it -> it.id },
                        contentType = { _, _ -> "muzakki" }
                    ) { index, mzk ->
                        Box(
                            modifier = Modifier
                                .animateItem()
                                .wizSmoothItemEntrance(index = index)
                        ) {
                            MuzakkiCard(
                                context = context,
                                muzakki = mzk,
                                currencyFormat = currencyFormat,
                                onClick = { viewModel.openMuzakkiDetail(mzk) }
                            )
                        }
                    }
                }

                AmilSubTab.MUSTAHIK -> {
                    if (mustahikList.isEmpty()) {
                        item {
                            Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                                Text("Belum ada data mustahik untuk wilayah/filter ini.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                            }
                        }
                    }
                    itemsIndexed(
                        items = mustahikList,
                        key = { _, it -> it.id },
                        contentType = { _, _ -> "mustahik" }
                    ) { index, mst ->
                        Box(
                            modifier = Modifier
                                .animateItem()
                                .wizSmoothItemEntrance(index = index)
                        ) {
                            MustahikCard(
                                context = context,
                                mustahik = mst,
                                currencyFormat = currencyFormat,
                                onClick = { viewModel.openMustahikDetail(mst) }
                            )
                        }
                    }
                }
            }
        }

        // Scoped FAB avoids recomposing the entire LazyColumn when bottom nav visibility toggles
        // and defers translation to the GPU graphics layer phase.
        DataAmilFab(
            viewModel = viewModel,
            selectedSubTab = selectedSubTab,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 16.dp, bottom = 20.dp)
        )
    }

    // Dialogs & Sheets
    if (isAddEditDonaturOpen) {
        AddEditDonaturDialog(
            donatur = editingDonatur,
            onDismiss = { viewModel.closeAddEditDonaturDialog() },
            onSave = { viewModel.saveDonatur(it) }
        )
    }

    if (isAddMuzakkiOpen) {
        AddMuzakkiDialog(
            onDismiss = { viewModel.closeAddMuzakkiDialog() },
            onSave = { viewModel.saveMuzakki(it) }
        )
    }

    if (isAddMustahikOpen) {
        AddMustahikDialog(
            onDismiss = { viewModel.closeAddMustahikDialog() },
            onSave = { viewModel.saveMustahik(it) }
        )
    }

    if (isZakatCalcOpen) {
        ZakatCalculatorDialog(
            onDismiss = { viewModel.closeZakatCalculator() },
            onProceedToPay = { nominal, jenis ->
                viewModel.proceedFromCalculatorToPay(nominal, jenis)
            }
        )
    }

    if (deletingDonaturId != null) {
        AlertDialog(
            onDismissRequest = {},
            properties = DialogProperties(dismissOnClickOutside = false, dismissOnBackPress = false),
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Hapus Data Donatur?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error)
                    IconButton(onClick = { viewModel.cancelDeleteDonatur() }, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.Close, contentDescription = "Tutup", modifier = Modifier.size(18.dp))
                    }
                }
            },
            text = { Text("Apakah Anda yakin ingin menghapus data donatur ini dari sistem Amil WIZ?") },
            confirmButton = {
                Button(
                    onClick = { viewModel.executeDeleteDonatur() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Ya, Hapus Data Donatur")
                }
            }
        )
    }

    selectedMuzakkiDetail?.let { muzakki ->
        MuzakkiDetailSheet(
            muzakki = muzakki,
            onDismiss = { viewModel.closeMuzakkiDetail() },
            onShareKuitansi = {
                viewModel.showSnackbar("Kuitansi digital WIZ dikirim ke WA ${it.nama}")
                viewModel.closeMuzakkiDetail()
            }
        )
    }

    selectedMustahikDetail?.let { mustahik ->
        MustahikDetailSheet(
            mustahik = mustahik,
            onDismiss = { viewModel.closeMustahikDetail() }
        )
    }
}

@Composable
private fun DataAmilStatsHeader(
    totalDonatur: Int,
    totalMuzakki: Int,
    totalMustahik: Int,
    onOpenCalculator: () -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.primary,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatItem(count = totalDonatur.toString(), label = "Donatur", icon = Icons.Default.Group)
                Divider(
                    modifier = Modifier
                        .height(30.dp)
                        .width(1.dp),
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.35f)
                )
                StatItem(count = totalMuzakki.toString(), label = "Muzakki", icon = Icons.Default.ReceiptLong)
                Divider(
                    modifier = Modifier
                        .height(30.dp)
                        .width(1.dp),
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.35f)
                )
                StatItem(count = totalMustahik.toString(), label = "Mustahik", icon = Icons.Default.VolunteerActivism)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenCalculator() },
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.secondary
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 7.dp, horizontal = 12.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Bolt, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Hitung Nisab & Zakat Syariah Amil", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSecondary)
                }
            }
        }
    }
}

@Composable
private fun StatItem(count: String, label: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = count, fontWeight = FontWeight.Black, fontSize = 16.sp, color = MaterialTheme.colorScheme.onPrimary)
        Text(text = label, fontSize = 10.sp, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f))
    }
}

@Composable
private fun AmilSubTabItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "SubTabBgColor"
    )
    val contentColor by animateColorAsState(
        targetValue = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "SubTabContentColor"
    )

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() },
        color = bgColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = title, fontSize = 12.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium, color = contentColor)
        }
    }
}

@Composable
private fun DataAmilFab(
    viewModel: WizViewModel,
    selectedSubTab: AmilSubTab,
    modifier: Modifier = Modifier
) {
    val isBottomNavVisible by viewModel.isBottomNavVisible.collectAsState()
    val shiftPx = with(LocalDensity.current) { -84.dp.toPx() }
    val translationY = animateFloatAsState(
        targetValue = if (isBottomNavVisible) shiftPx else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "FabTranslationY"
    )

    Box(
        modifier = modifier.graphicsLayer {
            this.translationY = translationY.value
        }
    ) {
        when (selectedSubTab) {
            AmilSubTab.DONATUR -> {
                FloatingActionButton(
                    onClick = { viewModel.openAddDonaturDialog() },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Tambah")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Donatur", fontWeight = FontWeight.Bold)
                    }
                }
            }
            AmilSubTab.MUZAKKI -> {
                FloatingActionButton(
                    onClick = { viewModel.openAddMuzakkiDialog() },
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Catat Zakat")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Catat Zakat", fontWeight = FontWeight.Bold)
                    }
                }
            }
            AmilSubTab.MUSTAHIK -> {
                FloatingActionButton(
                    onClick = { viewModel.openAddMustahikDialog() },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Daftar Mustahik")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Mustahik Baru", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun DonaturCard(
    context: Context,
    donatur: Donatur,
    currencyFormat: NumberFormat,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onContact: () -> Unit
) {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp)
            .border(width = 0.6.dp, color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f), shape = RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 0.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Header Row (Nama & Kategori)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(text = donatur.nama, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = donatur.kategori,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Phone Number
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Phone, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(13.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = donatur.nomorTelepon, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Gerai WIZ Badge (DIBAWAH NOMOR HP)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = "Gerai WIZ",
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = donatur.geraiWiz,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Address (Tanpa menampilkan koordinat mentah) & Tombol Link Google Maps
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(13.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = donatur.alamat, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                // Link Lihat Lokasi Maps
                TextButton(
                    onClick = {
                        val gmmIntentUri = Uri.parse("geo:${donatur.titikKoordinat}?q=${Uri.encode(donatur.alamat)}")
                        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                            setPackage("com.google.android.apps.maps")
                        }
                        try {
                            context.startActivity(mapIntent)
                        } catch (e: Exception) {
                            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(donatur.titikKoordinat)}"))
                            context.startActivity(webIntent)
                        }
                    },
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                ) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(text = "Lihat Lokasi ➔", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Document Status Badges
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Material3DocumentBadge(icon = Icons.Default.Home, label = "Rumah: ${donatur.statusFotoRumah}")
                Material3DocumentBadge(icon = Icons.Default.CreditCard, label = "KTP: ${donatur.statusFotoKtp}")
                Material3DocumentBadge(icon = Icons.Default.Description, label = "KK: ${donatur.statusFotoKk}")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(text = "Donasi Rutin / Bulan", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(text = currencyFormat.format(donatur.nominalDonasiRutin), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                }

                Column {
                    Text(text = "Total Akumulasi", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(text = currencyFormat.format(donatur.totalDonasi), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(6.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row {
                    IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                    }
                    IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                    }
                }

                OutlinedButton(
                    onClick = onContact,
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                ) {
                    Icon(Icons.Default.Send, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Sapa WA", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun MuzakkiCard(
    context: Context,
    muzakki: Muzakki,
    currencyFormat: NumberFormat,
    onClick: () -> Unit
) {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp)
            .clickable { onClick() }
            .border(width = 0.6.dp, color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f), shape = RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 0.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = muzakki.nama, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                    Text(text = "${muzakki.jenisZakat} • ${muzakki.tanggalBayar}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(2.dp))
                    // Gerai WIZ Badge
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Place,
                                contentDescription = "Gerai WIZ",
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(11.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = muzakki.geraiWiz,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(text = currencyFormat.format(muzakki.nominal), fontWeight = FontWeight.Black, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(text = muzakki.statusVerifikasi, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Address & Google Maps link
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(13.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = muzakki.alamat, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                TextButton(
                    onClick = {
                        val gmmIntentUri = Uri.parse("geo:${muzakki.titikKoordinat}?q=${Uri.encode(muzakki.alamat)}")
                        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                            setPackage("com.google.android.apps.maps")
                        }
                        try {
                            context.startActivity(mapIntent)
                        } catch (e: Exception) {
                            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(muzakki.titikKoordinat)}"))
                            context.startActivity(webIntent)
                        }
                    },
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                ) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(text = "Lihat Lokasi ➔", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Material3DocumentBadge(icon = Icons.Default.Home, label = "Rumah: ${muzakki.statusFotoRumah}")
                Material3DocumentBadge(icon = Icons.Default.CreditCard, label = "KTP: ${muzakki.statusFotoKtp}")
                Material3DocumentBadge(icon = Icons.Default.Description, label = "KK: ${muzakki.statusFotoKk}")
            }
        }
    }
}

@Composable
private fun MustahikCard(
    context: Context,
    mustahik: Mustahik,
    currencyFormat: NumberFormat,
    onClick: () -> Unit
) {

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp)
            .clickable { onClick() }
            .border(width = 0.6.dp, color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f), shape = RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 0.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = mustahik.nama, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                    Text(text = "${mustahik.programTerima} (${mustahik.kotaKabupaten})", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(2.dp))
                    // Gerai WIZ Badge
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Place,
                                contentDescription = "Gerai WIZ",
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(11.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = mustahik.geraiWiz,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(text = "Asnaf: ${mustahik.kategoriAsnaf}", modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Address & Google Maps link
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(13.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = mustahik.alamat, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                TextButton(
                    onClick = {
                        val gmmIntentUri = Uri.parse("geo:${mustahik.titikKoordinat}?q=${Uri.encode(mustahik.alamat)}")
                        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri).apply {
                            setPackage("com.google.android.apps.maps")
                        }
                        try {
                            context.startActivity(mapIntent)
                        } catch (e: Exception) {
                            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(mustahik.titikKoordinat)}"))
                            context.startActivity(webIntent)
                        }
                    },
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                ) {
                    Icon(Icons.Default.Map, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(text = "Lihat Lokasi ➔", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Material3DocumentBadge(icon = Icons.Default.Home, label = "Rumah: ${mustahik.statusFotoRumah}")
                Material3DocumentBadge(icon = Icons.Default.CreditCard, label = "KTP: ${mustahik.statusFotoKtp}")
                Material3DocumentBadge(icon = Icons.Default.Description, label = "KK: ${mustahik.statusFotoKk}")
            }

            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Bantuan: ${currencyFormat.format(mustahik.totalBantuan)}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(text = "Klik detail ➔", fontSize = 10.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun Material3DocumentBadge(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(11.dp))
            Spacer(modifier = Modifier.width(3.dp))
            Text(
                text = label,
                fontSize = 9.sp,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun SearchAndFilterBar(
    query: String,
    placeholder: String,
    categories: List<String>,
    selectedCategory: String,
    onQueryChange: (String) -> Unit,
    onCategorySelect: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = { Text(placeholder, fontSize = 12.sp) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { onQueryChange("") }) {
                        Icon(Icons.Default.Close, contentDescription = "Hapus Pencarian", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                    }
                }
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                focusedLabelColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            categories.forEach { cat ->
                FilterChip(
                    selected = selectedCategory == cat,
                    onClick = { onCategorySelect(cat) },
                    label = { Text(cat, fontSize = 11.sp, fontWeight = if (selectedCategory == cat) FontWeight.Bold else FontWeight.Medium) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        labelColor = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
        }
    }
}
