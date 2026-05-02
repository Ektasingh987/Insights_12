package com.hr.ui.insights

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// ─── UI State ────────────────────────────────────────────────────────────────

data class InsightsUiState(
    val isLoading          : Boolean            = false,
    val stabilityScore     : Int                = 78,
    val stabilityPoints    : List<StabilityPoint>  = InsightsDummyData.stabilityPoints,
    val cycleBarData       : List<CycleTrendBar>   = InsightsDummyData.cycleBarData,
    val bodyTrendPoints    : List<BodyTrendPoint>  = InsightsDummyData.bodyTrendMonthly,
    val donutSegments      : List<DonutSegment>    = InsightsDummyData.donutSegments,
    val lifestyleRows      : List<LifestyleRow>    = InsightsDummyData.lifestyleRows,
    val selectedNavIndex   : Int                = 2,         // "Insights" tab selected by default
    val selectedBodyTab    : BodyTab            = BodyTab.Monthly,
    val error              : String?            = null
)

enum class BodyTab { Monthly, Weekly }

// ─── ViewModel ───────────────────────────────────────────────────────────────

class InsightsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(InsightsUiState())
    val uiState: StateFlow<InsightsUiState> = _uiState.asStateFlow()

    // Called when the user taps Monthly / Weekly toggle
    fun onBodyTabSelected(tab: BodyTab) {
        val points = when (tab) {
            BodyTab.Monthly -> InsightsDummyData.bodyTrendMonthly
            BodyTab.Weekly  -> listOf(
                BodyTrendPoint("Mon", 61.5f),
                BodyTrendPoint("Tue", 60.8f),
                BodyTrendPoint("Wed", 62.1f),
                BodyTrendPoint("Thu", 61.0f),
                BodyTrendPoint("Fri", 63.4f),
                BodyTrendPoint("Sat", 62.7f),
                BodyTrendPoint("Sun", 61.9f),
            )
        }
        _uiState.value = _uiState.value.copy(
            selectedBodyTab = tab,
            bodyTrendPoints = points
        )
    }

    // Called when a bottom nav item is selected
    fun onNavItemSelected(index: Int) {
        _uiState.value = _uiState.value.copy(selectedNavIndex = index)
    }
}
