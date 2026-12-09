package com.msd.wiz.wizsulawesiselatan.data.model

enum class UserRole(
    val title: String,
    val levelName: String,
    val deskripsiPeran: String
) {
    KETUA_PUSAT(
        title = "Ketua WIZ Sulsel (Pusat)",
        levelName = "Level 1 - Executive Pusat",
        deskripsiPeran = "Pimpinan tertinggi WIZ Sulsel. Otorisasi final approval program & laporan audit 21 gerai."
    ),
    KETUA_GERAI(
        title = "Ketua Gerai Kab/Kota",
        levelName = "Level 2 - Pimpinan Gerai",
        deskripsiPeran = "Pimpinan Gerai Cabang. Verifikasi awal pengajuan program gerai & pengawasan operasional lokal."
    ),
    KOORDINATOR_PROGRAM(
        title = "Koordinator Program",
        levelName = "Level 3 - Program & Penyaluran",
        deskripsiPeran = "Penanggung jawab pelaksanaan program penyaluran, pengajuan program baru, & pemberdayaan mustahik."
    ),
    KOORDINATOR_KEUANGAN(
        title = "Koordinator Keuangan",
        levelName = "Level 3 - Keuangan & Kasir",
        deskripsiPeran = "Pengelola pencatatan zakat muzakki, penerbitan kuitansi digital, & arus kas gerai."
    ),
    KOORDINATOR_MARKOM(
        title = "Koordinator Markom",
        levelName = "Level 3 - Marketing & ZISCO",
        deskripsiPeran = "Pengelola penghimpunan dana, ZISCO Consultant, edukasi ZIS, & layanan donatur rutin."
    )
}

data class DataPribadiAmil(
    val nama: String,
    val tempatLahir: String,
    val tanggalLahir: String,
    val alamat: String
)

data class DataKeluargaAmil(
    val namaIstriSuami: String,
    val daftarAnak: List<String>
)

data class DataPendidikanAmil(
    val tingkatTerakhir: String, // "S1", "S2", "S3", "SMA", "SMP", "SD"
    val jurusan: String,
    val institusiSekolah: String,
    val tahunLulus: String
)

data class DataBerkasAmil(
    val fotoKtpStatus: String = "Terverifikasi",
    val fotoKkStatus: String = "Terverifikasi",
    val fotoIjazahStatus: String = "Terverifikasi",
    val fotoProfilUrl: String = "",
    val nomorSkAmanah: String = "SK-WIZ/SULSEL/2023/089",
    val tanggalSkAmanah: String = "01 Jan 2023"
)

data class AddressItem(
    val id: Int = 0,
    val addressType: String, // "KTP", "Domisili"
    val address: String,
    val postalCode: String,
    val isPrimary: Boolean = false
)

data class FamilyMemberItem(
    val id: Int = 0,
    val relationshipType: String, // "istri", "suami", "anak"
    val name: String,
    val dateOfBirth: String? = null,
    val notes: String? = null
)

data class EducationItem(
    val id: Int = 0,
    val educationLevelId: Int = 0,
    val educationLevelName: String, // "SD", "SMP", "SMA/SMK", "S1", "S2"
    val institutionName: String,
    val graduationYear: Int
)

data class DocumentItem(
    val id: Int = 0,
    val documentTypeId: Int = 0,
    val documentTypeName: String, // "Foto", "KTP", "Kartu Keluarga", "Ijazah"
    val originalName: String,
    val expiresAt: String? = null
)

data class AmilPegawai(
    val idAmil: String,
    val email: String,
    val nomorTelepon: String,
    val geraiWiz: String, // e.g. "Gerai Pusat Makassar" or "Gerai Parepare"
    val peranJabatan: String, // e.g. "Amil Zakat Senior"
    val role: UserRole = UserRole.KOORDINATOR_PROGRAM,
    val code: String = "amurejii",
    val avatarUrl: String = "",
    val startedAt: String = "2026-12-08",
    val status: String = "active",
    val pribadi: DataPribadiAmil,
    val keluarga: DataKeluargaAmil,
    val pendidikan: DataPendidikanAmil,
    val berkas: DataBerkasAmil,
    val addresses: List<AddressItem> = emptyList(),
    val familyMemberList: List<FamilyMemberItem> = emptyList(),
    val educationList: List<EducationItem> = emptyList(),
    val documentList: List<DocumentItem> = emptyList()
)

val DAFTAR_GERAI_SULSEL = listOf(
    "Gerai Pusat Makassar",
    "Gerai Gowa",
    "Gerai Maros",
    "Gerai Pangkep",
    "Gerai Barru",
    "Gerai Parepare",
    "Gerai Pinrang",
    "Gerai Sidrap",
    "Gerai Enrekang",
    "Gerai Luwu",
    "Gerai Palopo",
    "Gerai Luwu Utara",
    "Gerai Luwu Timur",
    "Gerai Tana Toraja",
    "Gerai Toraja Utara",
    "Gerai Soppeng",
    "Gerai Wajo",
    "Gerai Bone",
    "Gerai Sinjai",
    "Gerai Bulukumba",
    "Gerai Takalar"
)
