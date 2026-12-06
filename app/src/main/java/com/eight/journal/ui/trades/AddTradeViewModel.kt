package com.eight.journal.ui.trades

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eight.journal.domain.model.Account
import com.eight.journal.domain.model.MentalState
import com.eight.journal.domain.model.RuleAdherence
import com.eight.journal.domain.model.SetupTag
import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.model.TradeDirection
import com.eight.journal.domain.usecase.AddAccountUseCase
import com.eight.journal.domain.usecase.AddTradeUseCase
import com.eight.journal.domain.usecase.GetAccountsUseCase
import com.eight.journal.domain.usecase.GetRulesUseCase
import com.eight.journal.domain.usecase.GetSetupTagsUseCase
import com.eight.journal.domain.usecase.UpdateTradeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.datetime.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class AddTradeViewModel @Inject constructor(
    private val addTradeUseCase: AddTradeUseCase,
    private val updateTradeUseCase: UpdateTradeUseCase,
    private val getAccountsUseCase: GetAccountsUseCase,
    private val getRulesUseCase: GetRulesUseCase,
    private val getSetupTagsUseCase: GetSetupTagsUseCase
) : ViewModel() {

    // Form state
    private val _formState = MutableStateFlow(TradeFormState())
    val formState: kotlinx.coroutines.flow.StateFlow<TradeFormState> = _formState

    // Data for dropdowns
    val accounts = getAccountsUseCase().stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())
    val activeRules = getRulesUseCase().stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())
    val activeSetupTags = getSetupTagsUseCase().stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    // Trade ID for editing
    var tradeId: Long = 0
    private var isEditing = false

    fun loadTrade(trade: Trade) {
        tradeId = trade.id
        isEditing = true
        _formState.value = TradeFormState(
            accountId = trade.accountId,
            symbol = trade.symbol,
            direction = trade.direction,
            entryDateTime = trade.entryDateTime,
            entryPrice = trade.entryPrice.toString(),
            exitDateTime = trade.exitDateTime,
            exitPrice = trade.exitPrice?.toString() ?: "",
            size = trade.size.toString(),
            stopLoss = trade.stopLoss?.toString() ?: "",
            takeProfit = trade.takeProfit?.toString() ?: "",
            fee = trade.fee.toString(),
            setupType = trade.setupType ?: "",
            entryReason = trade.entryReason ?: "",
            exitReason = trade.exitReason ?: "",
            ruleAdherenceScore = trade.ruleAdherenceScore,
            preTradeMentalState = trade.preTradeMentalState,
            postTradeMentalState = trade.postTradeMentalState,
            session = trade.session ?: "",
            screenshotPath = trade.screenshotPath
        )
    }

    fun updateSymbol(symbol: String) {
        _formState.value = _formState.value.copy(symbol = symbol.uppercase())
    }

    fun updateDirection(direction: TradeDirection) {
        _formState.value = _formState.value.copy(direction = direction)
    }

    fun updateEntryDateTime(dateTime: LocalDateTime) {
        _formState.value = _formState.value.copy(entryDateTime = dateTime)
    }

    fun updateEntryPrice(price: String) {
        _formState.value = _formState.value.copy(entryPrice = price)
    }

    fun updateExitDateTime(dateTime: LocalDateTime?) {
        _formState.value = _formState.value.copy(exitDateTime = dateTime)
    }

    fun updateExitPrice(price: String) {
        _formState.value = _formState.value.copy(exitPrice = price)
    }

    fun updateSize(size: String) {
        _formState.value = _formState.value.copy(size = size)
    }

    fun updateStopLoss(sl: String) {
        _formState.value = _formState.value.copy(stopLoss = sl)
    }

    fun updateTakeProfit(tp: String) {
        _formState.value = _formState.value.copy(takeProfit = tp)
    }

    fun updateFee(fee: String) {
        _formState.value = _formState.value.copy(fee = fee)
    }

    fun updateAccountId(accountId: Long) {
        _formState.value = _formState.value.copy(accountId = accountId)
    }

    fun updateSetupType(setupType: String) {
        _formState.value = _formState.value.copy(setupType = setupType)
    }

    fun updateEntryReason(reason: String) {
        _formState.value = _formState.value.copy(entryReason = reason)
    }

    fun updateExitReason(reason: String) {
        _formState.value = _formState.value.copy(exitReason = reason)
    }

    fun updateRuleAdherence(score: RuleAdherence?) {
        _formState.value = _formState.value.copy(ruleAdherenceScore = score)
    }

    fun updatePreTradeMentalState(state: MentalState?) {
        _formState.value = _formState.value.copy(preTradeMentalState = state)
    }

    fun updatePostTradeMentalState(state: MentalState?) {
        _formState.value = _formState.value.copy(postTradeMentalState = state)
    }

    fun updateSession(session: String) {
        _formState.value = _formState.value.copy(session = session)
    }

    fun updateScreenshotPath(path: String?) {
        _formState.value = _formState.value.copy(screenshotPath = path)
    }

    suspend fun save(): Result<Trade> {
        val state = _formState.value
        val entryPrice = state.entryPrice.toDoubleOrNull() ?: return Result.failure(Exception("Invalid entry price"))
        val size = state.size.toDoubleOrNull() ?: return Result.failure(Exception("Invalid size"))
        val fee = state.fee.toDoubleOrNull() ?: 0.0

        val exitPrice = state.exitPrice.toDoubleOrNull()
        val stopLoss = state.stopLoss.toDoubleOrNull()
        val takeProfit = state.takeProfit.toDoubleOrNull()

        val trade = Trade(
            id = if (isEditing) tradeId else 0,
            accountId = state.accountId,
            symbol = state.symbol,
            direction = state.direction,
            entryDateTime = state.entryDateTime,
            entryPrice = entryPrice,
            exitDateTime = state.exitDateTime,
            exitPrice = exitPrice,
            size = size,
            stopLoss = stopLoss,
            takeProfit = takeProfit,
            fee = fee,
            setupType = state.setupType.ifBlank { null },
            entryReason = state.entryReason.ifBlank { null },
            exitReason = state.exitReason.ifBlank { null },
            ruleAdherenceScore = state.ruleAdherenceScore,
            preTradeMentalState = state.preTradeMentalState,
            postTradeMentalState = state.postTradeMentalState,
            session = state.session.ifBlank { null },
            screenshotPath = state.screenshotPath,
            createdAt = if (isEditing) LocalDateTime.now() else LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        ).copyWithCalculations()

        return try {
            if (isEditing) {
                updateTradeUseCase(trade)
            } else {
                val id = addTradeUseCase(trade)
                Result.success(trade.copy(id = id))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun reset() {
        _formState.value = TradeFormState(
            entryDateTime = LocalDateTime.now(),
            direction = TradeDirection.LONG
        )
        tradeId = 0
        isEditing = false
    }
}

data class TradeFormState(
    val accountId: Long = 0,
    val symbol: String = "",
    val direction: TradeDirection = TradeDirection.LONG,
    val entryDateTime: LocalDateTime = LocalDateTime.now(),
    val entryPrice: String = "",
    val exitDateTime: LocalDateTime? = null,
    val exitPrice: String = "",
    val size: String = "",
    val stopLoss: String = "",
    val takeProfit: String = "",
    val fee: String = "0",
    val setupType: String = "",
    val entryReason: String = "",
    val exitReason: String = "",
    val ruleAdherenceScore: RuleAdherence? = null,
    val preTradeMentalState: MentalState? = null,
    val postTradeMentalState: MentalState? = null,
    val session: String = "",
    val screenshotPath: String? = null
)

sealed class Result<out T> {
    data class Success<out T>(val value: T) : Result<T>()
    data class Failure(val exception: Exception) : Result<Nothing>()
}