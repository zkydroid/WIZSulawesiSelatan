package com.msd.wiz.wizsulawesiselatan.data.remote.dto

import com.google.gson.annotations.SerializedName

// --- Programs ---

data class ProgramListResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: List<ProgramDataDto> = emptyList(),
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null
)

data class ProgramDataDto(
    @SerializedName("type")
    val type: String = "programs",
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: ProgramAttributesDto,
    @SerializedName("relationships")
    val relationships: ProgramRelationshipsDto? = null
)

data class ProgramAttributesDto(
    @SerializedName("program_code")
    val programCode: String? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("description")
    val description: String? = null,
    @SerializedName("target_amount")
    val targetAmount: String? = null,
    @SerializedName("target_amount_formatted")
    val targetAmountFormatted: String? = null,
    @SerializedName("status")
    val status: String? = null
)

data class ProgramRelationshipsDto(
    @SerializedName("annual-goal")
    val annualGoal: RelationshipSingleDto? = null,
    @SerializedName("program-cluster")
    val programCluster: RelationshipSingleDto? = null,
    @SerializedName("program-field")
    val programField: RelationshipSingleDto? = null,
    @SerializedName("donatur-category")
    val donaturCategory: RelationshipSingleDto? = null,
    @SerializedName("organization-unit")
    val organizationUnit: RelationshipSingleDto? = null
)

// --- Asnaf Categories ---

data class AsnafListResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: List<AsnafDataDto> = emptyList(),
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null
)

data class AsnafDataDto(
    @SerializedName("type")
    val type: String = "asnaf-categories",
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: AsnafAttributesDto
)

data class AsnafAttributesDto(
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("is_active")
    val isActive: Boolean = true
)

// --- Program Campaigns ---

data class ProgramCampaignListResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: List<ProgramCampaignDataDto> = emptyList(),
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null
)

data class ProgramCampaignDataDto(
    @SerializedName("type")
    val type: String = "program-campaigns",
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: ProgramCampaignAttributesDto,
    @SerializedName("relationships")
    val relationships: ProgramCampaignRelationshipsDto? = null
)

data class ProgramCampaignAttributesDto(
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("start_date")
    val startDate: String? = null,
    @SerializedName("start_date_formatted")
    val startDateFormatted: String? = null,
    @SerializedName("end_date")
    val endDate: String? = null,
    @SerializedName("end_date_formatted")
    val endDateFormatted: String? = null,
    @SerializedName("target_amount")
    val targetAmount: String? = null,
    @SerializedName("target_amount_formatted")
    val targetAmountFormatted: String? = null,
    @SerializedName("description")
    val description: String? = null,
    @SerializedName("status")
    val status: String? = null
)

data class ProgramCampaignRelationshipsDto(
    @SerializedName("program")
    val program: RelationshipSingleDto? = null
)

// --- Program Disbursements (Pengajuan Program) ---

data class ProgramDisbursementListResponseDto(
    @SerializedName("jsonapi")
    val jsonapi: JsonApiVersion? = null,
    @SerializedName("data")
    val data: List<ProgramDisbursementDataDto> = emptyList(),
    @SerializedName("meta")
    val meta: PaginationMetaDto? = null
)

data class ProgramDisbursementDataDto(
    @SerializedName("type")
    val type: String = "program-disbursements",
    @SerializedName("id")
    val id: String,
    @SerializedName("attributes")
    val attributes: ProgramDisbursementAttributesDto,
    @SerializedName("relationships")
    val relationships: ProgramDisbursementRelationshipsDto? = null,
    @SerializedName("meta")
    val meta: ProgramDisbursementMetaDto? = null
)

data class ProgramDisbursementAttributesDto(
    @SerializedName("disbursement_code")
    val disbursementCode: String? = null,
    @SerializedName("activity_date")
    val activityDate: String? = null,
    @SerializedName("activity_date_formatted")
    val activityDateFormatted: String? = null,
    @SerializedName("mustahik_count")
    val mustahikCount: Int? = null,
    @SerializedName("pm_count")
    val pmCount: Int? = null,
    @SerializedName("requested_amount")
    val requestedAmount: String? = null,
    @SerializedName("requested_amount_formatted")
    val requestedAmountFormatted: String? = null,
    @SerializedName("notes")
    val notes: String? = null,
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("disbursed_at")
    val disbursedAt: String? = null,
    @SerializedName("disbursed_at_formatted")
    val disbursedAtFormatted: String? = null,
    @SerializedName("created_at")
    val createdAt: String? = null,
    @SerializedName("created_at_formatted")
    val createdAtFormatted: String? = null
)

data class ProgramDisbursementRelationshipsDto(
    @SerializedName("campaign")
    val campaign: RelationshipSingleDto? = null,
    @SerializedName("organization-unit")
    val organizationUnit: RelationshipSingleDto? = null,
    @SerializedName("current-tier-organization-unit")
    val currentTierOrganizationUnit: RelationshipSingleDto? = null,
    @SerializedName("asnaf-category")
    val asnafCategory: RelationshipSingleDto? = null,
    @SerializedName("fund-source")
    val fundSource: RelationshipSingleDto? = null,
    @SerializedName("distribution-type")
    val distributionType: RelationshipSingleDto? = null,
    @SerializedName("submitted-by")
    val submittedBy: RelationshipSingleDto? = null,
    @SerializedName("disbursed-by")
    val disbursedBy: RelationshipSingleDto? = null
)

data class ProgramDisbursementMetaDto(
    @SerializedName("labels")
    val labels: ProgramDisbursementLabelsDto? = null,
    @SerializedName("can_decide")
    val canDecide: Boolean = false,
    @SerializedName("can_update")
    val canUpdate: Boolean = false,
    @SerializedName("can_disburse")
    val canDisburse: Boolean = false
)

data class ProgramDisbursementLabelsDto(
    @SerializedName("campaign")
    val campaign: String? = null,
    @SerializedName("organization_unit")
    val organizationUnit: String? = null,
    @SerializedName("current_tier_organization_unit")
    val currentTierOrganizationUnit: String? = null,
    @SerializedName("asnaf_category")
    val asnafCategory: String? = null,
    @SerializedName("fund_source")
    val fundSource: String? = null,
    @SerializedName("distribution_type")
    val distributionType: String? = null,
    @SerializedName("submitted_by")
    val submittedBy: String? = null,
    @SerializedName("disbursed_by")
    val disbursedBy: String? = null
)
