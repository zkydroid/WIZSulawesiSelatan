package com.msd.wiz.wizsulawesiselatan.data.repository

import com.msd.wiz.wizsulawesiselatan.data.model.*
import com.msd.wiz.wizsulawesiselatan.data.remote.PickupScheduleMapper
import com.msd.wiz.wizsulawesiselatan.data.remote.ProgramCampaignMapper
import com.msd.wiz.wizsulawesiselatan.data.remote.RetrofitClient
import com.msd.wiz.wizsulawesiselatan.data.remote.ZiscoContainerMapper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.util.UUID

class WizRepository {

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

    private val _isLoadingCampaigns = MutableStateFlow(false)
    val isLoadingCampaigns: StateFlow<Boolean> = _isLoadingCampaigns.asStateFlow()

    suspend fun fetchProgramCampaignsFromApi(): Result<List<MarcomCampaign>> {
        val token = RetrofitClient.getTokenManager()?.getToken() ?: return Result.failure(Exception("No token"))
        _isLoadingCampaigns.value = true
        return try {
            val response = RetrofitClient.apiService.getProgramCampaigns("Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                val items = withContext(Dispatchers.Default) {
                    ProgramCampaignMapper.mapResponseToDomain(body)
                }
                _campaignList.value = items
                Result.success(items)
            } else {
                Result.failure(Exception("HTTP ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        } finally {
            _isLoadingCampaigns.value = false
        }
    }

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

    // ZISCO Containers State (Kotak Amal & Pundi Sedekah API Data)
    private val _ziscoContainerList = MutableStateFlow<List<ZiscoContainerItem>>(
        listOf(
            ZiscoContainerItem(
                id = "7",
                code = "KA-000003",
                containerType = "Kotak Amal",
                containerTypeRaw = "kotak_amal",
                status = "active",
                locationNote = "Lobi kantor",
                donaturId = "8",
                donaturName = "PT Contoh Niaga Makassar",
                donaturCode = "DNR-714197",
                geraiName = "WIZ Gerai Makassar",
                preferredAmilName = "Amil Penanggung Jawab",
                placedAtFormatted = "4 Desember 2026",
                nextPickupDateFormatted = "3 Januari 2027",
                isNextPickupOverdue = false,
                totalCollectedFormatted = "Rp. 0,-",
                totalCollectedAmount = 0.0,
                createdAtFormatted = "4 Desember 2026, 09:00"
            ),
            ZiscoContainerItem(
                id = "6",
                code = "KA-000002",
                containerType = "Kotak Amal",
                containerTypeRaw = "kotak_amal",
                status = "active",
                locationNote = "Di meja kasir",
                donaturId = "6",
                donaturName = "Warung Contoh Berkah",
                donaturCode = "DNR-400599",
                geraiName = "WIZ Gerai Parepare",
                preferredAmilName = "Irfan Maulana",
                placedAtFormatted = "20 Oktober 2026",
                nextPickupDateFormatted = "19 Desember 2026",
                isNextPickupOverdue = true,
                totalCollectedFormatted = "Rp. 840.000,-",
                totalCollectedAmount = 840000.0,
                createdAtFormatted = "20 Oktober 2026, 09:00"
            ),
            ZiscoContainerItem(
                id = "5",
                code = "KA-000001",
                containerType = "Kotak Amal",
                containerTypeRaw = "kotak_amal",
                status = "active",
                locationNote = "Dekat pintu utama",
                donaturId = "5",
                donaturName = "Masjid Al-Contoh Parepare",
                donaturCode = "DNR-565377",
                geraiName = "WIZ Gerai Parepare",
                preferredAmilName = "Irfan Maulana",
                placedAtFormatted = "19 November 2026",
                nextPickupDateFormatted = "18 Januari 2027",
                isNextPickupOverdue = false,
                totalCollectedFormatted = "Rp. 1.250.000,-",
                totalCollectedAmount = 1250000.0,
                createdAtFormatted = "19 November 2026, 09:00"
            ),
            ZiscoContainerItem(
                id = "4",
                code = "PS-000004",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                status = "withdrawn",
                locationNote = "Lokasi Penempatan ZISCO",
                donaturId = "2",
                donaturName = "Hasan Basri",
                donaturCode = "DNR-115105",
                geraiName = "WIZ Gerai Parepare",
                preferredAmilName = "Irfan Maulana",
                placedAtFormatted = "4 Desember 2026",
                nextPickupDateFormatted = "-",
                isNextPickupOverdue = false,
                totalCollectedFormatted = "Rp. 0,-",
                totalCollectedAmount = 0.0,
                createdAtFormatted = "4 Desember 2026, 09:00",
                statusNote = "Donatur beralih ke donasi transfer"
            ),
            ZiscoContainerItem(
                id = "3",
                code = "PS-000003",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                status = "active",
                locationNote = "Ruang Keluarga",
                donaturId = "4",
                donaturName = "Ilham Saputra",
                donaturCode = "DNR-320875",
                geraiName = "WIZ Gerai Parepare",
                preferredAmilName = "Irfan Maulana",
                placedAtFormatted = "14 November 2026",
                nextPickupDateFormatted = "27 Desember 2026",
                isNextPickupOverdue = true,
                totalCollectedFormatted = "Rp. 0,-",
                totalCollectedAmount = 0.0,
                createdAtFormatted = "14 November 2026, 09:00"
            ),
            ZiscoContainerItem(
                id = "2",
                code = "PS-000002",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                status = "active",
                locationNote = "Meja Rias",
                donaturId = "3",
                donaturName = "Marwah Idris",
                donaturCode = "DNR-144880",
                geraiName = "WIZ Gerai Parepare",
                preferredAmilName = "Irfan Maulana",
                placedAtFormatted = "10 Oktober 2026",
                nextPickupDateFormatted = "9 Desember 2026",
                isNextPickupOverdue = true,
                totalCollectedFormatted = "Rp. 0,-",
                totalCollectedAmount = 0.0,
                createdAtFormatted = "10 Oktober 2026, 09:00"
            ),
            ZiscoContainerItem(
                id = "1",
                code = "PS-000001",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                status = "active",
                locationNote = "Di ruang tamu",
                donaturId = "1",
                donaturName = "Ratna Dewi",
                donaturCode = "DNR-554195",
                geraiName = "WIZ Gerai Parepare",
                preferredAmilName = "Irfan Maulana",
                placedAtFormatted = "25 Oktober 2026",
                nextPickupDateFormatted = "24 Desember 2026",
                isNextPickupOverdue = true,
                totalCollectedFormatted = "Rp. 150.000,-",
                totalCollectedAmount = 150000.0,
                createdAtFormatted = "25 Oktober 2026, 09:00"
            )
        )
    )
    val ziscoContainerList: StateFlow<List<ZiscoContainerItem>> = _ziscoContainerList.asStateFlow()

    suspend fun fetchZiscoContainersFromApi(): Result<List<ZiscoContainerItem>> {
        val token = RetrofitClient.getTokenManager()?.getToken() ?: return Result.failure(Exception("No token"))
        return try {
            val response = RetrofitClient.apiService.getZiscoContainers("Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                val items = withContext(Dispatchers.Default) {
                    ZiscoContainerMapper.mapResponseToDomain(body)
                }
                _ziscoContainerList.value = items
                Result.success(items)
            } else {
                Result.failure(Exception("HTTP ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Pickup Schedules State (Jadwal Penjemputan API Data)
    private val _pickupScheduleList = MutableStateFlow<List<PickupScheduleItem>>(
        listOf(
            PickupScheduleItem(
                id = "3",
                scheduledDateFormatted = "9 November 2026",
                origin = "auto",
                status = "completed",
                displayStatus = "completed",
                isOverdue = false,
                completedAtFormatted = "9 November 2026, 09:00",
                collectedAmountFormatted = "Rp. 0,-",
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "10 Oktober 2026, 09:00",
                containerId = "2",
                containerCode = "PS-000002",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                donaturName = "Marwah Idris",
                donaturCode = "DNR-144880",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "10",
                scheduledDateFormatted = "19 November 2026",
                origin = "auto",
                status = "completed",
                displayStatus = "completed",
                isOverdue = false,
                completedAtFormatted = "19 November 2026, 09:00",
                collectedAmountFormatted = "Rp. 480.000,-",
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "20 Oktober 2026, 09:00",
                containerId = "6",
                containerCode = "KA-000002",
                containerType = "Kotak Amal",
                containerTypeRaw = "kotak_amal",
                donaturName = "Warung Contoh Berkah",
                donaturCode = "DNR-400599",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "1",
                scheduledDateFormatted = "24 November 2026",
                origin = "auto",
                status = "completed",
                displayStatus = "completed",
                isOverdue = false,
                completedAtFormatted = "24 November 2026, 09:00",
                collectedAmountFormatted = "Rp. 150.000,-",
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "25 Oktober 2026, 09:00",
                containerId = "1",
                containerCode = "PS-000001",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                donaturName = "Ratna Dewi",
                donaturCode = "DNR-554195",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "4",
                scheduledDateFormatted = "9 Desember 2026",
                origin = "auto",
                status = "scheduled",
                displayStatus = "overdue",
                isOverdue = true,
                completedAtFormatted = null,
                collectedAmountFormatted = null,
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "9 November 2026, 09:00",
                containerId = "2",
                containerCode = "PS-000002",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                donaturName = "Marwah Idris",
                donaturCode = "DNR-144880",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "5",
                scheduledDateFormatted = "14 Desember 2026",
                origin = "auto",
                status = "postponed",
                displayStatus = "postponed",
                isOverdue = false,
                completedAtFormatted = null,
                collectedAmountFormatted = null,
                postponedReason = "Donatur sedang di luar kota",
                isSystemPostponed = false,
                createdAtFormatted = "14 November 2026, 09:00",
                containerId = "3",
                containerCode = "PS-000003",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                donaturName = "Ilham Saputra",
                donaturCode = "DNR-320875",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "8",
                scheduledDateFormatted = "19 Desember 2026",
                origin = "auto",
                status = "completed",
                displayStatus = "completed",
                isOverdue = false,
                completedAtFormatted = "19 Desember 2026, 09:00",
                collectedAmountFormatted = "Rp. 1.250.000,-",
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "19 November 2026, 09:00",
                containerId = "5",
                containerCode = "KA-000001",
                containerType = "Kotak Amal",
                containerTypeRaw = "kotak_amal",
                donaturName = "Masjid Al-Contoh Parepare",
                donaturCode = "DNR-565377",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "11",
                scheduledDateFormatted = "19 Desember 2026",
                origin = "auto",
                status = "scheduled",
                displayStatus = "overdue",
                isOverdue = true,
                completedAtFormatted = null,
                collectedAmountFormatted = null,
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "19 November 2026, 09:00",
                containerId = "6",
                containerCode = "KA-000002",
                containerType = "Kotak Amal",
                containerTypeRaw = "kotak_amal",
                donaturName = "Warung Contoh Berkah",
                donaturCode = "DNR-400599",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "2",
                scheduledDateFormatted = "24 Desember 2026",
                origin = "auto",
                status = "scheduled",
                displayStatus = "overdue",
                isOverdue = true,
                completedAtFormatted = null,
                collectedAmountFormatted = null,
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "24 November 2026, 09:00",
                containerId = "1",
                containerCode = "PS-000001",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                donaturName = "Ratna Dewi",
                donaturCode = "DNR-554195",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "6",
                scheduledDateFormatted = "27 Desember 2026",
                origin = "manual",
                status = "scheduled",
                displayStatus = "overdue",
                isOverdue = true,
                completedAtFormatted = null,
                collectedAmountFormatted = null,
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "14 Desember 2026, 09:00",
                containerId = "3",
                containerCode = "PS-000003",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                donaturName = "Ilham Saputra",
                donaturCode = "DNR-320875",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "7",
                scheduledDateFormatted = "3 Januari 2027",
                origin = "auto",
                status = "postponed",
                displayStatus = "postponed",
                isOverdue = false,
                completedAtFormatted = null,
                collectedAmountFormatted = null,
                postponedReason = "Pundi/Kotak ditarik",
                isSystemPostponed = true,
                createdAtFormatted = "4 Desember 2026, 09:00",
                containerId = "4",
                containerCode = "PS-000004",
                containerType = "Pundi Sedekah",
                containerTypeRaw = "pundi",
                donaturName = "Hasan Basri",
                donaturCode = "DNR-115105",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            ),
            PickupScheduleItem(
                id = "12",
                scheduledDateFormatted = "3 Januari 2027",
                origin = "auto",
                status = "scheduled",
                displayStatus = "scheduled",
                isOverdue = false,
                completedAtFormatted = null,
                collectedAmountFormatted = null,
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "4 Desember 2026, 09:00",
                containerId = "7",
                containerCode = "KA-000003",
                containerType = "Kotak Amal",
                containerTypeRaw = "kotak_amal",
                donaturName = "PT Contoh Niaga Makassar",
                donaturCode = "DNR-714197",
                geraiName = "WIZ Gerai Makassar",
                amilFullName = "Amil Penanggung Jawab"
            ),
            PickupScheduleItem(
                id = "9",
                scheduledDateFormatted = "18 Januari 2027",
                origin = "auto",
                status = "scheduled",
                displayStatus = "scheduled",
                isOverdue = false,
                completedAtFormatted = null,
                collectedAmountFormatted = null,
                postponedReason = null,
                isSystemPostponed = false,
                createdAtFormatted = "19 Desember 2026, 09:00",
                containerId = "5",
                containerCode = "KA-000001",
                containerType = "Kotak Amal",
                containerTypeRaw = "kotak_amal",
                donaturName = "Masjid Al-Contoh Parepare",
                donaturCode = "DNR-565377",
                geraiName = "WIZ Gerai Parepare",
                amilFullName = "Irfan Maulana"
            )
        )
    )
    val pickupScheduleList: StateFlow<List<PickupScheduleItem>> = _pickupScheduleList.asStateFlow()

    private val _isLoadingPickupSchedules = MutableStateFlow(false)
    val isLoadingPickupSchedules: StateFlow<Boolean> = _isLoadingPickupSchedules.asStateFlow()

    suspend fun fetchPickupSchedulesFromApi(): Result<List<PickupScheduleItem>> {
        val token = RetrofitClient.getTokenManager()?.getToken() ?: return Result.failure(Exception("No token"))
        _isLoadingPickupSchedules.value = true
        return try {
            val response = RetrofitClient.apiService.getPickupSchedules("Bearer $token")
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                val items = withContext(Dispatchers.Default) {
                    PickupScheduleMapper.mapResponseToDomain(body)
                }
                _pickupScheduleList.value = items
                Result.success(items)
            } else {
                Result.failure(Exception("HTTP ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        } finally {
            _isLoadingPickupSchedules.value = false
        }
    }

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

    // API Sync helpers
    fun setDonaturList(items: List<Donatur>) {
        _donaturList.value = items
    }

    fun setMustahikList(items: List<Mustahik>) {
        _mustahikList.value = items
    }

    fun setProgramList(items: List<Program>) {
        _programList.value = items
    }

    fun setProposalList(items: List<ProgramProposal>) {
        _proposalList.value = items
    }

    // CRUD operations for Mustahik
    fun addMustahik(mustahik: Mustahik) {
        val newId = if (mustahik.id.isBlank()) "MST-${(3000..9999).random()}" else mustahik.id
        val newItem = mustahik.copy(id = newId)
        _mustahikList.value = listOf(newItem) + _mustahikList.value
    }
}
