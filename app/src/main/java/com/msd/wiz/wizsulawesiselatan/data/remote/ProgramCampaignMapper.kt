package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.model.MarcomCampaign
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.ProgramCampaignListResponseDto

object ProgramCampaignMapper {

    fun mapResponseToDomain(dto: ProgramCampaignListResponseDto): List<MarcomCampaign> {
        return dto.data.map { item ->
            val attr = item.attributes
            val programId = item.relationships?.program?.data?.id
            val displayStatus = when (attr.status?.lowercase()) {
                "ongoing" -> "Berjalan"
                "planned" -> "Terjadwal"
                "completed" -> "Selesai"
                "cancelled" -> "Dibatalkan"
                else -> attr.status?.replaceFirstChar { it.uppercase() } ?: "Aktif"
            }

            MarcomCampaign(
                id = item.id,
                judul = attr.name ?: "Kampanye Program #${item.id}",
                jenisKampanye = if (programId != null) "Program #$programId" else "Program WIZ",
                targetPlatform = attr.description ?: "Program Kampanye WIZ Sulawesi Selatan",
                estimasiJangkauan = 0,
                konversiDonasi = attr.targetAmount?.toDoubleOrNull() ?: 0.0,
                status = displayStatus,
                tanggalMulai = attr.startDateFormatted ?: attr.startDate ?: "-",
                tanggalSelesai = attr.endDateFormatted ?: attr.endDate,
                targetAmountFormatted = attr.targetAmountFormatted,
                programId = programId,
                description = attr.description
            )
        }
    }
}
