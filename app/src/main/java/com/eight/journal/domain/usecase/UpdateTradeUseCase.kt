package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.repository.TradeRepository
import javax.inject.Inject

class UpdateTradeUseCase @Inject constructor(
    private val tradeRepository: TradeRepository
) {
    operator fun invoke(trade: Trade) = tradeRepository.update(trade)
}