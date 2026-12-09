package com.example.rebuildkz.ui.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rebuildkz.data.repository.AdminLogRepository
import com.example.rebuildkz.data.repository.AuthRepository
import com.example.rebuildkz.data.repository.CatalogRepository
import com.example.rebuildkz.data.repository.ComplaintRepository
import com.example.rebuildkz.data.repository.MaterialRepository
import com.example.rebuildkz.data.repository.UserRepository
import com.example.rebuildkz.domain.model.AdminLog
import com.example.rebuildkz.domain.model.Category
import com.example.rebuildkz.domain.model.City
import com.example.rebuildkz.domain.model.Complaint
import com.example.rebuildkz.domain.model.ComplaintStatus
import com.example.rebuildkz.domain.model.DashboardStats
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.domain.model.User
import com.example.rebuildkz.domain.model.UserRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AdminViewModel(
    authRepository: AuthRepository,
    private val userRepository: UserRepository,
    private val materialRepository: MaterialRepository,
    private val catalogRepository: CatalogRepository,
    private val complaintRepository: ComplaintRepository,
    adminLogRepository: AdminLogRepository
) : ViewModel() {
    val user: StateFlow<User?> = authRepository.currentUser.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )
    val users: StateFlow<List<User>> = userRepository.observeUsers().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val listings: StateFlow<List<Material>> = materialRepository.observeAll().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val pending: StateFlow<List<Material>> = listings.map { list ->
        list.filter { it.status.name == "PENDING" }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val categories: StateFlow<List<Category>> = catalogRepository.observeCategories().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val cities: StateFlow<List<City>> = catalogRepository.observeCities().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val complaints: StateFlow<List<Complaint>> = complaintRepository.observeAll().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val logs: StateFlow<List<AdminLog>> = adminLogRepository.observeAll().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val stats: StateFlow<DashboardStats> = combine(users, listings, complaints) { u, m, c ->
        DashboardStats(
            users = u.size,
            allListings = m.size,
            pending = m.count { it.status.name == "PENDING" },
            free = m.count { it.isFree },
            complaints = c.count { it.status == ComplaintStatus.OPEN }
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DashboardStats(0, 0, 0, 0, 0))

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    private fun adminId(): Long? = user.value?.takeIf { it.role == UserRole.ADMIN }?.id

    fun approve(id: Long) {
        val admin = adminId() ?: return
        viewModelScope.launch { materialRepository.adminApprove(admin, id) }
    }

    fun reject(id: Long, reason: String) {
        val admin = adminId() ?: return
        viewModelScope.launch { materialRepository.adminReject(admin, id, reason) }
    }

    fun deleteListing(id: Long) {
        val admin = adminId() ?: return
        viewModelScope.launch { materialRepository.adminDelete(admin, id) }
    }

    fun setBlocked(userId: Long, blocked: Boolean) {
        val admin = adminId() ?: return
        viewModelScope.launch { userRepository.setBlocked(admin, userId, blocked) }
    }

    fun setRole(userId: Long, role: UserRole) {
        val admin = adminId() ?: return
        viewModelScope.launch { userRepository.setRole(admin, userId, role) }
    }

    fun addAdmin(name: String, email: String, password: String, phone: String) {
        val admin = adminId() ?: return
        viewModelScope.launch {
            val result = userRepository.addAdmin(admin, name, email, password, phone)
            _message.value = result.exceptionOrNull()?.message ?: "Әкімші қосылды"
        }
    }

    fun addCategory(name: String, iconKey: String) {
        val admin = adminId() ?: return
        viewModelScope.launch {
            val result = catalogRepository.addCategory(admin, name, iconKey)
            _message.value = result.exceptionOrNull()?.message
        }
    }

    fun updateCategory(category: Category) {
        val admin = adminId() ?: return
        viewModelScope.launch { catalogRepository.updateCategory(admin, category) }
    }

    fun deleteCategory(category: Category) {
        val admin = adminId() ?: return
        viewModelScope.launch { catalogRepository.deleteCategory(admin, category) }
    }

    fun addCity(name: String) {
        val admin = adminId() ?: return
        viewModelScope.launch {
            val result = catalogRepository.addCity(admin, name)
            _message.value = result.exceptionOrNull()?.message
        }
    }

    fun deleteCity(city: City) {
        val admin = adminId() ?: return
        viewModelScope.launch { catalogRepository.deleteCity(admin, city) }
    }

    fun closeComplaint(id: Long) {
        val admin = adminId() ?: return
        viewModelScope.launch { complaintRepository.close(admin, id) }
    }

    fun consumeMessage() {
        _message.value = null
    }
}
