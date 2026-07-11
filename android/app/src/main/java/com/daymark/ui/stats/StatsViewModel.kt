package com.daymark.ui.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.daymark.data.repository.HabitRepository
import com.daymark.util.DateUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class StatsUiState(
    val weekLabel: String = "",
    val weekOffset: Int = 0,
    val dailyRates: List<Int> = List(7) { 0 },
    val avgRate: Int = 0,
    val perfectDays: Int = 0,
    val totalHabits: Int = 0,
    val trendUp: Boolean? = null,
    val isCurrentWeek: Boolean = true,
    val isEmpty: Boolean = false
)

class StatsViewModel(private val repository: HabitRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(StatsUiState())
    val uiState: StateFlow<StatsUiState> = _uiState.asStateFlow()

    init {
        loadWeek(0)
    }

    fun loadWeek(offset: Int) {
        viewModelScope.launch {
            val week = DateUtils.getWeekRange(offset)
            val (rates, totalHabits) = repository.getWeekRates(week.dateKeys)

            if (totalHabits == 0) {
                _uiState.value = StatsUiState(
                    weekLabel = week.label,
                    weekOffset = offset,
                    isEmpty = true,
                    isCurrentWeek = week.isCurrentWeek
                )
                return@launch
            }

            val totalDone = rates.sumOf { if (it > 0) it.toDouble() / 100 * totalHabits else 0.0 }
            val avgRate = ((totalDone / (7 * totalHabits)) * 100).toInt()
            val perfectDays = rates.count { it == 100 }

            // Trend vs last week (only for current week)
            var trendUp: Boolean? = null
            if (week.isCurrentWeek) {
                val prevWeek = DateUtils.getWeekRange(-1)
                val (prevRates, _) = repository.getWeekRates(prevWeek.dateKeys)
                val prevTotalDone = prevRates.sumOf {
                    if (it > 0) it.toDouble() / 100 * totalHabits else 0.0
                }
                val prevAvg = ((prevTotalDone / (7 * totalHabits)) * 100).toInt()
                trendUp = when {
                    avgRate > prevAvg -> true
                    avgRate < prevAvg -> false
                    else -> null
                }
            }

            _uiState.value = StatsUiState(
                weekLabel = week.label,
                weekOffset = offset,
                dailyRates = rates,
                avgRate = avgRate,
                perfectDays = perfectDays,
                totalHabits = totalHabits,
                trendUp = trendUp,
                isCurrentWeek = week.isCurrentWeek
            )
        }
    }

    fun previousWeek() { loadWeek(_uiState.value.weekOffset - 1) }
    fun nextWeek() { loadWeek(_uiState.value.weekOffset + 1) }
    fun currentWeek() { loadWeek(0) }
}

class StatsViewModelFactory(private val repository: HabitRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return StatsViewModel(repository) as T
    }
}
