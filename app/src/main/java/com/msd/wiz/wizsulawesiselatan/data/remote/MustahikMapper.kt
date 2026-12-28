package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.model.Mustahik
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.MustahikDataDto

object MustahikMapper {

    fun toDomainList(data: List<MustahikDataDto>): List<Mustahik> {
        return data.map { toDomain(it) }
    }

    fun toDomain(item: MustahikDataDto): Mustahik {
        val attr = item.attributes

        val alamat = attr.domicileAddress?.takeIf { it.isNotBlank() }
            ?: attr.ktpAddress?.takeIf { it.isNotBlank() }
            ?: "-"

        val kotaKabupaten = listOfNotNull(
            attr.villageName?.takeIf { it.isNotBlank() },
            attr.districtName?.takeIf { it.isNotBlank() }
        ).joinToString(", ").ifBlank { "-" }

        val koordinat = if (!attr.latitude.isNullOrBlank() && !attr.longitude.isNullOrBlank()) {
            "${attr.latitude}, ${attr.longitude}"
        } else {
            "-"
        }

        val statusLabel = when (attr.status?.lowercase()) {
            "active" -> "Terlayani"
            "inactive" -> "Non-Aktif"
            else -> attr.status?.replaceFirstChar { it.uppercase() } ?: "Pengajuan"
        }

        val outletId = item.relationships?.outlet?.data?.id
        val geraiLabel = if (!outletId.isNullOrBlank()) "Gerai #$outletId" else "WIZ Sulawesi Selatan"

        val totalFamilyIncome = attr.totalFamilyIncome?.toDoubleOrNull()
            ?: attr.primaryIncome?.toDoubleOrNull()
            ?: 0.0

        val programInfo = buildString {
            val statusDomisili = attr.domicileStatus?.replaceFirstChar { it.uppercase() }
            if (!statusDomisili.isNullOrBlank()) append("Domisili: $statusDomisili")
            val dependents = attr.dependentCount
            if (dependents != null) {
                if (isNotEmpty()) append(" • ")
                append("Tanggungan: $dependents org")
            }
        }.ifBlank { "Data Mustahik API" }

        return Mustahik(
            id = attr.mustahikCode?.takeIf { it.isNotBlank() } ?: "MHK-${item.id}",
            nama = attr.name?.takeIf { it.isNotBlank() } ?: "Tanpa Nama",
            nik = attr.nik?.takeIf { it.isNotBlank() } ?: "-",
            kategoriAsnaf = if (attr.orphanStatus != null) "Yatim" else "Miskin",
            alamat = alamat,
            kotaKabupaten = kotaKabupaten,
            geraiWiz = geraiLabel,
            titikKoordinat = koordinat,
            statusFotoRumah = if (attr.homePhoto?.hasFile == true) {
                attr.homePhoto.originalName?.takeIf { it.isNotBlank() } ?: "Tersedia"
            } else "Belum Ada",
            statusFotoKtp = if (attr.ktpPhoto?.hasFile == true) {
                attr.ktpPhoto.originalName?.takeIf { it.isNotBlank() } ?: "Tersedia"
            } else "Belum Ada",
            statusFotoKk = if (attr.kkPhoto?.hasFile == true) {
                attr.kkPhoto.originalName?.takeIf { it.isNotBlank() } ?: "Tersedia"
            } else "Belum Ada",
            statusPenyaluran = statusLabel,
            totalBantuan = totalFamilyIncome,
            programTerima = programInfo,
            tanggalBantuan = attr.birthDateFormatted?.takeIf { it.isNotBlank() } ?: "-"
        )
    }
}
