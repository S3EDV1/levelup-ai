package ai.levelup.app.navigation

/**
 * The ten screens, in the order they were designed.
 *
 * Routes are plain strings; the label a person sees lives in the mode menu, in
 * strings.xml, not here.
 */
object Routes {
    const val CHAT = "chat"
    const val READ_STATE = "read_state"
    const val RADAR = "radar"
    const val FLOATING_WINDOW = "floating_window"
    const val SIDE_PANEL = "side_panel"
    const val BOTTOM_SHEET = "bottom_sheet"
    const val SESSION_LOG = "session_log"
    const val SETTINGS = "settings"
    const val MARKERS = "markers"
    const val PERMISSIONS = "permissions"
    const val VOICE = "voice"

    /** The main path, in the order the screens were designed. */
    val flow = listOf(
        PERMISSIONS,
        CHAT,
        RADAR,
        FLOATING_WINDOW,
        SIDE_PANEL,
        BOTTOM_SHEET,
        SESSION_LOG,
        SETTINGS
    )

    /** The two screens that hang off settings rather than the main path. */
    val attached = listOf(MARKERS, READ_STATE, VOICE)

    /** Every route the app can show. */
    val all = flow + attached
}
