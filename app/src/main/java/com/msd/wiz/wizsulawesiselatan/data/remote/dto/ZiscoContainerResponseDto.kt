package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ZiscoContainerResponseDto(
    @SerializedName("jsonapi") val jsonapi: JsonApiVersion? = null,
    @SerializedName("data") val data: List<ZiscoContainerDataDto>? = null,
    @SerializedName("meta") val meta: ZiscoMetaDto? = null,
    @SerializedName("included") val included: List<ZiscoIncludedResourceDto>? = null
)

data class ZiscoContainerDataDto(
    @SerializedName("type") val type: String = "zisco-containers",
    @SerializedName("id") val id: String = "",
    @SerializedName("attributes") val attributes: ZiscoContainerAttributesDto = ZiscoContainerAttributesDto(),
    @SerializedName("relationships") val relationships: ZiscoContainerRelationshipsDto? = null
)

data class ZiscoContainerAttributesDto(
    @SerializedName("url_key") val urlKey: String? = null,
    @SerializedName("type") val type: String = "kotak_amal", // "kotak_amal" or "pundi"
    @SerializedName("code") val code: String = "",
    @SerializedName("status") val status: String = "active",
    @SerializedName("status_changed_at") val statusChangedAt: String? = null,
    @SerializedName("status_changed_at_formatted") val statusChangedAtFormatted: String? = null,
    @SerializedName("status_note") val statusNote: String? = null,
    @SerializedName("pickup_interval_days") val pickupIntervalDays: Int? = 30,
    @SerializedName("placed_at") val placedAt: String? = null,
    @SerializedName("placed_at_formatted") val placedAtFormatted: String? = null,
    @SerializedName("location_note") val locationNote: String? = null,
    @SerializedName("next_pickup_date") val nextPickupDate: String? = null,
    @SerializedName("next_pickup_date_formatted") val nextPickupDateFormatted: String? = null,
    @SerializedName("next_pickup_overdue") val nextPickupOverdue: Boolean = false,
    @SerializedName("total_collected") val totalCollected: String? = "0.00",
    @SerializedName("total_collected_formatted") val totalCollectedFormatted: String? = "Rp. 0,-",
    @SerializedName("created_at") val createdAt: String? = null,
    @SerializedName("created_at_formatted") val createdAtFormatted: String? = null
)

data class ZiscoContainerRelationshipsDto(
    @SerializedName("donatur") val donatur: RelationshipDataWrapperDto? = null,
    @SerializedName("organization-unit") val organizationUnit: RelationshipDataWrapperDto? = null,
    @SerializedName("preferred-amil") val preferredAmil: RelationshipDataWrapperDto? = null
)

data class RelationshipDataWrapperDto(
    @SerializedName("data") val data: ResourceIdentifierDto? = null
)

data class ZiscoMetaDto(
    @SerializedName("total") val total: Int = 0
)

data class ZiscoIncludedResourceDto(
    @SerializedName("type") val type: String = "",
    @SerializedName("id") val id: String = "",
    @SerializedName("attributes") val attributes: ZiscoIncludedAttributesDto? = null
)

data class ZiscoIncludedAttributesDto(
    @SerializedName("donatur_code") val donaturCode: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("code") val amilCode: String? = null,
    @SerializedName("full_name") val amilFullName: String? = null
)
