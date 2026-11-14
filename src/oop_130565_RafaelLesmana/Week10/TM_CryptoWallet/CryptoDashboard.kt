package oop_130565_RafaelLesmana.Week10.TM_CryptoWallet

fun main() {
    val coinRepo = WalletRepository<Coin>()

    coinRepo.add(Coin("BTC", 1.5))
    coinRepo.add(Coin("ETH", 12.0))
    coinRepo.add(Coin("USDT", 2500.0))

    val response = ApiResponse("200 OK", coinRepo.getAll())

    println("=== STATUS RESPONS: ${response.status} ===")
    response.data.forEach { coin ->
        println("Koin: ${coin.name}, Saldo: ${coin.balance}")
    }
    val txRepo = WalletRepository<Transaction>()
    txRepo.add(Transaction("TX-001", 500.0))
    txRepo.add(Transaction("TX-002", 120.0))

    println("\n=== DATA TRANSAKSI ===")
    txRepo.getAll().forEach { tx ->
        println("ID Transaksi: ${tx.id}, Jumlah: ${tx.amount}")
    }
}