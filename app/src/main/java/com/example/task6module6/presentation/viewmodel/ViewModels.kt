package com.example.task6module6.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.task6module6.domain.model.Prize
import com.example.task6module6.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

// ── List ───────────────────────────────────────────────────────────────────

sealed class PrizeListUiState {
    object Loading : PrizeListUiState()
    data class Success(val prizes: List<Prize>) : PrizeListUiState()
    data class Error(val message: String) : PrizeListUiState()
}

@HiltViewModel
class PrizeListViewModel @Inject constructor(
    private val getPrizesUseCase: GetPrizesUseCase,
    private val deletePrizeUseCase: DeletePrizeUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PrizeListUiState>(PrizeListUiState.Loading)
    val uiState: StateFlow<PrizeListUiState> = _uiState

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory

    init { load() }

    fun setCategory(cat: String?) {
        _selectedCategory.value = cat
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.value = PrizeListUiState.Loading
            try {
                val prizes = getPrizesUseCase(category = _selectedCategory.value, limit = 50)
                _uiState.value = PrizeListUiState.Success(prizes)
                if (_categories.value.isEmpty()) {
                    _categories.value = getCategoriesUseCase()
                }
            } catch (e: Exception) {
                _uiState.value = PrizeListUiState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            try {
                deletePrizeUseCase(id)
                load()
            } catch (e: Exception) {
                _uiState.value = PrizeListUiState.Error("Ошибка удаления: ${e.message}")
            }
        }
    }
}

// ── Detail ─────────────────────────────────────────────────────────────────

sealed class PrizeDetailUiState {
    object Loading : PrizeDetailUiState()
    data class Success(val prize: Prize) : PrizeDetailUiState()
    data class Error(val message: String) : PrizeDetailUiState()
}

@HiltViewModel
class PrizeDetailViewModel @Inject constructor(
    private val getPrizeByIdUseCase: GetPrizeByIdUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val prizeId: Int = savedStateHandle["prizeId"] ?: 0

    private val _uiState = MutableStateFlow<PrizeDetailUiState>(PrizeDetailUiState.Loading)
    val uiState: StateFlow<PrizeDetailUiState> = _uiState

    init { load() }

    fun load() {
        viewModelScope.launch {
            _uiState.value = PrizeDetailUiState.Loading
            try {
                _uiState.value = PrizeDetailUiState.Success(getPrizeByIdUseCase(prizeId))
            } catch (e: Exception) {
                _uiState.value = PrizeDetailUiState.Error(e.message ?: "Ошибка")
            }
        }
    }
}
