package com.msd.wiz.wizsulawesiselatan.data.remote.dto

data class AmilProfileResponseDto(
    val jsonapi: JsonApiVersion?,
    val data: AmilData
)

data class AmilData(
    val type: String,
    val id: String,
    val attributes: AmilAttributes
)

data class AmilAttributes(
    val user_id: Int,
    val code: String,
    val full_name: String,
    val place_of_birth: String,
    val date_of_birth: String,
    val phone: String,
    val avatar_url: String?,
    val started_at: String?,
    val status: String,
    val membership: Any?,
    val addresses: List<AddressDto>,
    val family_members: List<FamilyMemberDto>,
    val educations: List<EducationDto>,
    val certifications: List<Any>?,
    val trainings: List<Any>?,
    val assignments: List<Any>?,
    val employments: List<Any>?,
    val documents: List<DocumentDto>
)

data class AddressDto(
    val id: Int,
    val address_type: String,
    val address: String,
    val postal_code: String,
    val is_primary: Boolean
)

data class FamilyMemberDto(
    val id: Int,
    val relationship_type: String,
    val name: String,
    val date_of_birth: String?,
    val notes: String?
)

data class EducationDto(
    val id: Int,
    val education_level_id: Int,
    val education_level_name: String,
    val institution_name: String,
    val graduation_year: Int
)

data class DocumentDto(
    val id: Int,
    val document_type_id: Int,
    val document_type_name: String,
    val original_name: String,
    val expires_at: String?
)
