package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.msd.wiz.wizsulawesiselatan.data.model.DAFTAR_GERAI_SULSEL
import com.msd.wiz.wizsulawesiselatan.data.model.Donatur

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditDonaturDialog(
    donatur: Donatur?,
    onDismiss: () -> Unit,
    onSave: (Donatur) -> Unit
) {
    var nama by remember { mutableStateOf(donatur?.nama ?: "") }
    var nomorTelepon by remember { mutableStateOf(donatur?.nomorTelepon ?: "") }
    var email by remember { mutableStateOf(donatur?.email ?: "") }
    var alamat by remember { mutableStateOf(donatur?.alamat ?: "") }
    var geraiWiz by remember { mutableStateOf(donatur?.geraiWiz ?: "Gerai Pusat Makassar") }
    var titikKoordinat by remember { mutableStateOf(donatur?.titikKoordinat ?: "-5.147665, 119.432732") }
    var kategori by remember { mutableStateOf(donatur?.kategori ?: "Individu") }
    var nominalRutin by remember { mutableStateOf(donatur?.nominalDonasiRutin?.toLong()?.toString() ?: "500000") }
    var status by remember { mutableStateOf(donatur?.status ?: "Aktif") }

    var isGeraiDropdownExpanded by remember { mutableStateOf(false) }
    var isKategoriDropdownExpanded by remember { mutableStateOf(false) }

    var validationError by remember { mutableStateOf<String?>(null) }
    val isEditing = donatur != null

    val kategoriOptions = listOf("Individu", "Korporat", "Komunitas")

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnClickOutside = false, dismissOnBackPress = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .border(width = 1.dp, color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f), shape = RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 16.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header Title
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = if (isEditing) "Edit Data Donatur" else "Tambah Donatur Baru",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (isEditing) "Perbarui informasi donatur WIZ" else "Isi formulir pendaftaran donatur WIZ",
                            style = MaterialTheme.typography.bodyMedium,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                if (validationError != null) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp),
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

                // Nama Field
                OutlinedTextField(
                    value = nama,
                    onValueChange = {
                        nama = it
                        validationError = null
                    },
                    label = { Text("Nama Lengkap Donatur *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Telepon Field
                OutlinedTextField(
                    value = nomorTelepon,
                    onValueChange = {
                        nomorTelepon = it
                        validationError = null
                    },
                    label = { Text("Nomor WhatsApp / HP *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Email Field
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Donatur", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Gerai WIZ Dropdown Selector (21 Gerai Sulsel)
                ExposedDropdownMenuBox(
                    expanded = isGeraiDropdownExpanded,
                    onExpandedChange = { isGeraiDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = geraiWiz,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Gerai WIZ Wilayah Penugasan *", fontSize = 12.sp) },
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

                Spacer(modifier = Modifier.height(10.dp))

                // Alamat Field
                OutlinedTextField(
                    value = alamat,
                    onValueChange = { alamat = it },
                    label = { Text("Alamat Tempat Tinggal", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Home, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Titik Koordinat GPS Field
                OutlinedTextField(
                    value = titikKoordinat,
                    onValueChange = { titikKoordinat = it },
                    label = { Text("Titik Koordinat GPS (Lat, Long)", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Kategori Dropdown Selector
                ExposedDropdownMenuBox(
                    expanded = isKategoriDropdownExpanded,
                    onExpandedChange = { isKategoriDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = kategori,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Kategori Donatur *", fontSize = 12.sp) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isKategoriDropdownExpanded) },
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    ExposedDropdownMenu(
                        expanded = isKategoriDropdownExpanded,
                        onDismissRequest = { isKategoriDropdownExpanded = false }
                    ) {
                        kategoriOptions.forEach { kat ->
                            DropdownMenuItem(
                                text = { Text(kat, fontSize = 12.sp) },
                                onClick = {
                                    kategori = kat
                                    isKategoriDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Nominal Donasi Rutin
                OutlinedTextField(
                    value = nominalRutin,
                    onValueChange = { nominalRutin = it.filter { char -> char.isDigit() } },
                    label = { Text("Nominal Donasi Rutin (Rp)", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Money, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Action Buttons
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
                            if (nama.isBlank() || nomorTelepon.isBlank()) {
                                validationError = "Nama dan nomor telepon wajib diisi!"
                                return@Button
                            }

                            val doubleNominal = nominalRutin.toDoubleOrNull() ?: 0.0

                            val updatedItem = Donatur(
                                id = donatur?.id ?: "",
                                nama = nama,
                                nomorTelepon = nomorTelepon,
                                email = email,
                                alamat = alamat,
                                geraiWiz = geraiWiz,
                                titikKoordinat = titikKoordinat,
                                statusFotoRumah = "Tersedia",
                                statusFotoKtp = "Tersedia",
                                statusFotoKk = "Tersedia",
                                kategori = kategori,
                                nominalDonasiRutin = doubleNominal,
                                totalDonasi = donatur?.totalDonasi ?: doubleNominal,
                                status = status,
                                tanggalBergabung = donatur?.tanggalBergabung ?: "Hari Ini"
                            )
                            onSave(updatedItem)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(if (isEditing) "Simpan" else "Tambah")
                    }
                }
            }
        }
    }
}
