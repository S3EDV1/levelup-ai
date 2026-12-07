package ai.levelup.app

import ai.levelup.app.data.EncryptedLiveCredentialStore
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * The key row promises the key is stored encrypted on the device. This is the test
 * that makes that true rather than a sentence: save through one store, read it back
 * through a brand new one built from the application context, which only finds the
 * value because it went to disk.
 *
 * Runs on a device or emulator: ./gradlew :app:connectedDebugAndroidTest
 */
@RunWith(AndroidJUnit4::class)
class LiveCredentialPersistenceTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun clean() {
        EncryptedLiveCredentialStore(context).clear()
    }

    @Test
    fun aSavedKeyIsReadBackByAFreshStore() {
        EncryptedLiveCredentialStore(context).save("test-key-1234")

        val reopened = EncryptedLiveCredentialStore(context)
        assertEquals("test-key-1234", reopened.read())
        assertTrue(reopened.has())
    }

    @Test
    fun clearingRemovesIt() {
        val store = EncryptedLiveCredentialStore(context)
        store.save("test-key-1234")
        store.clear()
        assertEquals("", EncryptedLiveCredentialStore(context).read())
    }

    @Test
    fun theKeyIsNotStoredInTheClear() {
        EncryptedLiveCredentialStore(context).save("plain-text-marker")
        val raw = context.getSharedPreferences("levelup_secrets", android.content.Context.MODE_PRIVATE)
            .all.toString()
        // The encrypted file is a different store; if the plain one held it, this fails.
        assertTrue("key leaked into an unencrypted preferences file", !raw.contains("plain-text-marker"))
    }
}
