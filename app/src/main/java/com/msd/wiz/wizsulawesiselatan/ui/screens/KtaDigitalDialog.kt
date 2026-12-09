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
import androidx.compose.material.icons.filled.FlipCameraAndroid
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
import androidx.compose.ui.text.style.TextOverflow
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
        properties = DialogProperties(
            dismissOnClickOutside = false,
            dismissOnBackPress = false,
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .wrapContentHeight(),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 20.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(18.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Header Action Bar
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
                                text = "KTA Digital Landscape Amil WIZ",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = WizPrimaryGreen
                            )
                            Text(
                                text = "Kartu Tanda Amil Zakat Format Horisontal Resmi",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Card Flip Button
                    OutlinedButton(
                        onClick = { isFrontCard = !isFrontCard },
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.FlipCameraAndroid,
                            contentDescription = "Putar",
                            tint = WizOrangeAccent,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isFrontCard) "Sisi Belakang ➔" else "↺ Sisi Depan",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = WizOrangeAccent
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // HIGH-END LANDSCAPE (HORIZONTAL ASPECT RATIO) PHYSICAL ID CARD
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.68f) // Horizontal ID Card Aspect Ratio (e.g. CR-80 card)
                        .border(
                            width = 2.dp,
                            brush = Brush.linearGradient(
                                colors = listOf(WizOrangeAccent, WizPrimaryGreen, WizOrangeAccent)
                            ),
                            shape = RoundedCornerShape(18.dp)
                        ),
                    shape = RoundedCornerShape(18.dp),
                    shadowElevation = 12.dp
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        WizPrimaryGreenDark,
                                        WizPrimaryGreen,
                                        WizPrimaryGreenDark
                                    )
                                )
                            )
                            .padding(14.dp)
                    ) {
                        if (isFrontCard) {
                            // SISI DEPAN LANDSCAPE
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                // Top Header Brand
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = Color.White,
                                            modifier = Modifier.padding(end = 6.dp)
                                        ) {
                                            Text(
                                                text = " WIZ ",
                                                fontWeight = FontWeight.Black,
                                                fontSize = 11.sp,
                                                color = WizPrimaryGreen
                                            )
                                        }
                                        Column {
                                            Text(
                                                text = "LAZNAS WAHDAH INSPIRASI ZAKAT",
                                                fontWeight = FontWeight.Black,
                                                fontSize = 11.sp,
                                                color = Color.White,
                                                letterSpacing = 0.5.sp
                                            )
                                            Text(
                                                text = "SK KEMENAG RI NO. 512 TAHUN 2019 • PERWAKILAN SULSEL",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 8.sp,
                                                color = WizOrangeAccent
                                            )
                                        }
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = WizOrangeAccent
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Verified,
                                                contentDescription = "Verified",
                                                tint = Color.White,
                                                modifier = Modifier.size(11.dp)
                                            )
                                            Spacer(modifier = Modifier.width(3.dp))
                                            Text(
                                                text = "AMIL RESMI",
                                                fontSize = 8.sp,
                                                fontWeight = FontWeight.Black,
                                                color = Color.White
                                            )
                                        }
                                    }
                                }

                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 4.dp),
                                    color = Color.White.copy(alpha = 0.25f)
                                )

                                // Main Content Layout: Photo (Left) + Details (Middle) + QR Scanner (Right)
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .weight(1f),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    // Left: Photo Avatar
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = Color.White,
                                        border = androidx.compose.foundation.BorderStroke(2.dp, WizOrangeAccent),
                                        modifier = Modifier
                                            .size(72.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                    ) {
                                        NetworkAvatarImage(
                                            imageUrl = session.avatarUrl.ifBlank { session.berkas.fotoProfilUrl },
                                            contentDescription = session.pribadi.nama,
                                            modifier = Modifier.fillMaxSize(),
                                            placeholderTint = WizPrimaryGreen,
                                            placeholderSize = 40.dp
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    // Middle: Name, Code, Role, Gerai
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = session.pribadi.nama,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = Color.White,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "Kode Amil: ${session.code} • ID #${session.idAmil}",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp,
                                            color = WizOrangeAccent
                                        )
                                        Text(
                                            text = session.peranJabatan,
                                            fontSize = 10.sp,
                                            color = Color.White.copy(alpha = 0.95f),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = session.geraiWiz,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color.White.copy(alpha = 0.8f)
                                        )
                                        Text(
                                            text = "TMT Bertugas: ${session.startedAt}",
                                            fontSize = 8.sp,
                                            color = Color.White.copy(alpha = 0.7f)
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(8.dp))

                                    // Right: QR Code Scanner Matrix Canvas & Hologram Security Badge
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = Color.White,
                                            modifier = Modifier.padding(bottom = 4.dp)
                                        ) {
                                            Canvas(modifier = Modifier.size(54.dp).padding(4.dp)) {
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
                                        }

                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = Icons.Default.Shield,
                                                contentDescription = "Hologram Security",
                                                tint = WizOrangeAccent,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Spacer(modifier = Modifier.width(2.dp))
                                            Text(
                                                text = "VERIFIED KTA",
                                                fontSize = 7.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )
                                        }
                                    }
                                }

                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 4.dp),
                                    color = Color.White.copy(alpha = 0.25f)
                                )

                                // Bottom Footer
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Status: ${session.status.uppercase()} BERTUGAS",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 9.sp,
                                        color = WizOrangeAccent
                                    )
                                    Text(
                                        text = "WIZ Sulawesi Selatan • Masa Berlaku s/d Dec 2028",
                                        fontSize = 8.sp,
                                        color = Color.White.copy(alpha = 0.85f)
                                    )
                                }
                            }
                        } else {
                            // SISI BELAKANG LANDSCAPE
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "KETENTUAN & SYARAT PENUGASAN AMIL RESMI WIZ",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    color = WizOrangeAccent
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = "1. Kartu Tanda Amil (KTA) ini merupakan dokumen resmi penugasan amil zakat WIZ.",
                                        fontSize = 8.sp,
                                        color = Color.White.copy(alpha = 0.9f)
                                    )
                                    Text(
                                        text = "2. Amil berhak menerima, mengelola, & menyalurkan ZISKA sesuai syariat Islam.",
                                        fontSize = 8.sp,
                                        color = Color.White.copy(alpha = 0.9f)
                                    )
                                    Text(
                                        text = "3. Wajib mematuhi Kode Etik Amil Zakat & Undang-Undang Pengelolaan Zakat RI.",
                                        fontSize = 8.sp,
                                        color = Color.White.copy(alpha = 0.9f)
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("SK Amanah Kerja:", fontSize = 8.sp, color = WizOrangeAccent)
                                        Text(session.berkas.nomorSkAmanah, fontSize = 8.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                        Text("Tgl SK: ${session.berkas.tanggalSkAmanah}", fontSize = 8.sp, color = Color.White.copy(alpha = 0.8f))
                                    }

                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text("Pengesahan Pusat", fontSize = 8.sp, color = Color.White.copy(alpha = 0.8f))
                                        Text("Ketua WIZ Sulsel", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                        Surface(
                                            shape = RoundedCornerShape(4.dp),
                                            color = WizOrangeAccent.copy(alpha = 0.2f)
                                        ) {
                                            Text(
                                                text = " [TERMETERAL DOKUMEN] ",
                                                fontSize = 7.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = WizOrangeAccent
                                            )
                                        }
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
