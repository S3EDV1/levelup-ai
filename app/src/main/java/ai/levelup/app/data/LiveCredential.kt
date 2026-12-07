package ai.levelup.app.data

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

/**
 * The one place the Live API credential is read from and written to.
 *
 * The key is never compiled in and never in the repo. He pastes it once on the
 * settings screen; it lands in EncryptedSharedPreferences, backed by the Android
 * keystore, and every session reads it through here. Swapping to Firebase AI Logic
 * or to server-minted ephemeral tokens later means changing this class and nothing
 * else.
 *
 * This is not a production setup: a key on the device is a key on the device. It is
 * here because it is what can be stood up tonight without a Firebase project.
 */
object LiveCredential {

    /**
     * The model every session asks for. One line to change.
     *
     * Flash on the free tier is 5 requests a minute and 20 a day, which a chat app
     * burns through in a conversation. The Lite models give 500 a day at 15 a
     * minute, so Lite is the default. The daily cap is per project, not per key,
     * and it resets at midnight Pacific.
     */
    const val MODEL = "gemini-3.5-flash-lite"

    private const val FILE = "levelup_secrets"
    private const val KEY = "gemini_api_key"

    fun read(context: Context): String? =
        prefs(context).getString(KEY, null)?.takeIf { it.isNotBlank() }

    fun save(context: Context, apiKey: String) {
        prefs(context).edit().putString(KEY, apiKey.trim()).apply()
    }

    fun clear(context: Context) {
        prefs(context).edit().remove(KEY).apply()
    }

    fun has(context: Context): Boolean = read(context) != null

    private fun prefs(context: Context) = EncryptedSharedPreferences.create(
        context,
        FILE,
        MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(),
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )
}
