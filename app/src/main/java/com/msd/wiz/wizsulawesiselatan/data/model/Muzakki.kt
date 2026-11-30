package com.msd.wiz.wizsulawesiselatan.data.model

data class Muzakki(
    val id: String,
    val nama: String,
    val nik: String,
    val jenisZakat: String, // "Zakat Maal", "Zakat Profesi", "Zakat Fitrah", "Infak/Sedekah"
    val nominal: Double,
    val tanggalBayar: String,
    val statusVerifikasi: String, // "Terverifikasi", "Menunggu"
    val noKuitansi: String,
    val telepon: String,
    val email: String,
    val alamat: String = "Jl. AP Pettarani No. 12, Makassar",
    val geraiWiz: String = "Gerai Pusat Makassar",
    val titikKoordinat: String = "-5.147820, 119.432910",
    val statusFotoRumah: String = "Tersedia",
    val statusFotoKtp: String = "Tersedia",
    val statusFotoKk: String = "Tersedia",
    val metodePembayaran: String // "Transfer Bank", "Tunai Amil", "QRIS WIZ"
)
