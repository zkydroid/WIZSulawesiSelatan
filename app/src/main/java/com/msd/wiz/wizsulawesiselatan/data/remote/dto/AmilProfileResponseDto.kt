package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AmilProfileResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: AmilData
)

data class AmilListResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: List<AmilData> = emptyList(),
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null
)

data class AmilData(
    @SerializedName("type")
    val type: String,
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: AmilAttributes
)

data class AmilAttributes(
    @SerializedName("user_id")
    val userId: Int,
    @SerializedName("code")
    val code: String,
    @SerializedName("full_name")
    val fullName: String,
    @SerializedName("place_of_birth")
    val placeOfBirth: String? = null,
    @SerializedName("date_of_birth")
    val dateOfBirth: String? = null,
    @SerializedName("phone")
    val phone: String? = null,
    @SerializedName("avatar_url")
    val avatarUrl: String? = null,
    @SerializedName("started_at")
    val startedAt: String? = null,
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("membership")
    val membership: Any? = null,
    @SerializedName("addresses")
    val addresses: List<AddressDto>? = null,
    @SerializedName("family_members")
    val familyMembers: List<FamilyMemberDto>? = null,
    @SerializedName("educations")
    val educations: List<EducationDto>? = null,
    @SerializedName("certifications")
    val certifications: List<Any>? = null,
    @SerializedName("trainings")
    val trainings: List<Any>? = null,
    @SerializedName("assignments")
    val assignments: List<Any>? = null,
    @SerializedName("employments")
    val employments: List<Any>? = null,
    @SerializedName("documents")
    val documents: List<DocumentDto>? = null
)

data class AddressDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("address_type")
    val addressType: String,
    @SerializedName("address")
    val address: String,
    @SerializedName("postal_code")
    val postalCode: String? = null,
    @SerializedName("is_primary")
    val isPrimary: Boolean = false
)

data class FamilyMemberDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("relationship_type")
    val relationshipType: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("date_of_birth")
    val dateOfBirth: String? = null,
    @SerializedName("notes")
    val notes: String? = null
)

data class EducationDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("education_level_id")
    val educationLevelId: Int,
    @SerializedName("education_level_name")
    val educationLevelName: String,
    @SerializedName("institution_name")
    val institutionName: String,
    @SerializedName("graduation_year")
    val graduationYear: Int? = null
)

data class DocumentDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("document_type_id")
    val documentTypeId: Int,
    @SerializedName("document_type_name")
    val documentTypeName: String,
    @SerializedName("original_name")
    val originalName: String,
    @SerializedName("expires_at")
    val expiresAt: String? = null
)
