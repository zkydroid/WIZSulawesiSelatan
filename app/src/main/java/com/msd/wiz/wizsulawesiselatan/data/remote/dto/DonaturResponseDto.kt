package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class DonaturListResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: List<DonaturDataDto> = emptyList(),
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null,
    @SerializedName("included")
    val included: List<DonaturIncludedDto> = emptyList()
)

data class DonaturDataDto(
    @SerializedName("type")
    val type: String = "donaturs",
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: DonaturAttributesDto,
    @SerializedName("relationships")
    val relationships: DonaturRelationshipsDto? = null
)

data class DonaturAttributesDto(
    @SerializedName("url_key")
    val urlKey: String? = null,
    @SerializedName("donatur_code")
    val donaturCode: String? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("address")
    val address: String? = null,
    @SerializedName("phone")
    val phone: String? = null,
    @SerializedName("email")
    val email: String? = null,
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("latitude")
    val latitude: String? = null,
    @SerializedName("longitude")
    val longitude: String? = null,
    @SerializedName("gender")
    val gender: String? = null,
    @SerializedName("birth_place")
    val birthPlace: String? = null,
    @SerializedName("birth_date")
    val birthDate: String? = null,
    @SerializedName("birth_date_formatted")
    val birthDateFormatted: String? = null,
    @SerializedName("nik")
    val nik: String? = null,
    @SerializedName("npwp")
    val npwp: String? = null,
    @SerializedName("npwz")
    val npwz: String? = null,
    @SerializedName("wiz_information_source")
    val wizInformationSource: String? = null,
    @SerializedName("company_name")
    val companyName: String? = null,
    @SerializedName("job_title")
    val jobTitle: String? = null,
    @SerializedName("income")
    val income: String? = null,
    @SerializedName("income_formatted")
    val incomeFormatted: String? = null,
    @SerializedName("home_photo_url")
    val homePhotoUrl: String? = null,
    @SerializedName("ktp_photo")
    val ktpPhoto: FileStatusDto? = null,
    @SerializedName("kk_photo")
    val kkPhoto: FileStatusDto? = null
)

data class FileStatusDto(
    @SerializedName("has_file")
    val hasFile: Boolean = false,
    @SerializedName("original_name")
    val originalName: String? = null
)

data class DonaturRelationshipsDto(
    @SerializedName("donatur-type")
    val donaturType: RelationshipSingleDto? = null,
    @SerializedName("country")
    val country: RelationshipSingleDto? = null,
    @SerializedName("province")
    val province: RelationshipSingleDto? = null,
    @SerializedName("city")
    val city: RelationshipSingleDto? = null,
    @SerializedName("outlet")
    val outlet: RelationshipSingleDto? = null,
    @SerializedName("occupation")
    val occupation: RelationshipSingleDto? = null,
    @SerializedName("business-field")
    val businessField: RelationshipSingleDto? = null,
    @SerializedName("education-level")
    val educationLevel: RelationshipSingleDto? = null,
    @SerializedName("categories")
    val categories: RelationshipListDto? = null
)

data class RelationshipSingleDto(
    @SerializedName("data")
    val data: ResourceIdentifierDto? = null
)

data class RelationshipListDto(
    @SerializedName("data")
    val data: List<ResourceIdentifierDto>? = emptyList()
)

data class ResourceIdentifierDto(
    @SerializedName("type")
    val type: String? = null,
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("meta")
    val meta: CategoryMetaDto? = null
)

data class CategoryMetaDto(
    @SerializedName("source")
    val source: String? = null,
    @SerializedName("added_at")
    val addedAt: String? = null
)

data class DonaturIncludedDto(
    @SerializedName("type")
    val type: String? = null,
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("attributes")
    val attributes: DonaturIncludedAttributesDto? = null
)

data class DonaturIncludedAttributesDto(
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("is_active")
    val isActive: Boolean? = null
)

// --- Donatur Types ---

data class DonaturTypeListResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: List<DonaturTypeDataDto> = emptyList(),
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null
)

data class DonaturTypeDataDto(
    @SerializedName("type")
    val type: String = "donatur-types",
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: DonaturIncludedAttributesDto
)
