package com.eight.journal.ui.trades

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eight.journal.domain.model.Account
import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.model.TradeDirection
import com.eight.journal.domain.usecase.AddTradeUseCase
import com.eight.journal.domain.usecase.GetAccountsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.datetime.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class QuickAddTradeViewModel @Inject constructor(
    private val addTradeUseCase: AddTradeUseCase,
    private val getAccountsUseCase: GetAccountsUseCase
) : ViewModel() {

    private val _formState = MutableStateFlow(QuickTradeFormState())
    val formState: kotlinx.coroutines.flow.StateFlow<QuickTradeFormState> = _formState

    val accounts = getAccountsUseCase().stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    fun updateSymbol(symbol: String) {
        _formState.value = _formState.value.copy(symbol = symbol.uppercase())
    }

    fun updateDirection(direction: TradeDirection) {
        _formState.value = _formState.value.copy(direction = direction)
    }

    fun updateEntryPrice(price: String) {
        _formState.value = _formState.value.copy(entryPrice = price)
    }

    fun updateSize(size: String) {
        _formState.value = _formState.value.copy(size = size)
    }

    fun updateStopLoss(sl: String) {
        _formState.value = _formState.value.copy(stopLoss = sl)
    }

    fun updateAccountId(accountId: Long) {
        _formState.value = _formState.value.copy(accountId = accountId)
    }

    fun updateSession(session: String) {
        _formState.value = _formState.value.copy(session = session)
    }

    suspend fun save(): Result<Trade> {
        val state = _formState.value
        val entryPrice = state.entryPrice.toDoubleOrNull() ?: return Result.failure(Exception("Invalid entry price"))
        val size = state.size.toDoubleOrNull() ?: return Result.failure(Exception("Invalid size"))
        val stopLoss = state.stopLoss.toDoubleOrNull()

        val trade = Trade(
            id = 0,
            accountId = state.accountId,
            symbol = state.symbol,
            direction = state.direction,
            entryDateTime = LocalDateTime.now(),
            entryPrice = entryPrice,
            exitDateTime = null,
            exitPrice = null,
            size = size,
            stopLoss = stopLoss,
            takeProfit = null,
            fee = 0.0,
            setupType = null,
            entryReason = "Quick entry",
            exitReason = null,
            ruleAdherenceScore = null,
            preTradeMentalState = null,
            postTradeMentalState = null,
            session = state.session.ifBlank { null },
            screenshotPath = null,
            createdAt = LocalDateTime.now(),
            updatedAt = LocalDateTime.now()
        ).copyWithCalculations()

        return try {
            val id = addTradeUseCase(trade)
            Result.success(trade.copy(id = id))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun reset() {
        _formState.value = QuickTradeFormState()
    }
}

data class QuickTradeFormState(
    val accountId: Long = 0,
    val symbol: String = "",
    val direction: TradeDirection = TradeDirection.LONG,
    val entryPrice: String = "",
    val size: String = "",
    val stopLoss: String = "",
    val session: String = ""
)

sealed class Result<out T> {
    data class Success<out T>(val value: T) : Result<T>()
    data class Failure(val exception: Exception) : Result<Nothing>()
}