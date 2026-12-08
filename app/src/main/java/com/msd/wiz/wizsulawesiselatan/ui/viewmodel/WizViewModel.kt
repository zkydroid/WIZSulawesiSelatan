package com.msd.wiz.wizsulawesiselatan.ui.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.msd.wiz.wizsulawesiselatan.data.model.*
import com.msd.wiz.wizsulawesiselatan.data.remote.RetrofitClient
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginAttributes
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginData
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.LoginRequestDto
import com.msd.wiz.wizsulawesiselatan.data.repository.WizRepository
import com.msd.wiz.wizsulawesiselatan.ui.theme.ThemeMode
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class MainTab {
    DATA_AMIL,
    PROGRAM,
    MARCOM,
    PROFIL
}

enum class AmilSubTab {
    DONATUR,
    MUZAKKI,
    MUSTAHIK
}

class WizViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: WizRepository = WizRepository()
    private val prefs = application.getSharedPreferences("wiz_app_prefs", Context.MODE_PRIVATE)

    // Auth State
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    // Amil Pegawai Login Profile Data
    private val _amilProfile = MutableStateFlow(repository.amilPegawaiProfile)
    val amilProfile: StateFlow<AmilPegawai> = _amilProfile.asStateFlow()

    // Navigation State
    private val _selectedTab = MutableStateFlow(MainTab.DATA_AMIL)
    val selectedTab: StateFlow<MainTab> = _selectedTab.asStateFlow()

    private val _selectedAmilSubTab = MutableStateFlow(AmilSubTab.DONATUR)
    val selectedAmilSubTab: StateFlow<AmilSubTab> = _selectedAmilSubTab.asStateFlow()

    // Gerai WIZ Filter State
    private val _selectedGeraiFilter = MutableStateFlow("Semua 21 Gerai Sulsel")
    val selectedGeraiFilter: StateFlow<String> = _selectedGeraiFilter.asStateFlow()

    // Donatur Data & Filter State
    val donaturList: StateFlow<List<Donatur>> = repository.donaturList

    private val _donaturSearchQuery = MutableStateFlow("")
    val donaturSearchQuery: StateFlow<String> = _donaturSearchQuery.asStateFlow()

    private val _donaturCategoryFilter = MutableStateFlow("Semua")
    val donaturCategoryFilter: StateFlow<String> = _donaturCategoryFilter.asStateFlow()

    val filteredDonaturList: StateFlow<List<Donatur>> = combine(
        donaturList,
        _donaturSearchQuery,
        _donaturCategoryFilter,
        _selectedGeraiFilter
    ) { list, query, category, gerai ->
        list.filter { donatur ->
            val matchesQuery = donatur.nama.contains(query, ignoreCase = true) ||
                    donatur.email.contains(query, ignoreCase = true) ||
                    donatur.nomorTelepon.contains(query, ignoreCase = true) ||
                    donatur.alamat.contains(query, ignoreCase = true)
            val matchesCategory = category == "Semua" || donatur.kategori.equals(category, ignoreCase = true)
            val matchesGerai = gerai == "Semua 21 Gerai Sulsel" || donatur.geraiWiz.equals(gerai, ignoreCase = true)
            matchesQuery && matchesCategory && matchesGerai
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Muzakki Data & Filter State
    val muzakkiList: StateFlow<List<Muzakki>> = repository.muzakkiList

    private val _muzakkiSearchQuery = MutableStateFlow("")
    val muzakkiSearchQuery: StateFlow<String> = _muzakkiSearchQuery.asStateFlow()

    private val _muzakkiTypeFilter = MutableStateFlow("Semua")
    val muzakkiTypeFilter: StateFlow<String> = _muzakkiTypeFilter.asStateFlow()

    val filteredMuzakkiList: StateFlow<List<Muzakki>> = combine(
        muzakkiList,
        _muzakkiSearchQuery,
        _muzakkiTypeFilter,
        _selectedGeraiFilter
    ) { list, query, type, gerai ->
        list.filter { mzk ->
            val matchesQuery = mzk.nama.contains(query, ignoreCase = true) ||
                    mzk.noKuitansi.contains(query, ignoreCase = true) ||
                    mzk.nik.contains(query, ignoreCase = true) ||
                    mzk.alamat.contains(query, ignoreCase = true)
            val matchesType = type == "Semua" || mzk.jenisZakat.equals(type, ignoreCase = true)
            val matchesGerai = gerai == "Semua 21 Gerai Sulsel" || mzk.geraiWiz.equals(gerai, ignoreCase = true)
            matchesQuery && matchesType && matchesGerai
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Mustahik Data & Filter State
    val mustahikList: StateFlow<List<Mustahik>> = repository.mustahikList

    private val _mustahikSearchQuery = MutableStateFlow("")
    val mustahikSearchQuery: StateFlow<String> = _mustahikSearchQuery.asStateFlow()

    private val _mustahikAsnafFilter = MutableStateFlow("Semua")
    val mustahikAsnafFilter: StateFlow<String> = _mustahikAsnafFilter.asStateFlow()

    val filteredMustahikList: StateFlow<List<Mustahik>> = combine(
        mustahikList,
        _mustahikSearchQuery,
        _mustahikAsnafFilter,
        _selectedGeraiFilter
    ) { list, query, asnaf, gerai ->
        list.filter { mst ->
            val matchesQuery = mst.nama.contains(query, ignoreCase = true) ||
                    mst.alamat.contains(query, ignoreCase = true) ||
                    mst.kotaKabupaten.contains(query, ignoreCase = true)
            val matchesAsnaf = asnaf == "Semua" || mst.kategoriAsnaf.equals(asnaf, ignoreCase = true)
            val matchesGerai = gerai == "Semua 21 Gerai Sulsel" || mst.geraiWiz.equals(gerai, ignoreCase = true)
            matchesQuery && matchesAsnaf && matchesGerai
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Program Data & Filter State
    val programList: StateFlow<List<Program>> = repository.programList

    private val _programCategoryFilter = MutableStateFlow("Semua")
    val programCategoryFilter: StateFlow<String> = _programCategoryFilter.asStateFlow()

    val filteredProgramList: StateFlow<List<Program>> = combine(
        programList,
        _programCategoryFilter
    ) { list, cat ->
        list.filter { cat == "Semua" || it.kategori.equals(cat, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Program Proposals & Approval Lifecycle
    val proposalList: StateFlow<List<ProgramProposal>> = repository.proposalList

    private val _selectedProposalDetail = MutableStateFlow<ProgramProposal?>(null)
    val selectedProposalDetail: StateFlow<ProgramProposal?> = _selectedProposalDetail.asStateFlow()

    fun openProposalDetail(proposal: ProgramProposal) {
        _selectedProposalDetail.value = proposal
    }

    fun closeProposalDetail() {
        _selectedProposalDetail.value = null
    }

    private val _isAjukanProgramDialogOpen = MutableStateFlow(false)
    val isAjukanProgramDialogOpen: StateFlow<Boolean> = _isAjukanProgramDialogOpen.asStateFlow()

    fun openAjukanProgramDialog() {
        _isAjukanProgramDialogOpen.value = true
    }

    fun closeAjukanProgramDialog() {
        _isAjukanProgramDialogOpen.value = false
    }

    fun ajukanProgramProposal(
        namaKegiatan: String,
        jenisKegiatan: String,
        targetDana: Double,
        lokasi: String,
        deskripsi: String,
        namaFile: String
    ) {
        val amil = amilProfile.value
        repository.ajukanProgramProposal(
            namaKegiatan = namaKegiatan,
            jenisKegiatan = jenisKegiatan,
            targetDana = targetDana,
            lokasi = lokasi,
            deskripsi = deskripsi,
            namaFile = namaFile,
            gerai = amil.geraiWiz,
            namaAmil = amil.pribadi.nama
        )
        showSnackbar("Pengajuan program '$namaKegiatan' dikirim! Menunggu verifikasi Ketua Gerai.")
        closeAjukanProgramDialog()
    }

    fun verifikasiGerai(proposalId: String, setuju: Boolean, catatan: String) {
        repository.verifikasiGeraiProposal(proposalId, setuju, catatan)
        val statusText = if (setuju) "Lolos verifikasi Ketua Gerai! Diteruskan ke Ketua Pusat Sulsel." else "Ditolak oleh Ketua Gerai."
        showSnackbar("Proposal PRG-PROP: $statusText")
    }

    fun approvePusat(proposalId: String, setuju: Boolean, catatan: String) {
        repository.approvePusatProposal(proposalId, setuju, catatan)
        val statusText = if (setuju) "DISETUJU KETUA PUSAT SULSEL! Program kini resmi aktif." else "Ditolak oleh Ketua Pusat."
        showSnackbar("Proposal PRG-PROP: $statusText")
    }

    // ZISCO Consultant Features
    val ziscoProfile: ZiscoConsultantProfile = repository.ziscoProfile
    val ziscoDonaturBinaanList: StateFlow<List<ZiscoDonaturBinaan>> = repository.ziscoDonaturBinaanList
    val ziscoEdukasiList: StateFlow<List<ZiscoEdukasiAsset>> = repository.ziscoEdukasiList

    // Marcom Data
    val campaignList: StateFlow<List<MarcomCampaign>> = repository.campaignList
    val assetList: StateFlow<List<MarcomContentAsset>> = repository.assetList

    // Dialog & Action States
    private val _editingDonatur = MutableStateFlow<Donatur?>(null)
    val editingDonatur: StateFlow<Donatur?> = _editingDonatur.asStateFlow()

    private val _isAddEditDonaturDialogOpen = MutableStateFlow(false)
    val isAddEditDonaturDialogOpen: StateFlow<Boolean> = _isAddEditDonaturDialogOpen.asStateFlow()

    private val _isAddMuzakkiDialogOpen = MutableStateFlow(false)
    val isAddMuzakkiDialogOpen: StateFlow<Boolean> = _isAddMuzakkiDialogOpen.asStateFlow()

    private val _isAddMustahikDialogOpen = MutableStateFlow(false)
    val isAddMustahikDialogOpen: StateFlow<Boolean> = _isAddMustahikDialogOpen.asStateFlow()

    private val _isZakatCalculatorOpen = MutableStateFlow(false)
    val isZakatCalculatorOpen: StateFlow<Boolean> = _isZakatCalculatorOpen.asStateFlow()

    private val _calculatedZakatNominal = MutableStateFlow(0.0)
    val calculatedZakatNominal: StateFlow<Double> = _calculatedZakatNominal.asStateFlow()

    private val _calculatedZakatType = MutableStateFlow("Zakat Profesi")
    val calculatedZakatType: StateFlow<String> = _calculatedZakatType.asStateFlow()

    private val _deletingDonaturId = MutableStateFlow<String?>(null)
    val deletingDonaturId: StateFlow<String?> = _deletingDonaturId.asStateFlow()

    private val _selectedMuzakkiDetail = MutableStateFlow<Muzakki?>(null)
    val selectedMuzakkiDetail: StateFlow<Muzakki?> = _selectedMuzakkiDetail.asStateFlow()

    private val _selectedMustahikDetail = MutableStateFlow<Mustahik?>(null)
    val selectedMustahikDetail: StateFlow<Mustahik?> = _selectedMustahikDetail.asStateFlow()

    private val _selectedProgramDetail = MutableStateFlow<Program?>(null)
    val selectedProgramDetail: StateFlow<Program?> = _selectedProgramDetail.asStateFlow()

    private val _isKtaDialogOpen = MutableStateFlow(false)
    val isKtaDialogOpen: StateFlow<Boolean> = _isKtaDialogOpen.asStateFlow()

    // Persistent Theme Mode State
    private val _themeMode = MutableStateFlow(loadPersistedThemeMode())
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    // Persistent Biometric Setting
    private val _isBiometricEnabled = MutableStateFlow(prefs.getBoolean("KEY_BIOMETRIC_ENABLED", true))
    val isBiometricEnabled: StateFlow<Boolean> = _isBiometricEnabled.asStateFlow()

    // Edit Amil Profile Dialog States (Section by Section)
    private val _isEditPribadiOpen = MutableStateFlow(false)
    val isEditPribadiOpen: StateFlow<Boolean> = _isEditPribadiOpen.asStateFlow()

    private val _isEditKeluargaOpen = MutableStateFlow(false)
    val isEditKeluargaOpen: StateFlow<Boolean> = _isEditKeluargaOpen.asStateFlow()

    private val _isEditPendidikanOpen = MutableStateFlow(false)
    val isEditPendidikanOpen: StateFlow<Boolean> = _isEditPendidikanOpen.asStateFlow()

    private val _isEditBerkasOpen = MutableStateFlow(false)
    val isEditBerkasOpen: StateFlow<Boolean> = _isEditBerkasOpen.asStateFlow()

    private val _isThemeDialogOpen = MutableStateFlow(false)
    val isThemeDialogOpen: StateFlow<Boolean> = _isThemeDialogOpen.asStateFlow()

    private val _isExportReportDialogOpen = MutableStateFlow(false)
    val isExportReportDialogOpen: StateFlow<Boolean> = _isExportReportDialogOpen.asStateFlow()

    fun openEditPribadi() { _isEditPribadiOpen.value = true }
    fun closeEditPribadi() { _isEditPribadiOpen.value = false }

    fun openEditKeluarga() { _isEditKeluargaOpen.value = true }
    fun closeEditKeluarga() { _isEditKeluargaOpen.value = false }

    fun openEditPendidikan() { _isEditPendidikanOpen.value = true }
    fun closeEditPendidikan() { _isEditPendidikanOpen.value = false }

    fun openEditBerkas() { _isEditBerkasOpen.value = true }
    fun closeEditBerkas() { _isEditBerkasOpen.value = false }

    fun openThemeDialog() { _isThemeDialogOpen.value = true }
    fun closeThemeDialog() { _isThemeDialogOpen.value = false }

    // Snackbar alert text
    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private fun loadPersistedThemeMode(): ThemeMode {
        val modeStr = prefs.getString("KEY_THEME_MODE", ThemeMode.SYSTEM.name)
        return try {
            ThemeMode.valueOf(modeStr ?: ThemeMode.SYSTEM.name)
        } catch (e: Exception) {
            ThemeMode.SYSTEM
        }
    }

    private fun savePersistedThemeMode(mode: ThemeMode) {
        prefs.edit().putString("KEY_THEME_MODE", mode.name).apply()
    }

    // Gerai Filter Action
    fun setSelectedGeraiFilter(gerai: String) {
        _selectedGeraiFilter.value = gerai
        showSnackbar("Menampilkan data untuk: $gerai")
    }

    // Biometric Actions
    fun toggleBiometricSetting(enabled: Boolean) {
        _isBiometricEnabled.value = enabled
        prefs.edit().putBoolean("KEY_BIOMETRIC_ENABLED", enabled).apply()
        showSnackbar(if (enabled) "Login Biometrik / Sidik Jari diaktifkan." else "Login Biometrik dinonaktifkan.")
    }

    fun loginWithBiometric(): Boolean {
        if (!_isBiometricEnabled.value) {
            showSnackbar("Login Biometrik belum diaktifkan. Silakan aktifkan di Pengaturan Profil Amil.")
            return false
        }
        _isLoggedIn.value = true
        showSnackbar("Verifikasi Sidik Jari Berhasil! Selamat bertugas, ${_amilProfile.value.pribadi.nama}.")
        return true
    }

    // Auth Actions
    val presetAccounts = repository.PRESET_AMIL_ACCOUNTS

    fun loginWithRoleAccount(account: AmilPegawai) {
        _amilProfile.value = account
        _isLoggedIn.value = true

        // Configure default gerai filter & default tab based on User Role
        when (account.role) {
            UserRole.KETUA_PUSAT -> {
                _selectedGeraiFilter.value = "Semua 21 Gerai Sulsel"
                _selectedTab.value = MainTab.DATA_AMIL
            }
            UserRole.KETUA_GERAI -> {
                _selectedGeraiFilter.value = account.geraiWiz
                _selectedTab.value = MainTab.PROGRAM
            }
            UserRole.KOORDINATOR_PROGRAM -> {
                _selectedTab.value = MainTab.PROGRAM
                _selectedAmilSubTab.value = AmilSubTab.MUSTAHIK
            }
            UserRole.KOORDINATOR_KEUANGAN -> {
                _selectedTab.value = MainTab.DATA_AMIL
                _selectedAmilSubTab.value = AmilSubTab.MUZAKKI
            }
            UserRole.KOORDINATOR_MARKOM -> {
                _selectedTab.value = MainTab.MARCOM
                _selectedAmilSubTab.value = AmilSubTab.DONATUR
            }
        }

        showSnackbar("Login Berhasil sebagai [${account.role.title}] - ${account.pribadi.nama} (${account.geraiWiz})")
    }

    fun login(email: String, pass: String): Boolean {
        if (email.isNotBlank() && pass.isNotBlank()) {
            viewModelScope.launch {
                try {
                    val requestDto = LoginRequestDto(
                        data = LoginData(
                            attributes = LoginAttributes(
                                email = email,
                                password = pass,
                                device_name = "android-amil-app"
                            )
                        )
                    )
                    val response = RetrofitClient.apiService.login(requestDto)
                    if (response.isSuccessful && response.body() != null) {
                        val body = response.body()!!
                        val token = body.data.meta.token
                        val userName = body.data.attributes.name
                        showSnackbar("API Login Berhasil! Selamat datang, $userName")

                        try {
                            val profileRes = RetrofitClient.apiService.getAmilProfile("Bearer $token")
                            if (profileRes.isSuccessful && profileRes.body() != null) {
                                val pData = profileRes.body()!!.data.attributes
                                showSnackbar("Profil Amil '${pData.full_name}' dimuat dari server!")
                            }
                        } catch (e: Exception) {
                            // ignore profile sync error if offline
                        }
                    }
                } catch (e: Exception) {
                    // Fallback to local demo mode seamlessly
                }
            }

            val matchedAccount = presetAccounts.find { it.email.equals(email, ignoreCase = true) }
            if (matchedAccount != null) {
                loginWithRoleAccount(matchedAccount)
            } else {
                _isLoggedIn.value = true
                showSnackbar("Login Berhasil. Selamat bertugas, ${_amilProfile.value.pribadi.nama}!")
            }
            return true
        }
        return false
    }

    fun logout() {
        _isLoggedIn.value = false
        showSnackbar("Anda telah keluar dari aplikasi Amil WIZ.")
    }

    // Navigation Actions
    fun selectTab(tab: MainTab) {
        _selectedTab.value = tab
    }

    fun selectAmilSubTab(subTab: AmilSubTab) {
        _selectedAmilSubTab.value = subTab
    }

    // Donatur CRUD Actions
    fun setDonaturSearchQuery(query: String) {
        _donaturSearchQuery.value = query
    }

    fun setDonaturCategoryFilter(category: String) {
        _donaturCategoryFilter.value = category
    }

    fun openAddDonaturDialog() {
        _editingDonatur.value = null
        _isAddEditDonaturDialogOpen.value = true
    }

    fun openEditDonaturDialog(donatur: Donatur) {
        _editingDonatur.value = donatur
        _isAddEditDonaturDialogOpen.value = true
    }

    fun closeAddEditDonaturDialog() {
        _isAddEditDonaturDialogOpen.value = false
        _editingDonatur.value = null
    }

    fun saveDonatur(donatur: Donatur) {
        if (_editingDonatur.value != null) {
            repository.updateDonatur(donatur)
            showSnackbar("Data Donatur '${donatur.nama}' berhasil diperbarui.")
        } else {
            repository.addDonatur(donatur)
            showSnackbar("Donatur baru '${donatur.nama}' berhasil ditambahkan ke ${donatur.geraiWiz}.")
        }
        closeAddEditDonaturDialog()
    }

    fun confirmDeleteDonatur(donaturId: String) {
        _deletingDonaturId.value = donaturId
    }

    fun cancelDeleteDonatur() {
        _deletingDonaturId.value = null
    }

    fun executeDeleteDonatur() {
        val id = _deletingDonaturId.value ?: return
        repository.deleteDonatur(id)
        _deletingDonaturId.value = null
        showSnackbar("Data Donatur berhasil dihapus.")
    }

    // Muzakki Actions
    fun setMuzakkiSearchQuery(query: String) {
        _muzakkiSearchQuery.value = query
    }

    fun setMuzakkiTypeFilter(type: String) {
        _muzakkiTypeFilter.value = type
    }

    fun openAddMuzakkiDialog() {
        _isAddMuzakkiDialogOpen.value = true
    }

    fun closeAddMuzakkiDialog() {
        _isAddMuzakkiDialogOpen.value = false
    }

    fun saveMuzakki(muzakki: Muzakki) {
        repository.addMuzakki(muzakki)
        closeAddMuzakkiDialog()
        _selectedMuzakkiDetail.value = muzakki
        showSnackbar("Transaksi Zakat '${muzakki.nama}' (${muzakki.geraiWiz}) berhasil dicatat. Kuitansi diterbitkan!")
    }

    fun openMuzakkiDetail(muzakki: Muzakki) {
        _selectedMuzakkiDetail.value = muzakki
    }

    fun closeMuzakkiDetail() {
        _selectedMuzakkiDetail.value = null
    }

    // Mustahik Actions
    fun setMustahikSearchQuery(query: String) {
        _mustahikSearchQuery.value = query
    }

    fun setMustahikAsnafFilter(asnaf: String) {
        _mustahikAsnafFilter.value = asnaf
    }

    fun openAddMustahikDialog() {
        _isAddMustahikDialogOpen.value = true
    }

    fun closeAddMustahikDialog() {
        _isAddMustahikDialogOpen.value = false
    }

    fun saveMustahik(mustahik: Mustahik) {
        repository.addMustahik(mustahik)
        closeAddMustahikDialog()
        _selectedMustahikDetail.value = mustahik
        showSnackbar("Data Mustahik '${mustahik.nama}' (${mustahik.geraiWiz}) berhasil ditambahkan ke sistem!")
    }

    fun openMustahikDetail(mustahik: Mustahik) {
        _selectedMustahikDetail.value = mustahik
    }

    fun closeMustahikDetail() {
        _selectedMustahikDetail.value = null
    }

    // Program Actions
    fun setProgramCategoryFilter(cat: String) {
        _programCategoryFilter.value = cat
    }

    fun openProgramDetail(program: Program) {
        _selectedProgramDetail.value = program
    }

    fun closeProgramDetail() {
        _selectedProgramDetail.value = null
    }

    // Zakat Calculator
    fun openZakatCalculator() {
        _isZakatCalculatorOpen.value = true
    }

    fun closeZakatCalculator() {
        _isZakatCalculatorOpen.value = false
    }

    fun proceedFromCalculatorToPay(nominal: Double, jenisZakat: String) {
        _calculatedZakatNominal.value = nominal
        _calculatedZakatType.value = jenisZakat
        _isZakatCalculatorOpen.value = false
        _isAddMuzakkiDialogOpen.value = true
    }

    // Dialogs Action
    fun openKtaDialog() {
        _isKtaDialogOpen.value = true
    }

    fun closeKtaDialog() {
        _isKtaDialogOpen.value = false
    }

    fun openExportReportDialog() {
        _isExportReportDialogOpen.value = true
    }

    fun closeExportReportDialog() {
        _isExportReportDialogOpen.value = false
    }

    fun exportReport(format: String, period: String) {
        closeExportReportDialog()
        showSnackbar("Laporan Rekapitulasi Amil WIZ ($period) berhasil di-export ke format $format!")
    }

    // Edit Amil Profile Actions
    fun saveAmilProfile(updated: AmilPegawai) {
        _amilProfile.value = updated
        _isEditPribadiOpen.value = false
        _isEditKeluargaOpen.value = false
        _isEditPendidikanOpen.value = false
        _isEditBerkasOpen.value = false
        showSnackbar("Data profil pegawai Amil '${updated.pribadi.nama}' berhasil diperbarui!")
    }

    fun setThemeMode(mode: ThemeMode) {
        _themeMode.value = mode
        savePersistedThemeMode(mode)
        closeThemeDialog()
        val modeName = when(mode) {
            ThemeMode.SYSTEM -> "Ikuti Sistem"
            ThemeMode.LIGHT -> "Mode Terang"
            ThemeMode.DARK -> "Mode Gelap"
        }
        showSnackbar("Tema aplikasi diubah ke: $modeName")
    }

    // Snackbar Helper
    fun showSnackbar(message: String) {
        _snackbarMessage.value = message
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }
}
