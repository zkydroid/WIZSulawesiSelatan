package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FamilyRestroom
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.msd.wiz.wizsulawesiselatan.data.model.AmilPegawai
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreen

@Composable
fun EditKeluargaDialog(
    amilProfile: AmilPegawai,
    onDismiss: () -> Unit,
    onSave: (AmilPegawai) -> Unit
) {
    var namaIstriSuami by remember { mutableStateOf(amilProfile.keluarga.namaIstriSuami) }
    val daftarAnakState = remember { mutableStateOf(amilProfile.keluarga.daftarAnak.toMutableList()) }

    var namaAnakInput by remember { mutableStateOf("") }
    var umurAnakInput by remember { mutableStateOf("") }

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnClickOutside = false, dismissOnBackPress = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .border(width = 1.dp, color = WizPrimaryGreen.copy(alpha = 0.2f), shape = RoundedCornerShape(24.dp)),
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
                        color = WizPrimaryGreen.copy(alpha = 0.12f),
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.FamilyRestroom, contentDescription = null, tint = WizPrimaryGreen, modifier = Modifier.size(20.dp))
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Edit Data Keluarga & Daftar Anak", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = WizPrimaryGreen)
                }

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = namaIstriSuami,
                    onValueChange = { namaIstriSuami = it },
                    label = { Text("Nama Pasangan (Istri / Suami)", fontSize = 12.sp) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "Daftar Anak & Usia (Tahun):", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = WizPrimaryGreen)

                daftarAnakState.value.forEachIndexed { index, anak ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "• $anak", fontSize = 12.sp, modifier = Modifier.weight(1f))
                        IconButton(onClick = { daftarAnakState.value.removeAt(index) }, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Add child with Age/Umur input
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = namaAnakInput,
                        onValueChange = { namaAnakInput = it },
                        placeholder = { Text("Nama Anak", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.weight(1.5f),
                        shape = RoundedCornerShape(10.dp)
                    )

                    OutlinedTextField(
                        value = umurAnakInput,
                        onValueChange = { umurAnakInput = it.filter { ch -> ch.isDigit() } },
                        placeholder = { Text("Usia (Thn)", fontSize = 11.sp) },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp)
                    )

                    Button(
                        onClick = {
                            if (namaAnakInput.isNotBlank()) {
                                val usiaStr = if (umurAnakInput.isNotBlank()) "$umurAnakInput Thn" else "Usia tdk diisi"
                                daftarAnakState.value.add("$namaAnakInput ($usiaStr)")
                                namaAnakInput = ""
                                umurAnakInput = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Tambah", modifier = Modifier.size(16.dp))
                        Text("Tambah", fontSize = 11.sp)
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                        Text("Tutup", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Button(
                        onClick = {
                            val updated = amilProfile.copy(
                                keluarga = amilProfile.keluarga.copy(namaIstriSuami = namaIstriSuami, daftarAnak = daftarAnakState.value)
                            )
                            onSave(updated)
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Simpan", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
