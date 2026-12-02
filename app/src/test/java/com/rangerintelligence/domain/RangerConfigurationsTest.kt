package com.rangerintelligence.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RangerConfigurationsTest {
    @Test
    fun includesInitialP703PowertrainTargets() {
        val engines = RangerConfigurations.all.map { it.engine }
        assertEquals(5, engines.size)
        assertTrue(engines.any { it.contains("2.0L Single-Turbo") })
        assertTrue(engines.any { it.contains("2.0L Bi-Turbo") })
        assertTrue(engines.any { it.contains("3.0L V6 Turbo Diesel") })
        assertTrue(engines.any { it.contains("EcoBoost Petrol") })
    }

    @Test
    fun everyConfigurationHasUniqueId() {
        val ids = RangerConfigurations.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }
}
