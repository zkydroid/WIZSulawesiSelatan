package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.model.Program
import com.msd.wiz.wizsulawesiselatan.data.model.ProgramProposal
import com.msd.wiz.wizsulawesiselatan.data.model.StatusPengajuanProgram
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.ProgramDataDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.ProgramDisbursementDataDto

object ProgramMapper {

    fun toProgramDomainList(data: List<ProgramDataDto>): List<Program> {
        return data.mapIndexed { index, item ->
            toProgramDomain(item, isFeatured = index == 0)
        }
    }

    fun toProgramDomain(item: ProgramDataDto, isFeatured: Boolean = false): Program {
        val attr = item.attributes
        val name = attr.name?.takeIf { it.isNotBlank() } ?: "Program #${item.id}"
        val target = attr.targetAmount?.toDoubleOrNull() ?: 0.0
        val statusLabel = when (attr.status?.lowercase()) {
            "active" -> "Berjalan"
            "inactive" -> "Non-Aktif"
            else -> attr.status?.replaceFirstChar { it.uppercase() } ?: "Berjalan"
        }

        val kategori = when (item.relationships?.programField?.data?.id) {
            "1" -> "Pendidikan"
            "2" -> "Ekonomi"
            "3" -> "Kesehatan"
            else -> "Sosial"
        }

        val unitId = item.relationships?.organizationUnit?.data?.id
        val lokasi = if (!unitId.isNullOrBlank()) "Unit #$unitId" else "WIZ Sulawesi Selatan"

        return Program(
            id = attr.programCode?.takeIf { it.isNotBlank() } ?: "PRG-${item.id}",
            judul = name,
            kategori = kategori,
            deskripsi = attr.description?.takeIf { it.isNotBlank() } ?: "Program resmi WIZ Sulawesi Selatan ($name).",
            targetDana = target,
            terkumpul = 0.0,
            jumlahPenerima = 0,
            lokasi = lokasi,
            isFeatured = isFeatured,
            status = statusLabel
        )
    }

    fun toProposalDomainList(data: List<ProgramDisbursementDataDto>): List<ProgramProposal> {
        return data.map { toProposalDomain(it) }
    }

    fun toProposalDomain(item: ProgramDisbursementDataDto): ProgramProposal {
        val attr = item.attributes
        val labels = item.meta?.labels

        val status = when (attr.status?.lowercase()) {
            "submitted" -> StatusPengajuanProgram.MENUNGGU_GERAI
            "in_review" -> StatusPengajuanProgram.MENUNGGU_PUSAT
            "approved", "disbursed" -> StatusPengajuanProgram.DISETUJUI
            "rejected" -> StatusPengajuanProgram.DITOLAK
            else -> StatusPengajuanProgram.MENUNGGU_GERAI
        }

        val campaignName = labels?.campaign?.takeIf { it.isNotBlank() }
            ?: "Pengajuan ${attr.disbursementCode ?: item.id}"
        val orgUnit = labels?.organizationUnit?.takeIf { it.isNotBlank() }
            ?: "WIZ Sulawesi Selatan"
        val asnaf = labels?.asnafCategory?.takeIf { it.isNotBlank() } ?: "Sosial"
        val requested = attr.requestedAmount?.toDoubleOrNull() ?: 0.0
        val submitter = labels?.submittedBy?.takeIf { it.isNotBlank() }
            ?: item.relationships?.submittedBy?.data?.id?.let { "User #$it" }
            ?: "Amil WIZ"

        val tierInfo = labels?.currentTierOrganizationUnit?.takeIf { it.isNotBlank() }
            ?.let { "Menunggu peninjauan: $it" }
            .orEmpty()

        val deskripsi = buildString {
            attr.notes?.takeIf { it.isNotBlank() }?.let { append(it) }
            val fund = labels?.fundSource?.takeIf { it.isNotBlank() }
            if (fund != null) {
                if (isNotEmpty()) append(" • ")
                append("Sumber Dana: $fund")
            }
            val dist = labels?.distributionType?.takeIf { it.isNotBlank() }
            if (dist != null) {
                if (isNotEmpty()) append(" • ")
                append("Jenis: $dist")
            }
            val mc = attr.mustahikCount
            if (mc != null) {
                if (isNotEmpty()) append(" • ")
                append("Mustahik: $mc org")
            }
        }.ifBlank { "Pengajuan penyaluran program." }

        return ProgramProposal(
            id = attr.disbursementCode?.takeIf { it.isNotBlank() } ?: "SPP-${item.id}",
            namaKegiatan = campaignName,
            jenisKegiatan = asnaf,
            geraiPengaju = orgUnit,
            namaAmilPengaju = submitter,
            targetDana = requested,
            lokasiKegiatan = orgUnit,
            deskripsi = deskripsi,
            namaFileProposal = attr.disbursementCode ?: "SPP-${item.id}",
            status = status,
            catatanGerai = tierInfo,
            catatanPusat = attr.disbursedAtFormatted?.let { "Dicairkan pada $it" }.orEmpty(),
            tanggalPengajuan = attr.createdAtFormatted?.takeIf { it.isNotBlank() }
                ?: attr.activityDateFormatted?.takeIf { it.isNotBlank() }
                ?: "-"
        )
    }
}
