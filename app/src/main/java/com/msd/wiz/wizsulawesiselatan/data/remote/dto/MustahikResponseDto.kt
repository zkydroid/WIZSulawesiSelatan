package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MustahikListResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: List<MustahikDataDto> = emptyList(),
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null
)

data class MustahikDataDto(
    @SerializedName("type")
    val type: String = "mustahiks",
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: MustahikAttributesDto,
    @SerializedName("relationships")
    val relationships: MustahikRelationshipsDto? = null
)

data class MustahikAttributesDto(
    @SerializedName("url_key")
    val urlKey: String? = null,
    @SerializedName("mustahik_code")
    val mustahikCode: String? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("ktp_address")
    val ktpAddress: String? = null,
    @SerializedName("domicile_address")
    val domicileAddress: String? = null,
    @SerializedName("district_name")
    val districtName: String? = null,
    @SerializedName("village_name")
    val villageName: String? = null,
    @SerializedName("hamlet")
    val hamlet: String? = null,
    @SerializedName("rt")
    val rt: String? = null,
    @SerializedName("rw")
    val rw: String? = null,
    @SerializedName("postal_code")
    val postalCode: String? = null,
    @SerializedName("latitude")
    val latitude: String? = null,
    @SerializedName("longitude")
    val longitude: String? = null,
    @SerializedName("domicile_status")
    val domicileStatus: String? = null,
    @SerializedName("phone")
    val phone: String? = null,
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("home_photo")
    val homePhoto: FileStatusDto? = null,
    @SerializedName("gender")
    val gender: String? = null,
    @SerializedName("birth_place")
    val birthPlace: String? = null,
    @SerializedName("birth_date")
    val birthDate: String? = null,
    @SerializedName("birth_date_formatted")
    val birthDateFormatted: String? = null,
    @SerializedName("religion")
    val religion: String? = null,
    @SerializedName("nik")
    val nik: String? = null,
    @SerializedName("no_kk")
    val noKk: String? = null,
    @SerializedName("ktp_photo")
    val ktpPhoto: FileStatusDto? = null,
    @SerializedName("kk_photo")
    val kkPhoto: FileStatusDto? = null,
    @SerializedName("marital_status")
    val maritalStatus: String? = null,
    @SerializedName("profile_photo")
    val profilePhoto: FileStatusDto? = null,
    @SerializedName("residency_status")
    val residencyStatus: String? = null,
    @SerializedName("head_of_family_name")
    val headOfFamilyName: String? = null,
    @SerializedName("relationship_to_head")
    val relationshipToHead: String? = null,
    @SerializedName("family_member_count")
    val familyMemberCount: Int? = null,
    @SerializedName("dependent_count")
    val dependentCount: Int? = null,
    @SerializedName("children_count")
    val childrenCount: Int? = null,
    @SerializedName("schooling_children_count")
    val schoolingChildrenCount: Int? = null,
    @SerializedName("dropout_children_count")
    val dropoutChildrenCount: Int? = null,
    @SerializedName("elderly_count")
    val elderlyCount: Int? = null,
    @SerializedName("disabled_member_count")
    val disabledMemberCount: Int? = null,
    @SerializedName("unemployed_member_count")
    val unemployedMemberCount: Int? = null,
    @SerializedName("orphan_status")
    val orphanStatus: String? = null,
    @SerializedName("secondary_occupation")
    val secondaryOccupation: String? = null,
    @SerializedName("employment_status")
    val employmentStatus: String? = null,
    @SerializedName("workplace_name")
    val workplaceName: String? = null,
    @SerializedName("primary_income")
    val primaryIncome: String? = null,
    @SerializedName("primary_income_formatted")
    val primaryIncomeFormatted: String? = null,
    @SerializedName("additional_income")
    val additionalIncome: String? = null,
    @SerializedName("additional_income_formatted")
    val additionalIncomeFormatted: String? = null,
    @SerializedName("spouse_income")
    val spouseIncome: String? = null,
    @SerializedName("spouse_income_formatted")
    val spouseIncomeFormatted: String? = null,
    @SerializedName("family_member_income")
    val familyMemberIncome: String? = null,
    @SerializedName("family_member_income_formatted")
    val familyMemberIncomeFormatted: String? = null,
    @SerializedName("total_family_income")
    val totalFamilyIncome: String? = null,
    @SerializedName("total_family_income_formatted")
    val totalFamilyIncomeFormatted: String? = null,
    @SerializedName("food_expense")
    val foodExpense: String? = null,
    @SerializedName("food_expense_formatted")
    val foodExpenseFormatted: String? = null,
    @SerializedName("education_expense")
    val educationExpense: String? = null,
    @SerializedName("education_expense_formatted")
    val educationExpenseFormatted: String? = null,
    @SerializedName("health_expense")
    val healthExpense: String? = null,
    @SerializedName("health_expense_formatted")
    val healthExpenseFormatted: String? = null,
    @SerializedName("housing_expense")
    val housingExpense: String? = null,
    @SerializedName("housing_expense_formatted")
    val housingExpenseFormatted: String? = null,
    @SerializedName("transportation_expense")
    val transportationExpense: String? = null,
    @SerializedName("transportation_expense_formatted")
    val transportationExpenseFormatted: String? = null,
    @SerializedName("debt_amount")
    val debtAmount: String? = null,
    @SerializedName("debt_amount_formatted")
    val debtAmountFormatted: String? = null,
    @SerializedName("debt_source")
    val debtSource: String? = null,
    @SerializedName("productive_assets")
    val productiveAssets: String? = null,
    @SerializedName("nonproductive_assets")
    val nonproductiveAssets: String? = null
)

data class MustahikRelationshipsDto(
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
    val businessField: RelationshipSingleDto? = null
)
