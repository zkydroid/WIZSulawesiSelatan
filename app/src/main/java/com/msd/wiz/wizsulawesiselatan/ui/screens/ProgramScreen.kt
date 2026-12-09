package com.msd.wiz.wizsulawesiselatan.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NoteAdd
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Rule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.msd.wiz.wizsulawesiselatan.data.model.Program
import com.msd.wiz.wizsulawesiselatan.data.model.ProgramProposal
import com.msd.wiz.wizsulawesiselatan.data.model.StatusPengajuanProgram
import com.msd.wiz.wizsulawesiselatan.data.model.UserRole
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizOrangeAccent
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreen
import com.msd.wiz.wizsulawesiselatan.ui.theme.WizPrimaryGreenDark
import com.msd.wiz.wizsulawesiselatan.ui.viewmodel.WizViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun ProgramScreen(viewModel: WizViewModel) {
    val programList by viewModel.filteredProgramList.collectAsState()
    val proposalList by viewModel.proposalList.collectAsState()
    val selectedCategory by viewModel.programCategoryFilter.collectAsState()
    val selectedDetail by viewModel.selectedProgramDetail.collectAsState()
    val selectedProposalDetail by viewModel.selectedProposalDetail.collectAsState()

    val isAjukanOpen by viewModel.isAjukanProgramDialogOpen.collectAsState()
    val amilProfile by viewModel.amilProfile.collectAsState()

    var activeProgramTab by remember { mutableStateOf(0) } // 0: Program Aktif, 1: List Pengajuan Program

    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    val featuredProgram = remember(programList) { programList.firstOrNull { it.isFeatured } }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Sub-Tab Segment Switcher (Program Aktif vs List Pengajuan Program)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            color = WizPrimaryGreen.copy(alpha = 0.08f)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    onClick = { activeProgramTab = 0 },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = if (activeProgramTab == 0) WizPrimaryGreen else Color.Transparent
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolunteerActivism,
                            contentDescription = null,
                            tint = if (activeProgramTab == 0) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Program Aktif (${programList.size})",
                            fontSize = 12.sp,
                            fontWeight = if (activeProgramTab == 0) FontWeight.Bold else FontWeight.Medium,
                            color = if (activeProgramTab == 0) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    onClick = { activeProgramTab = 1 },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = if (activeProgramTab == 1) WizPrimaryGreen else Color.Transparent
                ) {
                    Row(
                        modifier = Modifier.padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.NoteAdd,
                            contentDescription = null,
                            tint = if (activeProgramTab == 1) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "List Pengajuan (${proposalList.size})",
                            fontSize = 12.sp,
                            fontWeight = if (activeProgramTab == 1) FontWeight.Bold else FontWeight.Medium,
                            color = if (activeProgramTab == 1) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        AnimatedContent(
            targetState = activeProgramTab,
            transitionSpec = {
                fadeIn(animationSpec = tween(220)) + slideInHorizontally(initialOffsetX = { 100 }) togetherWith
                        fadeOut(animationSpec = tween(180)) + slideOutHorizontally(targetOffsetX = { -100 })
            },
            label = "ProgramTabTransition"
        ) { targetTab ->
            if (targetTab == 0) {
                // Program Aktif Publik
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            items(listOf("Semua", "Pendidikan", "Dakwah", "Ekonomi", "Kesehatan", "Sosial")) { cat ->
                                FilterChip(
                                    selected = selectedCategory == cat,
                                    onClick = { viewModel.setProgramCategoryFilter(cat) },
                                    label = { Text(cat, fontSize = 11.sp, fontWeight = if (selectedCategory == cat) FontWeight.Bold else FontWeight.Medium) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = WizPrimaryGreen,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }
                    }

                    featuredProgram?.let { featured ->
                        item {
                            FeaturedProgramCard(
                                program = featured,
                                currencyFormat = currencyFormat,
                                onClick = { viewModel.openProgramDetail(featured) }
                            )
                        }
                    }

                    item {
                        Text(
                            text = "Daftar Program Penyaluran WIZ Sulsel Active",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = WizPrimaryGreen
                        )
                    }

                    items(programList, key = { it.id }) { program ->
                        ProgramCardItem(
                            program = program,
                            currencyFormat = currencyFormat,
                            onClick = { viewModel.openProgramDetail(program) }
                        )
                    }
                }
            } else {
                // List Pengajuan Program (Clean Summary Card -> Click opens Timeline Screen)
                Box(modifier = Modifier.fillMaxSize()) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 80.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                color = WizPrimaryGreen,
                                shadowElevation = 4.dp
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp)
                                ) {
                                    Text("Daftar Pengajuan Program Amil", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp)
                                    Text("Klik pada item untuk melacak detail & alur timeline persetujuan", fontSize = 11.sp, color = Color.White.copy(alpha = 0.9f))
                                }
                            }
                        }

                        items(proposalList, key = { it.id }) { proposal ->
                            ProposalSummaryItemCard(
                                proposal = proposal,
                                currencyFormat = currencyFormat,
                                onClick = { viewModel.openProposalDetail(proposal) }
                            )
                        }
                    }

                    // Floating Action Button at Bottom-Right Corner
                    FloatingActionButton(
                        onClick = { viewModel.openAjukanProgramDialog() },
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(20.dp),
                        containerColor = WizPrimaryGreen,
                        contentColor = Color.White
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Ajukan")
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Ajukan Program", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }

    if (isAjukanOpen) {
        AjukanProgramDialog(
            geraiAmil = amilProfile?.geraiWiz ?: "WIZ Sulawesi Selatan",
            namaAmil = amilProfile?.pribadi?.nama ?: "Amil WIZ",
            onDismiss = { viewModel.closeAjukanProgramDialog() },
            onSubmit = { nama, jenis, target, lokasi, deskripsi, file ->
                viewModel.ajukanProgramProposal(nama, jenis, target, lokasi, deskripsi, file)
            }
        )
    }

    selectedProposalDetail?.let { proposal ->
        ProposalTimelineDialog(
            proposal = proposal,
            userRole = amilProfile?.role ?: UserRole.KOORDINATOR_PROGRAM,
            currencyFormat = currencyFormat,
            onDismiss = { viewModel.closeProposalDetail() },
            onVerifikasiGerai = { setuju ->
                viewModel.verifikasiGerai(proposal.id, setuju, if (setuju) "Diverifikasi & disetujui Ketua Gerai." else "Catatan perbaikan Gerai.")
            },
            onApprovePusat = { setuju ->
                viewModel.approvePusat(proposal.id, setuju, if (setuju) "ACC Ketua Pusat WIZ Sulsel. Program Resmi Aktif." else "Ditolak Pusat.")
            }
        )
    }

    selectedDetail?.let { prog ->
        ProgramDetailDialog(
            program = prog,
            currencyFormat = currencyFormat,
            onDismiss = { viewModel.closeProgramDetail() },
            onSalurkanBantuan = {
                viewModel.showSnackbar("Penyaluran bantuan program '${prog.judul}' diproses.")
                viewModel.closeProgramDetail()
            }
        )
    }
}

@Composable
private fun ProposalSummaryItemCard(
    proposal: ProgramProposal,
    currencyFormat: NumberFormat,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(width = 1.dp, color = WizPrimaryGreen.copy(alpha = 0.2f), shape = RoundedCornerShape(18.dp)),
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 3.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = when (proposal.status) {
                        StatusPengajuanProgram.MENUNGGU_GERAI -> WizOrangeAccent.copy(alpha = 0.2f)
                        StatusPengajuanProgram.MENUNGGU_PUSAT -> WizOrangeAccent.copy(alpha = 0.35f)
                        StatusPengajuanProgram.DISETUJUI -> WizPrimaryGreen.copy(alpha = 0.15f)
                        StatusPengajuanProgram.DITOLAK -> MaterialTheme.colorScheme.errorContainer
                    }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = when (proposal.status) {
                                StatusPengajuanProgram.MENUNGGU_GERAI -> Icons.Default.HourglassTop
                                StatusPengajuanProgram.MENUNGGU_PUSAT -> Icons.Default.Rule
                                StatusPengajuanProgram.DISETUJUI -> Icons.Default.Verified
                                StatusPengajuanProgram.DITOLAK -> Icons.Default.Cancel
                            },
                            contentDescription = null,
                            tint = when (proposal.status) {
                                StatusPengajuanProgram.DISETUJUI -> WizPrimaryGreen
                                StatusPengajuanProgram.DITOLAK -> MaterialTheme.colorScheme.error
                                else -> WizOrangeAccent
                            },
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = proposal.status.label,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = when (proposal.status) {
                                StatusPengajuanProgram.DISETUJUI -> WizPrimaryGreen
                                StatusPengajuanProgram.DITOLAK -> MaterialTheme.colorScheme.error
                                else -> WizOrangeAccent
                            }
                        )
                    }
                }

                Text(text = proposal.tanggalPengajuan, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = proposal.namaKegiatan, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = WizPrimaryGreen)
            Text(text = "${proposal.jenisKegiatan} • ${proposal.lokasiKegiatan}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Target: ${currencyFormat.format(proposal.targetDana)}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = WizOrangeAccent)

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = WizPrimaryGreen.copy(alpha = 0.12f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Timeline, contentDescription = null, tint = WizPrimaryGreen, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "Lacak Timeline ➔", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = WizPrimaryGreen)
                    }
                }
            }
        }
    }
}

@Composable
private fun ProposalTimelineDialog(
    proposal: ProgramProposal,
    userRole: UserRole,
    currencyFormat: NumberFormat,
    onDismiss: () -> Unit,
    onVerifikasiGerai: (Boolean) -> Unit,
    onApprovePusat: (Boolean) -> Unit
) {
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
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = WizPrimaryGreen.copy(alpha = 0.12f),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Timeline, contentDescription = null, tint = WizPrimaryGreen, modifier = Modifier.size(22.dp))
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Lacak Alur Timeline Pengajuan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = WizPrimaryGreen
                        )
                        Text(
                            text = "ID: ${proposal.id} • ${proposal.tanggalPengajuan}",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Summary Info Card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = WizPrimaryGreen.copy(alpha = 0.08f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(text = proposal.namaKegiatan, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = WizPrimaryGreen)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Jenis: ${proposal.jenisKegiatan} • Lokasi: ${proposal.lokasiKegiatan}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "Target Anggaran: ${currencyFormat.format(proposal.targetDana)}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = WizOrangeAccent)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "📄 Berkas: ${proposal.namaFileProposal}", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = WizPrimaryGreen)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Timeline Status Persetujuan:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Vertical Timeline View
                Column(modifier = Modifier.fillMaxWidth()) {
                    // STEP 1
                    TimelineNodeItem(
                        stepNumber = "1",
                        title = "Amil Mengajukan Proposal",
                        subtitle = "Oleh ${proposal.namaAmilPengaju} (${proposal.geraiPengaju})",
                        detailText = "Tgl Pengajuan: ${proposal.tanggalPengajuan}",
                        statusType = TimelineStepStatus.COMPLETED,
                        isLast = false
                    )

                    // STEP 2
                    val step2Status = when (proposal.status) {
                        StatusPengajuanProgram.MENUNGGU_GERAI -> TimelineStepStatus.IN_PROGRESS
                        StatusPengajuanProgram.MENUNGGU_PUSAT, StatusPengajuanProgram.DISETUJUI -> TimelineStepStatus.COMPLETED
                        StatusPengajuanProgram.DITOLAK -> if (proposal.catatanGerai.isNotEmpty()) TimelineStepStatus.REJECTED else TimelineStepStatus.PENDING
                    }
                    val canVerifyGerai = userRole == UserRole.KETUA_GERAI || userRole == UserRole.KETUA_PUSAT

                    TimelineNodeItem(
                        stepNumber = "2",
                        title = "Cek & Verifikasi Ketua Gerai",
                        subtitle = if (step2Status == TimelineStepStatus.COMPLETED) "Diverifikasi & Disetujui Gerai (${proposal.geraiPengaju})" else "Pemeriksaan berkas & survei lokasi oleh Ketua Gerai",
                        detailText = if (proposal.catatanGerai.isNotEmpty()) "Catatan Gerai: ${proposal.catatanGerai}" else null,
                        statusType = step2Status,
                        isLast = false,
                        actionContent = if (proposal.status == StatusPengajuanProgram.MENUNGGU_GERAI) {
                            {
                                if (canVerifyGerai) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp)
                                    ) {
                                        Button(
                                            onClick = { onVerifikasiGerai(true) },
                                            modifier = Modifier.weight(1f),
                                            colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
                                            shape = RoundedCornerShape(8.dp),
                                            contentPadding = PaddingValues(vertical = 4.dp)
                                        ) {
                                            Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(13.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Setujui Gerai", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                        }

                                        OutlinedButton(
                                            onClick = { onVerifikasiGerai(false) },
                                            modifier = Modifier.weight(1f),
                                            shape = RoundedCornerShape(8.dp),
                                            contentPadding = PaddingValues(vertical = 4.dp)
                                        ) {
                                            Icon(Icons.Default.Cancel, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(13.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Tolak", fontSize = 10.sp, color = MaterialTheme.colorScheme.error)
                                        }
                                    }
                                } else {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = WizOrangeAccent.copy(alpha = 0.15f),
                                        modifier = Modifier.padding(top = 4.dp)
                                    ) {
                                        Text(
                                            text = "🔒 Menunggu Verifikasi Gerai (Otorisasi Ketua Gerai)",
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = WizOrangeAccent
                                        )
                                    }
                                }
                            }
                        } else null
                    )

                    // STEP 3
                    val step3Status = when (proposal.status) {
                        StatusPengajuanProgram.MENUNGGU_GERAI -> TimelineStepStatus.PENDING
                        StatusPengajuanProgram.MENUNGGU_PUSAT -> TimelineStepStatus.IN_PROGRESS
                        StatusPengajuanProgram.DISETUJUI -> TimelineStepStatus.COMPLETED
                        StatusPengajuanProgram.DITOLAK -> TimelineStepStatus.REJECTED
                    }
                    val canApprovePusat = userRole == UserRole.KETUA_PUSAT

                    TimelineNodeItem(
                        stepNumber = "3",
                        title = "Approval Final Ketua Pusat WIZ Sulsel",
                        subtitle = if (step3Status == TimelineStepStatus.COMPLETED) "ACC Disetujui Ketua Pusat WIZ Sulsel" else "Pengesahan anggaran & legalitas operasional",
                        detailText = if (proposal.catatanPusat.isNotEmpty()) "Catatan Pusat: ${proposal.catatanPusat}" else null,
                        statusType = step3Status,
                        isLast = false,
                        actionContent = if (proposal.status == StatusPengajuanProgram.MENUNGGU_PUSAT) {
                            {
                                if (canApprovePusat) {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp)
                                    ) {
                                        Button(
                                            onClick = { onApprovePusat(true) },
                                            modifier = Modifier.weight(1f),
                                            colors = ButtonDefaults.buttonColors(containerColor = WizOrangeAccent),
                                            shape = RoundedCornerShape(8.dp),
                                            contentPadding = PaddingValues(vertical = 4.dp)
                                        ) {
                                            Icon(Icons.Default.AssignmentTurnedIn, contentDescription = null, modifier = Modifier.size(13.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Approve Pusat", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                        }

                                        OutlinedButton(
                                            onClick = { onApprovePusat(false) },
                                            modifier = Modifier.weight(1f),
                                            shape = RoundedCornerShape(8.dp),
                                            contentPadding = PaddingValues(vertical = 4.dp)
                                        ) {
                                            Icon(Icons.Default.Cancel, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(13.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Tolak", fontSize = 10.sp, color = MaterialTheme.colorScheme.error)
                                        }
                                    }
                                } else {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = WizPrimaryGreen.copy(alpha = 0.15f),
                                        modifier = Modifier.padding(top = 4.dp)
                                    ) {
                                        Text(
                                            text = "🔒 Menunggu Approval Final (Otorisasi Ketua WIZ Sulsel Pusat)",
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = WizPrimaryGreen
                                        )
                                    }
                                }
                            }
                        } else null
                    )

                    // STEP 4
                    val step4Status = if (proposal.status == StatusPengajuanProgram.DISETUJUI) TimelineStepStatus.COMPLETED else TimelineStepStatus.PENDING

                    TimelineNodeItem(
                        stepNumber = "4",
                        title = "Program Live & Ready Disalurkan",
                        subtitle = if (step4Status == TimelineStepStatus.COMPLETED) "Program Resmi Aktif di Daftar Penyaluran Publik 🚀" else "Menunggu kelengkapan persetujuan",
                        detailText = null,
                        statusType = step4Status,
                        isLast = true
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Bottom Close Button
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tutup", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

enum class TimelineStepStatus {
    COMPLETED,
    IN_PROGRESS,
    PENDING,
    REJECTED
}

@Composable
private fun TimelineNodeItem(
    stepNumber: String,
    title: String,
    subtitle: String,
    detailText: String?,
    statusType: TimelineStepStatus,
    isLast: Boolean,
    actionContent: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(28.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = when (statusType) {
                    TimelineStepStatus.COMPLETED -> WizPrimaryGreen
                    TimelineStepStatus.IN_PROGRESS -> WizOrangeAccent
                    TimelineStepStatus.REJECTED -> MaterialTheme.colorScheme.error
                    TimelineStepStatus.PENDING -> MaterialTheme.colorScheme.outlineVariant
                },
                modifier = Modifier.size(22.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = when (statusType) {
                            TimelineStepStatus.COMPLETED -> Icons.Default.Check
                            TimelineStepStatus.IN_PROGRESS -> Icons.Default.HourglassTop
                            TimelineStepStatus.REJECTED -> Icons.Default.Close
                            TimelineStepStatus.PENDING -> Icons.Default.RadioButtonUnchecked
                        },
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }

            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .weight(1f)
                        .background(
                            color = if (statusType == TimelineStepStatus.COMPLETED) WizPrimaryGreen else MaterialTheme.colorScheme.outlineVariant
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (isLast) 0.dp else 16.dp)
        ) {
            Text(
                text = "$stepNumber. $title",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = when (statusType) {
                    TimelineStepStatus.COMPLETED -> WizPrimaryGreen
                    TimelineStepStatus.IN_PROGRESS -> WizOrangeAccent
                    TimelineStepStatus.REJECTED -> MaterialTheme.colorScheme.error
                    TimelineStepStatus.PENDING -> MaterialTheme.colorScheme.onSurfaceVariant
                }
            )

            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            detailText?.let { detail ->
                Text(
                    text = detail,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = WizPrimaryGreen,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            actionContent?.invoke()
        }
    }
}

@Composable
private fun FeaturedProgramCard(
    program: Program,
    currencyFormat: NumberFormat,
    onClick: () -> Unit
) {
    val progress = (program.terkumpul / program.targetDana).coerceIn(0.0, 1.0).toFloat()

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 6.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            WizPrimaryGreenDark,
                            WizPrimaryGreen
                        )
                    )
                )
                .padding(16.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = WizOrangeAccent
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = Color.White, modifier = Modifier.size(11.dp))
                            Spacer(modifier = Modifier.width(3.dp))
                            Text("PROGRAM UNGGULAN WIZ", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }

                    Text(text = program.lokasi, fontSize = 10.sp, color = Color.White.copy(alpha = 0.85f))
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = program.judul,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = program.deskripsi,
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.9f),
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = WizOrangeAccent,
                    trackColor = Color.White.copy(alpha = 0.3f)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Terkumpul: ${currencyFormat.format(program.terkumpul)}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = WizOrangeAccent)
                    Text(text = "${(progress * 100).toInt()}% Target", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun ProgramCardItem(
    program: Program,
    currencyFormat: NumberFormat,
    onClick: () -> Unit
) {
    val progress = (program.terkumpul / program.targetDana).coerceIn(0.0, 1.0).toFloat()

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(width = 1.dp, color = WizPrimaryGreen.copy(alpha = 0.15f), shape = RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 2.dp,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = WizPrimaryGreen.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = program.kategori,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = WizPrimaryGreen
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = WizOrangeAccent, modifier = Modifier.size(13.dp))
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(text = program.lokasi, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = program.judul, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = WizPrimaryGreen)

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(CircleShape),
                color = WizPrimaryGreen,
                trackColor = WizPrimaryGreen.copy(alpha = 0.15f)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Target: ${currencyFormat.format(program.targetDana)}", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(text = "Terkumpul: ${currencyFormat.format(program.terkumpul)}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = WizOrangeAccent)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "${program.jumlahPenerima} Penerima", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = WizPrimaryGreen)
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = WizPrimaryGreen, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@Composable
private fun ProgramDetailDialog(
    program: Program,
    currencyFormat: NumberFormat,
    onDismiss: () -> Unit,
    onSalurkanBantuan: () -> Unit
) {
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnClickOutside = false, dismissOnBackPress = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = program.judul, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = WizPrimaryGreen)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(text = program.deskripsi, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = WizPrimaryGreen.copy(alpha = 0.08f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Target Dana", fontSize = 11.sp)
                            Text(currencyFormat.format(program.targetDana), fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Terkumpul saat ini", fontSize = 11.sp)
                            Text(currencyFormat.format(program.terkumpul), fontWeight = FontWeight.Bold, fontSize = 11.sp, color = WizOrangeAccent)
                        }
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Penerima Manfaat", fontSize = 11.sp)
                            Text("${program.jumlahPenerima} Mustahik", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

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
                        onClick = onSalurkanBantuan,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = WizPrimaryGreen),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.VolunteerActivism, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Salurkan", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
