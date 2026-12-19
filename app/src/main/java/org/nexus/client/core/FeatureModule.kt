package org.nexus.client.core

/**
 * Contract for app-level features.
 * Modules are isolated UI/application features and do not expose third-party process access.
 */
interface FeatureModule {
    val id: String
    val title: String
    val description: String
    val category: ModuleCategory
    val isAvailable: Boolean
}

enum class ModuleCategory { MONITORING, PERSONALIZATION, DIAGNOSTICS }

object ModuleRegistry {
    val modules: List<FeatureModule> = listOf(
        BuiltInModule("performance-monitor", "Performance Monitor",
            "Acompanhe métricas disponíveis do próprio aplicativo e do dispositivo.",
            ModuleCategory.MONITORING, true),
        BuiltInModule("hud-designer", "HUD Designer",
            "Organize elementos visuais da interface do NEXUS.",
            ModuleCategory.PERSONALIZATION, true),
        BuiltInModule("theme-engine", "Theme Engine",
            "Personalize cores, transparência e aparência.",
            ModuleCategory.PERSONALIZATION, true),
        BuiltInModule("profiles", "Profile Manager",
            "Salve e alterne configurações do aplicativo.",
            ModuleCategory.PERSONALIZATION, false),
        BuiltInModule("crash-diagnostics", "Crash Diagnostics",
            "Consulte relatórios de falhas gerados pelo próprio NEXUS.",
            ModuleCategory.DIAGNOSTICS, false)
    )
}

private data class BuiltInModule(
    override val id: String,
    override val title: String,
    override val description: String,
    override val category: ModuleCategory,
    override val isAvailable: Boolean
) : FeatureModule
