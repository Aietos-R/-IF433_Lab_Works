package oop_130565_RafaelLesmana.Week11.TM_SmartHome

data class SmartDevice(
    var name: String,
    var category: String,
    var isOnline: Boolean = false,
    var powerLoad: Int = 0
)