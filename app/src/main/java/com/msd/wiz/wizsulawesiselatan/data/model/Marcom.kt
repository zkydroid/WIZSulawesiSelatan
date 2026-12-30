package com.msd.wiz.wizsulawesiselatan.data.model

data class MarcomCampaign(
    val id: String,
    val judul: String,
    val jenisKampanye: String, // "Digital Banner", "Broadcast WA", "Event Kajian", "Social Media"
    val targetPlatform: String,
    val estimasiJangkauan: Int,
    val konversiDonasi: Double,
    val status: String, // "Berjalan", "Terjadwal", "Selesai", "Aktif"
    val tanggalMulai: String,
    val tanggalSelesai: String? = null,
    val targetAmountFormatted: String? = null,
    val programId: String? = null,
    val description: String? = null
)

data class MarcomContentAsset(
    val id: String,
    val judul: String,
    val tipe: String, // "Flyer / Poster", "Video Teaser", "Template WA", "Naskah Khutbah"
    val fileFormat: String, // "PNG", "MP4", "TXT", "PDF"
    val ukuranFile: String,
    val tanggalUpload: String
)

data class ZiscoConsultantProfile(
    val idZisco: String,
    val nama: String,
    val kodeReferral: String,
    val geraiPenugasan: String,
    val targetFundraising: Double,
    val terkumpulFundraising: Double,
    val jumlahDonaturBinaan: Int,
    val totalDonasiBulanIni: Double
)

data class ZiscoDonaturBinaan(
    val id: String,
    val namaDonatur: String,
    val kategori: String, // "Individu", "Korporat", "Instansi"
    val nominalRutin: Double,
    val statusDonasiBulanIni: String, // "Sudah Menunaikan", "Belum Menunaikan"
    val nomorHp: String,
    val lokasi: String,
    val tanggalTerakhirSapa: String
)

data class ZiscoEdukasiAsset(
    val id: String,
    val judul: String,
    val kualifikasiTarget: String, // "Masyarakat Umum", "Pengusaha & Muzakki", "Instansi / Sekolah"
    val tipeMedia: String, // "PDF Brosur", "Panduan Fiqih ZIS", "Video Transparansi"
    val fileUrl: String,
    val ringkasanNaskah: String
)

data class ZiscoContainerItem(
    val id: String,
    val code: String, // e.g. "KA-000002" or "PS-000001"
    val containerType: String, // "Kotak Amal" or "Pundi Sedekah"
    val containerTypeRaw: String, // "kotak_amal" or "pundi"
    val status: String, // "active" or "withdrawn"
    val locationNote: String,
    val donaturId: String,
    val donaturName: String,
    val donaturCode: String,
    val geraiName: String,
    val preferredAmilName: String,
    val placedAtFormatted: String,
    val nextPickupDateFormatted: String,
    val isNextPickupOverdue: Boolean,
    val totalCollectedFormatted: String,
    val totalCollectedAmount: Double,
    val createdAtFormatted: String,
    val statusNote: String? = null
)

data class PickupScheduleItem(
    val id: String,
    val scheduledDateFormatted: String,
    val origin: String, // "auto", "manual"
    val status: String, // "completed", "scheduled", "postponed"
    val displayStatus: String, // "completed", "overdue", "postponed", "scheduled"
    val isOverdue: Boolean,
    val completedAtFormatted: String?,
    val collectedAmountFormatted: String?,
    val postponedReason: String?,
    val isSystemPostponed: Boolean,
    val createdAtFormatted: String,
    val containerId: String,
    val containerCode: String,
    val containerType: String, // "Kotak Amal" or "Pundi Sedekah"
    val containerTypeRaw: String,
    val donaturName: String,
    val donaturCode: String,
    val geraiName: String,
    val amilFullName: String
)

