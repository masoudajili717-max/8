package com.eight.journal.domain.usecase

import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.repository.TradeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTradesUseCase @Inject constructor(
    private val tradeRepository: TradeRepository
) {
    operator fun invoke(): Flow<List<Trade>> = tradeRepository.getAll()
}