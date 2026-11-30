package com.msd.wiz.wizsulawesiselatan.data.model

data class MarcomCampaign(
    val id: String,
    val judul: String,
    val jenisKampanye: String, // "Digital Banner", "Broadcast WA", "Event Kajian", "Social Media"
    val targetPlatform: String,
    val estimasiJangkauan: Int,
    val konversiDonasi: Double,
    val status: String, // "Aktif", "Draft", "Selesai"
    val tanggalMulai: String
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

