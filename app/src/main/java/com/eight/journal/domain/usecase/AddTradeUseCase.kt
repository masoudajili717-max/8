package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.repository.TradeRepository
import javax.inject.Inject

class AddTradeUseCase @Inject constructor(
    private val tradeRepository: TradeRepository
) {
    operator fun invoke(trade: Trade): Long = tradeRepository.insert(trade)
}