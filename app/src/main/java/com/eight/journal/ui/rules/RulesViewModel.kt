package com.eight.journal.ui.rules

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eight.journal.domain.model.Rule
import com.eight.journal.domain.usecase.AddRuleUseCase
import com.eight.journal.domain.usecase.GetRulesUseCase
import com.eight.journal.domain.usecase.UpdateRuleUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.datetime.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class RulesViewModel @Inject constructor(
    private val getRulesUseCase: GetRulesUseCase,
    private val addRuleUseCase: AddRuleUseCase,
    private val updateRuleUseCase: UpdateRuleUseCase
) : ViewModel() {

    val rules = getRulesUseCase().stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())
    val allRules = getRulesUseCase.getAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    private val _uiState = MutableStateFlow(RulesUiState())
    val uiState: kotlinx.coroutines.flow.StateFlow<RulesUiState> = _uiState

    suspend fun addRule(rule: Rule) {
        addRuleUseCase(rule)
    }

    suspend fun updateRule(rule: Rule) {
        updateRuleUseCase(rule)
    }

    suspend fun toggleRule(rule: Rule) {
        updateRuleUseCase(rule.toggleActive())
    }

    suspend fun deleteRule(ruleId: Long) {
        // Need DeleteRuleUseCase
    }
}

data class RulesUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val showingAddDialog: Boolean = false,
    val editingRule: Rule? = null
)