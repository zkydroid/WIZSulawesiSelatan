# 🕌 WIZ Sulawesi Selatan - Aplikasi Sistem Manajemen Amil Zakat

![Android](https://img.shields.io/badge/Android-36-006E54?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.4-F28B15?style=for-the-badge&logo=kotlin&logoColor=white)
![Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-006E54?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![LAZNAS WIZ](https://img.shields.io/badge/LAZNAS-Wahdah%20Inspirasi%20Zakat-F28B15?style=for-the-badge)

Aplikasi mobile resmi **Sistem Manajemen Amil Zakat LAZNAS Wahdah Inspirasi Zakat (WIZ) Perwakilan Sulawesi Selatan** yang dibangun menggunakan **Jetpack Compose (Material 3 / Material You)** dengan bahasa **Kotlin**. 

Aplikasi ini dirancang untuk mempermudah operasional 21 Gerai WIZ di Sulawesi Selatan dalam pengelolaan data Amil, Donatur, Muzakki, Mustahik, alur persetujuan pengajuan program, transaksi keuangan, serta ZISCO Hub.

---

## 🎨 Identitas Visual & Palette Brand
Aplikasi mengadopsi **Material 3 (Material You) Design System** dengan 2 warna brand utama WIZ yang terkunci rapat:
- 🟢 **WIZ Emerald Green (`#006E54`)**: Warna utama (*Primary*) mewakili keberkahan, profesionalisme, dan kepercayaan syariah.
- 🟠 **WIZ Warm Orange (`#F28B15`)**: Warna sekunder/aksen (*Secondary & Accent*) mewakili kehangatan, semangat kepedulian, dan dinamisme sosial.

---

## 🛡️ Multi-Level Access Control (RBAC)
Sistem membagi hak akses pengguna ke dalam 3 level utama untuk menjaga keamanan dan otorisasi operasional di 21 Gerai Sulsel:

1. **Level 1: Ketua WIZ Sulsel (Pusat Makassar)**
   - *Nama*: **Zulfitrah, S.E.** (`zulfitrah@wiz.or.id`)
   - *Wewenang*: Akses eksekutif penuh 21 Gerai Sulsel, Otorisasi Final Approval (Step 3) proposal program, dan audit laporan rekapitulasi wilayah.
2. **Level 2: Ketua Gerai Kab/Kota (Pimpinan Gerai)**
   - *Nama*: **Haeruddin Barsyam, S.E.** (`haeruddin.pare@wiz.or.id` - Gerai Parepare)
   - *Wewenang*: Otorisasi Verifikasi & Peninjauan Awal (Step 2) proposal program gerai, serta pengawasan operasional lokal cabang.
3. **Level 3: Koordinator Gerai**
   - **Koordinator Program**: Fokus pada penyaluran, data Mustahik, dan Pengajuan Program Baru (Step 1).
   - **Koordinator Keuangan**: Fokus pada data Muzakki, pencatatan kuitansi digital, kalkulator zakat, dan arus kas kasir.
   - **Koordinator Markom**: Fokus pada ZISCO Hub, media promo, materi edukasi ZIS, dan broadcast WhatsApp.

---

## ✨ Fitur-Fitur Utama

### 📋 1. Alur Pengajuan Program (3-Step Approval Workflow)
- **Step 1**: Amil Mengajukan Proposal (`AjukanProgramDialog`).
- **Step 2**: Cek & Verifikasi oleh Ketua Gerai (Otorisasi Khusus Level 2 & 1).
- **Step 3**: Approval Final oleh Ketua WIZ Sulsel Pusat (Otorisasi Khusus Level 1).
- **Step 4**: Program Aktif dan dipublikasikan ke daftar program penyaluran publik.
- **Tampilan Timeline**: Visualisasi *order tracking timeline* bertingkat via `ProposalTimelineDialog`.

### 🤝 2. ZISCO Hub (Marketing & Komunikasi)
- **Fundraising**: Pengelolaan QRIS resmi WIZ dan link referral amil.
- **Edukasi ZIS**: Perpustakaan literasi zakat dan fitur bagikan materi edukasi.
- **Pendampingan Donatur**: Layanan Sapa WhatsApp Direct untuk hubungan donatur binaan.

### 👥 3. Manajemen Data Amil (Donatur, Muzakki, Mustahik)
- **Data Donatur**: Database donatur rutin, peta lokasi rumah donatur (GPS), dan status kelengkapan berkas.
- **Data Muzakki**: Pencatatan transaksi zakat, cetak kuitansi digital, dan kalkulator zakat syariah.
- **Data Mustahik**: Pengelompokan 8 Asnaf penerima manfaat dan riwayat bantuan.
- **Export Laporan**: Unduh laporan rekapitulasi amil dalam format PDF dan Excel.

### 👤 4. Profil Amil & Form Edit Per Seksi
- Form edit data profil amil terbagi ke dalam seksi terfokus:
  - *Data Pribadi & Kontak*
  - *Data Keluarga & Daftar Anak (dengan input Usia/Umur)*
  - *Pendidikan & Upload Ijazah Terakhir*
  - *Berkas Legalitas KTP & Kartu Keluarga (KK)*
- **KTA Digital Amil**: Tampilan QR Code identitas resmi Amil WIZ.
- **Autentikasi Biometrik**: Fitur login instan berbasis Sidik Jari.

---

## 🛠️ Teknologi & Stack Pembangunan
- **Language**: Kotlin 2.4
- **UI Framework**: Jetpack Compose (Material 3 / Material You)
- **Architecture**: MVVM (Model-View-ViewModel) + Repository Pattern
- **State Management**: Kotlin StateFlow & SharedFlow
- **Asynchronous**: Kotlin Coroutines
- **Build System**: Gradle 9.9.3 + Version Catalogs (`libs.versions.toml`)
- **Target SDK**: Android 15 (API Level 36) / Minimum SDK: API Level 24
- **App Version**: v1.0.0 (Dev)

---

## 🚀 Panduan Membuka & Menjalankan Project

### Prasyarat
- **Android Studio**: Ladybug / 2026.2+ (atau versi terbaru)
- **JDK**: Java Development Kit 17 atau lebih tinggi
- **Android SDK**: API 36 (Android 15)

### Langkah Jalankan
1. **Clone Repositori**:
   ```bash
   git clone https://github.com/zkydroid/WIZSulawesiSelatan.git
   cd WIZSulawesiSelatan
   ```
2. **Buka di Android Studio**: Buka folder project ini melalui Android Studio.
3. **Gradle Sync**: Tunggu hingga proses Gradle Sync selesai secara otomatis.
4. **Jalankan Aplikasi**: Pilih Emulator atau Perangkat Android fisik, lalu tekan tombol **Run `app`** (`Shift + F10`).

---

## 📜 Lisensi & Hak Cipta
Hak Cipta © 2026 **LAZNAS Wahdah Inspirasi Zakat (WIZ) Perwakilan Sulawesi Selatan**.  
Seluruh hak cipta dilindungi undang-undang. SK Kemenag RI No. 512 Tahun 2019.
