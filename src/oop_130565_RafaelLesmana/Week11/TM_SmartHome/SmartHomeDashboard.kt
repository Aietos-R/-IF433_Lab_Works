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
}