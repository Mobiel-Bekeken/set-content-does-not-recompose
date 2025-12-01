package nl.mobielbekeken.setcontentdoesnotrecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.layout_main)
        findViewById<ComposeView>(R.id.composeView).setContent {
            var showText by remember { mutableStateOf(true) }
            LaunchedEffect(Unit) {
                delay(3.seconds)
                showText = false
            }
            if (showText) {
                Text("Text to show")
            }
        }
    }
}