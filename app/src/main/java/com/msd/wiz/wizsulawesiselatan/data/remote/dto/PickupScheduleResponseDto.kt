package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PickupScheduleResponseDto(
    @SerializedName("jsonapi") val jsonapi: JsonApiVersion? = null,
    @SerializedName("data") val data: List<PickupScheduleDataDto>? = null,
    @SerializedName("meta") val meta: PickupMetaDto? = null,
    @SerializedName("included") val included: List<PickupIncludedResourceDto>? = null
)

data class PickupScheduleDataDto(
    @SerializedName("type") val type: String = "pickup-schedules",
    @SerializedName("id") val id: String = "",
    @SerializedName("attributes") val attributes: PickupScheduleAttributesDto = PickupScheduleAttributesDto(),
    @SerializedName("relationships") val relationships: PickupScheduleRelationshipsDto? = null
)

data class PickupScheduleAttributesDto(
    @SerializedName("scheduled_date") val scheduledDate: String? = null,
    @SerializedName("scheduled_date_formatted") val scheduledDateFormatted: String? = null,
    @SerializedName("origin") val origin: String? = "auto", // "auto" or "manual"
    @SerializedName("status") val status: String = "scheduled", // "completed", "scheduled", "postponed"
    @SerializedName("is_overdue") val isOverdue: Boolean = false,
    @SerializedName("display_status") val displayStatus: String = "scheduled", // "completed", "overdue", "postponed", "scheduled"
    @SerializedName("completed_at") val completedAt: String? = null,
    @SerializedName("completed_at_formatted") val completedAtFormatted: String? = null,
    @SerializedName("collected_amount") val collectedAmount: String? = null,
    @SerializedName("collected_amount_formatted") val collectedAmountFormatted: String? = null,
    @SerializedName("postponed_reason") val postponedReason: String? = null,
    @SerializedName("is_system_postponed") val isSystemPostponed: Boolean = false,
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("created_at_formatted") val createdAtFormatted: String? = null
)

data class PickupScheduleRelationshipsDto(
    @SerializedName("zisco-container") val ziscoContainer: RelationshipDataWrapperDto? = null,
    @SerializedName("amil") val amil: RelationshipDataWrapperDto? = null,
    @SerializedName("collected-by-amil") val collectedByAmil: RelationshipDataWrapperDto? = null,
    @SerializedName("donation-transaction") val donationTransaction: RelationshipDataWrapperDto? = null,
    @SerializedName("rescheduled-schedule") val rescheduledSchedule: RelationshipDataWrapperDto? = null
)

data class PickupMetaDto(
    @SerializedName("total") val total: Int = 0
)

data class PickupIncludedResourceDto(
    @SerializedName("type") val type: String = "",
    @SerializedName("id") val id: String = "",
    @SerializedName("attributes") val attributes: PickupIncludedAttributesDto? = null,
    @SerializedName("relationships") val relationships: PickupIncludedRelationshipsDto? = null
)

data class PickupIncludedAttributesDto(
    @SerializedName("type") val containerType: String? = null,
    @SerializedName("code") val containerCode: String? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("donatur_code") val donaturCode: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("full_name") val amilFullName: String? = null
)

data class PickupIncludedRelationshipsDto(
    @SerializedName("donatur") val donatur: RelationshipDataWrapperDto? = null,
    @SerializedName("organization-unit") val organizationUnit: RelationshipDataWrapperDto? = null
)
