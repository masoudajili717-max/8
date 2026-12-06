package com.eight.journal.domain.usecase

import com.eight.journal.domain.repository.TradeRepository
import javax.inject.Inject

class DeleteTradeUseCase @Inject constructor(
    private val tradeRepository: TradeRepository
) {
    operator fun invoke(tradeId: Long) = tradeRepository.delete(tradeId)
}