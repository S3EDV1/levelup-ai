package ai.levelup.app.data

/**
 * The seam the settings screen writes through, so the screen can be rendered and
 * tested without the Android keystore. The app itself always uses
 * EncryptedLiveCredentialStore.
 */
interface LiveCredentialStore {
    fun read(): String
    fun save(apiKey: String)
    fun clear() = Unit
    fun has(): Boolean = read().isNotEmpty()

    object InMemory : LiveCredentialStore {
        private var key: String = ""
        override fun read(): String = key
        override fun save(apiKey: String) {
            key = apiKey.trim()
        }
        override fun clear() {
            key = ""
        }
    }
}
