package com.daymark.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.daymark.data.model.DailyCheck
import com.daymark.data.model.Habit
import com.daymark.data.repository.HabitRepository
import com.daymark.util.DateUtils
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class HomeUiState(
    val habits: List<HabitWithCheck> = emptyList(),
    val allChecked: Boolean = false,
    val dateWeekday: String = "",
    val dateFull: String = "",
    val showToast: ToastMessage? = null
)

data class HabitWithCheck(
    val habit: Habit,
    val isChecked: Boolean,
    val streak: Int = 0
)

data class ToastMessage(
    val text: String,
    val type: ToastType = ToastType.INFO
)

enum class ToastType { SUCCESS, INFO, WARN, ERROR }

class HomeViewModel(private val repository: HabitRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        // Observe habits
        viewModelScope.launch {
            repository.observeHabits().collect { habits ->
                refreshState(habits)
            }
        }
    }

    private suspend fun refreshState(habits: List<Habit>) {
        val today = repository.todayKey()
        val habitsWithChecks = habits.map { habit ->
            val checked = repository.isCheckedToday(habit.id)
            val streak = if (checked) repository.getStreak(habit.id) else 0
            HabitWithCheck(habit = habit, isChecked = checked, streak = streak)
        }

        val allChecked = habits.isNotEmpty() && habitsWithChecks.all { it.isChecked }

        _uiState.value = HomeUiState(
            habits = habitsWithChecks,
            allChecked = allChecked,
            dateWeekday = DateUtils.weekdayChinese(),
            dateFull = DateUtils.displayDate()
        )
    }

    fun toggleCheck(habitId: String) {
        viewModelScope.launch {
            val newlyChecked = repository.toggleCheck(habitId)
            val habits = repository.getAllHabits()
            refreshState(habits)

            // Streak badge logic is handled by the UI layer via Compose state
        }
    }

    fun clearToast() {
        _uiState.update { it.copy(showToast = null) }
    }
}

class HomeViewModelFactory(private val repository: HabitRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return HomeViewModel(repository) as T
    }
}
