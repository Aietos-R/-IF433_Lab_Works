package oop_130565_RafaelLesmana.Week10.TM_CryptoWallet

class WalletRepository<T> {
    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> {
        return items
    }
    fun <R : Any> search(predicate: (T) -> Boolean): List<T> {
            return items.filter(predicate)
    }
}