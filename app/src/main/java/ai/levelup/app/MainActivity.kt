package ai.levelup.app

import ai.levelup.app.navigation.LevelUpApp
import ai.levelup.app.ui.theme.GraphiteBase
import ai.levelup.app.ui.theme.LevelUpTheme
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LevelUpTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = GraphiteBase
                ) {
                    LevelUpApp()
                }
            }
        }
    }
}
