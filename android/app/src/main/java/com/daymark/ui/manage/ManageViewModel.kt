package com.daymark.ui.manage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.daymark.data.model.Habit
import com.daymark.data.repository.HabitRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ManageUiState(
    val habits: List<Habit> = emptyList(),
    val showEditDialog: Boolean = false,
    val editingHabit: Habit? = null,
    val showDeleteConfirm: Habit? = null,
    val toastMessage: String? = null
)

class ManageViewModel(private val repository: HabitRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(ManageUiState())
    val uiState: StateFlow<ManageUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeHabits().collect { habits ->
                _uiState.update { it.copy(habits = habits) }
            }
        }
    }

    fun openCreateDialog() {
        _uiState.update { it.copy(showEditDialog = true, editingHabit = null) }
    }

    fun openEditDialog(habit: Habit) {
        _uiState.update { it.copy(showEditDialog = true, editingHabit = habit) }
    }

    fun closeEditDialog() {
        _uiState.update { it.copy(showEditDialog = false, editingHabit = null) }
    }

    fun saveHabit(name: String, icon: String) {
        viewModelScope.launch {
            val editing = _uiState.value.editingHabit
            if (editing != null) {
                repository.updateHabit(editing.copy(name = name, icon = icon))
            } else {
                val newHabit = Habit(
                    id = "h${System.currentTimeMillis()}",
                    name = name,
                    icon = icon
                )
                repository.saveHabit(newHabit)
            }
            _uiState.update { it.copy(showEditDialog = false, editingHabit = null) }
        }
    }

    fun requestDelete(habit: Habit) {
        _uiState.update { it.copy(showDeleteConfirm = habit) }
    }

    fun cancelDelete() {
        _uiState.update { it.copy(showDeleteConfirm = null) }
    }

    fun confirmDelete() {
        val habit = _uiState.value.showDeleteConfirm ?: return
        viewModelScope.launch {
            repository.deleteHabit(habit.id)
            _uiState.update { it.copy(showDeleteConfirm = null) }
        }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }
}

class ManageViewModelFactory(private val repository: HabitRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return ManageViewModel(repository) as T
    }
}
