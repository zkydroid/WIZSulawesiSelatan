package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Money
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.ReceiptLong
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
import com.msd.wiz.wizsulawesiselatan.data.model.Muzakki
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMuzakkiDialog(
    onDismiss: () -> Unit,
    onSave: (Muzakki) -> Unit
) {
    var nama by remember { mutableStateOf("") }
    var nik by remember { mutableStateOf("") }
    var telepon by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var geraiWiz by remember { mutableStateOf("Gerai Pusat Makassar") }
    var jenisZakat by remember { mutableStateOf("Zakat Maal") }
    var nominalText by remember { mutableStateOf("1000000") }
    var metodePembayaran by remember { mutableStateOf("Transfer Bank BSI") }
    var statusVerifikasi by remember { mutableStateOf("Terverifikasi") }

    var isGeraiDropdownExpanded by remember { mutableStateOf(false) }
    var isJenisZakatDropdownExpanded by remember { mutableStateOf(false) }
    var isMetodeDropdownExpanded by remember { mutableStateOf(false) }

    var validationError by remember { mutableStateOf<String?>(null) }

    val jenisZakatOptions = listOf("Zakat Maal", "Zakat Profesi", "Zakat Fitrah", "Infak/Sedekah")
    val metodeOptions = listOf("Transfer Bank BSI", "Transfer Bank Muamalat", "QRIS WIZ", "Tunai Amil")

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
                            Icon(Icons.Default.ReceiptLong, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text(
                            text = "Catat Pembayaran Zakat Baru",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Pencatatan transaksi Zakat Muzakki & kuitansi digital WIZ",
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
                    onValueChange = { input: String ->
                        nama = input
                        validationError = null
                    },
                    label = { Text("Nama Lengkap Muzakki *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // NIK Field
                OutlinedTextField(
                    value = nik,
                    onValueChange = { input: String -> nik = input.filter { char -> char.isDigit() } },
                    label = { Text("NIK Muzakki (Opsional)", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Badge, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Telepon Field
                OutlinedTextField(
                    value = telepon,
                    onValueChange = { input: String -> telepon = input },
                    label = { Text("Nomor WhatsApp / HP *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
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

                // Jenis Zakat Dropdown Selector
                ExposedDropdownMenuBox(
                    expanded = isJenisZakatDropdownExpanded,
                    onExpandedChange = { isJenisZakatDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = jenisZakat,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Jenis Zakat *", fontSize = 12.sp) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isJenisZakatDropdownExpanded) },
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    ExposedDropdownMenu(
                        expanded = isJenisZakatDropdownExpanded,
                        onDismissRequest = { isJenisZakatDropdownExpanded = false }
                    ) {
                        jenisZakatOptions.forEach { type ->
                            DropdownMenuItem(
                                text = { Text(type, fontSize = 12.sp) },
                                onClick = {
                                    jenisZakat = type
                                    isJenisZakatDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Nominal Zakat
                OutlinedTextField(
                    value = nominalText,
                    onValueChange = { input: String -> nominalText = input.filter { char -> char.isDigit() } },
                    label = { Text("Nominal Pembayaran Zakat (Rp) *", fontSize = 12.sp) },
                    leadingIcon = { Icon(Icons.Default.Money, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(18.dp)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Metode Pembayaran Dropdown Selector
                ExposedDropdownMenuBox(
                    expanded = isMetodeDropdownExpanded,
                    onExpandedChange = { isMetodeDropdownExpanded = it }
                ) {
                    OutlinedTextField(
                        value = metodePembayaran,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Metode Pembayaran *", fontSize = 12.sp) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isMetodeDropdownExpanded) },
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    ExposedDropdownMenu(
                        expanded = isMetodeDropdownExpanded,
                        onDismissRequest = { isMetodeDropdownExpanded = false }
                    ) {
                        metodeOptions.forEach { method ->
                            DropdownMenuItem(
                                text = { Text(method, fontSize = 12.sp) },
                                onClick = {
                                    metodePembayaran = method
                                    isMetodeDropdownExpanded = false
                                }
                            )
                        }
                    }
                }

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
                            if (nama.isBlank() || telepon.isBlank() || nominalText.isBlank()) {
                                validationError = "Nama, telepon, dan nominal zakat wajib diisi!"
                                return@Button
                            }

                            val nominalDouble = nominalText.toDoubleOrNull() ?: 0.0
                            val currentDateStr = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID")).format(Date())

                            val newMuzakki = Muzakki(
                                id = "",
                                nama = nama,
                                nik = if (nik.isBlank()) "7371${(1000000000..9999999999).random()}" else nik,
                                jenisZakat = jenisZakat,
                                nominal = nominalDouble,
                                tanggalBayar = currentDateStr,
                                statusVerifikasi = statusVerifikasi,
                                noKuitansi = "",
                                telepon = telepon,
                                email = email,
                                geraiWiz = geraiWiz,
                                metodePembayaran = metodePembayaran
                            )
                            onSave(newMuzakki)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Terbitkan Kuitansi", fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                    }
                }
            }
        }
    }
}
