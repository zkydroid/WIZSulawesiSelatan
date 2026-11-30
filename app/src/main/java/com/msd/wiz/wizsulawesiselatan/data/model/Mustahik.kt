package com.msd.wiz.wizsulawesiselatan.data.model

data class Mustahik(
    val id: String,
    val nama: String,
    val nik: String,
    val kategoriAsnaf: String, // "Fakir", "Miskin", "Amil", "Mualaf", "Riqab", "Gharim", "Fisabilillah", "Ibnus Sabil"
    val alamat: String,
    val kotaKabupaten: String, // e.g., "Makassar", "Gowa", "Maros", "Bone", "Palopo"
    val geraiWiz: String = "Gerai Pusat Makassar",
    val titikKoordinat: String = "-5.150120, 119.435880",
    val statusFotoRumah: String = "Tersedia",
    val statusFotoKtp: String = "Tersedia",
    val statusFotoKk: String = "Tersedia",
    val statusPenyaluran: String, // "Terlayani", "Dalam Proses", "Pengajuan"
    val totalBantuan: Double,
    val programTerima: String,
    val tanggalBantuan: String
)
