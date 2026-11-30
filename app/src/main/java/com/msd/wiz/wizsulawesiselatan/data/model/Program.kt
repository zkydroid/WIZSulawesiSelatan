package com.msd.wiz.wizsulawesiselatan.data.model

data class Program(
    val id: String,
    val judul: String,
    val kategori: String, // "Pendidikan", "Dakwah", "Sosial", "Ekonomi", "Kesehatan"
    val deskripsi: String,
    val targetDana: Double,
    val terkumpul: Double,
    val jumlahPenerima: Int,
    val lokasi: String,
    val isFeatured: Boolean = false,
    val status: String = "Berjalan"
)

enum class StatusPengajuanProgram(val label: String) {
    MENUNGGU_GERAI("Menunggu Cek Ketua Gerai"),
    MENUNGGU_PUSAT("Menunggu Approval Pusat Sulsel"),
    DISETUJUI("Disetujui & Aktif"),
    DITOLAK("Ditolak")
}

data class ProgramProposal(
    val id: String,
    val namaKegiatan: String,
    val jenisKegiatan: String, // "Pendidikan", "Dakwah", "Sosial", "Ekonomi", "Kesehatan", "Kemanusiaan"
    val geraiPengaju: String,
    val namaAmilPengaju: String,
    val targetDana: Double,
    val lokasiKegiatan: String,
    val deskripsi: String,
    val namaFileProposal: String,
    val status: StatusPengajuanProgram,
    val catatanGerai: String = "",
    val catatanPusat: String = "",
    val tanggalPengajuan: String
)

