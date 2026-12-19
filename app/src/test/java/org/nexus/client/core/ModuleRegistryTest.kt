package org.nexus.client.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ModuleRegistryTest {
    @Test
    fun moduleIdsAreUnique() {
        val ids = ModuleRegistry.modules.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun everyModuleHasDisplayText() {
        assertTrue(ModuleRegistry.modules.all {
            it.title.isNotBlank() && it.description.isNotBlank()
        })
    }

    @Test
    fun registryContainsExpectedCoreFeatures() {
        val ids = ModuleRegistry.modules.map { it.id }.toSet()
        assertTrue("performance-monitor" in ids)
        assertTrue("theme-engine" in ids)
        assertTrue("crash-diagnostics" in ids)
    }
}
