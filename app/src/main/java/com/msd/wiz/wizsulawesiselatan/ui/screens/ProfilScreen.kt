package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilData
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.UserData
import com.msd.wiz.wizsulawesiselatan.ui.components.LocalBottomNavHeight
import com.msd.wiz.wizsulawesiselatan.ui.components.NetworkAvatarImage
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.WizViewModel

@Composable
fun ProfilScreen(viewModel: WizViewModel) {
    val amilProfile by viewModel.amilProfile.collectAsState()
    val apiUserData by viewModel.apiUserData.collectAsState()
    val apiAmilData by viewModel.apiAmilData.collectAsState()
    val isProfileLoading by viewModel.isProfileLoading.collectAsState()
    val profileError by viewModel.profileError.collectAsState()

    val isEditPribadiOpen by viewModel.isEditPribadiOpen.collectAsState()
    val isEditKeluargaOpen by viewModel.isEditKeluargaOpen.collectAsState()
    val isEditPendidikanOpen by viewModel.isEditPendidikanOpen.collectAsState()
    val isEditBerkasOpen by viewModel.isEditBerkasOpen.collectAsState()

    var selectedProfileTab by remember { mutableStateOf(0) } // 0: Pribadi, 1: Keluarga, 2: Pendidikan, 3: Berkas
    val bottomNavHeight = LocalBottomNavHeight.current

    LaunchedEffect(apiAmilData) {
        if (apiAmilData == null && !isProfileLoading && profileError == null) {
            viewModel.refreshAmilProfile()
        }
    }

    val displayName = apiAmilData?.attributes?.fullName
        ?: apiUserData?.attributes?.name
        ?: "Memuat Profil..."
    val displayRoleTitle = amilProfile?.peranJabatan
        ?: apiUserData?.attributes?.roles?.takeIf { it.isNotEmpty() }?.joinToString(", ")
        ?: "Amil WIZ"
    val displayCode = apiAmilData?.attributes?.code ?: "-"
    val displayStatus = apiAmilData?.attributes?.status?.uppercase() ?: "-"
    val displayAvatarUrl = apiAmilData?.attributes?.avatarUrl
    val displayEmail = apiUserData?.attributes?.email ?: amilProfile?.email ?: "-"

    val profileScrollState = rememberScrollState()

    LaunchedEffect(profileScrollState) {
        var prevVal = 0
        snapshotFlow { profileScrollState.value }.collect { currentVal ->
            if (currentVal > prevVal + 24) {
                viewModel.setBottomNavVisible(false)
            } else if (currentVal < prevVal - 24 || currentVal <= 10) {
                viewModel.setBottomNavVisible(true)
            }
            prevVal = currentVal
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(profileScrollState)
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = bottomNavHeight + 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Amil Identity Card Header
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(width = 0.8.dp, color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f), shape = RoundedCornerShape(26.dp)),
            shape = RoundedCornerShape(26.dp),
            color = MaterialTheme.colorScheme.primary,
            shadowElevation = 2.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser,
                    contentDescription = "Verified Amil",
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.TopStart)
                )

                IconButton(
                    onClick = { viewModel.refreshAmilProfile() },
                    enabled = !isProfileLoading,
                    modifier = Modifier
                        .size(28.dp)
                        .align(Alignment.TopEnd)
                ) {
                    if (isProfileLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Muat Ulang Profil dari Server",
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        contentAlignment = Alignment.BottomEnd,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier
                                .size(76.dp)
                                .clip(CircleShape)
                        ) {
                            NetworkAvatarImage(
                                imageUrl = displayAvatarUrl,
                                contentDescription = displayName,
                                modifier = Modifier.fillMaxSize(),
                                placeholderTint = MaterialTheme.colorScheme.onSecondary,
                                placeholderSize = 42.dp
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .size(26.dp)
                                .clickable { viewModel.showSnackbar("Foto profil diambil dari data Amil server.") },
                            shadowElevation = 1.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.PhotoCamera,
                                    contentDescription = "Foto Profil",
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = displayName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = displayRoleTitle,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.95f),
                        textAlign = TextAlign.Center
                    )

                    if (amilProfile != null) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.25f),
                            modifier = Modifier.padding(vertical = 3.dp)
                        ) {
                            Text(
                                text = "${amilProfile!!.role.levelName} • ${amilProfile!!.role.title}",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }

                    Text(
                        text = "Kode: $displayCode • ID #${apiAmilData?.id ?: "-"}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.secondary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.secondary
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.HomeWork, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondary, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "Status: $displayStatus",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSecondary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Profile Tab Switcher (Pribadi, Keluarga, Pendidikan, Berkas SK)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(width = 0.6.dp, color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f), shape = RoundedCornerShape(26.dp)),
            shape = RoundedCornerShape(26.dp),
            shadowElevation = 0.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Data Pegawai Amil WIZ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    IconButton(
                        onClick = { viewModel.refreshAmilProfile() },
                        enabled = !isProfileLoading,
                        modifier = Modifier.size(32.dp)
                    ) {
                        if (isProfileLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        } else {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Sinkronkan Profil dari Server",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                when {
                    apiAmilData == null && isProfileLoading -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Memuat data profil Amil dari API...",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    apiAmilData == null -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = profileError ?: "Data profil Amil belum dimuat dari server.",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.error,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { viewModel.refreshAmilProfile() },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Muat Ulang dari Server", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    else -> {
                        val currentApiAmil = apiAmilData!!
                        ScrollableTabRow(
                            selectedTabIndex = selectedProfileTab,
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            contentColor = MaterialTheme.colorScheme.primary,
                            edgePadding = 8.dp
                        ) {
                            Tab(
                                selected = selectedProfileTab == 0,
                                onClick = { selectedProfileTab = 0 },
                                text = { Text("Pribadi", fontWeight = FontWeight.Bold, fontSize = 11.sp) }
                            )
                            Tab(
                                selected = selectedProfileTab == 1,
                                onClick = { selectedProfileTab = 1 },
                                text = { Text("Keluarga", fontWeight = FontWeight.Bold, fontSize = 11.sp) }
                            )
                            Tab(
                                selected = selectedProfileTab == 2,
                                onClick = { selectedProfileTab = 2 },
                                text = { Text("Pendidikan", fontWeight = FontWeight.Bold, fontSize = 11.sp) }
                            )
                            Tab(
                                selected = selectedProfileTab == 3,
                                onClick = { selectedProfileTab = 3 },
                                text = { Text("Berkas SK", fontWeight = FontWeight.Bold, fontSize = 11.sp) }
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        AnimatedContent(
                            targetState = selectedProfileTab,
                            transitionSpec = {
                                fadeIn(animationSpec = tween(220)) + slideInHorizontally(initialOffsetX = { 100 }) togetherWith
                                        fadeOut(animationSpec = tween(180)) + slideOutHorizontally(targetOffsetX = { -100 })
                            },
                            label = "ProfileTabContentTransition"
                        ) { targetTab ->
                            when (targetTab) {
                                0 -> PribadiTabContent(
                                    apiAmilData = currentApiAmil,
                                    apiUserData = apiUserData,
                                    fallbackEmail = displayEmail,
                                    onEdit = { viewModel.openEditPribadi() }
                                )
                                1 -> KeluargaTabContent(
                                    apiAmilData = currentApiAmil,
                                    onEdit = { viewModel.openEditKeluarga() }
                                )
                                2 -> PendidikanTabContent(
                                    apiAmilData = currentApiAmil,
                                    onEdit = { viewModel.openEditPendidikan() }
                                )
                                3 -> BerkasTabContent(
                                    apiAmilData = currentApiAmil,
                                    onEdit = { viewModel.openEditBerkas() }
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Quick Menu Items (KTA Digital, Export Report, Dark Mode, Help)
        Text(
            text = "Pengaturan & Fitur Amil",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(width = 0.6.dp, color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f), shape = RoundedCornerShape(26.dp)),
            shape = RoundedCornerShape(26.dp),
            shadowElevation = 0.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column {
                ProfileMenuItem(
                    icon = Icons.Default.Badge,
                    title = "Kartu Tanda Amil Digital (KTA WIZ)",
                    subtitle = "Tampilkan QR Code Identitas Resmi Amil",
                    onClick = { viewModel.openKtaDialog() }
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                ProfileMenuItem(
                    icon = Icons.Default.Assessment,
                    title = "Export Laporan Rekapitulasi Zakat",
                    subtitle = "Unduh Laporan Audit Penghimpunan & Mustahik (PDF/Excel)",
                    onClick = { viewModel.openExportReportDialog() }
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                ProfileMenuItem(
                    icon = Icons.Default.Lock,
                    title = "Pengaturan Tema Tampilan",
                    subtitle = "Pilih Mode Terang, Gelap, atau Ikuti Sistem",
                    onClick = { viewModel.openThemeDialog() }
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                // Biometric Toggle Item
                val isBiometricEnabled by viewModel.isBiometricEnabled.collectAsState()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Fingerprint,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(text = "Aktifkan Login Biometrik", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                            Text(text = "Login instan menggunakan Sidik Jari / Biometrik", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    Switch(
                        checked = isBiometricEnabled,
                        onCheckedChange = { viewModel.toggleBiometricSetting(it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                            checkedTrackColor = MaterialTheme.colorScheme.primary,
                            uncheckedThumbColor = MaterialTheme.colorScheme.outline,
                            uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Logout Button
        Button(
            onClick = { viewModel.logout() },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            shape = RoundedCornerShape(14.dp)
        ) {
            Icon(Icons.Default.Logout, contentDescription = null, tint = MaterialTheme.colorScheme.onError)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Keluar dari Aplikasi Amil", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(bottomNavHeight + 16.dp))
    }

    // Individual Section Edit Dialogs (when profile is loaded)
    val loadedProfile = amilProfile
    if (loadedProfile != null) {
        if (isEditPribadiOpen) {
            EditPribadiDialog(
                amilProfile = loadedProfile,
                onDismiss = { viewModel.closeEditPribadi() },
                onSave = { viewModel.saveAmilProfile(it) }
            )
        }

        if (isEditKeluargaOpen) {
            EditKeluargaDialog(
                amilProfile = loadedProfile,
                onDismiss = { viewModel.closeEditKeluarga() },
                onSave = { viewModel.saveAmilProfile(it) }
            )
        }

        if (isEditPendidikanOpen) {
            EditPendidikanDialog(
                amilProfile = loadedProfile,
                onDismiss = { viewModel.closeEditPendidikan() },
                onSave = { viewModel.saveAmilProfile(it) }
            )
        }

        if (isEditBerkasOpen) {
            EditBerkasDialog(
                amilProfile = loadedProfile,
                onDismiss = { viewModel.closeEditBerkas() },
                onSave = { viewModel.saveAmilProfile(it) }
            )
        }
    }
}

@Composable
private fun PribadiTabContent(
    apiAmilData: AmilData,
    apiUserData: UserData?,
    fallbackEmail: String,
    onEdit: () -> Unit
) {
    val attr = apiAmilData.attributes
    Column {
        ProfileInfoRow(label = "Nama Lengkap", value = attr.fullName, isBold = true)
        ProfileInfoRow(
            label = "Tempat, Tanggal Lahir",
            value = "${attr.placeOfBirth ?: "-"}, ${attr.dateOfBirth ?: "-"}"
        )

        val addresses = attr.addresses.orEmpty()
        if (addresses.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Daftar Alamat", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            addresses.forEach { addr ->
                val primaryTag = if (addr.isPrimary) " • Utama" else ""
                val postal = addr.postalCode?.takeIf { it.isNotBlank() }?.let { " ($it)" } ?: ""
                Text(
                    text = "• [${addr.addressType}$primaryTag] ${addr.address}$postal",
                    fontSize = 13.sp,
                    fontWeight = if (addr.isPrimary) FontWeight.Bold else FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }
        } else {
            ProfileInfoRow(label = "Alamat", value = "Belum ada data alamat")
        }

        ProfileInfoRow(label = "Nomor Telepon / WhatsApp", value = attr.phone?.ifBlank { "-" } ?: "-")
        ProfileInfoRow(label = "Email Akun", value = apiUserData?.attributes?.email ?: fallbackEmail)
        ProfileInfoRow(label = "Kode Amil", value = attr.code)
        ProfileInfoRow(label = "Mulai Bertugas", value = attr.startedAt ?: "-")
        ProfileInfoRow(label = "Status Keaktifan", value = attr.status?.uppercase() ?: "-", isBold = true)

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 6.dp)
        ) {
            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Edit Data Pribadi", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun KeluargaTabContent(apiAmilData: AmilData, onEdit: () -> Unit) {
    val members = apiAmilData.attributes.familyMembers.orEmpty()
    Column {
        if (members.isNotEmpty()) {
            val spouse = members.firstOrNull {
                val r = it.relationshipType.lowercase()
                r == "istri" || r == "suami" || r == "pasangan"
            }
            if (spouse != null) {
                val spouseBirth = spouse.dateOfBirth?.let { " (Lahir: $it)" } ?: ""
                ProfileInfoRow(
                    label = "Pasangan (${spouse.relationshipType.replaceFirstChar { it.uppercase() }})",
                    value = "${spouse.name}$spouseBirth",
                    isBold = true
                )
            }
            val others = members.filter { it != spouse }
            if (others.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Anggota Keluarga / Anak:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                others.forEachIndexed { index, member ->
                    val dob = member.dateOfBirth?.let { " (Lahir: $it)" } ?: ""
                    val rel = member.relationshipType.replaceFirstChar { it.uppercase() }
                    Text(
                        text = "• ${index + 1}. ${member.name} [$rel]$dob",
                        fontSize = 13.sp,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        } else {
            Text(
                text = "Belum ada data keluarga pada server.",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 6.dp)
        ) {
            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Edit Data Keluarga & Anak", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun PendidikanTabContent(apiAmilData: AmilData, onEdit: () -> Unit) {
    val educations = apiAmilData.attributes.educations.orEmpty()
        .sortedByDescending { it.graduationYear ?: 0 }
    Column {
        if (educations.isNotEmpty()) {
            Text("Riwayat Pendidikan:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
            Spacer(modifier = Modifier.height(4.dp))
            educations.forEachIndexed { index, edu ->
                ProfileInfoRow(
                    label = "${edu.educationLevelName} • Lulus ${edu.graduationYear ?: "-"}",
                    value = edu.institutionName,
                    isBold = index == 0
                )
            }
        } else {
            Text(
                text = "Belum ada riwayat pendidikan pada server.",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 6.dp)
        ) {
            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Edit Pendidikan & Ijazah", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun BerkasTabContent(apiAmilData: AmilData, onEdit: () -> Unit) {
    val attr = apiAmilData.attributes
    val documents = attr.documents.orEmpty()
    Column {
        if (documents.isNotEmpty()) {
            documents.forEach { doc ->
                val exp = doc.expiresAt?.take(10)?.let { " (Berlaku s/d $it)" } ?: ""
                ProfileInfoRow(
                    label = "Dokumen ${doc.documentTypeName}",
                    value = "${doc.originalName}$exp"
                )
            }
        } else {
            Text(
                text = "Belum ada berkas dokumen pada server.",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        ProfileInfoRow(
            label = "Identitas Amil Server",
            value = "ID #${apiAmilData.id} (${attr.code}) • Mulai ${attr.startedAt ?: "-"}",
            isBold = true
        )
        ProfileInfoRow(
            label = "Sertifikasi / Pelatihan / Penugasan",
            value = "Sertifikasi: ${attr.certifications?.size ?: 0} • Pelatihan: ${attr.trainings?.size ?: 0} • Penugasan: ${attr.assignments?.size ?: 0}"
        )

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(vertical = 6.dp)
        ) {
            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Edit Berkas KTP & KK", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ProfileInfoRow(label: String, value: String, isBold: Boolean = false) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(text = label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontSize = 13.sp, fontWeight = if (isBold) FontWeight.Bold else FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun ProfileMenuItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
                    Text(text = subtitle, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
