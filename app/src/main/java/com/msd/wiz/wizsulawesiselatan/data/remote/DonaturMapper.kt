package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.model.Donatur
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.DonaturDataDto
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.DonaturIncludedDto

object DonaturMapper {

    fun toDomainList(
        data: List<DonaturDataDto>,
        included: List<DonaturIncludedDto>
    ): List<Donatur> {
        val categoryMap = included
            .filter { it.type == "donatur-categories" && !it.id.isNullOrBlank() }
            .associateBy({ it.id!! }, { it.attributes?.name.orEmpty() })

        return data.map { item ->
            toDomain(item, categoryMap)
        }
    }

    fun toDomain(
        item: DonaturDataDto,
        categoryMap: Map<String, String> = emptyMap()
    ): Donatur {
        val attr = item.attributes
        val categoryNames = item.relationships?.categories?.data
            .orEmpty()
            .mapNotNull { rel -> rel.id?.let { categoryMap[it] }?.takeIf { it.isNotBlank() } }

        val kategori = if (categoryNames.isNotEmpty()) {
            categoryNames.joinToString(", ")
        } else {
            if (!attr.companyName.isNullOrBlank()) "Korporat" else "Individu"
        }

        val koordinat = if (!attr.latitude.isNullOrBlank() && !attr.longitude.isNullOrBlank()) {
            "${attr.latitude}, ${attr.longitude}"
        } else {
            "-"
        }

        val statusLabel = when (attr.status?.lowercase()) {
            "active" -> "Aktif"
            "inactive" -> "Non-Aktif"
            else -> attr.status?.replaceFirstChar { it.uppercase() } ?: "Aktif"
        }

        val incomeValue = attr.income?.toDoubleOrNull() ?: 0.0

        val joinedDate = item.relationships?.categories?.data
            .orEmpty()
            .firstOrNull { !it.meta?.addedAt.isNullOrBlank() }
            ?.meta?.addedAt?.take(10)
            ?: "-"

        val outletId = item.relationships?.outlet?.data?.id
        val geraiLabel = if (!outletId.isNullOrBlank()) "Gerai #$outletId" else "WIZ Sulawesi Selatan"

        return Donatur(
            id = attr.donaturCode?.takeIf { it.isNotBlank() } ?: "DNR-${item.id}",
            nama = attr.name?.takeIf { it.isNotBlank() } ?: "Tanpa Nama",
            nomorTelepon = attr.phone?.takeIf { it.isNotBlank() } ?: "-",
            email = attr.email?.takeIf { it.isNotBlank() } ?: "-",
            alamat = attr.address?.takeIf { it.isNotBlank() } ?: "-",
            geraiWiz = geraiLabel,
            titikKoordinat = koordinat,
            statusFotoRumah = if (!attr.homePhotoUrl.isNullOrBlank()) "Tersedia" else "Belum Ada",
            statusFotoKtp = if (attr.ktpPhoto?.hasFile == true) {
                attr.ktpPhoto.originalName?.takeIf { it.isNotBlank() } ?: "Tersedia"
            } else "Belum Ada",
            statusFotoKk = if (attr.kkPhoto?.hasFile == true) {
                attr.kkPhoto.originalName?.takeIf { it.isNotBlank() } ?: "Tersedia"
            } else "Belum Ada",
            kategori = kategori,
            nominalDonasiRutin = incomeValue,
            totalDonasi = incomeValue,
            status = statusLabel,
            tanggalBergabung = joinedDate
        )
    }
}
