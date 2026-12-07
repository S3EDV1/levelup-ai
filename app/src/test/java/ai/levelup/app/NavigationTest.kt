package ai.levelup.app

import ai.levelup.app.navigation.Routes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The flow is the product: onboarding, then the chat, the four modes, the log, then
 * settings. These tests keep the route table honest.
 */
class NavigationTest {

    @Test
    fun thereAreTenScreensAndTenDistinctRoutes() {
        assertEquals(10, Routes.all.size)
        assertEquals(10, Routes.all.toSet().size)
    }

    @Test
    fun theAppLaunchesOnTheFirstRunScreen() {
        assertEquals(Routes.PERMISSIONS, Routes.flow.first())
    }

    @Test
    fun onboardingHandsOffToTheChat() {
        assertEquals(Routes.CHAT, Routes.flow[1])
    }

    @Test
    fun theFourModesComeOffTheChatInOrder() {
        assertEquals(
            listOf(Routes.RADAR, Routes.FLOATING_WINDOW, Routes.SIDE_PANEL, Routes.BOTTOM_SHEET),
            Routes.flow.subList(2, 6)
        )
    }

    @Test
    fun theLogComesBeforeSettings() {
        assertTrue(Routes.flow.indexOf(Routes.SESSION_LOG) < Routes.flow.indexOf(Routes.SETTINGS))
        assertEquals(Routes.SETTINGS, Routes.flow.last())
    }

    @Test
    fun everyRouteIsOnTheMainPathOrHangsOffIt() {
        Routes.attached.forEach { assertTrue("$it is in the main path and attached", it !in Routes.flow) }
        assertEquals(Routes.all.toSet(), (Routes.flow + Routes.attached).toSet())
    }

    @Test
    fun routesAreCleanIdentifiers() {
        Routes.all.forEach { route ->
            assertTrue("blank route", route.isNotBlank())
            assertTrue("$route has whitespace", route.none { it.isWhitespace() })
            assertEquals("$route should be lower snake case", route, route.lowercase())
        }
    }
}
