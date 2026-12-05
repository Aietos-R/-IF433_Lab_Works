package oop_130565_RafaelLesmana.week13

import java.io.File
import java.io.FileNotFoundException

data class TradeRecord(
    val id: Int,
    val symbol: String,
    val type: String,
    val margin: Double,
    val pnl: Double
)

fun TradeRecord.toCsv(): String {
    return "$id,$symbol,$type,$margin,$pnl"
}

fun fromCsvTrade(line: String): TradeRecord? {
    return try {
        val parts = line.split(",")
        val id = parts[0].trim().toInt()
        val symbol = parts[1].trim()
        val type = parts[2].trim()
        val margin = parts[3].trim().toDouble()
        val pnl = parts[4].trim().toDouble()
        TradeRecord(id, symbol, type, margin, pnl)
    } catch (e: Exception) {
        println("(Log) Data korup diabaikan: $line")
        null
    }
}

fun saveTrades(trades: List<TradeRecord>, path: String) {
    File(path).printWriter().use { writer ->
        trades.forEach { trade ->
            writer.println(trade.toCsv())
        }
    }
}

fun loadTrades(path: String): List<TradeRecord> {
    return try {
        File(path).readLines().mapNotNull { line ->
            fromCsvTrade(line)
        }
    } catch (e: FileNotFoundException) {
        println("Error: File $path tidak ditemukan.")
        emptyList()
    }
}

fun main() {
    val sampleTrades = listOf(
        TradeRecord(1, "BTCUSDT", "Long", 500.0, 75.5),
        TradeRecord(2, "ETHUSDT", "Short", 300.0, -20.0),
        TradeRecord(3, "SOLUSDT", "Long", 250.0, 40.0)
    )
    saveTrades(sampleTrades, "crypto_trades.csv")

    File("crypto_trades.csv").appendText("CORRUPT_ID, DOGEUSDT, Hold, XX ,YY\n")

    val loadedData = loadTrades("crypto_trades.csv")
    val totalPnl = loadedData.sumOf { it.pnl }

    println("\n=== DAFTAR TRADE VALID ===")
    loadedData.forEach { trade ->
        println("ID: ${trade.id} | ${trade.symbol} (${trade.type}) | Margin: ${trade.margin} | PnL: ${trade.pnl}")
    }
    println("==== TOTAL PnL BERSIH: $totalPnl ====")

}