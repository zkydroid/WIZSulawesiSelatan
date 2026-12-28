package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.Close
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.msd.wiz.wizsulawesiselatan.data.model.DAFTAR_GERAI_SULSEL
import com.msd.wiz.wizsulawesiselatan.data.model.Mustahik
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMustahikDialog(
    onDismiss: () -> Unit,
    onSave: (Mustahik) -> Unit
) {
    var nama by remember { mutableStateOf("") }
    var nik by remember { mutableStateOf("") }
    var kategoriAsnaf by remember { mutableStateOf("Fakir") }
    var alamat by remember { mutableStateOf("") }
    var kotaKabupaten by remember { mutableStateOf("Kota Makassar") }
    var geraiWiz by remember { mutableStateOf("Gerai Pusat Makassar") }
    var programTerima by remember { mutableStateOf("Bantuan Sembako & Santunan Lansia") }
    var totalBantuanText by remember { mutableStateOf("2500000") }
    var statusPenyaluran by remember { mutableStateOf("Terlayani") }

    var isGeraiDropdownExpanded by remember { mutableStateOf(false) }
    var isAsnafDropdownExpanded by remember { mutableStateOf(false) }

    var validationError by remember { mutableStateOf<String?>(null) }

    val asnafOptions = listOf("Fakir", "Miskin", "Fisabilillah", "Gharim", "Mualaf", "Riqab", "Ibnus Sabil", "Amil")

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
                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.VolunteerActivism, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = "Form Pendaftaran Mustahik Baru",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Registrasi data calon penerima manfaat Zakat WIZ Sulsel",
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
                    onValueChange = { newValue: String ->
                        nama = newValue
                        validationError = null
                    },
                    label = { Text("Nama Lengkap Mustahik *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // NIK Field
                OutlinedTextField(
                    value = nik,
                    onValueChange = { newValue: String -> nik = newValue.filter { char -> char.isDigit() } },
                    label = { Text("NIK Mustahik *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Badge, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Gerai WIZ Dropdown Selector
                ExposedDropdownMenuBox(
                    expanded = isGeraiDropdownExpanded,
                    onExpandedChange = { isGeraiDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = geraiWiz,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Gerai WIZ Wilayah *", fontSize = 12.sp) },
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

                // Kategori Asnaf Dropdown Selector
                ExposedDropdownMenuBox(
                    expanded = isAsnafDropdownExpanded,
                    onExpandedChange = { isAsnafDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = kategoriAsnaf,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Kategori Asnaf Zakat *", fontSize = 12.sp) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isAsnafDropdownExpanded) },
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    ExposedDropdownMenu(
                        expanded = isAsnafDropdownExpanded,
                        onDismissRequest = { isAsnafDropdownExpanded = false }
                    ) {
                        asnafOptions.forEach { asnaf ->
                            DropdownMenuItem(
                                text = { Text(asnaf, fontSize = 12.sp) },
                                onClick = {
                                    kategoriAsnaf = asnaf
                                    isAsnafDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Alamat Field
                OutlinedTextField(
                    value = alamat,
                    onValueChange = { newValue: String -> alamat = newValue },
                    label = { Text("Alamat Tempat Tinggal", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Home, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Nominal Bantuan
                OutlinedTextField(
                    value = totalBantuanText,
                    onValueChange = { newValue: String -> totalBantuanText = newValue.filter { char -> char.isDigit() } },
                    label = { Text("Estimasi Nominal Bantuan (Rp) *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Money, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Buttons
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
                            if (nama.isBlank() || nik.isBlank() || totalBantuanText.isBlank()) {
                                validationError = "Nama, NIK, dan nominal bantuan wajib diisi!"
                                return@Button
                            }

                            val bantuanDouble = totalBantuanText.toDoubleOrNull() ?: 0.0
                            val currentDateStr = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID")).format(Date())

                            val newMustahik = Mustahik(
                                id = "",
                                nama = nama,
                                nik = nik,
                                kategoriAsnaf = kategoriAsnaf,
                                alamat = if (alamat.isBlank()) "Sulawesi Selatan" else alamat,
                                kotaKabupaten = kotaKabupaten,
                                geraiWiz = geraiWiz,
                                statusPenyaluran = statusPenyaluran,
                                totalBantuan = bantuanDouble,
                                programTerima = programTerima,
                                tanggalBantuan = currentDateStr
                            )
                            onSave(newMustahik)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Daftarkan")
                    }
                }
            }
        }
    }
}
