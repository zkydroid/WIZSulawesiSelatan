package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MarkEmailRead
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizOrangeAccent
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TwoFactorAuthDialog(
    initialEmail: String,
    initialPhone: String,
    generatedOtp: String,
    onSendOtp: (channel: String, destination: String) -> Unit,
    onVerifyOtp: (otpCode: String) -> Boolean,
    onDismiss: () -> Unit,
    onSuccess: () -> Unit
) {
    var selectedChannel by remember { mutableStateOf("WhatsApp") } // "WhatsApp" or "Email"
    var destinationInput by remember { mutableStateOf(initialPhone) }

    var otpDigit1 by remember { mutableStateOf("") }
    var otpDigit2 by remember { mutableStateOf("") }
    var otpDigit3 by remember { mutableStateOf("") }
    var otpDigit4 by remember { mutableStateOf("") }
    var otpDigit5 by remember { mutableStateOf("") }
    var otpDigit6 by remember { mutableStateOf("") }

    var fullOtpCode by remember { mutableStateOf("") }
    var isOtpSent by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var activeOtpHint by remember { mutableStateOf(generatedOtp) }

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
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Icon & Title
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = WizPrimaryGreen.copy(alpha = 0.12f),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Security,
                            contentDescription = null,
                            tint = WizPrimaryGreen,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Autentikasi Dua Faktor (2FA)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = WizPrimaryGreen,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "Langkah verifikasi keamanan tambahan untuk melindungi akun Amil WIZ Anda",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(14.dp))

                if (errorMessage != null) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = errorMessage!!,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(10.dp),
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // STEP 1: PILIH METODE PENGIRIMAN OTP
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "1. Pilih Saluran Pengiriman Kode OTP:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = WizPrimaryGreen
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = selectedChannel == "WhatsApp",
                                onClick = {
                                    selectedChannel = "WhatsApp"
                                    destinationInput = initialPhone
                                    isOtpSent = false
                                },
                                label = { Text("WhatsApp", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(14.dp)) },
                                modifier = Modifier.weight(1f),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = WizPrimaryGreen,
                                    selectedLabelColor = Color.White
                                )
                            )

                            FilterChip(
                                selected = selectedChannel == "Email",
                                onClick = {
                                    selectedChannel = "Email"
                                    destinationInput = initialEmail
                                    isOtpSent = false
                                },
                                label = { Text("Email", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                                leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(14.dp)) },
                                modifier = Modifier.weight(1f),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = WizPrimaryGreen,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = destinationInput,
                            onValueChange = { destinationInput = it; isOtpSent = false },
                            label = { Text(if (selectedChannel == "WhatsApp") "Nomor WA Penerima *" else "Email Penerima *", fontSize = 11.sp) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = if (selectedChannel == "WhatsApp") KeyboardType.Phone else KeyboardType.Email,
                                imeAction = ImeAction.Done
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                if (destinationInput.isBlank()) {
                                    errorMessage = "Tujuan pengiriman OTP tidak boleh kosong!"
                                    return@Button
                                }
                                onSendOtp(selectedChannel, destinationInput)
                                isOtpSent = true
                                activeOtpHint = generatedOtp
                                errorMessage = null
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = WizOrangeAccent),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(vertical = 6.dp)
                        ) {
                            Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isOtpSent) "Kirim Ulang Kode OTP (6 Digit)" else "Kirim Kode OTP (6 Digit)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // STEP 2: INPUT 6-DIGIT OTP
                Text(
                    text = "2. Masukkan 6-Digit Kode OTP:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    color = WizPrimaryGreen,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                // 6 Pin Digit Input Boxes
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OtpDigitBox(value = otpDigit1, onValueChange = { if (it.length <= 1) otpDigit1 = it }, modifier = Modifier.weight(1f))
                    OtpDigitBox(value = otpDigit2, onValueChange = { if (it.length <= 1) otpDigit2 = it }, modifier = Modifier.weight(1f))
                    OtpDigitBox(value = otpDigit3, onValueChange = { if (it.length <= 1) otpDigit3 = it }, modifier = Modifier.weight(1f))
                    OtpDigitBox(value = otpDigit4, onValueChange = { if (it.length <= 1) otpDigit4 = it }, modifier = Modifier.weight(1f))
                    OtpDigitBox(value = otpDigit5, onValueChange = { if (it.length <= 1) otpDigit5 = it }, modifier = Modifier.weight(1f))
                    OtpDigitBox(value = otpDigit6, onValueChange = { if (it.length <= 1) otpDigit6 = it }, modifier = Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Single text field backup for quick pasting
                OutlinedTextField(
                    value = fullOtpCode,
                    onValueChange = { input ->
                        val digits = input.filter { it.isDigit() }.take(6)
                        fullOtpCode = digits
                        if (digits.length >= 1) otpDigit1 = digits.getOrNull(0)?.toString() ?: ""
                        if (digits.length >= 2) otpDigit2 = digits.getOrNull(1)?.toString() ?: ""
                        if (digits.length >= 3) otpDigit3 = digits.getOrNull(2)?.toString() ?: ""
                        if (digits.length >= 4) otpDigit4 = digits.getOrNull(3)?.toString() ?: ""
                        if (digits.length >= 5) otpDigit5 = digits.getOrNull(4)?.toString() ?: ""
                        if (digits.length >= 6) otpDigit6 = digits.getOrNull(5)?.toString() ?: ""
                    },
                    placeholder = { Text("Atau ketik 6 digit OTP di sini", fontSize = 11.sp, textAlign = TextAlign.Center) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Demo Helper Card showing generated OTP
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = WizPrimaryGreen.copy(alpha = 0.08f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val target = activeOtpHint.ifBlank { "737101" }
                            fullOtpCode = target
                            if (target.length >= 6) {
                                otpDigit1 = target[0].toString()
                                otpDigit2 = target[1].toString()
                                otpDigit3 = target[2].toString()
                                otpDigit4 = target[3].toString()
                                otpDigit5 = target[4].toString()
                                otpDigit6 = target[5].toString()
                            }
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(Icons.Default.MarkEmailRead, contentDescription = null, tint = WizPrimaryGreen, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Ketuk untuk Isi Otomatis Kode Demo: ${activeOtpHint.ifBlank { "737101" }}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = WizPrimaryGreen
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Action Buttons Side-by-Side (Tutup & Verifikasi)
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
                        Text("Batal", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }

                    Button(
                        onClick = {
                            val finalCode = fullOtpCode.ifBlank {
                                "$otpDigit1$otpDigit2$otpDigit3$otpDigit4$otpDigit5$otpDigit6"
                            }
                            if (finalCode.length < 6) {
                                errorMessage = "Kode OTP wajib diisi 6 digit!"
                                return@Button
                            }

                            val isSuccess = onVerifyOtp(finalCode)
                            if (isSuccess) {
                                onSuccess()
                            } else {
                                errorMessage = "Kode OTP [$finalCode] salah! Periksa kembali."
                            }
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.VerifiedUser, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Verifikasi & Masuk", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun OtpDigitBox(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier.height(52.dp),
        textStyle = LocalTextStyle.current.copy(
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = WizPrimaryGreen
        ),
        shape = RoundedCornerShape(10.dp)
    )
}
