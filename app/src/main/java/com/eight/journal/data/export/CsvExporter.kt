package com.eight.journal.data.export

import android.content.ContentResolver
import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.eight.journal.domain.model.Trade
import com.eight.journal.domain.model.TradeDirection
import com.eight.journal.domain.model.TradeResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format.DateTimeFormatter
import kotlinx.datetime.format.FormatSpec
import kotlinx.datetime.format.Pattern
import java.io.OutputStream
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

class CsvExporter @Inject constructor(
    private val context: Context
) {
    private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
    private val numberFormat = DecimalFormat("#,##0.00", DecimalFormatSymbols(Locale.US))

    suspend fun exportTrades(trades: List<Trade>): Result<Uri> = withContext(Dispatchers.IO) {
        try {
            val csvContent = buildCsv(trades)
            val fileName = "trades_${LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"))}.csv"
            val uri = saveToMediaStore(csvContent, fileName)
            Result.success(uri)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun buildCsv(trades: List<Trade>): String {
        val sb = StringBuilder()
        // Header
        sb.appendLine("ID,Account,Symbol,Direction,Entry DateTime,Entry Price,Exit DateTime,Exit Price,Size,Stop Loss,Take Profit,Fee,Net P&L,R-Multiple,Risk:Reward,Setup Type,Entry Reason,Exit Reason,Rule Adherence,Pre-Trade Mental,Post-Trade Mental,Session,Result")

        trades.forEach { trade ->
            val exitDateTime = trade.exitDateTime?.format(dateFormatter) ?: ""
            val exitPrice = trade.exitPrice?.let { numberFormat.format(it) } ?: ""
            val stopLoss = trade.stopLoss?.let { numberFormat.format(it) } ?: ""
            val takeProfit = trade.takeProfit?.let { numberFormat.format(it) } ?: ""
            val netPnl = trade.netPnl?.let { numberFormat.format(it) } ?: ""
            val rMultiple = trade.rMultiple?.let { numberFormat.format(it) } ?: ""
            val riskReward = trade.riskRewardRatio?.let { numberFormat.format(it) } ?: ""

            sb.appendLine(
                "${trade.id}," +
                "\"${trade.accountId}\"," +
                "\"${trade.symbol}\"," +
                "${trade.direction.name}," +
                "\"${trade.entryDateTime.format(dateFormatter)}\"," +
                "${numberFormat.format(trade.entryPrice)}," +
                "\"$exitDateTime\"," +
                "$exitPrice," +
                "${numberFormat.format(trade.size)}," +
                "$stopLoss," +
                "$takeProfit," +
                "${numberFormat.format(trade.fee)}," +
                "$netPnl," +
                "$rMultiple," +
                "$riskReward," +
                "\"${trade.setupType ?: ""}\"," +
                "\"${trade.entryReason ?: ""}\"," +
                "\"${trade.exitReason ?: ""}\"," +
                "${trade.ruleAdherenceScore?.value ?: ""}," +
                "${trade.preTradeMentalState?.value ?: ""}," +
                "${trade.postTradeMentalState?.value ?: ""}," +
                "\"${trade.session ?: ""}\"," +
                "${trade.result.name}"
            )
        }
        return sb.toString()
    }

    private fun saveToMediaStore(content: String, fileName: String): Uri {
        val resolver: ContentResolver = context.contentResolver
        val contentValues = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
            put(MediaStore.MediaColumns.MIME_TYPE, "text/csv")
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
            }
        }

        val uri: Uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
            ?: throw RuntimeException("Failed to create MediaStore entry")

        resolver.openOutputStream(uri)?.use { outputStream ->
            outputStream.write(content.toByteArray())
        } ?: throw RuntimeException("Failed to open output stream")

        return uri
    }
}

sealed class Result<out T> {
    data class Success<out T>(val value: T) : Result<T>()
    data class Failure(val exception: Exception) : Result<Nothing>()
}