package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.msd.wiz.wizsulawesiselatan.data.model.AmilPegawai
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizOrangeAccent
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreen
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.WizViewModel

@Composable
fun ProfilScreen(viewModel: WizViewModel) {
    val amilProfile by viewModel.amilProfile.collectAsState()

    val isEditPribadiOpen by viewModel.isEditPribadiOpen.collectAsState()
    val isEditKeluargaOpen by viewModel.isEditKeluargaOpen.collectAsState()
    val isEditPendidikanOpen by viewModel.isEditPendidikanOpen.collectAsState()
    val isEditBerkasOpen by viewModel.isEditBerkasOpen.collectAsState()

    var selectedProfileTab by remember { mutableStateOf(0) } // 0: Pribadi, 1: Keluarga, 2: Pendidikan, 3: Berkas

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Amil Identity Card Header
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .border(width = 1.dp, color = WizOrangeAccent, shape = RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            color = WizPrimaryGreen,
            shadowElevation = 8.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser,
                    contentDescription = "Verified Amil",
                    tint = WizOrangeAccent,
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.TopStart)
                )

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
                            color = WizOrangeAccent,
                            modifier = Modifier.size(76.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(42.dp)
                                )
                            }
                        }

                        Surface(
                            shape = CircleShape,
                            color = WizPrimaryGreen,
                            modifier = Modifier
                                .size(26.dp)
                                .clickable { viewModel.showSnackbar("Fitur ubah foto profil pegawai Amil dibuka!") },
                            shadowElevation = 4.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.PhotoCamera,
                                    contentDescription = "Ubah Foto Profil",
                                    tint = Color.White,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = amilProfile.pribadi.nama,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = amilProfile.peranJabatan,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.95f),
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color.White.copy(alpha = 0.25f),
                        modifier = Modifier.padding(vertical = 3.dp)
                    ) {
                        Text(
                            text = "${amilProfile.role.levelName} • ${amilProfile.role.title}",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Text(
                        text = "ID: ${amilProfile.idAmil}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = WizOrangeAccent,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = WizOrangeAccent
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.HomeWork, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = amilProfile.geraiWiz,
                                fontSize = 11.sp,
                                color = Color.White,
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
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            shadowElevation = 3.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Data Pegawai Amil WIZ",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = WizPrimaryGreen
                )

                Spacer(modifier = Modifier.height(12.dp))

                ScrollableTabRow(
                    selectedTabIndex = selectedProfileTab,
                    containerColor = WizPrimaryGreen.copy(alpha = 0.08f),
                    contentColor = WizPrimaryGreen,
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
                        0 -> PribadiTabContent(amilProfile = amilProfile, onEdit = { viewModel.openEditPribadi() })
                        1 -> KeluargaTabContent(amilProfile = amilProfile, onEdit = { viewModel.openEditKeluarga() })
                        2 -> PendidikanTabContent(amilProfile = amilProfile, onEdit = { viewModel.openEditPendidikan() })
                        3 -> BerkasTabContent(amilProfile = amilProfile, onEdit = { viewModel.openEditBerkas() })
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
            color = WizPrimaryGreen,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            shadowElevation = 3.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column {
                ProfileMenuItem(
                    icon = Icons.Default.Badge,
                    title = "Kartu Tanda Amil Digital (KTA WIZ)",
                    subtitle = "Tampilkan QR Code Identitas Resmi Amil",
                    onClick = { viewModel.openKtaDialog() }
                )
                Divider(color = MaterialTheme.colorScheme.outlineVariant)
                ProfileMenuItem(
                    icon = Icons.Default.Assessment,
                    title = "Export Laporan Rekapitulasi Zakat",
                    subtitle = "Unduh Laporan Audit Penghimpunan & Mustahik (PDF/Excel)",
                    onClick = { viewModel.openExportReportDialog() }
                )
                Divider(color = MaterialTheme.colorScheme.outlineVariant)
                ProfileMenuItem(
                    icon = Icons.Default.Lock,
                    title = "Pengaturan Tema Tampilan",
                    subtitle = "Pilih Mode Terang, Gelap, atau Ikuti Sistem",
                    onClick = { viewModel.openThemeDialog() }
                )
                Divider(color = MaterialTheme.colorScheme.outlineVariant)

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
                            color = WizPrimaryGreen.copy(alpha = 0.12f),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Fingerprint,
                                    contentDescription = null,
                                    tint = WizPrimaryGreen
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
                            checkedThumbColor = Color.White,
                            checkedTrackColor = WizPrimaryGreen,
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
            Icon(Icons.Default.Logout, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Keluar dari Aplikasi Amil", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(32.dp))
    }

    // Individual Section Edit Dialogs
    if (isEditPribadiOpen) {
        EditPribadiDialog(
            amilProfile = amilProfile,
            onDismiss = { viewModel.closeEditPribadi() },
            onSave = { viewModel.saveAmilProfile(it) }
        )
    }

    if (isEditKeluargaOpen) {
        EditKeluargaDialog(
            amilProfile = amilProfile,
            onDismiss = { viewModel.closeEditKeluarga() },
            onSave = { viewModel.saveAmilProfile(it) }
        )
    }

    if (isEditPendidikanOpen) {
        EditPendidikanDialog(
            amilProfile = amilProfile,
            onDismiss = { viewModel.closeEditPendidikan() },
            onSave = { viewModel.saveAmilProfile(it) }
        )
    }

    if (isEditBerkasOpen) {
        EditBerkasDialog(
            amilProfile = amilProfile,
            onDismiss = { viewModel.closeEditBerkas() },
            onSave = { viewModel.saveAmilProfile(it) }
        )
    }
}

@Composable
private fun PribadiTabContent(amilProfile: AmilPegawai, onEdit: () -> Unit) {
    Column {
        ProfileInfoRow(label = "Nama Lengkap", value = amilProfile.pribadi.nama, isBold = true)
        ProfileInfoRow(label = "Tempat, Tanggal Lahir", value = "${amilProfile.pribadi.tempatLahir}, ${amilProfile.pribadi.tanggalLahir}")
        ProfileInfoRow(label = "Alamat Domisili", value = amilProfile.pribadi.alamat)
        ProfileInfoRow(label = "Nomor WhatsApp", value = amilProfile.nomorTelepon)
        ProfileInfoRow(label = "Email WIZ Resmi", value = amilProfile.email)
        ProfileInfoRow(label = "Gerai WIZ Penugasan", value = amilProfile.geraiWiz, isBold = true)

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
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
private fun KeluargaTabContent(amilProfile: AmilPegawai, onEdit: () -> Unit) {
    Column {
        ProfileInfoRow(label = "Pasangan (Istri/Suami)", value = amilProfile.keluarga.namaIstriSuami, isBold = true)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Daftar Anak & Usia:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = WizPrimaryGreen)
        amilProfile.keluarga.daftarAnak.forEachIndexed { index, anak ->
            Text("• ${index + 1}. $anak", fontSize = 13.sp, modifier = Modifier.padding(vertical = 2.dp))
        }

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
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
private fun PendidikanTabContent(amilProfile: AmilPegawai, onEdit: () -> Unit) {
    Column {
        ProfileInfoRow(label = "Tingkat Pendidikan", value = amilProfile.pendidikan.tingkatTerakhir, isBold = true)
        ProfileInfoRow(label = "Jurusan", value = amilProfile.pendidikan.jurusan)
        ProfileInfoRow(label = "Universitas / Sekolah", value = amilProfile.pendidikan.institusiSekolah)
        ProfileInfoRow(label = "Status Ijazah", value = amilProfile.berkas.fotoIjazahStatus)

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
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
private fun BerkasTabContent(amilProfile: AmilPegawai, onEdit: () -> Unit) {
    Column {
        ProfileInfoRow(label = "Foto KTP", value = amilProfile.berkas.fotoKtpStatus)
        ProfileInfoRow(label = "Foto KK", value = amilProfile.berkas.fotoKkStatus)
        ProfileInfoRow(label = "SK Amanah Kerja WIZ", value = "${amilProfile.berkas.nomorSkAmanah} (${amilProfile.berkas.tanggalSkAmanah})", isBold = true)

        Spacer(modifier = Modifier.height(14.dp))
        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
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
        Text(text = value, fontSize = 13.sp, fontWeight = if (isBold) FontWeight.Bold else FontWeight.Medium, color = if (isBold) WizPrimaryGreen else MaterialTheme.colorScheme.onSurface)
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
                    color = WizPrimaryGreen.copy(alpha = 0.12f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(imageVector = icon, contentDescription = null, tint = WizPrimaryGreen)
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
