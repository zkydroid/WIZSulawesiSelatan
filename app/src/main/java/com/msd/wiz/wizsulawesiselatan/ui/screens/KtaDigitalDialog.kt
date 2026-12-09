package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.msd.wiz.wizsulawesiselatan.data.model.AmilPegawai
import com.msd.wiz.wizsulawesiselatan.ui.components.NetworkAvatarImage
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizOrangeAccent
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreen
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreenDark

@Composable
fun KtaDigitalDialog(
    session: AmilPegawai,
    onDismiss: () -> Unit,
    onDownload: () -> Unit
) {
    var isFrontCard by remember { mutableStateOf(true) }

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
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = WizPrimaryGreen.copy(alpha = 0.12f),
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Badge,
                                    contentDescription = null,
                                    tint = WizPrimaryGreen,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "KTA Digital Amil Resmi WIZ",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = WizPrimaryGreen
                            )
                            Text(
                                text = "Kartu Tanda Amil Zakat Terverifikasi",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Card Flip Button
                    TextButton(
                        onClick = { isFrontCard = !isFrontCard },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = if (isFrontCard) "Lihat Belakang ➔" else "↺ Lihat Depan",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = WizOrangeAccent
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Official High-End KTA Card Design
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 2.dp,
                            brush = Brush.linearGradient(
                                colors = listOf(WizOrangeAccent, WizPrimaryGreen, WizOrangeAccent)
                            ),
                            shape = RoundedCornerShape(20.dp)
                        ),
                    shape = RoundedCornerShape(20.dp),
                    shadowElevation = 10.dp
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        WizPrimaryGreenDark,
                                        WizPrimaryGreen,
                                        WizPrimaryGreenDark
                                    )
                                )
                            )
                            .padding(18.dp)
                    ) {
                        if (isFrontCard) {
                            // DEPAN KTA
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                // Header Badge & SK
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "LAZNAS WAHDAH INSPIRASI ZAKAT",
                                            fontWeight = FontWeight.Black,
                                            fontSize = 12.sp,
                                            color = Color.White,
                                            letterSpacing = 0.5.sp
                                        )
                                        Text(
                                            text = "SK KEMENAG RI NO. 512 TAHUN 2019",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 9.sp,
                                            color = WizOrangeAccent
                                        )
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = WizOrangeAccent
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Verified,
                                                contentDescription = "Verified",
                                                tint = Color.White,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Spacer(modifier = Modifier.width(3.dp))
                                            Text(
                                                text = "RESMI",
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Black,
                                                color = Color.White
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                // Avatar & Details
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color.White,
                                        border = androidx.compose.foundation.BorderStroke(2.dp, WizOrangeAccent),
                                        modifier = Modifier
                                            .size(68.dp)
                                            .clip(CircleShape)
                                    ) {
                                        NetworkAvatarImage(
                                            imageUrl = session.avatarUrl.ifBlank { session.berkas.fotoProfilUrl },
                                            contentDescription = session.pribadi.nama,
                                            modifier = Modifier.fillMaxSize(),
                                            placeholderTint = WizPrimaryGreen,
                                            placeholderSize = 38.dp
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = session.pribadi.nama,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "Kode Amil: ${session.code} • ID: ${session.idAmil}",
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 11.sp,
                                            color = WizOrangeAccent
                                        )
                                        Text(
                                            text = session.peranJabatan,
                                            fontSize = 11.sp,
                                            color = Color.White.copy(alpha = 0.95f)
                                        )
                                        Text(
                                            text = session.geraiWiz,
                                            fontSize = 10.sp,
                                            color = Color.White.copy(alpha = 0.8f)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                // QR Code Scanner & Hologram Badge
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color.White, shape = RoundedCornerShape(12.dp))
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    // Simulated Matrix QR Code Canvas
                                    Canvas(modifier = Modifier.size(54.dp)) {
                                        val sizePx = size.width
                                        val cellSize = sizePx / 5f

                                        drawRect(Color.Black, Offset(0f, 0f), Size(cellSize * 2, cellSize * 2))
                                        drawRect(Color.White, Offset(cellSize * 0.5f, cellSize * 0.5f), Size(cellSize, cellSize))

                                        drawRect(Color.Black, Offset(cellSize * 3, 0f), Size(cellSize * 2, cellSize * 2))
                                        drawRect(Color.White, Offset(cellSize * 3.5f, cellSize * 0.5f), Size(cellSize, cellSize))

                                        drawRect(Color.Black, Offset(0f, cellSize * 3), Size(cellSize * 2, cellSize * 2))
                                        drawRect(Color.White, Offset(cellSize * 0.5f, cellSize * 3.5f), Size(cellSize, cellSize))

                                        drawRect(Color.Black, Offset(cellSize * 2.5f, cellSize * 2.5f), Size(cellSize, cellSize))
                                        drawRect(Color.Black, Offset(cellSize * 4f, cellSize * 4f), Size(cellSize, cellSize))
                                    }

                                    Column(
                                        modifier = Modifier
                                            .padding(start = 10.dp)
                                            .weight(1f),
                                        horizontalAlignment = Alignment.Start
                                    ) {
                                        Text(
                                            text = "SCAN UNTUK VERIFIKASI KTA",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 9.sp,
                                            color = WizPrimaryGreen
                                        )
                                        Text(
                                            text = "Status: ${session.status.uppercase()} BERTUGAS",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp,
                                            color = WizOrangeAccent
                                        )
                                        Text(
                                            text = "TMT Amil: ${session.startedAt}",
                                            fontSize = 9.sp,
                                            color = Color.DarkGray
                                        )
                                    }

                                    Icon(
                                        imageVector = Icons.Default.Shield,
                                        contentDescription = "Hologram Security",
                                        tint = WizOrangeAccent,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        } else {
                            // BELAKANG KTA
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.Start
                            ) {
                                Text(
                                    text = "KETENTUAN & HAK AMIL RESMI WIZ",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = WizOrangeAccent
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "1. Kartu ini merupakan bukti sah penugasan Amil Zakat WIZ Sulsel.",
                                    fontSize = 10.sp,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = "2. Berhak menghimpun & menyalurkan ZISKA sesuai syariat Islam.",
                                    fontSize = 10.sp,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = "3. Wajib mematuhi SOP dan Kode Etik Amil Zakat Nasional.",
                                    fontSize = 10.sp,
                                    color = Color.White.copy(alpha = 0.9f)
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("SK Amanah Penugasan:", fontSize = 9.sp, color = WizOrangeAccent)
                                        Text(session.berkas.nomorSkAmanah, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                        Text("Tgl SK: ${session.berkas.tanggalSkAmanah}", fontSize = 9.sp, color = Color.White.copy(alpha = 0.8f))
                                    }

                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("Pengesahan Pusat", fontSize = 9.sp, color = Color.White.copy(alpha = 0.8f))
                                        Text("Ketua WIZ Sulsel", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Bottom Action Buttons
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
                        onClick = onDownload,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Unduh KTA", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
