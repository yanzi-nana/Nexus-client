package org.nexus.client.monitoring

import android.app.ActivityManager
import android.content.Context
import android.os.Build
import android.os.PowerManager
import android.os.Process
import android.os.Debug

data class DeviceMetrics(
    val appMemoryMb: Int,
    val availableMemoryMb: Int,
    val totalMemoryMb: Int,
    val memoryLow: Boolean,
    val thermalStatus: String,
    val sdkLevel: Int
)

class DeviceMetricsReader(context: Context) {
    private val appContext = context.applicationContext

    fun read(): DeviceMetrics {
        val activityManager = appContext.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val powerManager = appContext.getSystemService(Context.POWER_SERVICE) as PowerManager

        val memoryInfo = ActivityManager.MemoryInfo().also(activityManager::getMemoryInfo)
        val processMemory = Debug.MemoryInfo().also { Debug.getMemoryInfo(it) }

        val appMemoryKb = processMemory.totalPss
        val totalMemory = memoryInfo.totalMem / 1024L / 1024L
        val availableMemory = memoryInfo.availMem / 1024L / 1024L

        val thermal = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            thermalLabel(powerManager.currentThermalStatus)
        } else {
            "Indisponível nesta versão"
        }

        return DeviceMetrics(
            appMemoryMb = appMemoryKb / 1024,
            availableMemoryMb = availableMemory.toInt(),
            totalMemoryMb = totalMemory.toInt(),
            memoryLow = memoryInfo.lowMemory,
            thermalStatus = thermal,
            sdkLevel = Build.VERSION.SDK_INT
        )
    }

    private fun thermalLabel(status: Int): String = when (status) {
        PowerManager.THERMAL_STATUS_NONE -> "Normal"
        PowerManager.THERMAL_STATUS_LIGHT -> "Leve"
        PowerManager.THERMAL_STATUS_MODERATE -> "Moderado"
        PowerManager.THERMAL_STATUS_SEVERE -> "Elevado"
        PowerManager.THERMAL_STATUS_CRITICAL -> "Crítico"
        PowerManager.THERMAL_STATUS_EMERGENCY -> "Emergência"
        PowerManager.THERMAL_STATUS_SHUTDOWN -> "Desligamento iminente"
        else -> "Desconhecido"
    }
}
