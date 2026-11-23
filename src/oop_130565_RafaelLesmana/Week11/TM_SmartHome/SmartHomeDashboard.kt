package oop_130565_RafaelLesmana.Week11.TM_SmartHome

fun main() {
    val homeDevices = mutableListOf<SmartDevice>()

    val livingRoomLamp = SmartDevice(
        name = "Philips WiZ Living Room",
        category = "Lighting",
        isOnline = true,
        powerLoad = 12
    ).apply {
        isOnline = true
        powerLoad = 12
    }.also {
        homeDevices.add(it)
    }

    SmartDevice("Ezviz Outdoor", "Camera").apply {
        isOnline = true
        powerLoad = 5
    }.also {
        println("(LOG) Kamera terhubung: ${it.name}")
        homeDevices.add(it)
    }

    val acUnit = run {
        val ac = SmartDevice("Daikin Inverter (Kabel 3x2.5)", "HVAC", false, 800)
        ac
    }
    homeDevices.add(acUnit)

    val petFeeder = SmartDevice("Picolo's Auto Feeder", "Pet Care", true, 10)
    homeDevices.add(petFeeder)

    println("\n=== PENCARIAN PERANGKAT KAMERA ===")
    val searchResult = homeDevices.find { it.category == "Camera" }
    searchResult?.let {
        println(it.diagnose())
    }

    println("\n=== RINGKASAN SMART HOME ===")
    with(homeDevices) {
        println("Total perangkat terdaftar: ${this.size}")
    }

    val totalPower = homeDevices.run {
        sumOf { it.powerLoad }
    }
    println("Total beban daya: $totalPower Watt")

    println("\n=== DIAGNOSTIK SEMUA PERANGKAT ===")
    homeDevices.forEach {
        println(it.diagnose())
    }
}