package com.msd.wiz.wizsulawesiselatan.ui.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.msd.wiz.wizsulawesiselatan.data.model.*
import com.msd.wiz.wizsulawesiselatan.data.remote.DonaturMapper
import com.msd.wiz.wizsulawesiselatan.data.remote.MustahikMapper
import com.msd.wiz.wizsulawesiselatan.data.remote.ProgramMapper
import com.msd.wiz.wizsulawesiselatan.data.remote.RetrofitClient
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.AmilData
import com.msd.wiz.wizsulawesiselatan.data.remote.dto.UserData
import com.msd.wiz.wizsulawesiselatan.data.repository.AuthRepository
import com.msd.wiz.wizsulawesiselatan.data.repository.AuthResult
import com.msd.wiz.wizsulawesiselatan.data.repository.WizRepository
import com.msd.wiz.wizsulawesiselatan.ui.theme.ThemeMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext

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

    init {
        RetrofitClient.init(application)
    }

    private val repository: WizRepository = WizRepository()
    private val authRepository: AuthRepository = AuthRepository()
    private val prefs = application.getSharedPreferences("wiz_app_prefs", Context.MODE_PRIVATE)

    // Auth State
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    private val _isLoginLoading = MutableStateFlow(false)
    val isLoginLoading: StateFlow<Boolean> = _isLoginLoading.asStateFlow()

    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError.asStateFlow()

    private val _isProfileLoading = MutableStateFlow(false)
    val isProfileLoading: StateFlow<Boolean> = _isProfileLoading.asStateFlow()

    private val _profileError = MutableStateFlow<String?>(null)
    val profileError: StateFlow<String?> = _profileError.asStateFlow()

    private val _isCheckingSession = MutableStateFlow(false)
    val isCheckingSession: StateFlow<Boolean> = _isCheckingSession.asStateFlow()

    private val _apiUserData = MutableStateFlow<UserData?>(null)
    val apiUserData: StateFlow<UserData?> = _apiUserData.asStateFlow()

    private val _apiAmilData = MutableStateFlow<AmilData?>(null)
    val apiAmilData: StateFlow<AmilData?> = _apiAmilData.asStateFlow()

    // Amil Pegawai Login Profile Data (sourced strictly from API)
    private val _amilProfile = MutableStateFlow<AmilPegawai?>(null)
    val amilProfile: StateFlow<AmilPegawai?> = _amilProfile.asStateFlow()

    // Bottom Nav Visibility State (Scroll-Aware Show/Hide)
    private val _isBottomNavVisible = MutableStateFlow(true)
    val isBottomNavVisible: StateFlow<Boolean> = _isBottomNavVisible.asStateFlow()

    fun setBottomNavVisible(visible: Boolean) {
        if (_isBottomNavVisible.value != visible) {
            _isBottomNavVisible.value = visible
        }
    }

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

    private val _donaturTypeList = MutableStateFlow(listOf("Semua", "Individu", "Institusi", "Masjid", "Toko/Warung"))
    val donaturTypeList: StateFlow<List<String>> = _donaturTypeList.asStateFlow()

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
    }.flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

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
    }.flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Mustahik Data & Filter State
    val mustahikList: StateFlow<List<Mustahik>> = repository.mustahikList

    private val _mustahikSearchQuery = MutableStateFlow("")
    val mustahikSearchQuery: StateFlow<String> = _mustahikSearchQuery.asStateFlow()

    private val _mustahikAsnafFilter = MutableStateFlow("Semua")
    val mustahikAsnafFilter: StateFlow<String> = _mustahikAsnafFilter.asStateFlow()

    private val _asnafCategoryList = MutableStateFlow(
        listOf("Semua", "Amil", "Fakir", "Fisabilillah", "Gharimin", "Ibnu Sabil", "Miskin", "Muallaf", "Riqab")
    )
    val asnafCategoryList: StateFlow<List<String>> = _asnafCategoryList.asStateFlow()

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
    }.flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Program Data & Filter State
    val programList: StateFlow<List<Program>> = repository.programList

    private val _programCategoryFilter = MutableStateFlow("Semua")
    val programCategoryFilter: StateFlow<String> = _programCategoryFilter.asStateFlow()

    val filteredProgramList: StateFlow<List<Program>> = combine(
        programList,
        _programCategoryFilter
    ) { list, cat ->
        list.filter { cat == "Semua" || it.kategori.equals(cat, ignoreCase = true) }
    }.flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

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
        val gerai = amil?.geraiWiz ?: "WIZ Sulawesi Selatan"
        val namaAmil = amil?.pribadi?.nama ?: _apiUserData.value?.attributes?.name ?: "Amil WIZ"
        repository.ajukanProgramProposal(
            namaKegiatan = namaKegiatan,
            jenisKegiatan = jenisKegiatan,
            targetDana = targetDana,
            lokasi = lokasi,
            deskripsi = deskripsi,
            namaFile = namaFile,
            gerai = gerai,
            namaAmil = namaAmil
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
    val ziscoContainerList: StateFlow<List<ZiscoContainerItem>> = repository.ziscoContainerList
    val pickupScheduleList: StateFlow<List<PickupScheduleItem>> = repository.pickupScheduleList
    val isLoadingPickupSchedules: StateFlow<Boolean> = repository.isLoadingPickupSchedules

    fun fetchZiscoContainers() {
        viewModelScope.launch {
            repository.fetchZiscoContainersFromApi()
        }
    }

    fun fetchPickupSchedules() {
        viewModelScope.launch {
            repository.fetchPickupSchedulesFromApi()
        }
    }

    // Marcom Data
    val campaignList: StateFlow<List<MarcomCampaign>> = repository.campaignList
    val isLoadingCampaigns: StateFlow<Boolean> = repository.isLoadingCampaigns
    val assetList: StateFlow<List<MarcomContentAsset>> = repository.assetList

    fun fetchProgramCampaigns() {
        viewModelScope.launch {
            repository.fetchProgramCampaignsFromApi()
        }
    }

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

    // CRUD Operations for Addresses
    fun addAddress(addressType: String, address: String, postalCode: String, isPrimary: Boolean) {
        val currentProfile = _amilProfile.value ?: return
        val newId = (currentProfile.addresses.maxOfOrNull { it.id } ?: 0) + 1
        val newAddress = AddressItem(
            id = newId,
            addressType = addressType,
            address = address,
            postalCode = postalCode,
            isPrimary = isPrimary
        )
        val updatedAddresses = if (isPrimary) {
            currentProfile.addresses.map { it.copy(isPrimary = false) } + newAddress
        } else {
            currentProfile.addresses + newAddress
        }
        val updatedProfile = currentProfile.copy(
            addresses = updatedAddresses,
            pribadi = if (isPrimary || currentProfile.pribadi.alamat.isBlank()) {
                currentProfile.pribadi.copy(alamat = address)
            } else currentProfile.pribadi
        )
        _amilProfile.value = updatedProfile
        showSnackbar("Alamat [$addressType] berhasil ditambahkan!")
    }

    fun updateAddress(id: Int, addressType: String, address: String, postalCode: String, isPrimary: Boolean) {
        val currentProfile = _amilProfile.value ?: return
        val updatedAddresses = currentProfile.addresses.map { item ->
            if (item.id == id) {
                item.copy(addressType = addressType, address = address, postalCode = postalCode, isPrimary = isPrimary)
            } else if (isPrimary) {
                item.copy(isPrimary = false)
            } else item
        }
        val updatedProfile = currentProfile.copy(
            addresses = updatedAddresses,
            pribadi = if (isPrimary) currentProfile.pribadi.copy(alamat = address) else currentProfile.pribadi
        )
        _amilProfile.value = updatedProfile
        showSnackbar("Alamat [$addressType] berhasil diperbarui!")
    }

    fun deleteAddress(id: Int) {
        val currentProfile = _amilProfile.value ?: return
        val updatedAddresses = currentProfile.addresses.filterNot { it.id == id }
        _amilProfile.value = currentProfile.copy(addresses = updatedAddresses)
        showSnackbar("Alamat berhasil dihapus!")
    }

    // CRUD Operations for Family Members
    fun addFamilyMember(relationshipType: String, name: String, dateOfBirth: String?, notes: String?) {
        val currentProfile = _amilProfile.value ?: return
        val newId = (currentProfile.familyMemberList.maxOfOrNull { it.id } ?: 0) + 1
        val newItem = FamilyMemberItem(
            id = newId,
            relationshipType = relationshipType,
            name = name,
            dateOfBirth = dateOfBirth,
            notes = notes
        )
        val updatedList = currentProfile.familyMemberList + newItem
        _amilProfile.value = currentProfile.copy(familyMemberList = updatedList)
        showSnackbar("Anggota keluarga '$name' [$relationshipType] berhasil ditambahkan!")
    }

    fun updateFamilyMember(id: Int, relationshipType: String, name: String, dateOfBirth: String?, notes: String?) {
        val currentProfile = _amilProfile.value ?: return
        val updatedList = currentProfile.familyMemberList.map { item ->
            if (item.id == id) {
                item.copy(relationshipType = relationshipType, name = name, dateOfBirth = dateOfBirth, notes = notes)
            } else item
        }
        _amilProfile.value = currentProfile.copy(familyMemberList = updatedList)
        showSnackbar("Data anggota keluarga '$name' berhasil diperbarui!")
    }

    fun deleteFamilyMember(id: Int) {
        val currentProfile = _amilProfile.value ?: return
        val updatedList = currentProfile.familyMemberList.filterNot { it.id == id }
        _amilProfile.value = currentProfile.copy(familyMemberList = updatedList)
        showSnackbar("Anggota keluarga berhasil dihapus!")
    }

    // CRUD Operations for Education
    fun addEducation(educationLevelName: String, institutionName: String, graduationYear: Int) {
        val currentProfile = _amilProfile.value ?: return
        val newId = (currentProfile.educationList.maxOfOrNull { it.id } ?: 0) + 1
        val newItem = EducationItem(
            id = newId,
            educationLevelName = educationLevelName,
            institutionName = institutionName,
            graduationYear = graduationYear
        )
        val updatedList = currentProfile.educationList + newItem
        _amilProfile.value = currentProfile.copy(educationList = updatedList)
        showSnackbar("Riwayat pendidikan '$educationLevelName - $institutionName' berhasil ditambahkan!")
    }

    fun updateEducation(id: Int, educationLevelName: String, institutionName: String, graduationYear: Int) {
        val currentProfile = _amilProfile.value ?: return
        val updatedList = currentProfile.educationList.map { item ->
            if (item.id == id) {
                item.copy(educationLevelName = educationLevelName, institutionName = institutionName, graduationYear = graduationYear)
            } else item
        }
        _amilProfile.value = currentProfile.copy(educationList = updatedList)
        showSnackbar("Pendidikan '$educationLevelName' berhasil diperbarui!")
    }

    fun deleteEducation(id: Int) {
        val currentProfile = _amilProfile.value ?: return
        val updatedList = currentProfile.educationList.filterNot { it.id == id }
        _amilProfile.value = currentProfile.copy(educationList = updatedList)
        showSnackbar("Riwayat pendidikan berhasil dihapus!")
    }

    // CRUD Operations for Documents
    fun addDocument(documentTypeName: String, originalName: String, expiresAt: String?) {
        val currentProfile = _amilProfile.value ?: return
        val newId = (currentProfile.documentList.maxOfOrNull { it.id } ?: 0) + 1
        val newItem = DocumentItem(
            id = newId,
            documentTypeName = documentTypeName,
            originalName = originalName,
            expiresAt = expiresAt
        )
        val updatedList = currentProfile.documentList + newItem
        _amilProfile.value = currentProfile.copy(documentList = updatedList)
        showSnackbar("Dokumen '$documentTypeName ($originalName)' berhasil ditambahkan!")
    }

    fun updateDocument(id: Int, documentTypeName: String, originalName: String, expiresAt: String?) {
        val currentProfile = _amilProfile.value ?: return
        val updatedList = currentProfile.documentList.map { item ->
            if (item.id == id) {
                item.copy(documentTypeName = documentTypeName, originalName = originalName, expiresAt = expiresAt)
            } else item
        }
        _amilProfile.value = currentProfile.copy(documentList = updatedList)
        showSnackbar("Dokumen '$documentTypeName' berhasil diperbarui!")
    }

    fun deleteDocument(id: Int) {
        val currentProfile = _amilProfile.value ?: return
        val updatedList = currentProfile.documentList.filterNot { it.id == id }
        _amilProfile.value = currentProfile.copy(documentList = updatedList)
        showSnackbar("Dokumen berhasil dihapus!")
    }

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

    init {
        if (authRepository.hasSavedSession()) {
            restoreSavedSession(isStartupCheck = true)
        }
    }

    private fun restoreSavedSession(isStartupCheck: Boolean = false) {
        viewModelScope.launch {
            if (isStartupCheck) {
                _isCheckingSession.value = true
            }
            _isProfileLoading.value = true
            _profileError.value = null
            when (val result = authRepository.restoreSession()) {
                is AuthResult.Success -> {
                    _apiUserData.value = result.data.userData
                    _apiAmilData.value = result.data.amilData
                    _amilProfile.value = result.data.amilPegawai
                    _profileError.value = result.data.profileError
                    _isLoggedIn.value = true
                    refreshDonaturFromApi()
                    refreshMustahikFromApi()
                    refreshProgramDataFromApi()
                }
                is AuthResult.Error -> {
                    _isLoggedIn.value = false
                    if (result.httpCode != 401 && result.httpCode != 403 && !isStartupCheck) {
                        _loginError.value = result.message
                    }
                }
            }
            _isProfileLoading.value = false
            _isCheckingSession.value = false
        }
    }

    fun getRememberedEmail(): String {
        return RetrofitClient.getTokenManager()?.getRememberedEmail().orEmpty()
    }

    fun loginWithBiometric(): Boolean {
        if (!_isBiometricEnabled.value) {
            showSnackbar("Login Biometrik belum diaktifkan. Silakan aktifkan di Pengaturan Profil Amil.")
            return false
        }
        _loginError.value = null
        _isLoggedIn.value = true
        if (authRepository.hasSavedSession()) {
            restoreSavedSession(isStartupCheck = false)
        } else {
            showSnackbar("Verifikasi Sidik Jari Berhasil! Selamat bertugas, ${_amilProfile.value?.pribadi?.nama ?: "Amil WIZ"}.")
        }
        return true
    }

    fun clearLoginError() {
        _loginError.value = null
    }

    fun login(email: String, pass: String, rememberMe: Boolean = true) {
        val trimmedEmail = email.trim()
        if (trimmedEmail.isBlank() || pass.isBlank()) {
            _loginError.value = "Email dan Kata Sandi wajib diisi!"
            return
        }
        if (_isLoginLoading.value) return

        viewModelScope.launch {
            _isLoginLoading.value = true
            _loginError.value = null

            RetrofitClient.getTokenManager()?.saveRememberedEmail(
                if (rememberMe) trimmedEmail else null
            )

            when (val result = authRepository.login(trimmedEmail, pass)) {
                is AuthResult.Success -> {
                    _apiUserData.value = result.data.userData
                    _apiAmilData.value = result.data.amilData
                    _amilProfile.value = result.data.amilPegawai
                    _profileError.value = result.data.profileError
                    _selectedGeraiFilter.value = "Semua 21 Gerai Sulsel"
                    _selectedTab.value = MainTab.DATA_AMIL
                    _isLoggedIn.value = true
                    refreshDonaturFromApi()
                    refreshMustahikFromApi()
                    refreshProgramDataFromApi()

                    val displayName = result.data.amilPegawai?.pribadi?.nama
                        ?: result.data.userData.attributes.name
                    showSnackbar("Login Berhasil! Selamat datang, $displayName")
                }
                is AuthResult.Error -> {
                    _loginError.value = result.message
                }
            }

            _isLoginLoading.value = false
        }
    }

    fun refreshAmilProfile() {
        val userId = _apiUserData.value?.id ?: RetrofitClient.getTokenManager()?.getUserId()
        if (userId.isNullOrBlank()) {
            _profileError.value = "Sesi pengguna tidak ditemukan. Silakan login kembali."
            return
        }

        viewModelScope.launch {
            _isProfileLoading.value = true
            _profileError.value = null
            when (val result = authRepository.fetchAmilProfileForUser(
                userId = userId,
                userData = _apiUserData.value
            )) {
                is AuthResult.Success -> {
                    _apiAmilData.value = result.data.first
                    _amilProfile.value = result.data.second
                    _profileError.value = null
                    showSnackbar("Profil Amil '${result.data.second.pribadi.nama}' berhasil dimuat dari server.")
                }
                is AuthResult.Error -> {
                    _profileError.value = result.message
                    showSnackbar(result.message)
                }
            }
            _isProfileLoading.value = false
        }
    }

    fun refreshDonaturFromApi() {
        val authHeader = RetrofitClient.getTokenManager()?.getAuthorizationHeader() ?: return
        viewModelScope.launch {
            supervisorScope {
                launch {
                    try {
                        val typeRes = RetrofitClient.apiService.getDonaturTypes(authHeader)
                        if (typeRes.isSuccessful && typeRes.body() != null) {
                            val body = typeRes.body()!!
                            val activeTypes = withContext(Dispatchers.Default) {
                                body.data
                                    .filter { it.attributes.isActive != false }
                                    .mapNotNull { it.attributes.name?.takeIf { n -> n.isNotBlank() } }
                            }
                            if (activeTypes.isNotEmpty()) {
                                _donaturTypeList.value = listOf("Semua") + activeTypes
                            }
                        }
                    } catch (_: Exception) {
                        // Keep default list on network failure
                    }
                }
                launch {
                    try {
                        val response = RetrofitClient.apiService.getDonaturs(authHeader)
                        if (response.isSuccessful && response.body() != null) {
                            val body = response.body()!!
                            val mapped = withContext(Dispatchers.Default) {
                                DonaturMapper.toDomainList(body.data, body.included)
                            }
                            repository.setDonaturList(mapped)
                        }
                    } catch (_: Exception) {
                        // Keep existing list on network failure
                    }
                }
            }
        }
    }

    fun refreshMustahikFromApi() {
        val authHeader = RetrofitClient.getTokenManager()?.getAuthorizationHeader() ?: return
        viewModelScope.launch {
            supervisorScope {
                launch {
                    try {
                        val asnafRes = RetrofitClient.apiService.getAsnafCategories(authHeader)
                        if (asnafRes.isSuccessful && asnafRes.body() != null) {
                            val body = asnafRes.body()!!
                            val activeAsnafs = withContext(Dispatchers.Default) {
                                body.data
                                    .filter { it.attributes.isActive }
                                    .mapNotNull { it.attributes.name?.takeIf { n -> n.isNotBlank() } }
                            }
                            if (activeAsnafs.isNotEmpty()) {
                                _asnafCategoryList.value = listOf("Semua") + activeAsnafs
                            }
                        }
                    } catch (_: Exception) {
                        // Keep default list on network failure
                    }
                }
                launch {
                    try {
                        val response = RetrofitClient.apiService.getMustahiks(authHeader)
                        if (response.isSuccessful && response.body() != null) {
                            val body = response.body()!!
                            val mapped = withContext(Dispatchers.Default) {
                                MustahikMapper.toDomainList(body.data)
                            }
                            repository.setMustahikList(mapped)
                        }
                    } catch (_: Exception) {
                        // Keep existing list on network failure
                    }
                }
            }
        }
    }

    fun refreshProgramDataFromApi() {
        val authHeader = RetrofitClient.getTokenManager()?.getAuthorizationHeader() ?: return
        viewModelScope.launch {
            supervisorScope {
                launch {
                    try {
                        val programRes = RetrofitClient.apiService.getPrograms(authHeader)
                        if (programRes.isSuccessful && programRes.body() != null) {
                            val body = programRes.body()!!
                            val mapped = withContext(Dispatchers.Default) {
                                ProgramMapper.toProgramDomainList(body.data)
                            }
                            repository.setProgramList(mapped)
                        }
                    } catch (_: Exception) {
                        // Keep existing list on network failure
                    }
                }
                launch {
                    try {
                        val disbursementRes = RetrofitClient.apiService.getProgramDisbursements(authHeader)
                        if (disbursementRes.isSuccessful && disbursementRes.body() != null) {
                            val body = disbursementRes.body()!!
                            val mapped = withContext(Dispatchers.Default) {
                                ProgramMapper.toProposalDomainList(body.data)
                            }
                            repository.setProposalList(mapped)
                        }
                    } catch (_: Exception) {
                        // Keep existing list on network failure
                    }
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _apiUserData.value = null
            _apiAmilData.value = null
            _amilProfile.value = null
            _profileError.value = null
            _loginError.value = null
            _isLoggedIn.value = false
            showSnackbar("Anda telah keluar dari aplikasi Amil WIZ.")
        }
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
