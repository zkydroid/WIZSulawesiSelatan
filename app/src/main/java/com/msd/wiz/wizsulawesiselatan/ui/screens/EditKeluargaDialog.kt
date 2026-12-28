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
import androidx.compose.material.icons.filled.FamilyRestroom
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
import com.msd.wiz.wizsulawesiselatan.data.model.FamilyMemberItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditKeluargaDialog(
    amilProfile: AmilPegawai,
    onDismiss: () -> Unit,
    onSave: (AmilPegawai) -> Unit
) {
    var namaIstriSuami by remember { mutableStateOf(amilProfile.keluarga.namaIstriSuami) }
    val familyListState = remember { mutableStateOf(amilProfile.familyMemberList.toMutableList()) }

    var newRelationType by remember { mutableStateOf("anak") } // "istri", "suami", "anak"
    var newMemberName by remember { mutableStateOf("") }
    var newMemberDob by remember { mutableStateOf("") }
    var newMemberNotes by remember { mutableStateOf("") }

    var isRelationDropdownExpanded by remember { mutableStateOf(false) }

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
                            Icon(Icons.Default.FamilyRestroom, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Edit Data Anggota Keluarga API", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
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

                Text(text = "Daftar Anggota Keluarga / Anak API:", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)

                Spacer(modifier = Modifier.height(6.dp))

                familyListState.value.forEachIndexed { index, member ->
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
                                Text(
                                    text = "${member.name} [${member.relationshipType.uppercase()}]",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                val dob = member.dateOfBirth?.takeIf { it.isNotBlank() }?.let { "Tgl Lahir: $it" } ?: ""
                                val notes = member.notes?.takeIf { it.isNotBlank() }?.let { " • $it" } ?: ""
                                if (dob.isNotBlank() || notes.isNotBlank()) {
                                    Text(
                                        text = "$dob$notes",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            IconButton(
                                onClick = { familyListState.value.removeAt(index) },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Hapus Anggota",
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Add Family Member Form
                Text(text = "+ Tambah Anggota Keluarga / Anak:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                Spacer(modifier = Modifier.height(4.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    ExposedDropdownMenuBox(
                        expanded = isRelationDropdownExpanded,
                        onExpandedChange = { isRelationDropdownExpanded = it },
                        modifier = Modifier.weight(1f)
                    ) {
                        OutlinedTextField(
                            value = newRelationType.uppercase(),
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Hubungan", fontSize = 10.sp) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isRelationDropdownExpanded) },
                            modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable).fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )
                        ExposedDropdownMenu(
                            expanded = isRelationDropdownExpanded,
                            onDismissRequest = { isRelationDropdownExpanded = false }
                        ) {
                            listOf("anak", "istri", "suami", "orangtua").forEach { rel ->
                                DropdownMenuItem(
                                    text = { Text(rel.uppercase(), fontSize = 11.sp) },
                                    onClick = { newRelationType = rel; isRelationDropdownExpanded = false }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = newMemberName,
                        onValueChange = { newMemberName = it },
                        label = { Text("Nama Lengkap", fontSize = 10.sp) },
                        singleLine = true,
                        modifier = Modifier.weight(1.5f),
                        shape = RoundedCornerShape(10.dp)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                OutlinedTextField(
                    value = newMemberDob,
                    onValueChange = { newMemberDob = it },
                    label = { Text("Tgl Lahir (YYYY-MM-DD)", fontSize = 11.sp) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Button(
                    onClick = {
                        if (newMemberName.isNotBlank()) {
                            val newItem = FamilyMemberItem(
                                id = (familyListState.value.maxOfOrNull { it.id } ?: 0) + 1,
                                relationshipType = newRelationType,
                                name = newMemberName,
                                dateOfBirth = newMemberDob.ifBlank { null },
                                notes = null
                            )
                            familyListState.value.add(newItem)
                            newMemberName = ""
                            newMemberDob = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary, contentColor = MaterialTheme.colorScheme.onPrimary),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Tambah Anggota Keluarga", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                        Text("Tutup", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Button(
                        onClick = {
                            val updatedChildren = familyListState.value
                                .filter { it.relationshipType.equals("anak", ignoreCase = true) }
                                .map { "${it.name} (${it.dateOfBirth?.take(4) ?: ""})" }

                            val updated = amilProfile.copy(
                                keluarga = amilProfile.keluarga.copy(
                                    namaIstriSuami = namaIstriSuami,
                                    daftarAnak = if (updatedChildren.isNotEmpty()) updatedChildren else amilProfile.keluarga.daftarAnak
                                ),
                                familyMemberList = familyListState.value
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
