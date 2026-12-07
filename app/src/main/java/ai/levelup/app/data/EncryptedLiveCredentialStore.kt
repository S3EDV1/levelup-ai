package ai.levelup.app.data

import android.content.Context

/**
 * The store the app actually runs on: EncryptedSharedPreferences, backed by the
 * Android keystore. The key survives a restart because it is on disk, encrypted with
 * a key the keystore holds.
 */
class EncryptedLiveCredentialStore(context: Context) : LiveCredentialStore {

    private val appContext = context.applicationContext

    override fun read(): String = LiveCredential.read(appContext) ?: ""

    override fun save(apiKey: String) = LiveCredential.save(appContext, apiKey)

    override fun clear() = LiveCredential.clear(appContext)

    override fun has(): Boolean = LiveCredential.has(appContext)
}
