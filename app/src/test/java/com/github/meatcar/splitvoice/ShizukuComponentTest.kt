package com.github.meatcar.splitvoice

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment

@RunWith(RobolectricTestRunner::class)
class ShizukuComponentTest {
    @Test
    fun userServiceComponentUsesInstalledApplicationId() {
        val context = RuntimeEnvironment.getApplication()

        val component = routeServiceComponent(context)

        assertEquals(context.packageName, component.packageName)
        assertEquals(RouteService::class.java.name, component.className)
        assertEquals("com.github.thetrashkid.a2dpkeep", component.packageName)
    }
}
