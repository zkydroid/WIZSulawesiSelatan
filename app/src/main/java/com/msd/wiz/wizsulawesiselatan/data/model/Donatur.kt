package com.msd.wiz.wizsulawesiselatan.data.model

data class Donatur(
    val id: String,
    val nama: String,
    val nomorTelepon: String,
    val email: String,
    val alamat: String,
    val geraiWiz: String = "Gerai Pusat Makassar",
    val titikKoordinat: String = "-5.147665, 119.432732",
    val statusFotoRumah: String = "Tersedia",
    val statusFotoKtp: String = "Tersedia",
    val statusFotoKk: String = "Tersedia",
    val kategori: String, // "Individu", "Korporat", "Komunitas"
    val nominalDonasiRutin: Double,
    val totalDonasi: Double,
    val status: String, // "Aktif", "Non-Aktif"
    val tanggalBergabung: String
)
