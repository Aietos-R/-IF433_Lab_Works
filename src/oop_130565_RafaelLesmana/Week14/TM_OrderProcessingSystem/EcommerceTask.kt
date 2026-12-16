package oop_130565_RafaelLesmana.Week14
import java.io.File
import java.io.FileOutputStream

interface OrderRepository {
    fun saveOrder(itemName: String, finalPrice: Double, customerType: String)
}

class CsvOrderRepository(private val file: File = File("orders.csv")) : OrderRepository {
    override fun saveOrder(itemName: String, finalPrice: Double, customerType: String) {
        FileOutputStream(file, true).bufferedWriter().use { writer ->
            writer.write("$itemName,$finalPrice,$customerType")
            writer.newLine()
        }
    }
}

interface NotificationService {
    fun sendNotification(itemName: String)
}

class EmailNotifier : NotificationService {
    override fun sendNotification(itemName: String) {
        println("Email terkirim: Pesanan $itemName Anda telah dikonfirmasi!")
    }
}

interface PricingStrategy {
    val customerType: String
    fun calculate(price: Double): Double
}

class VipPricing : PricingStrategy {
    override val customerType = "VIP"
    override fun calculate(price: Double): Double = price * 0.90
}

class RegularPricing : PricingStrategy {
    override val customerType = "REGULAR"
    override fun calculate(price: Double): Double = price
}

class SafeOrderProcessor(
    private val repo: OrderRepository,
    private val notifier: NotificationService
) {
    fun processOrder(itemName: String, basePrice: Double, strategy: PricingStrategy) {
        val finalPrice = strategy.calculate(basePrice)

        println("Memproses pesanan $itemName seharga $finalPrice")
        repo.saveOrder(itemName, finalPrice, strategy.customerType)
        notifier.sendNotification(itemName)
    }

}