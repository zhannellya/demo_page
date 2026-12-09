package com.example.rebuildkz.ui.material

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rebuildkz.data.repository.AuthRepository
import com.example.rebuildkz.data.repository.CatalogRepository
import com.example.rebuildkz.data.repository.ChatRepository
import com.example.rebuildkz.data.repository.ComplaintRepository
import com.example.rebuildkz.data.repository.FavoriteRepository
import com.example.rebuildkz.data.repository.MaterialRepository
import com.example.rebuildkz.data.repository.UserRepository
import com.example.rebuildkz.domain.model.Category
import com.example.rebuildkz.domain.model.City
import com.example.rebuildkz.domain.model.ListingDraft
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.domain.model.User
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class MaterialViewModel(
    authRepository: AuthRepository,
    private val materialRepository: MaterialRepository,
    catalogRepository: CatalogRepository,
    private val favoriteRepository: FavoriteRepository,
    private val chatRepository: ChatRepository,
    private val complaintRepository: ComplaintRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    val user: StateFlow<User?> = authRepository.currentUser.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )
    val categories: StateFlow<List<Category>> = catalogRepository.observeCategories().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )
    val cities: StateFlow<List<City>> = catalogRepository.observeCities().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList()
    )

    private val materialId = MutableStateFlow(0L)
    val material: StateFlow<Material?> = materialId.flatMapLatest { id ->
        if (id == 0L) flowOf(null) else materialRepository.observeById(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val seller: StateFlow<User?> = material.flatMapLatest { m ->
        if (m == null) flowOf(null) else userRepository.observe(m.sellerId)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val favoriteIds: StateFlow<Set<Long>> = user.flatMapLatest { u ->
        if (u == null) flowOf(emptySet()) else favoriteRepository.observeIds(u.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    private val _savedId = MutableStateFlow<Long?>(null)
    val savedId: StateFlow<Long?> = _savedId.asStateFlow()

    fun load(id: Long) {
        materialId.value = id
    }

    fun toggleFavorite(id: Long) {
        val u = user.value ?: return
        viewModelScope.launch { favoriteRepository.toggle(u.id, id) }
    }

    fun save(draft: ListingDraft, existing: Material?, onDone: (Long?) -> Unit) {
        val u = user.value ?: return
        viewModelScope.launch {
            val result = if (existing == null) {
                materialRepository.create(u, draft)
            } else {
                materialRepository.updateOwn(u, existing, draft).map { existing.id }
            }
            result.fold(
                onSuccess = {
                    _savedId.value = it
                    _message.value = "Хабарлама сақталды (күтуде)"
                    onDone(it)
                },
                onFailure = {
                    _message.value = it.message
                    onDone(null)
                }
            )
        }
    }

    fun delete(id: Long, onDone: (Boolean) -> Unit) {
        val u = user.value ?: return
        viewModelScope.launch {
            val result = materialRepository.deleteOwn(u, id)
            onDone(result.isSuccess)
            _message.value = result.exceptionOrNull()?.message
        }
    }

    fun setStatus(id: Long, status: ListingStatus) {
        val u = user.value ?: return
        viewModelScope.launch { materialRepository.setStatus(u, id, status) }
    }

    fun openChat(materialId: Long, onOpened: (Long?) -> Unit) {
        val u = user.value ?: return
        viewModelScope.launch {
            val result = chatRepository.openOrCreate(u, materialId)
            result.fold(
                onSuccess = { onOpened(it) },
                onFailure = {
                    _message.value = it.message
                    onOpened(null)
                }
            )
        }
    }

    fun report(materialId: Long, reason: String, onDone: (Boolean) -> Unit) {
        val u = user.value ?: return
        viewModelScope.launch {
            val result = complaintRepository.report(u.id, materialId, reason)
            _message.value = result.exceptionOrNull()?.message ?: "Шағым жіберілді"
            onDone(result.isSuccess)
        }
    }

    fun consumeMessage() {
        _message.value = null
    }
}
