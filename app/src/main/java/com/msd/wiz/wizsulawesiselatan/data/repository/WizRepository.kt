package com.msd.wiz.wizsulawesiselatan.data.repository

import com.msd.wiz.wizsulawesiselatan.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class WizRepository {

    // 5 Preset Accounts representing 3 Levels of Amil Access
    val PRESET_AMIL_ACCOUNTS = listOf(
        // Level 1: Ketua WIZ Sulsel (Pusat Makassar) - Zulfitrah
        AmilPegawai(
            idAmil = "AML-7371-001",
            email = "zulfitrah@wiz.or.id",
            nomorTelepon = "081241100001",
            geraiWiz = "Gerai Pusat Makassar",
            peranJabatan = "Ketua WIZ Sulawesi Selatan (Pusat)",
            role = UserRole.KETUA_PUSAT,
            pribadi = DataPribadiAmil(
                nama = "Zulfitrah, S.E.",
                tempatLahir = "Makassar",
                tanggalLahir = "10 Mei 1982",
                alamat = "Jl. AP Pettarani No. 100, Makassar"
            ),
            keluarga = DataKeluargaAmil(
                namaIstriSuami = "Hj. Rahmawati, S.Pd",
                daftarAnak = listOf("Ahmad Zaki (14 Thn)", "Aisyah Humaira (10 Thn)")
            ),
            pendidikan = DataPendidikanAmil(
                tingkatTerakhir = "S2",
                jurusan = "Manajemen Keuangan Syariah",
                institusiSekolah = "Universitas Hasanuddin",
                tahunLulus = "2008"
            ),
            berkas = DataBerkasAmil(
                fotoKtpStatus = "Terverifikasi (7371011005820001)",
                fotoKkStatus = "Terverifikasi",
                fotoIjazahStatus = "Terverifikasi (Ijazah S2)",
                nomorSkAmanah = "SK-WIZ/PUSAT-SULSEL/2022/001",
                tanggalSkAmanah = "01 Januari 2022"
            )
        ),
        // Level 2: Ketua Gerai Kab/Kota (Kota Parepare) - Haeruddin Barsyam
        AmilPegawai(
            idAmil = "AML-7372-010",
            email = "haeruddin.pare@wiz.or.id",
            nomorTelepon = "085242200010",
            geraiWiz = "Gerai Parepare",
            peranJabatan = "Ketua WIZ Gerai Kota Parepare",
            role = UserRole.KETUA_GERAI,
            pribadi = DataPribadiAmil(
                nama = "Haeruddin Barsyam, S.E.",
                tempatLahir = "Parepare",
                tanggalLahir = "22 Agustus 1985",
                alamat = "Jl. Bau Massepe No. 88, Kota Parepare"
            ),
            keluarga = DataKeluargaAmil(
                namaIstriSuami = "Khadijah, S.E.",
                daftarAnak = listOf("Muhammad Fatih (8 Thn)")
            ),
            pendidikan = DataPendidikanAmil(
                tingkatTerakhir = "S1",
                jurusan = "Ekonomi Islam",
                institusiSekolah = "STAIN Parepare",
                tahunLulus = "2009"
            ),
            berkas = DataBerkasAmil(
                fotoKtpStatus = "Terverifikasi (7372022208850003)",
                fotoKkStatus = "Terverifikasi",
                fotoIjazahStatus = "Terverifikasi (Ijazah S1)",
                nomorSkAmanah = "SK-WIZ/GERAI-PARE/2023/012",
                tanggalSkAmanah = "15 Januari 2023"
            )
        ),
        // Level 3: Koordinator Program 1
        AmilPegawai(
            idAmil = "AML-7371-042",
            email = "koordinator.program@wiz.or.id",
            nomorTelepon = "081241100233",
            geraiWiz = "Gerai Pusat Makassar",
            peranJabatan = "Koordinator Program Penyaluran",
            role = UserRole.KOORDINATOR_PROGRAM,
            pribadi = DataPribadiAmil(
                nama = "Koordinator Program 1 (Ust. Ahmad Fauzi)",
                tempatLahir = "Makassar",
                tanggalLahir = "14 November 1988",
                alamat = "Jl. Sunu Kompleks Dosen Unhas No. 18, Makassar"
            ),
            keluarga = DataKeluargaAmil(
                namaIstriSuami = "Hj. Nurul Inayah, S.Pd",
                daftarAnak = listOf("Muhammad Abdullah (10 Thn)", "Siti Maryam (6 Thn)")
            ),
            pendidikan = DataPendidikanAmil(
                tingkatTerakhir = "S1",
                jurusan = "Ekonomi Islam",
                institusiSekolah = "Universitas Hasanuddin",
                tahunLulus = "2011"
            ),
            berkas = DataBerkasAmil(
                fotoKtpStatus = "Terverifikasi",
                fotoKkStatus = "Terverifikasi",
                fotoIjazahStatus = "Terverifikasi",
                nomorSkAmanah = "SK-WIZ/SULSEL-MKS/2023/089",
                tanggalSkAmanah = "01 Januari 2023"
            )
        ),
        // Level 3: Koordinator Keuangan 2
        AmilPegawai(
            idAmil = "AML-7371-055",
            email = "koordinator.keuangan@wiz.or.id",
            nomorTelepon = "081342111055",
            geraiWiz = "Gerai Pusat Makassar",
            peranJabatan = "Koordinator Keuangan & Arus Kas",
            role = UserRole.KOORDINATOR_KEUANGAN,
            pribadi = DataPribadiAmil(
                nama = "Koordinator Keuangan 2 (Hj. Andi Fatimah)",
                tempatLahir = "Gowa",
                tanggalLahir = "05 April 1990",
                alamat = "Jl. Sultan Hasanuddin No. 30, Gowa"
            ),
            keluarga = DataKeluargaAmil(
                namaIstriSuami = "Drs. H. Mulyadi",
                daftarAnak = listOf("Ali Mulyadi (4 Thn)")
            ),
            pendidikan = DataPendidikanAmil(
                tingkatTerakhir = "S1",
                jurusan = "Akuntansi Syariah",
                institusiSekolah = "UIN Alauddin Makassar",
                tahunLulus = "2012"
            ),
            berkas = DataBerkasAmil(
                fotoKtpStatus = "Terverifikasi",
                fotoKkStatus = "Terverifikasi",
                fotoIjazahStatus = "Terverifikasi",
                nomorSkAmanah = "SK-WIZ/FINANCE/2023/044",
                tanggalSkAmanah = "01 Februari 2023"
            )
        ),
        // Level 3: Koordinator Markom 3
        AmilPegawai(
            idAmil = "AML-7371-077",
            email = "koordinator.markom@wiz.or.id",
            nomorTelepon = "085399887077",
            geraiWiz = "Gerai Pusat Makassar",
            peranJabatan = "Koordinator Marketing Komunikasi & ZISCO",
            role = UserRole.KOORDINATOR_MARKOM,
            pribadi = DataPribadiAmil(
                nama = "Koordinator Markom 3 (Rahmat Hidayat)",
                tempatLahir = "Makassar",
                tanggalLahir = "18 Desember 1992",
                alamat = "Jl. Toddopuli X No. 5, Makassar"
            ),
            keluarga = DataKeluargaAmil(
                namaIstriSuami = "Nurjannah, S.I.Kom",
                daftarAnak = listOf("Fatih Hidayat (2 Thn)")
            ),
            pendidikan = DataPendidikanAmil(
                tingkatTerakhir = "S1",
                jurusan = "Ilmu Komunikasi",
                institusiSekolah = "Universitas Negeri Makassar",
                tahunLulus = "2014"
            ),
            berkas = DataBerkasAmil(
                fotoKtpStatus = "Terverifikasi",
                fotoKkStatus = "Terverifikasi",
                fotoIjazahStatus = "Terverifikasi",
                nomorSkAmanah = "SK-WIZ/MARKOM/2023/021",
                tanggalSkAmanah = "10 Januari 2023"
            )
        )
    )

    val amilPegawaiProfile get() = PRESET_AMIL_ACCOUNTS.first()

    // Initial Donatur state with Gerai & GPS Coordinates & Document Status
    private val _donaturList = MutableStateFlow<List<Donatur>>(
        listOf(
            Donatur(
                id = "DON-1001",
                nama = "H. Andi Muhammad Syahrir",
                nomorTelepon = "081241982301",
                email = "syahrir.andi@gmail.com",
                alamat = "Jl. AP Pettarani No. 45, Makassar",
                geraiWiz = "Gerai Pusat Makassar",
                titikKoordinat = "-5.147665, 119.432732",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                kategori = "Individu",
                nominalDonasiRutin = 1000000.0,
                totalDonasi = 12000000.0,
                status = "Aktif",
                tanggalBergabung = "12 Jan 2023"
            ),
            Donatur(
                id = "DON-1002",
                nama = "PT Sulawesi Trans Mandiri",
                nomorTelepon = "08114400192",
                email = "corporate@sulawesitrans.co.id",
                alamat = "Kawasan Industri Makassar (KIMA) 10",
                geraiWiz = "Gerai Pusat Makassar",
                titikKoordinat = "-5.112340, 119.489120",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                kategori = "Korporat",
                nominalDonasiRutin = 5000000.0,
                totalDonasi = 60000000.0,
                status = "Aktif",
                tanggalBergabung = "05 Mar 2022"
            ),
            Donatur(
                id = "DON-1003",
                nama = "Hj. Nurhaeda Bugis",
                nomorTelepon = "085299881122",
                email = "nurhaeda.haji@yahoo.com",
                alamat = "Jl. Perintis Kemerdekaan KM 12, Tamalanrea",
                geraiWiz = "Gerai Pusat Makassar",
                titikKoordinat = "-5.132890, 119.498110",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                kategori = "Individu",
                nominalDonasiRutin = 500000.0,
                totalDonasi = 4500000.0,
                status = "Aktif",
                tanggalBergabung = "18 Jun 2023"
            ),
            Donatur(
                id = "DON-1004",
                nama = "Komunitas Pemuda Hijrah Gowa",
                nomorTelepon = "089612345678",
                email = "pemudahijrah.gowa@gmail.com",
                alamat = "Jl. Sultan Hasanuddin, Sungguminasa",
                geraiWiz = "Gerai Gowa",
                titikKoordinat = "-5.201200, 119.452300",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                kategori = "Komunitas",
                nominalDonasiRutin = 2500000.0,
                totalDonasi = 22500000.0,
                status = "Aktif",
                tanggalBergabung = "01 Nov 2022"
            ),
            Donatur(
                id = "DON-1005",
                nama = "Dr. H. Ruslan Kasim, Sp.PD",
                nomorTelepon = "081355443322",
                email = "ruslan.kasim@medik.unhas.ac.id",
                alamat = "Kompleks Dosen Unhas Tamalanrea, Makassar",
                geraiWiz = "Gerai Pusat Makassar",
                titikKoordinat = "-5.139010, 119.487620",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                kategori = "Individu",
                nominalDonasiRutin = 1500000.0,
                totalDonasi = 18000000.0,
                status = "Aktif",
                tanggalBergabung = "14 Feb 2023"
            )
        )
    )
    val donaturList: StateFlow<List<Donatur>> = _donaturList.asStateFlow()

    // Initial Muzakki state
    private val _muzakkiList = MutableStateFlow<List<Muzakki>>(
        listOf(
            Muzakki(
                id = "MZK-2001",
                nama = "Ir. H. Syamsuddin Said",
                nik = "7371011508750002",
                jenisZakat = "Zakat Maal",
                nominal = 7500000.0,
                tanggalBayar = "24 Feb 2025",
                statusVerifikasi = "Terverifikasi",
                noKuitansi = "KW-WIZ-2025-0291",
                telepon = "0811420911",
                email = "syamsuddin.said@gmail.com",
                alamat = "Jl. Boulevard Panakkukang No. 88, Makassar",
                geraiWiz = "Gerai Pusat Makassar",
                titikKoordinat = "-5.155600, 119.448900",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                metodePembayaran = "Transfer Bank BSI"
            ),
            Muzakki(
                id = "MZK-2002",
                nama = "Dr. Nurul Hikmah, M.Sc",
                nik = "7371045211820001",
                jenisZakat = "Zakat Profesi",
                nominal = 1250000.0,
                tanggalBayar = "22 Feb 2025",
                statusVerifikasi = "Terverifikasi",
                noKuitansi = "KW-WIZ-2025-0284",
                telepon = "0853412099",
                email = "nurul.hikmah@unhas.ac.id",
                alamat = "Perumahan Dosen Unhas Tamalanrea",
                geraiWiz = "Gerai Pusat Makassar",
                titikKoordinat = "-5.138900, 119.489100",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                metodePembayaran = "QRIS WIZ Sulsel"
            ),
            Muzakki(
                id = "MZK-2003",
                nama = "H. Baharuddin Lopa, S.H.",
                nik = "7306021404690003",
                jenisZakat = "Zakat Maal",
                nominal = 15000000.0,
                tanggalBayar = "20 Feb 2025",
                statusVerifikasi = "Terverifikasi",
                noKuitansi = "KW-WIZ-2025-0275",
                telepon = "081299887766",
                email = "lopa.bahar@law.co.id",
                alamat = "Jl. Poros Maros - Makassar KM 22",
                geraiWiz = "Gerai Maros",
                titikKoordinat = "-5.008900, 119.578100",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                metodePembayaran = "Transfer Bank Muamalat"
            ),
            Muzakki(
                id = "MZK-2004",
                nama = "Ahmad Rizal Al-Farisi",
                nik = "7371081909940004",
                jenisZakat = "Infak/Sedekah",
                nominal = 500000.0,
                tanggalBayar = "18 Feb 2025",
                statusVerifikasi = "Terverifikasi",
                noKuitansi = "KW-WIZ-2025-0260",
                telepon = "087840112233",
                email = "rizal.al-farisi@gmail.com",
                alamat = "Jl. Baji Gau No. 14, Makassar",
                geraiWiz = "Gerai Pusat Makassar",
                titikKoordinat = "-5.161200, 119.418200",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                metodePembayaran = "Tunai Amil"
            )
        )
    )
    val muzakkiList: StateFlow<List<Muzakki>> = _muzakkiList.asStateFlow()

    // Initial Mustahik state
    private val _mustahikList = MutableStateFlow<List<Mustahik>>(
        listOf(
            Mustahik(
                id = "MST-3001",
                nama = "Daeng dg. Rabiah",
                nik = "7371056012580001",
                kategoriAsnaf = "Fakir",
                alamat = "Kel. Parang Loe, Kec. Tamalanrea",
                kotaKabupaten = "Kota Makassar",
                geraiWiz = "Gerai Pusat Makassar",
                titikKoordinat = "-5.124500, 119.512300",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                statusPenyaluran = "Terlayani",
                totalBantuan = 3500000.0,
                programTerima = "Bantuan Sembako & Santunan Lansia",
                tanggalBantuan = "15 Feb 2025"
            ),
            Mustahik(
                id = "MST-3002",
                nama = "Muhammad Haekal",
                nik = "7306011203100002",
                kategoriAsnaf = "Fisabilillah",
                alamat = "Pondok Tahfizh Wadil Qur'an, Sungguminasa",
                kotaKabupaten = "Kab. Gowa",
                geraiWiz = "Gerai Gowa",
                titikKoordinat = "-5.210900, 119.461200",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                statusPenyaluran = "Terlayani",
                totalBantuan = 6000000.0,
                programTerima = "Beasiswa Amil Anak Sholeh",
                tanggalBantuan = "10 Feb 2025"
            ),
            Mustahik(
                id = "MST-3003",
                nama = "Jafaruddin Daeng Baso",
                nik = "7309031007800005",
                kategoriAsnaf = "Miskin",
                alamat = "Desa Lau, Kec. Maros Baru",
                kotaKabupaten = "Kab. Maros",
                geraiWiz = "Gerai Maros",
                titikKoordinat = "-5.012300, 119.569800",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                statusPenyaluran = "Dalam Proses",
                totalBantuan = 4000000.0,
                programTerima = "Pemberdayaan UMKM Barakka",
                tanggalBantuan = "05 Feb 2025"
            ),
            Mustahik(
                id = "MST-3004",
                nama = "Ust. Abdurrahman Al-Makassari",
                nik = "7371021105850003",
                kategoriAsnaf = "Fisabilillah",
                alamat = "Kec. Palikka, Watampone",
                kotaKabupaten = "Kab. Bone",
                geraiWiz = "Gerai Bone",
                titikKoordinat = "-4.538900, 120.329800",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                statusPenyaluran = "Terlayani",
                totalBantuan = 5000000.0,
                programTerima = "Kafalah Dai Pelosok Sulawesi",
                tanggalBantuan = "01 Feb 2025"
            ),
            Mustahik(
                id = "MST-3005",
                nama = "Siti Aisyah Binti Usman",
                nik = "7317046508920004",
                kategoriAsnaf = "Gharim",
                alamat = "Kel. Wara Selatan, Palopo",
                kotaKabupaten = "Kota Palopo",
                geraiWiz = "Gerai Palopo",
                titikKoordinat = "-2.991200, 120.198200",
                statusFotoRumah = "Tersedia",
                statusFotoKtp = "Tersedia",
                statusFotoKk = "Tersedia",
                statusPenyaluran = "Pengajuan",
                totalBantuan = 2500000.0,
                programTerima = "Pemberdayaan Ekonomi Ibu Tangguh",
                tanggalBantuan = "28 Jan 2025"
            )
        )
    )
    val mustahikList: StateFlow<List<Mustahik>> = _mustahikList.asStateFlow()

    // Initial Program state
    private val _programList = MutableStateFlow<List<Program>>(
        listOf(
            Program(
                id = "PRG-4001",
                judul = "Beasiswa Santri Tahfizh & Dhuafa Sulsel",
                kategori = "Pendidikan",
                deskripsi = "Program bantuan pendidikan dan biaya hidup lengkap untuk santri penghafal Al-Qur'an dan anak dhuafa di Sulawesi Selatan.",
                targetDana = 250000000.0,
                terkumpul = 185000000.0,
                jumlahPenerima = 120,
                lokasi = "Makassar, Gowa & Maros",
                isFeatured = true,
                status = "Berjalan"
            ),
            Program(
                id = "PRG-4002",
                judul = "Tebar 10.000 Mushaf Al-Qur'an Pelosok",
                kategori = "Dakwah",
                deskripsi = "Pendistribusian Al-Qur'an hafalan berkualitas ke masjid-masjid dan rumah tahfizh di daerah pedalaman Sulawesi.",
                targetDana = 150000000.0,
                terkumpul = 112000000.0,
                jumlahPenerima = 850,
                lokasi = "Bone, Luwu Utara & Toraja",
                isFeatured = true,
                status = "Berjalan"
            ),
            Program(
                id = "PRG-4003",
                judul = "Pemberdayaan Ekonomi UMKM Zakat Barakka",
                kategori = "Ekonomi",
                deskripsi = "Bantuan modal usaha syariah, pendampingan manajemen bisnis, dan branding untuk pedagang kecil dhuafa.",
                targetDana = 300000000.0,
                terkumpul = 210000000.0,
                jumlahPenerima = 65,
                lokasi = "Kota Makassar & Parepare",
                isFeatured = false,
                status = "Berjalan"
            ),
            Program(
                id = "PRG-4004",
                judul = "Layanan Kesehatan Keliling & Bekam Gratis",
                kategori = "Kesehatan",
                deskripsi = "Pemeriksaan medis gratis, pembagian obat-obatan, serta terapi Thibbun Nabawi untuk warga dhuafa pesisir.",
                targetDana = 100000000.0,
                terkumpul = 78000000.0,
                jumlahPenerima = 400,
                lokasi = "Pesisir Takalar & Pangkep",
                isFeatured = false,
                status = "Berjalan"
            ),
            Program(
                id = "PRG-4005",
                judul = "Tanggap Bencana & Sembako Darurat",
                kategori = "Sosial",
                deskripsi = "Penyaluran logistik, bantuan dapur umum, dan pemulihan pasca bencana untuk daerah terdampak banjir & longsor.",
                targetDana = 200000000.0,
                terkumpul = 160000000.0,
                jumlahPenerima = 500,
                lokasi = "Luwu & Sidrap",
                isFeatured = false,
                status = "Berjalan"
            )
        )
    )
    val programList: StateFlow<List<Program>> = _programList.asStateFlow()

    // Initial Marcom State
    private val _campaignList = MutableStateFlow<List<MarcomCampaign>>(
        listOf(
            MarcomCampaign(
                id = "CMP-5001",
                judul = "Kampanye Ramadhan Berkah 1446 H",
                jenisKampanye = "Social Media & Broadcast WA",
                targetPlatform = "Instagram, WA Blast, Portal News",
                estimasiJangkauan = 45000,
                konversiDonasi = 185000000.0,
                status = "Aktif",
                tanggalMulai = "01 Feb 2025"
            ),
            MarcomCampaign(
                id = "CMP-5002",
                judul = "Gerakan Zakat Profesi ASN & Dokter",
                jenisKampanye = "Event Kajian & Billboard",
                targetPlatform = "Kajian Bulanan & Spanduk Makassar",
                estimasiJangkauan = 18000,
                konversiDonasi = 75000000.0,
                status = "Aktif",
                tanggalMulai = "15 Jan 2025"
            ),
            MarcomCampaign(
                id = "CMP-5003",
                judul = "Wakaf Produktif Sumur & Masjid Pelosok",
                jenisKampanye = "Digital Banner & Video",
                targetPlatform = "Website WIZ & YouTube Shorts",
                estimasiJangkauan = 25000,
                konversiDonasi = 92000000.0,
                status = "Aktif",
                tanggalMulai = "10 Jan 2025"
            )
        )
    )
    val campaignList: StateFlow<List<MarcomCampaign>> = _campaignList.asStateFlow()

    private val _assetList = MutableStateFlow<List<MarcomContentAsset>>(
        listOf(
            MarcomContentAsset(
                id = "AST-6001",
                judul = "Flyer Edukasi Zakat Maal & Fitrah 2025",
                tipe = "Flyer / Poster",
                fileFormat = "PNG / HD",
                ukuranFile = "4.2 MB",
                tanggalUpload = "12 Feb 2025"
            ),
            MarcomContentAsset(
                id = "AST-6002",
                judul = "Video Teaser Beasiswa Santri Tahfizh",
                tipe = "Video Teaser",
                fileFormat = "MP4 1080p",
                ukuranFile = "28.5 MB",
                tanggalUpload = "10 Feb 2025"
            ),
            MarcomContentAsset(
                id = "AST-6003",
                judul = "Template Pesan Sapaan Donatur WA",
                tipe = "Template WA",
                fileFormat = "TXT / Naskah",
                ukuranFile = "12 KB",
                tanggalUpload = "08 Feb 2025"
            )
        )
    )
    val assetList: StateFlow<List<MarcomContentAsset>> = _assetList.asStateFlow()

    // Program Proposals State
    private val _proposalList = MutableStateFlow<List<ProgramProposal>>(
        listOf(
            ProgramProposal(
                id = "PRG-PROP-001",
                namaKegiatan = "Bantuan Pelatihan Usaha & Modal UMKM Berkah Maros",
                jenisKegiatan = "Ekonomi",
                geraiPengaju = "Gerai Maros",
                namaAmilPengaju = "Ahmad Rizal, S.E.",
                targetDana = 45000000.0,
                lokasiKegiatan = "Kec. Turikale, Kab. Maros",
                deskripsi = "Program pendampingan dan permodalan usaha bagi 15 pelaku UMKM binaan Maros.",
                namaFileProposal = "PROPOSAL-UMKM-MAROS-2026.pdf",
                status = StatusPengajuanProgram.MENUNGGU_GERAI,
                tanggalPengajuan = "15 Feb 2026"
            ),
            ProgramProposal(
                id = "PRG-PROP-002",
                namaKegiatan = "Pembangunan Sumur Bor & Air Bersih Pelosok Gowa",
                jenisKegiatan = "Kemanusiaan",
                geraiPengaju = "Gerai Gowa",
                namaAmilPengaju = "Nur Hidayat, S.Pd",
                targetDana = 75000000.0,
                lokasiKegiatan = "Kec. Tinggimoncong, Kab. Gowa",
                deskripsi = "Penyediaan instalasi air bersih dan sumur bor untuk 120 KK yang terdampak kekeringan.",
                namaFileProposal = "SURAT-PROPOSAL-SUMURBOR-GOWA.pdf",
                status = StatusPengajuanProgram.MENUNGGU_PUSAT,
                catatanGerai = "Berkas kelayakan fisik & lokasi sudah ditinjau langsung oleh Ketua Gerai Gowa. Sangat direkomendasikan.",
                tanggalPengajuan = "12 Feb 2026"
            ),
            ProgramProposal(
                id = "PRG-PROP-003",
                namaKegiatan = "Beasiswa Orang Tua Asuh Yatim & Dhuafa Sulsel",
                jenisKegiatan = "Pendidikan",
                geraiPengaju = "Gerai Pusat Makassar",
                namaAmilPengaju = "Ustadz Ahmad Fauzi, S.E.",
                targetDana = 150000000.0,
                lokasiKegiatan = "Seluruh Gerai Se-Sulawesi Selatan",
                deskripsi = "Penyaluran beasiswa pendidikan rutin bulanan untuk 100 santri & siswa yatim dhuafa.",
                namaFileProposal = "PROPOSAL-BEASISWA-SULSEL-2026.pdf",
                status = StatusPengajuanProgram.DISETUJUI,
                catatanGerai = "Terverifikasi lengkap.",
                catatanPusat = "ACC Ketua Pusat WIZ Sulsel. Program aktif dan siap dihimpun.",
                tanggalPengajuan = "01 Feb 2026"
            )
        )
    )
    val proposalList: StateFlow<List<ProgramProposal>> = _proposalList.asStateFlow()

    // ZISCO Consultant Profile State
    val ziscoProfile = ZiscoConsultantProfile(
        idZisco = "ZISCO-AML-042",
        nama = "Ustadz Ahmad Fauzi, S.E.",
        kodeReferral = "WIZ-FAUZI-042",
        geraiPenugasan = "Gerai Pusat Makassar",
        targetFundraising = 50000000.0,
        terkumpulFundraising = 48500000.0,
        jumlahDonaturBinaan = 38,
        totalDonasiBulanIni = 18500000.0
    )

    // ZISCO Donatur Binaan List
    private val _ziscoDonaturBinaanList = MutableStateFlow<List<ZiscoDonaturBinaan>>(
        listOf(
            ZiscoDonaturBinaan(
                id = "ZDB-01",
                namaDonatur = "H. Andi Muhammad Syahrir",
                kategori = "Individu",
                nominalRutin = 1000000.0,
                statusDonasiBulanIni = "Sudah Menunaikan",
                nomorHp = "081241982301",
                lokasi = "Makassar",
                tanggalTerakhirSapa = "10 Feb 2026"
            ),
            ZiscoDonaturBinaan(
                id = "ZDB-02",
                namaDonatur = "PT Sulawesi Trans Mandiri",
                kategori = "Korporat",
                nominalRutin = 5000000.0,
                statusDonasiBulanIni = "Belum Menunaikan",
                nomorHp = "08114400192",
                lokasi = "KIMA Makassar",
                tanggalTerakhirSapa = "01 Feb 2026"
            ),
            ZiscoDonaturBinaan(
                id = "ZDB-03",
                namaDonatur = "Dr. H. Ruslan Kasim, Sp.PD",
                kategori = "Individu",
                nominalRutin = 1500000.0,
                statusDonasiBulanIni = "Sudah Menunaikan",
                nomorHp = "081355443322",
                lokasi = "Tamalanrea Makassar",
                tanggalTerakhirSapa = "14 Feb 2026"
            )
        )
    )
    val ziscoDonaturBinaanList: StateFlow<List<ZiscoDonaturBinaan>> = _ziscoDonaturBinaanList.asStateFlow()

    // ZISCO Edukasi Assets
    private val _ziscoEdukasiList = MutableStateFlow<List<ZiscoEdukasiAsset>>(
        listOf(
            ZiscoEdukasiAsset(
                id = "ZEA-01",
                judul = "Brosur Digital Zakat Maal & Fiqih Nisab Emas 2026",
                kualifikasiTarget = "Pengusaha & Muzakki",
                tipeMedia = "PDF Brosur",
                fileUrl = "https://wiz.or.id/media/Brosur-Fiqih-Zakat-2026.pdf",
                ringkasanNaskah = "Assalamu'alaikum Warahmatullah. Berikut panduan nisab zakat maal & profesi WIZ Sulsel untuk kemudahan perhitungan zakat Bapak/Ibu."
            ),
            ZiscoEdukasiAsset(
                id = "ZEA-02",
                judul = "Laporan Transparansi Penyaluran Zakat WIZ Sulsel 2025",
                kualifikasiTarget = "Masyarakat Umum & Donatur",
                tipeMedia = "PDF Laporan Audit",
                fileUrl = "https://wiz.or.id/media/Laporan-Audit-WIZ-2025.pdf",
                ringkasanNaskah = "Jazakumullah Khairan atas kepercayaan Bapak/Ibu. Berikut laporan transparansi audit penyaluran zakat untuk 18.000+ Mustahik di Sulsel."
            ),
            ZiscoEdukasiAsset(
                id = "ZEA-03",
                judul = "Naskah Edukasi Zakat Profesi Pegawai & Instansi",
                kualifikasiTarget = "Instansi / Perusahaan",
                tipeMedia = "Naskah WA",
                fileUrl = "https://wiz.or.id/media/Naskah-Zakat-Profesi.txt",
                ringkasanNaskah = "Menunaikan zakat profesi sebesar 2,5% dari penghasilan bersih merupakan bentuk pembersihan harta dan keberkahan rezeki."
            )
        )
    )
    val ziscoEdukasiList: StateFlow<List<ZiscoEdukasiAsset>> = _ziscoEdukasiList.asStateFlow()

    // Program Proposal Actions
    fun ajukanProgramProposal(
        namaKegiatan: String,
        jenisKegiatan: String,
        targetDana: Double,
        lokasi: String,
        deskripsi: String,
        namaFile: String,
        gerai: String,
        namaAmil: String
    ) {
        val newProposal = ProgramProposal(
            id = "PRG-PROP-0${(100..999).random()}",
            namaKegiatan = namaKegiatan,
            jenisKegiatan = jenisKegiatan,
            geraiPengaju = gerai,
            namaAmilPengaju = namaAmil,
            targetDana = targetDana,
            lokasiKegiatan = lokasi,
            deskripsi = deskripsi,
            namaFileProposal = if (namaFile.isBlank()) "SURAT-PROPOSAL-${jenisKegiatan.uppercase()}.pdf" else namaFile,
            status = StatusPengajuanProgram.MENUNGGU_GERAI,
            tanggalPengajuan = "Hari Ini"
        )
        _proposalList.value = listOf(newProposal) + _proposalList.value
    }

    fun verifikasiGeraiProposal(proposalId: String, setuju: Boolean, catatan: String) {
        _proposalList.value = _proposalList.value.map { prop ->
            if (prop.id == proposalId) {
                if (setuju) {
                    prop.copy(
                        status = StatusPengajuanProgram.MENUNGGU_PUSAT,
                        catatanGerai = catatan.ifBlank { "Diverifikasi & disetujui Ketua Gerai." }
                    )
                } else {
                    prop.copy(
                        status = StatusPengajuanProgram.DITOLAK,
                        catatanGerai = catatan.ifBlank { "Ditolak oleh Ketua Gerai." }
                    )
                }
            } else prop
        }
    }

    fun approvePusatProposal(proposalId: String, setuju: Boolean, catatan: String) {
        _proposalList.value = _proposalList.value.map { prop ->
            if (prop.id == proposalId) {
                if (setuju) {
                    val updated = prop.copy(
                        status = StatusPengajuanProgram.DISETUJUI,
                        catatanPusat = catatan.ifBlank { "Disetujui Ketua Pusat WIZ Sulsel. Program resmi aktif." }
                    )
                    // Automatically add to active public programs list!
                    addActiveProgramFromProposal(updated)
                    updated
                } else {
                    prop.copy(
                        status = StatusPengajuanProgram.DITOLAK,
                        catatanPusat = catatan.ifBlank { "Ditolak oleh Ketua Pusat WIZ Sulsel." }
                    )
                }
            } else prop
        }
    }

    private fun addActiveProgramFromProposal(proposal: ProgramProposal) {
        val newProgram = Program(
            id = "PRG-${(1000..9999).random()}",
            judul = proposal.namaKegiatan,
            kategori = proposal.jenisKegiatan,
            deskripsi = proposal.deskripsi,
            targetDana = proposal.targetDana,
            terkumpul = 0.0,
            jumlahPenerima = 50,
            lokasi = proposal.lokasiKegiatan,
            isFeatured = false,
            status = "Berjalan"
        )
        _programList.value = listOf(newProgram) + _programList.value
    }

    // CRUD operations for Donatur
    fun addDonatur(donatur: Donatur) {
        val newId = if (donatur.id.isBlank()) "DON-${UUID.randomUUID().toString().take(4).uppercase()}" else donatur.id
        val newItem = donatur.copy(id = newId)
        _donaturList.value = listOf(newItem) + _donaturList.value
    }

    fun updateDonatur(donatur: Donatur) {
        _donaturList.value = _donaturList.value.map {
            if (it.id == donatur.id) donatur else it
        }
    }

    fun deleteDonatur(donaturId: String) {
        _donaturList.value = _donaturList.value.filter { it.id != donaturId }
    }

    // CRUD operations for Muzakki
    fun addMuzakki(muzakki: Muzakki) {
        val newId = if (muzakki.id.isBlank()) "MZK-${(2000..9999).random()}" else muzakki.id
        val newReceipt = if (muzakki.noKuitansi.isBlank()) "KW-WIZ-2025-0${(300..999).random()}" else muzakki.noKuitansi
        val newItem = muzakki.copy(id = newId, noKuitansi = newReceipt)
        _muzakkiList.value = listOf(newItem) + _muzakkiList.value
    }

    // CRUD operations for Mustahik
    fun addMustahik(mustahik: Mustahik) {
        val newId = if (mustahik.id.isBlank()) "MST-${(3000..9999).random()}" else mustahik.id
        val newItem = mustahik.copy(id = newId)
        _mustahikList.value = listOf(newItem) + _mustahikList.value
    }
}
