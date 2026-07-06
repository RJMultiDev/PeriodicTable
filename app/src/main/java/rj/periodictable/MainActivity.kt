package rj.periodictable

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import rj.periodictable.ui.navigation.AppNavigation
import rj.periodictable.ui.theme.PeriodicTableTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PeriodicTableTheme {
                AppNavigation()
            }
        }
    }
}
