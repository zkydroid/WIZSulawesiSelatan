package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.model.PickupScheduleItem
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.PickupScheduleResponseDto

object PickupScheduleMapper {

    fun mapResponseToDomain(dto: PickupScheduleResponseDto): List<PickupScheduleItem> {
        val dataList = dto.data ?: return emptyList()
        val includedList = dto.included ?: emptyList()

        val containerMap = includedList
            .filter { it.type == "zisco-containers" }
            .associateBy { it.id }

        val donaturMap = includedList
            .filter { it.type == "donaturs" }
            .associateBy { it.id }

        val orgUnitMap = includedList
            .filter { it.type == "organization-units" }
            .associateBy { it.id }

        val amilMap = includedList
            .filter { it.type == "amils" }
            .associateBy { it.id }

        return dataList.map { scheduleDto ->
            val attr = scheduleDto.attributes
            val rels = scheduleDto.relationships

            val containerId = rels?.ziscoContainer?.data?.id.orEmpty()
            val containerInc = containerMap[containerId]
            val rawType = containerInc?.attributes?.containerType ?: "pundi"
            val containerCode = containerInc?.attributes?.containerCode ?: "ZISCO-#$containerId"

            val donaturId = containerInc?.relationships?.donatur?.data?.id.orEmpty()
            val donaturInc = donaturMap[donaturId]
            val donaturName = donaturInc?.attributes?.name ?: "Donatur ZISCO #${donaturId}"
            val donaturCode = donaturInc?.attributes?.donaturCode ?: ""

            val orgUnitId = containerInc?.relationships?.organizationUnit?.data?.id.orEmpty()
            val orgUnitInc = orgUnitMap[orgUnitId]
            val geraiName = orgUnitInc?.attributes?.name ?: "WIZ Gerai Sulsel"

            val amilId = rels?.amil?.data?.id ?: rels?.collectedByAmil?.data?.id.orEmpty()
            val amilInc = amilMap[amilId]
            val amilFullName = amilInc?.attributes?.amilFullName
                ?: amilInc?.attributes?.name
                ?: "Belum Ditugaskan"

            val displayType = when {
                rawType.lowercase().contains("pundi") -> "Pundi Sedekah"
                rawType.lowercase().contains("kotak") -> "Kotak Amal"
                else -> rawType.replaceFirstChar { it.uppercase() }
            }

            PickupScheduleItem(
                id = scheduleDto.id,
                scheduledDateFormatted = attr.scheduledDateFormatted ?: attr.scheduledDate ?: "-",
                origin = attr.origin ?: "auto",
                status = attr.status,
                displayStatus = attr.displayStatus,
                isOverdue = attr.isOverdue,
                completedAtFormatted = attr.completedAtFormatted,
                collectedAmountFormatted = attr.collectedAmountFormatted,
                postponedReason = attr.postponedReason,
                isSystemPostponed = attr.isSystemPostponed,
                createdAtFormatted = attr.createdAtFormatted ?: "-",
                containerId = containerId,
                containerCode = containerCode,
                containerType = displayType,
                containerTypeRaw = rawType,
                donaturName = donaturName,
                donaturCode = donaturCode,
                geraiName = geraiName,
                amilFullName = amilFullName
            )
        }
    }
}
