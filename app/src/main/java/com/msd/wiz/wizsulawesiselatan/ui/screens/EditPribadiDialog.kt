package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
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
import com.msd.wiz.wizsulawesiselatan.data.model.AddressItem
import com.msd.wiz.wizsulawesiselatan.data.model.AmilPegawai
import com.msd.wiz.wizsulawesiselatan.data.model.DAFTAR_GERAI_SULSEL

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditPribadiDialog(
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

    val addressesState = remember { mutableStateOf(amilProfile.addresses.toMutableList()) }
    var newAddressType by remember { mutableStateOf("Domisili") }
    var newAddressText by remember { mutableStateOf("") }
    var newPostalCode by remember { mutableStateOf("") }
    var newIsPrimary by remember { mutableStateOf(false) }

    var isGeraiDropdownExpanded by remember { mutableStateOf(false) }
    var isTypeDropdownExpanded by remember { mutableStateOf(false) }
    var validationError by remember { mutableStateOf<String?>(null) }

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
                Row(verticalAlignment = Alignment.CenterVertically) {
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
                    Text(text = "Edit Data Pribadi & Alamat API", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
                }

                Spacer(modifier = Modifier.height(14.dp))

                if (validationError != null) {
                    Surface(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(text = validationError!!, color = MaterialTheme.colorScheme.onErrorContainer, modifier = Modifier.padding(10.dp), fontSize = 12.sp)
                    }
                }

                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it; validationError = null },
                    label = { Text("Nama Lengkap Amil *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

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
                        label = { Text("Tgl Lahir (YYYY-MM-DD)", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.weight(1.2f),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = nomorTelepon,
                    onValueChange = { nomorTelepon = it },
                    label = { Text("Nomor Telepon / WhatsApp *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email WIZ *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                ExposedDropdownMenuBox(
                    expanded = isGeraiDropdownExpanded,
                    onExpandedChange = { isGeraiDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = geraiWiz,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Gerai Penugasan *", fontSize = 12.sp) },
                        leadingIcon = { Icon(Icons.Default.HomeWork, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isGeraiDropdownExpanded) },
                        modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable).fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = isGeraiDropdownExpanded,
                        onDismissRequest = { isGeraiDropdownExpanded = false }
                    ) {
                        DAFTAR_GERAI_SULSEL.forEach { gerai ->
                            DropdownMenuItem(
                                text = { Text(gerai, fontSize = 12.sp) },
                                onClick = { geraiWiz = gerai; isGeraiDropdownExpanded = false }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Addresses CRUD Section
                Text(text = "Daftar Alamat API (KTP / Domisili):", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)

                Spacer(modifier = Modifier.height(6.dp))

                addressesState.value.forEachIndexed { index, addr ->
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                val tagPrimary = if (addr.isPrimary) " (Utama)" else ""
                                Text(
                                    text = "${addr.addressType}$tagPrimary",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${addr.address} ${if (addr.postalCode.isNotBlank()) "(${addr.postalCode})" else ""}",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            IconButton(
                                onClick = { addressesState.value.removeAt(index) },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Hapus Alamat",
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Add Address Subform
                Text(text = "+ Tambah Alamat Baru:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                Spacer(modifier = Modifier.height(4.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ExposedDropdownMenuBox(
                        expanded = isTypeDropdownExpanded,
                        onExpandedChange = { isTypeDropdownExpanded = it },
                        modifier = Modifier.weight(1f)
                    ) {
                        OutlinedTextField(
                            value = newAddressType,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Tipe", fontSize = 10.sp) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isTypeDropdownExpanded) },
                            modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable).fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )
                        ExposedDropdownMenu(
                            expanded = isTypeDropdownExpanded,
                            onDismissRequest = { isTypeDropdownExpanded = false }
                        ) {
                            listOf("KTP", "Domisili", "Kantor").forEach { t ->
                                DropdownMenuItem(
                                    text = { Text(t, fontSize = 11.sp) },
                                    onClick = { newAddressType = t; isTypeDropdownExpanded = false }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = newPostalCode,
                        onValueChange = { newPostalCode = it },
                        label = { Text("Kode Pos", fontSize = 10.sp) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = newAddressText,
                    onValueChange = { newAddressText = it },
                    label = { Text("Jalan / Kelurahan / Kecamatan", fontSize = 11.sp) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Button(
                    onClick = {
                        if (newAddressText.isNotBlank()) {
                            val newAddr = AddressItem(
                                id = (addressesState.value.maxOfOrNull { it.id } ?: 0) + 1,
                                addressType = newAddressType,
                                address = newAddressText,
                                postalCode = newPostalCode,
                                isPrimary = addressesState.value.isEmpty()
                            )
                            addressesState.value.add(newAddr)
                            newAddressText = ""
                            newPostalCode = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Tambah Alamat Ke Daftar", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                        Text("Tutup", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Button(
                        onClick = {
                            if (nama.isBlank() || nomorTelepon.isBlank() || email.isBlank()) {
                                validationError = "Nama, nomor telepon, dan email wajib diisi!"
                                return@Button
                            }
                            val updated = amilProfile.copy(
                                nomorTelepon = nomorTelepon,
                                email = email,
                                geraiWiz = geraiWiz,
                                pribadi = amilProfile.pribadi.copy(
                                    nama = nama,
                                    tempatLahir = tempatLahir,
                                    tanggalLahir = tanggalLahir,
                                    alamat = addressesState.value.firstOrNull { it.isPrimary }?.address ?: alamat
                                ),
                                addresses = addressesState.value
                            )
                            onSave(updated)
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
