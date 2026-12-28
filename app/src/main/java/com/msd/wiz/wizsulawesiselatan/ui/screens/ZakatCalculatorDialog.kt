package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Money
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
import java.text.NumberFormat
import java.util.Locale

@Composable
fun ZakatCalculatorDialog(
    onDismiss: () -> Unit,
    onProceedToPay: (Double, String) -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) } // 0: Zakat Profesi, 1: Zakat Maal

    // Zakat Profesi Inputs
    var gajiUtamaText by remember { mutableStateOf("10000000") }
    var bonusText by remember { mutableStateOf("0") }
    var pengeluaranText by remember { mutableStateOf("2000000") }

    // Zakat Maal Inputs
    var totalHartaText by remember { mutableStateOf("120000000") }

    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

    // Nishab Standards (Setara 85 gr Emas ≈ Rp 102.000.000 / tahun, Rp 8.500.000 / bulan)
    val nishabBulanan = 8500000.0
    val nishabTahunan = 102000000.0

    val gaji = gajiUtamaText.toDoubleOrNull() ?: 0.0
    val bonus = bonusText.toDoubleOrNull() ?: 0.0
    val pengeluaran = pengeluaranText.toDoubleOrNull() ?: 0.0
    val bersihBulanan = (gaji + bonus - pengeluaran).coerceAtLeast(0.0)

    val isProfesiWajib = bersihBulanan >= nishabBulanan
    val nominalZakatProfesi = if (isProfesiWajib) bersihBulanan * 0.025 else 0.0

    val totalHarta = totalHartaText.toDoubleOrNull() ?: 0.0
    val isMaalWajib = totalHarta >= nishabTahunan
    val nominalZakatMaal = if (isMaalWajib) totalHarta * 0.025 else 0.0

    val activeNominal = if (selectedTab == 0) nominalZakatProfesi else nominalZakatMaal
    val activeIsWajib = if (selectedTab == 0) isProfesiWajib else isMaalWajib
    val activeType = if (selectedTab == 0) "Zakat Profesi" else "Zakat Maal"

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnClickOutside = false, dismissOnBackPress = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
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
                    Icon(
                        imageVector = Icons.Default.Calculate,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Kalkulator Zakat Syariah",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Tab Switcher
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Zakat Profesi", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Zakat Maal / Harta", fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (selectedTab == 0) {
                    // Zakat Profesi Inputs
                    OutlinedTextField(
                        value = gajiUtamaText,
                        onValueChange = { newValue: String -> gajiUtamaText = newValue.filter { char -> char.isDigit() } },
                        label = { Text("Pendapatan Utama Per Bulan (Rp)") },
                        leadingIcon = { Icon(Icons.Default.Money, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = bonusText,
                        onValueChange = { newValue: String -> bonusText = newValue.filter { char -> char.isDigit() } },
                        label = { Text("Bonus / Pendapatan Lainnya (Rp)") },
                        leadingIcon = { Icon(Icons.Default.Money, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = pengeluaranText,
                        onValueChange = { newValue: String -> pengeluaranText = newValue.filter { char -> char.isDigit() } },
                        label = { Text("Pengeluaran Kebutuhan Pokok (Rp)") },
                        leadingIcon = { Icon(Icons.Default.Money, contentDescription = null, tint = MaterialTheme.colorScheme.secondary) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                } else {
                    // Zakat Maal Inputs
                    OutlinedTextField(
                        value = totalHartaText,
                        onValueChange = { newValue: String -> totalHartaText = newValue.filter { char -> char.isDigit() } },
                        label = { Text("Total Tabungan / Deposito / Emas (Rp)") },
                        leadingIcon = { Icon(Icons.Default.Money, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Calculated Result Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = if (activeIsWajib) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (activeIsWajib) Icons.Default.CheckCircle else Icons.Default.Info,
                                contentDescription = null,
                                tint = if (activeIsWajib) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (activeIsWajib) "Status: WAJIB BERZAKAT (2.5%)" else "Status: Belum Wajib Zakat (Disarankan Infak)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (activeIsWajib) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Kewajiban Zakat Anda:",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Text(
                            text = currencyFormat.format(activeNominal),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = if (selectedTab == 0) "Standar Nishab Bulanan: Rp 8.500.000" else "Standar Nishab Tahunan: Rp 102.000.000 (85gr Emas)",
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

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
                        onClick = { onProceedToPay(activeNominal, activeType) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Salurkan ➔",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
