package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.FamilyRestroom
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.msd.wiz.wizsulawesiselatan.data.model.AmilPegawai
import com.msd.wiz.wizsulawesiselatan.data.model.DAFTAR_GERAI_SULSEL

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditAmilProfileDialog(
    amilProfile: AmilPegawai,
    onDismiss: () -> Unit,
    onSave: (AmilPegawai) -> Unit
) {
    var nama by remember { mutableStateOf(amilProfile.pribadi.nama) }
    var tempatLahir by remember { mutableStateOf(amilProfile.pribadi.tempatLahir) }
    var tanggalLahir by remember { mutableStateOf(amilProfile.pribadi.tanggalLahir) }
    var alamat by remember { mutableStateOf(amilProfile.pribadi.alamat) }
    var nomorTelepon by remember { mutableStateOf(amilProfile.nomorTelepon) }
    var email by remember { mutableStateOf(amilProfile.email) }
    var geraiWiz by remember { mutableStateOf(amilProfile.geraiWiz) }
    var namaIstriSuami by remember { mutableStateOf(amilProfile.keluarga.namaIstriSuami) }

    // Editable Daftar Anak List
    val daftarAnakState = remember { mutableStateOf(amilProfile.keluarga.daftarAnak.toMutableList()) }
    var anakBaruInput by remember { mutableStateOf("") }
    var tingkatAnakInput by remember { mutableStateOf("SD") }

    var tingkatPendidikan by remember { mutableStateOf(amilProfile.pendidikan.tingkatTerakhir) }
    var jurusan by remember { mutableStateOf(amilProfile.pendidikan.jurusan) }
    var institusi by remember { mutableStateOf(amilProfile.pendidikan.institusiSekolah) }

    // Upload Files Status
    var fotoKtpStatus by remember { mutableStateOf(amilProfile.berkas.fotoKtpStatus) }
    var fotoKkStatus by remember { mutableStateOf(amilProfile.berkas.fotoKkStatus) }
    var fotoIjazahStatus by remember { mutableStateOf(amilProfile.berkas.fotoIjazahStatus) }

    var isGeraiDropdownExpanded by remember { mutableStateOf(false) }
    var isAnakTingkatDropdown by remember { mutableStateOf(false) }
    var validationError by remember { mutableStateOf<String?>(null) }

    val tingkatPendidikanAnakOptions = listOf("PAUD / TK", "SD", "SMP", "SMA / Sederajat", "Kuliah / S1")

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnClickOutside = false, dismissOnBackPress = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.9f)
                .border(width = 1.dp, color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f), shape = RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 16.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Edit & Lengkapi Data Profil Amil",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Perbarui informasi pribadi, keluarga, pendidikan, & dokumen berkas",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                if (validationError != null) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = validationError!!,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(10.dp),
                            fontSize = 12.sp
                        )
                    }
                }

                // Scrollable Form Sections
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // SECTION 1: DATA PRIBADI & KONTAK
                    ProfileSectionCard(title = "1. Data Pribadi & Kontak", icon = Icons.Default.Person) {
                        OutlinedTextField(
                            value = nama,
                            onValueChange = { nama = it; validationError = null },
                            label = { Text("Nama Lengkap Amil *", fontSize = 12.sp) },
                            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = tempatLahir,
                                onValueChange = { tempatLahir = it },
                                label = { Text("Tempat Lahir", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            OutlinedTextField(
                                value = tanggalLahir,
                                onValueChange = { tanggalLahir = it },
                                label = { Text("Tgl Lahir", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = nomorTelepon,
                            onValueChange = { nomorTelepon = it },
                            label = { Text("Nomor WhatsApp *", fontSize = 12.sp) },
                            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Email Resmi WIZ *", fontSize = 12.sp) },
                            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        ExposedDropdownMenuBox(
                            expanded = isGeraiDropdownExpanded,
                            onExpandedChange = { isGeraiDropdownExpanded = it }
                        ) {
                            OutlinedTextField(
                                value = geraiWiz,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Gerai WIZ Penugasan *", fontSize = 12.sp) },
                                leadingIcon = { Icon(Icons.Default.HomeWork, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isGeraiDropdownExpanded) },
                                modifier = Modifier
                                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                    .fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            )

                            ExposedDropdownMenu(
                                expanded = isGeraiDropdownExpanded,
                                onDismissRequest = { isGeraiDropdownExpanded = false }
                            ) {
                                DAFTAR_GERAI_SULSEL.forEach { gerai ->
                                    DropdownMenuItem(
                                        text = { Text(gerai, fontSize = 12.sp) },
                                        onClick = {
                                            geraiWiz = gerai
                                            isGeraiDropdownExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = alamat,
                            onValueChange = { alamat = it },
                            label = { Text("Alamat Domisili", fontSize = 12.sp) },
                            leadingIcon = { Icon(Icons.Default.Home, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }

                    // SECTION 2: KELUARGA & DAFTAR ANAK (SD - Kuliah)
                    ProfileSectionCard(title = "2. Data Keluarga & Daftar Anak", icon = Icons.Default.FamilyRestroom) {
                        OutlinedTextField(
                            value = namaIstriSuami,
                            onValueChange = { namaIstriSuami = it },
                            label = { Text("Nama Pasangan (Istri / Suami)", fontSize = 12.sp) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(text = "Daftar Anak (Pendidikan SD s/d Terakhir):", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)

                        // List existing children with delete option
                        daftarAnakState.value.forEachIndexed { index, anak ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = "• $anak", fontSize = 12.sp, modifier = Modifier.weight(1f))
                                IconButton(
                                    onClick = { daftarAnakState.value.removeAt(index) },
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        // Add new child subform
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = anakBaruInput,
                                onValueChange = { anakBaruInput = it },
                                placeholder = { Text("Nama Anak", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.weight(1.5f),
                                shape = RoundedCornerShape(10.dp)
                            )

                            Box(modifier = Modifier.weight(1f)) {
                                OutlinedTextField(
                                    value = tingkatAnakInput,
                                    onValueChange = {},
                                    readOnly = true,
                                    placeholder = { Text("Jenjang", fontSize = 11.sp) },
                                    trailingIcon = {
                                        IconButton(onClick = { isAnakTingkatDropdown = true }) {
                                            Icon(Icons.Default.School, contentDescription = "Pilih", modifier = Modifier.size(16.dp))
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { isAnakTingkatDropdown = true },
                                    shape = RoundedCornerShape(10.dp)
                                )
                                DropdownMenu(
                                    expanded = isAnakTingkatDropdown,
                                    onDismissRequest = { isAnakTingkatDropdown = false }
                                ) {
                                    tingkatPendidikanAnakOptions.forEach { tingkat ->
                                        DropdownMenuItem(
                                            text = { Text(tingkat, fontSize = 11.sp) },
                                            onClick = {
                                                tingkatAnakInput = tingkat
                                                isAnakTingkatDropdown = false
                                            }
                                        )
                                    }
                                }
                            }

                            Button(
                                onClick = {
                                    if (anakBaruInput.isNotBlank()) {
                                        daftarAnakState.value.add("$anakBaruInput ($tingkatAnakInput)")
                                        anakBaruInput = ""
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 8.dp)
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Tambah", modifier = Modifier.size(16.dp))
                                Text("Tambah", fontSize = 11.sp)
                            }
                        }
                    }

                    // SECTION 3: PENDIDIKAN & UPLOAD IJAZAH
                    ProfileSectionCard(title = "3. Pendidikan & Upload Ijazah", icon = Icons.Default.School) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = tingkatPendidikan,
                                onValueChange = { tingkatPendidikan = it },
                                label = { Text("Pendidikan Terakhir", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            OutlinedTextField(
                                value = jurusan,
                                onValueChange = { jurusan = it },
                                label = { Text("Jurusan", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = institusi,
                            onValueChange = { institusi = it },
                            label = { Text("Institusi / Universitas / Sekolah", fontSize = 12.sp) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Upload Ijazah Last file
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Icon(Icons.Default.Description, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column {
                                        Text("Ijazah Terakhir", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                                        Text("Status: $fotoIjazahStatus", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }

                                OutlinedButton(
                                    onClick = { fotoIjazahStatus = "Terverifikasi (File Baru Diunggah)" },
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text("Ganti File", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    // SECTION 4: BERKAS KTP & KK
                    ProfileSectionCard(title = "4. Berkas Legalitas (KTP & KK)", icon = Icons.Default.Verified) {
                        // KTP Upload Card
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Icon(Icons.Default.AttachFile, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column {
                                        Text("Berkas KTP Amil", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                                        Text("Status: $fotoKtpStatus", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }

                                OutlinedButton(
                                    onClick = { fotoKtpStatus = "Terverifikasi (KTP Baru Diunggah)" },
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text("Ganti KTP", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // KK Upload Card
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Icon(Icons.Default.AttachFile, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Column {
                                        Text("Berkas Kartu Keluarga (KK)", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                                        Text("Status: $fotoKkStatus", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }

                                OutlinedButton(
                                    onClick = { fotoKkStatus = "Terverifikasi (KK Baru Diunggah)" },
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text("Ganti KK", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Bottom Action Buttons (Tutup beside Simpan)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Tutup", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }

                    Button(
                        onClick = {
                            if (nama.isBlank() || nomorTelepon.isBlank() || email.isBlank()) {
                                validationError = "Nama, nomor telepon, dan email wajib diisi!"
                                return@Button
                            }

                            val updatedProfile = amilProfile.copy(
                                nomorTelepon = nomorTelepon,
                                email = email,
                                geraiWiz = geraiWiz,
                                pribadi = amilProfile.pribadi.copy(
                                    nama = nama,
                                    tempatLahir = tempatLahir,
                                    tanggalLahir = tanggalLahir,
                                    alamat = alamat
                                ),
                                keluarga = amilProfile.keluarga.copy(
                                    namaIstriSuami = namaIstriSuami,
                                    daftarAnak = daftarAnakState.value
                                ),
                                pendidikan = amilProfile.pendidikan.copy(
                                    tingkatTerakhir = tingkatPendidikan,
                                    jurusan = jurusan,
                                    institusiSekolah = institusi
                                ),
                                berkas = amilProfile.berkas.copy(
                                    fotoKtpStatus = fotoKtpStatus,
                                    fotoKkStatus = fotoKkStatus,
                                    fotoIjazahStatus = fotoIjazahStatus
                                )
                            )
                            onSave(updatedProfile)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Simpan", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileSectionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)
            }
            Spacer(modifier = Modifier.height(10.dp))
            content()
        }
    }
}
