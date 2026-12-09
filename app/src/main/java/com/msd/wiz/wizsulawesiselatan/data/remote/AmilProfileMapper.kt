package com.msd.wiz.wizsulawesiselatan.data.remote

import com.msd.wiz.wizsulawesiselatan.data.model.AmilPegawai
import com.msd.wiz.wizsulawesiselatan.data.model.DataBerkasAmil
import com.msd.wiz.wizsulawesiselatan.data.model.DataKeluargaAmil
import com.msd.wiz.wizsulawesiselatan.data.model.DataPendidikanAmil
import com.msd.wiz.wizsulawesiselatan.data.model.DataPribadiAmil
import com.msd.wiz.wizsulawesiselatan.data.model.UserRole
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilData
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.UserData

object AmilProfileMapper {

    fun toDomain(
        amilData: AmilData,
        userData: UserData? = null,
        fallbackEmail: String = ""
    ): AmilPegawai {
        val attr = amilData.attributes
        val userEmail = userData?.attributes?.email ?: fallbackEmail
        val roles = userData?.attributes?.roles.orEmpty()

        val addresses = attr.addresses.orEmpty()
        val primaryAddress = addresses.firstOrNull { it.isPrimary } ?: addresses.firstOrNull()
        val formattedAddress = primaryAddress?.let { addr ->
            val postal = addr.postalCode?.takeIf { it.isNotBlank() }
            if (postal != null) "${addr.address}, $postal (${addr.addressType})"
            else "${addr.address} (${addr.addressType})"
        } ?: "-"

        val familyMembers = attr.familyMembers.orEmpty()
        val spouse = familyMembers.firstOrNull {
            val rel = it.relationshipType.lowercase()
            rel == "istri" || rel == "suami" || rel == "pasangan"
        }?.name ?: "-"

        val children = familyMembers
            .filter { it.relationshipType.equals("anak", ignoreCase = true) }
            .map { child ->
                val dob = child.dateOfBirth?.takeIf { it.isNotBlank() }
                if (dob != null) "${child.name} (Lahir: $dob)" else child.name
            }

        val educations = attr.educations.orEmpty()
        val highestEducation = educations
            .sortedWith(compareByDescending<com.msd.wiz.wizsulawesiselatan.data.remote.dto.EducationDto> {
                it.educationLevelId
            }.thenByDescending { it.graduationYear ?: 0 })
            .firstOrNull()

        val documents = attr.documents.orEmpty()
        val ktpDoc = documents.firstOrNull { it.documentTypeName.equals("KTP", ignoreCase = true) }
        val kkDoc = documents.firstOrNull { it.documentTypeName.equals("KK", ignoreCase = true) }
        val fotoDoc = documents.firstOrNull { it.documentTypeName.equals("Foto", ignoreCase = true) }
        val ijazahDoc = documents.firstOrNull { it.documentTypeName.contains("Ijazah", ignoreCase = true) }

        val mappedRole = mapUserRole(roles)
        val statusLabel = when (attr.status?.lowercase()) {
            "active" -> "Aktif"
            "inactive" -> "Non-Aktif"
            else -> attr.status ?: "Aktif"
        }

        val peranJabatan = if (roles.isNotEmpty()) {
            roles.joinToString(", ")
        } else {
            "Amil WIZ ($statusLabel)"
        }

        return AmilPegawai(
            idAmil = attr.code.ifBlank { "AMIL-${amilData.id}" },
            email = userEmail.ifBlank { "-" },
            nomorTelepon = attr.phone?.ifBlank { "-" } ?: "-",
            geraiWiz = "WIZ Sulawesi Selatan",
            peranJabatan = peranJabatan,
            role = mappedRole,
            pribadi = DataPribadiAmil(
                nama = attr.fullName,
                tempatLahir = attr.placeOfBirth?.ifBlank { "-" } ?: "-",
                tanggalLahir = attr.dateOfBirth?.ifBlank { "-" } ?: "-",
                alamat = formattedAddress
            ),
            keluarga = DataKeluargaAmil(
                namaIstriSuami = spouse,
                daftarAnak = children
            ),
            pendidikan = DataPendidikanAmil(
                tingkatTerakhir = highestEducation?.educationLevelName ?: "-",
                jurusan = if (educations.size > 1) {
                    educations.joinToString(" • ") { it.educationLevelName }
                } else {
                    "-"
                },
                institusiSekolah = highestEducation?.institutionName ?: "-",
                tahunLulus = highestEducation?.graduationYear?.toString() ?: "-"
            ),
            berkas = DataBerkasAmil(
                fotoKtpStatus = ktpDoc?.let { "${it.originalName}${formatExpiry(it.expiresAt)}" }
                    ?: "Belum diunggah",
                fotoKkStatus = kkDoc?.let { "${it.originalName}${formatExpiry(it.expiresAt)}" }
                    ?: (fotoDoc?.let { "Foto: ${it.originalName}" } ?: "Belum diunggah"),
                fotoIjazahStatus = ijazahDoc?.originalName
                    ?: highestEducation?.let { "Terdata (${it.educationLevelName} - ${it.graduationYear ?: "-"})" }
                    ?: "Belum diunggah",
                fotoProfilUrl = attr.avatarUrl.orEmpty(),
                nomorSkAmanah = "ID #${amilData.id} (${attr.code})",
                tanggalSkAmanah = attr.startedAt ?: "-"
            )
        )
    }

    private fun formatExpiry(expiresAt: String?): String {
        val date = expiresAt?.take(10)?.takeIf { it.isNotBlank() } ?: return ""
        return " (Berlaku s/d $date)"
    }

    private fun mapUserRole(roles: List<String>): UserRole {
        val joined = roles.joinToString(" ").lowercase()
        return when {
            joined.contains("pusat") || joined.contains("super") || joined.contains("admin") ->
                UserRole.KETUA_PUSAT
            joined.contains("gerai") || joined.contains("cabang") ->
                UserRole.KETUA_GERAI
            joined.contains("keuangan") || joined.contains("finance") ->
                UserRole.KOORDINATOR_KEUANGAN
            joined.contains("markom") || joined.contains("marcom") || joined.contains("zisco") ->
                UserRole.KOORDINATOR_MARKOM
            else -> UserRole.KOORDINATOR_PROGRAM
        }
    }
}
