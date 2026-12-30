package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.model.ZiscoContainerItem
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.ZiscoContainerResponseDto

object ZiscoContainerMapper {

    fun mapResponseToDomain(dto: ZiscoContainerResponseDto): List<ZiscoContainerItem> {
        val dataList = dto.data ?: return emptyList()
        val includedList = dto.included ?: emptyList()

        // Index included resources for O(1) lookup
        val donaturMap = includedList
            .filter { it.type == "donaturs" }
            .associateBy { it.id }

        val orgUnitMap = includedList
            .filter { it.type == "organization-units" }
            .associateBy { it.id }

        val amilMap = includedList
            .filter { it.type == "amils" }
            .associateBy { it.id }

        return dataList.map { containerDto ->
            val attr = containerDto.attributes
            val rels = containerDto.relationships

            val donaturId = rels?.donatur?.data?.id.orEmpty()
            val donaturInc = donaturMap[donaturId]
            val donaturName = donaturInc?.attributes?.name ?: "Donatur ZISCO #${donaturId}"
            val donaturCode = donaturInc?.attributes?.donaturCode ?: ""

            val orgUnitId = rels?.organizationUnit?.data?.id.orEmpty()
            val orgUnitInc = orgUnitMap[orgUnitId]
            val geraiName = orgUnitInc?.attributes?.name ?: "WIZ Gerai Sulsel"

            val amilId = rels?.preferredAmil?.data?.id.orEmpty()
            val amilInc = amilMap[amilId]
            val amilName = amilInc?.attributes?.amilFullName ?: amilInc?.attributes?.name ?: "Amil Penanggung Jawab"

            val rawType = attr.type.lowercase()
            val displayType = when {
                rawType.contains("pundi") -> "Pundi Sedekah"
                rawType.contains("kotak") -> "Kotak Amal"
                else -> attr.type.replaceFirstChar { it.uppercase() }
            }

            val totalAmt = attr.totalCollected?.toDoubleOrNull() ?: 0.0

            ZiscoContainerItem(
                id = containerDto.id,
                code = attr.code,
                containerType = displayType,
                containerTypeRaw = attr.type,
                status = attr.status,
                locationNote = attr.locationNote ?: "Lokasi Penempatan ZISCO",
                donaturId = donaturId,
                donaturName = donaturName,
                donaturCode = donaturCode,
                geraiName = geraiName,
                preferredAmilName = amilName,
                placedAtFormatted = attr.placedAtFormatted ?: "-",
                nextPickupDateFormatted = attr.nextPickupDateFormatted ?: "-",
                isNextPickupOverdue = attr.nextPickupOverdue,
                totalCollectedFormatted = attr.totalCollectedFormatted ?: "Rp. 0,-",
                totalCollectedAmount = totalAmt,
                createdAtFormatted = attr.createdAtFormatted ?: "-",
                statusNote = attr.statusNote
            )
        }
    }
}
