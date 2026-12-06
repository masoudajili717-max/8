package com.eight.journal.domain.usecase

import com.eight.journal.data.export.CsvExporter
import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.repository.TradeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ExportTradesUseCase @Inject constructor(
    private val tradeRepository: TradeRepository,
    private val csvExporter: CsvExporter
) {
    operator fun invoke(): Flow<CsvExporter.Result<android.net.Uri>> {
        val trades = tradeRepository.getAllForExport()
        return csvExporter.exportTrades(trades).asFlow()
    }
}